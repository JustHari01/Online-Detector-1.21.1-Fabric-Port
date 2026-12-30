package andrews.online_detector.network.server;

import andrews.online_detector.block_entities.AdvancedOnlineDetectorBlockEntity;
import andrews.online_detector.util.Reference;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.UUID;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public record MessageServerSelectPlayer(BlockPos pos, UUID uuid) implements CustomPacketPayload {
    public static final Type<MessageServerSelectPlayer> TYPE = new Type<>(
        ResourceLocation.fromNamespaceAndPath(Reference.MODID, "select_player_packet"));
    public static final StreamCodec<RegistryFriendlyByteBuf,MessageServerSelectPlayer> CODEC =
        StreamCodec.of((buf,msg) -> {
            buf.writeBlockPos(msg.pos);
            buf.writeUUID(msg.uuid);
        }, buf -> new MessageServerSelectPlayer(buf.readBlockPos(),buf.readUUID()));
    @Override public Type<MessageServerSelectPlayer> type() { return TYPE; }

    public static void registerPacket() {
        PayloadTypeRegistry.playC2S().register(TYPE,CODEC);
        ServerPlayNetworking.registerGlobalReceiver(TYPE,(msg,ctx) -> {
            var player=ctx.player();
            var level=player.serverLevel();
            var pos=msg.pos;
            if (player.isSpectator() || !player.canInteractWithBlock(pos, 1.0)
                || !level.hasChunkAt(pos) || !level.mayInteract(player,pos)) return;
            var target=level.getServer().getPlayerList().getPlayer(msg.uuid);
            if (target==null || !(level.getBlockEntity(pos) instanceof AdvancedOnlineDetectorBlockEntity detector)) return;
            detector.setOwnerUUID(msg.uuid);
            detector.setOwnerName(target.getGameProfile().getName());
            var head=new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.PLAYER_HEAD);
            head.set(net.minecraft.core.component.DataComponents.PROFILE,
                new net.minecraft.world.item.component.ResolvableProfile(target.getGameProfile()));
            detector.setOwnerHead(head);
            detector.setChanged();
            level.sendBlockUpdated(pos,detector.getBlockState(),detector.getBlockState(),2);
        });
    }
}
