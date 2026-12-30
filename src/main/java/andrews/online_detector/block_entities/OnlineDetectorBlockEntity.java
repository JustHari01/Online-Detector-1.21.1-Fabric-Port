package andrews.online_detector.block_entities;

import andrews.online_detector.OnlineDetector;
import andrews.online_detector.objects.blocks.OnlineDetectorBlock;
import andrews.online_detector.registry.ODBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class OnlineDetectorBlockEntity extends BlockEntity
{
	private UUID ownerID;
	private String ownerName;
	protected int updateFrequency;
	private ItemStack ownerHead = new ItemStack(Items.AIR);
	
	public OnlineDetectorBlockEntity(BlockPos pos, BlockState state)
	{
		super(ODBlockEntities.ONLINE_DETECTOR, pos, state);
		this.updateFrequency = OnlineDetector.OD_CONFIG.ODCommonConfig.onlineCheckFrequency;
	}
	
	public OnlineDetectorBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState state)
	{
		super(blockEntityType, pos, state);
		this.updateFrequency = OnlineDetector.OD_CONFIG.ODCommonConfig.onlineCheckFrequency;
	}

	public static void tick(Level level, BlockPos pos, BlockState state, OnlineDetectorBlockEntity blockEntity)
	{
		// Reduces how often the TileEntity attempts to run the code
		if(level.getGameTime() % (long) blockEntity.updateFrequency == 0L)
		{	
			// We make sure everything happens server side.
			if(level instanceof ServerLevel serverLevel) // TODO: Once I make a Core Mod, add a isServerSide check and replace this
			{
				List<UUID> playerIDs = new ArrayList<>();
				for(Player player : serverLevel.getServer().getPlayerList().getPlayers())
					playerIDs.add(player.getUUID());

				boolean isActive = state.getValue(OnlineDetectorBlock.IS_ACTIVE);
				boolean shouldBeActive = playerIDs.contains(blockEntity.getOwnerUUID());
				if (isActive != shouldBeActive)
					level.setBlockAndUpdate(pos, state.setValue(OnlineDetectorBlock.IS_ACTIVE, shouldBeActive));
			}
		}
	}

	// Used to synchronize the TileEntity with the client when the chunk it is in is loaded
	@Override
	public CompoundTag getUpdateTag(net.minecraft.core.HolderLookup.Provider registries)
	{
		CompoundTag compound = new CompoundTag();
		this.saveToNBT(compound, registries);
		return compound;
	}

	// Used to synchronize the TileEntity with the client when the chunk it is in is loaded
	@Nullable
	@Override
	public Packet<ClientGamePacketListener> getUpdatePacket()
	{
		// Will get tag from #getUpdateTag
		return ClientboundBlockEntityDataPacket.create(this);
	}

	@Override
	protected void saveAdditional(CompoundTag compound, net.minecraft.core.HolderLookup.Provider registries)
	{
		super.saveAdditional(compound, registries);
		this.saveToNBT(compound, registries);
	}

	@Override
	protected void loadAdditional(CompoundTag compound, net.minecraft.core.HolderLookup.Provider registries)
	{
		super.loadAdditional(compound, registries);
		this.loadFromNBT(compound, registries);
	}

	/**
	 * Used to save data to the NBT
	 */
	private void saveToNBT(CompoundTag compound, net.minecraft.core.HolderLookup.Provider registries)
	{
		CompoundTag onlineDetectorNBT = new CompoundTag();
		if(this.ownerID != null)
			onlineDetectorNBT.putUUID("OwnerID", this.ownerID);
		if(this.ownerName != null)
			onlineDetectorNBT.putString("OwnerName", this.ownerName);
		if(this.ownerHead != null && !this.ownerHead.isEmpty())
			onlineDetectorNBT.put("OwnerHead", this.ownerHead.save(registries));
		compound.put("OnlineDetectorValues", onlineDetectorNBT);
	}
	
	/**
	 * Used to load data from the NBT
	 */
	private void loadFromNBT(CompoundTag compound, net.minecraft.core.HolderLookup.Provider registries)
	{
		CompoundTag onlineDetectorNBT = compound.getCompound("OnlineDetectorValues");
		if(onlineDetectorNBT.contains("OwnerID"))
			this.ownerID = onlineDetectorNBT.getUUID("OwnerID");
		if(onlineDetectorNBT.contains("OwnerName", Tag.TAG_STRING))
			this.ownerName = onlineDetectorNBT.getString("OwnerName");
		if(onlineDetectorNBT.contains("OwnerHead"))
			this.ownerHead = ItemStack.parseOptional(registries, onlineDetectorNBT.getCompound("OwnerHead"));
	}
	
	/**
	 * @return - The UUID of the Player this OnlineDetector was assigned to.
	 */
	public UUID getOwnerUUID()
	{
		return this.ownerID;
	}
	
	/**
	 * Sets the owner of this OnlineDetector
	 * @param uuid - The UUID of the player that will be assigned as the owner of this OnlineDetector
	 */
	public void setOwnerUUID(UUID uuid)
	{
		this.ownerID = uuid;
	}
	
	/**
	 * @return - The Name of the Player this OnlineDetector was assigned to.
	 */
	public String getOwnerName()
	{
		return this.ownerName;
	}
	
	/**
	 * Sets the owner name of this OnlineDetector
	 * @param name - The name of the player that will be assigned as the owner of this OnlineDetector
	 */
	public void setOwnerName(String name)
	{
		this.ownerName = name;
	}
	
	public ItemStack getOwnerHead()
	{
		return this.ownerHead;
	}
	
	public void setOwnerHead(ItemStack stack)
	{
		this.ownerHead = stack;
	}
}
