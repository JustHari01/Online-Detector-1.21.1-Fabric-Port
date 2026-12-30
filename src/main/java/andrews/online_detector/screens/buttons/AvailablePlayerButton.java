package andrews.online_detector.screens.buttons;

import andrews.online_detector.block_entities.AdvancedOnlineDetectorBlockEntity;
import andrews.online_detector.screens.menus.AdvancedOnlineDetectorScreen;
import andrews.online_detector.util.NetworkUtil;
import andrews.online_detector.util.Reference;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.UUID;

public class AvailablePlayerButton extends AbstractButton
{
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Reference.MODID, "textures/gui/menus/advanced_online_detector_menu.png");
	private final Font fontRenderer;
	private final PlayerInfo playerInfo;
	private final AdvancedOnlineDetectorBlockEntity blockEntity;
	private final AdvancedOnlineDetectorScreen screen;
	private final int buttonIdx;
	
	public AvailablePlayerButton(AdvancedOnlineDetectorBlockEntity blockEntity, PlayerInfo playerInfo, int xPos, int yPos, AdvancedOnlineDetectorScreen screen, int buttonIdx)
	{
		super(xPos, yPos, 165, 12, Component.literal(""));
		this.fontRenderer = Minecraft.getInstance().font;
		this.blockEntity = blockEntity;
		this.playerInfo = playerInfo;
		this.screen = screen;
		this.buttonIdx = buttonIdx;
	}

	@Override
	public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick)
	{
		int u = 0;
		int v = this.isHoveredOrFocused() ? 143 : 131;

		this.active = true;
		if(this.buttonIdx < (this.screen.getCurrentPage() * 5) - 5 || this.buttonIdx >= this.screen.getCurrentPage() * 5)
		{
			this.active = false;
			v = 244;
		}
		//Renders the Button
		graphics.setColor(1.0f, 1.0f, 1.0f, this.alpha);
		graphics.blit(TEXTURE, this.getX(), this.getY(), u, v, this.getWidth(), this.getHeight());
		if(!(this.buttonIdx < (this.screen.getCurrentPage() * 5) - 5 || this.buttonIdx >= this.screen.getCurrentPage() * 5))
		{
			graphics.drawString(this.fontRenderer, this.playerInfo.getProfile().getName(), this.getX() + 12, this.getY() + 2, 0x000000, false);
			graphics.pose().pushPose();
			graphics.pose().translate(this.getX() + 1, this.getY() + 1, 0);
			graphics.pose().scale(1.25F, 1.25F, 1.0F);
			graphics.setColor(1F, 1F, 1F, 1F);
			graphics.blit(this.playerInfo.getSkin().texture(), 0, 0, 8, 8, 8.0F, 8, 8, 8, 64, 64);
			graphics.pose().popPose();
		}
		graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
	}

	@Override
	public void onPress()
	{
		if(this.playerInfo.getProfile().getId() != null)
		{
			UUID uuid = this.playerInfo.getProfile().getId();
			String name = this.playerInfo.getProfile().getName();
			NetworkUtil.newSelectPlayerMessage(this.blockEntity.getBlockPos(), uuid);
		}
		Minecraft.getInstance().setScreen(null);
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput output)
	{
		this.defaultButtonNarrationText(output);
	}
}
