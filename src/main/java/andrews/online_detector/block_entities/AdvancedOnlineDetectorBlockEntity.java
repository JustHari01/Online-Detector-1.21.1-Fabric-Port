package andrews.online_detector.block_entities;

import andrews.online_detector.objects.blocks.AdvancedOnlineDetectorBlock;
import andrews.online_detector.registry.ODBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AdvancedOnlineDetectorBlockEntity extends OnlineDetectorBlockEntity
{
	public AdvancedOnlineDetectorBlockEntity(BlockPos pos, BlockState state)
	{
		super(ODBlockEntities.ADVANCED_ONLINE_DETECTOR, pos, state);
	}

	public static void tick(Level level, BlockPos pos, BlockState state, AdvancedOnlineDetectorBlockEntity blockEntity)
	{
		// Reduces how often the TileEntity attempts to run the code
		if(level.getGameTime() % (long) blockEntity.updateFrequency == 0L)
		{	
			// We make sure everything happens server side.
			if(level instanceof ServerLevel serverLevel)  // TODO: Once I make a Core Mod, add a isServerSide check and replace this
			{
				List<UUID> playerIDs = new ArrayList<>();
				for(Player player : serverLevel.getServer().getPlayerList().getPlayers())
					playerIDs.add(player.getUUID());

				boolean isActive = state.getValue(AdvancedOnlineDetectorBlock.IS_ACTIVE);
				boolean shouldBeActive = playerIDs.contains(blockEntity.getOwnerUUID());
				if (isActive != shouldBeActive)
					level.setBlockAndUpdate(pos, state.setValue(AdvancedOnlineDetectorBlock.IS_ACTIVE, shouldBeActive));
			}
		}
	}
}
