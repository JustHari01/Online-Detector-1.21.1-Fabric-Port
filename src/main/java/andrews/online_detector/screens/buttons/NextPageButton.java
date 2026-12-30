package andrews.online_detector.screens.buttons;

import andrews.online_detector.screens.menus.AdvancedOnlineDetectorScreen;
import andrews.online_detector.util.Reference;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;


public class NextPageButton extends AbstractButton
{
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Reference.MODID, "textures/gui/menus/advanced_online_detector_menu.png");
	private final AdvancedOnlineDetectorScreen screen;
	
	public NextPageButton(int xPos, int yPos, AdvancedOnlineDetectorScreen screen)
	{
		super(xPos, yPos, 14, 14, Component.literal(""));
		this.screen = screen;
	}

	@Override
	public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick)
	{
		int u = this.isHoveredOrFocused() ? 14 : 0;
		int v = 169;

		this.active = true;
		if(!(this.screen.getCurrentPage() < this.screen.getTotalPages()))
		{
			this.active = false;
			u = 28;
		}
		// Renders the Button
		graphics.setColor(1.0f, 1.0f, 1.0f, this.alpha);
		graphics.blit(TEXTURE, this.getX(), this.getY(), u, v, this.getWidth(), this.getHeight());
		graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput output)
	{
		this.defaultButtonNarrationText(output);
	}

	@Override
	public void onPress()
	{
		this.screen.increasePage();
	}
}
