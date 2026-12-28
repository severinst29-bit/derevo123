package xmastrees;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

/** Leaf texture with 4 wind levels of 8 frames each: calm, snow, rain, thunderstorm. */
public class WindSprite extends TextureAtlasSprite {
    private static final int FRAMES = 8;
    private static final int[] TICKS = {4, 3, 2, 1};

    protected WindSprite(String name) {
        super(name);
    }

    private static int level() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.world == null || mc.player == null) {
            return 0;
        }
        if (mc.world.getThunderStrength(1.0F) > 0.5F) {
            return 3;
        }
        if (mc.world.getRainStrength(1.0F) > 0.2F) {
            float temperature = mc.world.getBiome(new BlockPos(mc.player)).getDefaultTemperature();
            return temperature < 0.15F ? 1 : 2;
        }
        return 0;
    }

    @Override
    public void updateAnimation() {
        if (Minecraft.getMinecraft().isGamePaused() || framesTextureData.size() < FRAMES * TICKS.length) {
            return;
        }
        int level = level();
        if (++tickCounter >= TICKS[level]) {
            tickCounter = 0;
            frameCounter = (frameCounter + 1) % FRAMES;
            TextureUtil.uploadTextureMipmap(framesTextureData.get(level * FRAMES + frameCounter),
                    width, height, originX, originY, false, false);
        }
    }

    @Mod.EventBusSubscriber(value = Side.CLIENT, modid = XmasTrees.MODID)
    public static class Register {
        @SubscribeEvent
        public static void stitch(TextureStitchEvent.Pre event) {
            String[] names = {"br_light_w0", "br_light_w1", "br_light_w2", "br_light_w3", "br_light_w4", "br_snow_w0", "br_snow_w1", "br_snow_w2", "br_snow_w3", "br_snow_w4", "br_spruce_w0", "br_spruce_w1", "br_spruce_w2", "br_spruce_w3", "br_spruce_w4", "cl_birch_w0", "cl_birch_w1", "cl_birch_w2", "cl_birch_w3", "cl_birch_w4", "cl_birch_snow_w0", "cl_birch_snow_w1", "cl_birch_snow_w2", "cl_birch_snow_w3", "cl_birch_snow_w4", "cl_cherry_w0", "cl_cherry_w1", "cl_cherry_w2", "cl_cherry_w3", "cl_cherry_w4", "cl_cherry_snow_w0", "cl_cherry_snow_w1", "cl_cherry_snow_w2", "cl_cherry_snow_w3", "cl_cherry_snow_w4", "cl_oak_w0", "cl_oak_w1", "cl_oak_w2", "cl_oak_w3", "cl_oak_w4", "cl_oak_snow_w0", "cl_oak_snow_w1", "cl_oak_snow_w2", "cl_oak_snow_w3", "cl_oak_snow_w4"};
            for (String n : names) {
                event.getMap().setTextureEntry(new WindSprite(XmasTrees.MODID + ":blocks/" + n));
            }
        }
    }
}
