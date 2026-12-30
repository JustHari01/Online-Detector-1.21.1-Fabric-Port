package andrews.online_detector.registry;

import andrews.online_detector.objects.blocks.AdvancedOnlineDetectorBlock;
import andrews.online_detector.objects.blocks.OnlineDetectorBlock;
import andrews.online_detector.registry.util.RegistryUtils;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class ODBlocks
{
	public static final Block ONLINE_DETECTOR = RegistryUtils.createBlock("online_detector", new OnlineDetectorBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F, 6.0F).requiresCorrectToolForDrops().lightLevel(OnlineDetectorBlock.getLightValueLit(7))));
	public static final Block ADVANCED_ONLINE_DETECTOR = RegistryUtils.createBlock("advanced_online_detector", new AdvancedOnlineDetectorBlock(BlockBehaviour.Properties.ofFullCopy(ONLINE_DETECTOR).mapColor(MapColor.GOLD)));

	public static void init() {}
}
