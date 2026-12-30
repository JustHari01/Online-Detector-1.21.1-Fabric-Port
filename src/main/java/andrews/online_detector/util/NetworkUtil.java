package andrews.online_detector.util;

import andrews.online_detector.network.server.MessageServerSelectPlayer;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;

import java.util.UUID;

public class NetworkUtil
{
	public static void newSelectPlayerMessage(BlockPos pos, UUID uuid) {
        ClientPlayNetworking.send(new MessageServerSelectPlayer(pos,uuid));
    }
}
