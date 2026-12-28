package xmastrees;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockTree extends Block {
    private static final AxisAlignedBB TRUNK = new AxisAlignedBB(0.25, 0, 0.25, 0.75, 1, 0.75);

    public BlockTree(String name) {
        super(Material.WOOD);
        setRegistryName(XmasTrees.MODID, name);
        setUnlocalizedName(XmasTrees.MODID + "." + name);
        setCreativeTab(XmasTrees.TAB);
        setHardness(0.5F);
        setSoundType(SoundType.PLANT);
        setLightOpacity(0);
        if (name.contains("newyear")) {
            setLightLevel(0.7F);
        }
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        return TRUNK;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer getBlockLayer() {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }
}
