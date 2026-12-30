package com.acertainyoyo.bunnymod.block;

import com.acertainyoyo.bunnymod.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CornCropBlock extends CropBlock {
	private static final VoxelShape[] SHAPES = new VoxelShape[]{
		Block.box(2.0D, 0.0D, 2.0D, 14.0D, 5.0D, 14.0D),
		Block.box(2.0D, 0.0D, 2.0D, 14.0D, 7.0D, 14.0D),
		Block.box(2.0D, 0.0D, 2.0D, 14.0D, 10.0D, 14.0D),
		Block.box(2.0D, 0.0D, 2.0D, 14.0D, 12.0D, 14.0D),
		Block.box(2.0D, 0.0D, 2.0D, 14.0D, 14.0D, 14.0D),
		Block.box(2.0D, 0.0D, 2.0D, 14.0D, 15.0D, 14.0D),
		Block.box(2.0D, 0.0D, 2.0D, 14.0D, 16.0D, 14.0D),
		Block.box(2.0D, 0.0D, 2.0D, 14.0D, 16.0D, 14.0D)
	};

	public CornCropBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected ItemLike getBaseSeedId() {
		return ModItems.CORN;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPES[this.getAge(state)];
	}
}
