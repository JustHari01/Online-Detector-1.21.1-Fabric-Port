package andrews.online_detector.block_entities.render;

import andrews.online_detector.block_entities.OnlineDetectorBlockEntity;
import andrews.online_detector.util.NetworkUtil;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.Items;

public class AdvancedOnlineDetectorBlockEntityRenderer extends OnlineDetectorBlockEntityRenderer
{
	public AdvancedOnlineDetectorBlockEntityRenderer(BlockEntityRendererProvider.Context context)
	{
		super(context);
	}

	@Override
	protected void renderPlayerFace(OnlineDetectorBlockEntity blockEntity, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay)
	{
		if(blockEntity.getOwnerUUID() != null && blockEntity.getOwnerName() != null)
			if(blockEntity.getOwnerHead().getItem() == Items.AIR)
				blockEntity.setOwnerHead(getCustomHead(blockEntity.getOwnerName()));

		int i = (int)blockEntity.getBlockPos().asLong();
		// We make sure the stack has been initialized before attempting to render it
		if(blockEntity.getOwnerHead().getItem() != Items.AIR)
			Minecraft.getInstance().getItemRenderer().renderStatic(blockEntity.getOwnerHead(), ItemDisplayContext.FIXED, packedLight, packedOverlay, poseStack, bufferSource, blockEntity.getLevel(), i);
	}
}
