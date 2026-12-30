package probe;
import andrews.online_detector.registry.ODBlocks;
import andrews.online_detector.block_entities.OnlineDetectorBlockEntity;
import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import java.util.UUID;
public class ServerCheck implements DedicatedServerModInitializer {
 public void onInitializeServer(){
  ServerLifecycleEvents.SERVER_STARTED.register(server->{
   var w=server.overworld();
   var pos=new BlockPos(0,100,0);
   for(var b:new net.minecraft.world.level.block.Block[]{ODBlocks.ONLINE_DETECTOR,ODBlocks.ADVANCED_ONLINE_DETECTOR}){
    var id=net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(b);
    if(server.getRecipeManager().byKey(id).isEmpty()) throw new AssertionError(id);
    w.setBlockAndUpdate(pos,b.defaultBlockState());
    var be=(OnlineDetectorBlockEntity)w.getBlockEntity(pos);
    var owner=UUID.randomUUID();
    be.setOwnerUUID(owner);
    be.setOwnerName("TestUser");
    be.setOwnerHead(new ItemStack(Items.PLAYER_HEAD));
    var nbt=be.saveWithoutMetadata(w.registryAccess());
    w.removeBlock(pos,false);
    w.setBlockAndUpdate(pos,b.defaultBlockState());
    var copy=(OnlineDetectorBlockEntity)w.getBlockEntity(pos);
    copy.loadWithComponents(nbt,w.registryAccess());
    if(!owner.equals(copy.getOwnerUUID()) || !"TestUser".equals(copy.getOwnerName()) || !copy.getOwnerHead().is(Items.PLAYER_HEAD)) throw new AssertionError(nbt);
    var player=new net.minecraft.server.level.ServerPlayer(server,w,
        new com.mojang.authlib.GameProfile(owner,"TestUser"),net.minecraft.server.level.ClientInformation.createDefault());
    server.getWorldData().overworldData().setGameTime(200L);
    var players=server.getPlayerList().getPlayers();
    var ticker=copy.getBlockState().getTicker(w,copy.getType());
    for(boolean online:new boolean[]{false,true,false}){
     if(online) players.add(player); else players.remove(player);
     ((net.minecraft.world.level.block.entity.BlockEntityTicker)ticker).tick(w,pos,w.getBlockState(pos),copy);
     var state=w.getBlockState(pos);
     for(boolean inverse:new boolean[]{false,true}){
      var mode=state.setValue(andrews.online_detector.objects.blocks.OnlineDetectorBlock.IS_INVERTED,inverse);
      for(var dir:net.minecraft.core.Direction.values()){
       int expected=(online!=inverse && dir!=net.minecraft.core.Direction.DOWN)?15:0;
       if(mode.getSignal(w,pos,dir)!=expected) throw new AssertionError(id+" "+online+" "+dir);
      }
     }
    }
    System.out.println("PASS 36 simulated signal checks "+id);
    w.removeBlock(pos,false);
    System.out.println("PASS recipe placement NBT "+id);
   }
  });
 }
}
