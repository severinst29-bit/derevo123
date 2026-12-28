package xmastrees;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod(modid = XmasTrees.MODID, name = "Xmas Trees", version = "1.0", acceptedMinecraftVersions = "[1.12.2]")
@Mod.EventBusSubscriber(modid = XmasTrees.MODID)
public class XmasTrees {
    public static final String MODID = "xmastrees";
    static final String[] NAMES = {"small", "small_snow", "small_newyear", "medium", "medium_snow", "medium_newyear", "large", "large_snow", "large_newyear", "oak_small", "oak_medium", "oak_large", "birch_small", "birch_medium", "birch_large", "cherry_small", "cherry_medium", "cherry_large", "car", "monster", "oak_small_snow", "oak_medium_snow", "oak_large_snow", "birch_small_snow", "birch_medium_snow", "birch_large_snow", "cherry_small_snow", "cherry_medium_snow", "cherry_large_snow", "small_newyear_snow", "medium_newyear_snow", "large_newyear_snow"};
    static final Block[] BLOCKS = new Block[NAMES.length];

    static final CreativeTabs TAB = new CreativeTabs(MODID) {
        @Override
        public ItemStack getTabIconItem() {
            return new ItemStack(BLOCKS[5]);
        }
    };

    @SubscribeEvent
    public static void blocks(RegistryEvent.Register<Block> e) {
        for (int i = 0; i < NAMES.length; i++) {
            boolean deco = NAMES[i].equals("car") || NAMES[i].equals("monster");
            BLOCKS[i] = deco ? new BlockDeco(NAMES[i]) : new BlockTree(NAMES[i]);
            e.getRegistry().register(BLOCKS[i]);
        }
    }

    @SubscribeEvent
    public static void items(RegistryEvent.Register<Item> e) {
        for (Block b : BLOCKS) {
            e.getRegistry().register(new ItemBlock(b).setRegistryName(b.getRegistryName()));
        }
    }
}
