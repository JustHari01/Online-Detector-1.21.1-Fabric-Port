package andrews.online_detector.screens.menus;

import andrews.online_detector.block_entities.AdvancedOnlineDetectorBlockEntity;
import andrews.online_detector.screens.buttons.AvailablePlayerButton;
import andrews.online_detector.screens.buttons.NextPageButton;
import andrews.online_detector.screens.buttons.PreviousPageButton;
import andrews.online_detector.util.Reference;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;

public class AdvancedOnlineDetectorScreen extends Screen
{
	private static final ResourceLocation MENU_TEXTURE = ResourceLocation.fromNamespaceAndPath(Reference.MODID, "textures/gui/menus/advanced_online_detector_menu.png");
	private static final Component TITLE = Component.translatable("gui.online_detector.advanced_online_detector");
	private static final Component TRACKING_TXT = Component.translatable("gui.online_detector.tracking");
	private static final Component AVAILABLE_TXT = Component.translatable("gui.online_detector.available");
	private final AdvancedOnlineDetectorBlockEntity blockEntity;
	private int x, y;
	private final int textureWidth, textureHeight;
	private int totalPages;
	private int currentPage;
	
	public AdvancedOnlineDetectorScreen(AdvancedOnlineDetectorBlockEntity blockEntity)
	{
		super(TITLE);
		this.blockEntity = blockEntity;
		this.textureWidth = 177;
		this.textureHeight = 131;
		this.currentPage = 1;
	}
	
	@Override
	protected void init()
	{
		this.x = (this.width - this.textureWidth) / 2;
		this.y = (this.height - this.textureHeight) / 2;
		// The Buttons in the Gui Menu
		ArrayList<PlayerInfo> playerList = new ArrayList<>();
		if(Minecraft.getInstance().getConnection() != null)
			playerList.addAll(Minecraft.getInstance().getConnection().getOnlinePlayers());
		this.totalPages = (int) Math.ceil(playerList.size() / 5.0D);
		int buttonIndex = 0;
		for (PlayerInfo playerInfo : playerList)
		{
			this.addRenderableWidget(new AvailablePlayerButton(this.blockEntity, playerInfo, this.x + 6, this.y + 51 + (buttonIndex * 12) - ((int) Math.floor(buttonIndex / 5) * 60), this, buttonIndex));
			buttonIndex++;
		}
		// Page control Buttons
		this.addRenderableWidget(new PreviousPageButton(this.x + 5, this.y + 113, this));
		this.addRenderableWidget(new NextPageButton(this.x + 158, this.y + 113, this));
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick)
	{
		// Renders background gradient
		this.renderTransparentBackground(graphics);
		// Renders screen texture
		graphics.blit(MENU_TEXTURE, this.x, this.y, 0, 0, this.textureWidth, this.textureHeight);
		// Renders screen contents
		this.drawCenteredString(TITLE, this.width / 2, this.y + 6, 4210752, false, graphics);
		graphics.drawString(this.font, TRACKING_TXT, this.x + 5, this.y + 18, 0x000000, false);
		// The name of the Player that is being tracked
		if(this.blockEntity.getOwnerName() != null)
			graphics.drawString(this.font, this.blockEntity.getOwnerName(), ((this.width / 2) - (this.font.width(this.blockEntity.getOwnerName()) / 2)), this.y + 29, 0xffffff, false);
		graphics.drawString(this.font, AVAILABLE_TXT, this.x + 5, this.y + 41, 0x000000, false);
		graphics.drawString(this.font, this.currentPage + "/" + this.totalPages, ((this.width / 2) - (this.font.width(this.currentPage + "/" + this.totalPages) / 2)), this.y + 116, 0x000000, false);
		// Renders the screens widgets
		super.render(graphics, mouseX, mouseY, partialTick);
	}

	// render() uses this to render the background and buttons, but since I want my buttons rendered last I need to also add background manually
	@Override
	public void renderBackground(GuiGraphics guiGraphics, int i, int j, float f) {}

	@Override
	public boolean keyPressed(int keyCode, int scanCode, int modifiers)
	{
		super.keyPressed(keyCode, scanCode, modifiers);
		if(this.minecraft.options.keyInventory.matches(keyCode, scanCode))
			this.onClose();
		return true;
	}

	@Override
	public boolean isPauseScreen()
	{
		return false;
	}
	
	/**
	 * Used to open this Gui, because class loading is a little child that screams if it does not like you
	 * @param blockEntity The Advanced Online Detector Block Entity
	 */
	public static void open(AdvancedOnlineDetectorBlockEntity blockEntity)
	{
		Minecraft.getInstance().setScreen(new AdvancedOnlineDetectorScreen(blockEntity));
	}

	public void drawCenteredString(Component text, int x, int y, int color, boolean dropShadow, GuiGraphics graphics)
	{
		this.font.drawInBatch(text, x - this.font.width(text) / 2, y, color, dropShadow, graphics.pose().last().pose(), graphics.bufferSource(), Font.DisplayMode.NORMAL, 0, 15728880);
	}
	
	public int getTotalPages()
	{
		return this.totalPages;
	}
	
	public int getCurrentPage()
	{
		return this.currentPage;
	}
	
	public void increasePage()
	{
		this.currentPage++;
	}
	
	public void decreasePage()
	{
		if(this.currentPage > 1) this.currentPage--;
	}
}
