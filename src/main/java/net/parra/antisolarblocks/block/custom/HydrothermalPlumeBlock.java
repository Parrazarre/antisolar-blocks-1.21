package net.parra.antisolarblocks.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.*;
import net.minecraft.world.tick.ScheduledTickView;
import net.parra.antisolarblocks.block.ModBlocks;
import net.parra.antisolarblocks.particle.ModParticles;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class HydrothermalPlumeBlock extends Block implements FluidDrainable {
    public static final MapCodec<HydrothermalPlumeBlock> CODEC = createCodec(HydrothermalPlumeBlock::new);
    public static final BooleanProperty DRAG = Properties.DRAG;
    private static final int SCHEDULED_TICK_DELAY = 5;

    @Override
    public MapCodec<HydrothermalPlumeBlock> getCodec() {
        return CODEC;
    }

    public HydrothermalPlumeBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(DRAG, Boolean.valueOf(true)));
    }


    protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        BlockState blockState = world.getBlockState(pos.up());
        ServerWorld serverWorld = (ServerWorld) world;
        if (blockState.isAir()) {
            entity.onBubbleColumnSurfaceCollision((Boolean)state.get(DRAG));
            if (!world.isClient) {

                for (int i = 0; i < 2; i++) {
                    serverWorld.spawnParticles(
                            ParticleTypes.SPLASH,
                            (double)pos.getX() + world.random.nextDouble(),
                            (double)(pos.getY() + 1),
                            (double)pos.getZ() + world.random.nextDouble(),
                            1,
                            0.0,
                            0.0,
                            0.0,
                            1.0
                    );
                    serverWorld.spawnParticles(
                            ParticleTypes.BUBBLE,
                            (double)pos.getX() + world.random.nextDouble(),
                            (double)(pos.getY() + 1),
                            (double)pos.getZ() + world.random.nextDouble(),
                            1,
                            0.0,
                            0.01,
                            0.0,
                            0.2
                    );
                }
            }
        } else {
            entity.onBubbleColumnCollision((Boolean)state.get(DRAG));
        }

        if (!world.isClient && world.getDifficulty() != Difficulty.PEACEFUL) {
            if (!entity.isFireImmune() && entity.getType() != EntityType.ITEM) {
                entity.damage(serverWorld, world.getDamageSources().hotFloor(), 0.8F);
            }
        }
    }

    @Override
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        update(world, pos, state, world.getBlockState(pos.down()));
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return Fluids.WATER.getStill(false);
    }

    public static void update(WorldAccess world, BlockPos pos, BlockState state) {
        update(world, pos, world.getBlockState(pos), state);
    }

    public static void update(WorldAccess world, BlockPos pos, BlockState water, BlockState bubbleSource) {
        if (isStillWater(water)) {
            BlockState blockState = getBubbleState(bubbleSource);
            world.setBlockState(pos, blockState, Block.NOTIFY_LISTENERS);
            BlockPos.Mutable mutable = pos.mutableCopy().move(Direction.UP);

            while (isStillWater(world.getBlockState(mutable))) {
                if (!world.setBlockState(mutable, blockState, Block.NOTIFY_LISTENERS)) {
                    return;
                }

                mutable.move(Direction.UP);
            }
        }
    }

    private static boolean isStillWater(BlockState state) {
        return state.isOf(ModBlocks.HYDROTHERMAL_PLUME) || state.isOf(Blocks.WATER) && state.getFluidState().getLevel() >= 8 && state.getFluidState().isStill();
    }

    private static BlockState getBubbleState(BlockState state) {
        if (state.isOf(ModBlocks.HYDROTHERMAL_PLUME)) {
            return state;
        } else if (state.isOf(ModBlocks.HYDROTHERMAL_VENT)) {
            return ModBlocks.HYDROTHERMAL_PLUME.getDefaultState().with(DRAG, Boolean.valueOf(false));
        } else {
            return Blocks.WATER.getDefaultState();
        }
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        double d = (double)pos.getX();
        double e = (double)pos.getY();
        double f = (double)pos.getZ();
        if ((Boolean)state.get(DRAG)) {
            world.addImportantParticle(ModParticles.DARK_PLUME_PARTICLE, d + 0.5, e + 0.8, f, 0.01, 0.1, 0.01);
            if (random.nextInt(200) == 0) {
                world.playSound(
                        d,
                        e,
                        f,
                        SoundEvents.BLOCK_BUBBLE_COLUMN_WHIRLPOOL_AMBIENT,
                        SoundCategory.BLOCKS,
                        0.2F + random.nextFloat() * 0.2F,
                        0.9F + random.nextFloat() * 0.15F,
                        false
                );
            }
        } else {
            world.addImportantParticle(ModParticles.DARK_PLUME_PARTICLE, d + 0.5, e, f + 0.5, 0.01, 0.1, 0.01);
            world.addImportantParticle(
                    ModParticles.DARK_PLUME_PARTICLE, d + (double)random.nextFloat(), e + (double)random.nextFloat(), f + (double)random.nextFloat(), 0.0, 0.04, 0.0
            );
            if (random.nextInt(200) == 0) {
                world.playSound(
                        d, e, f, SoundEvents.BLOCK_BUBBLE_COLUMN_UPWARDS_AMBIENT, SoundCategory.BLOCKS, 0.2F + random.nextFloat() * 0.2F, 0.9F + random.nextFloat() * 0.15F, false
                );
            }
        }
    }


    protected BlockState getStateForNeighborUpdate(
            BlockState state, WorldAccess world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random
    ) {
        world.scheduleFluidTick(pos, Fluids.WATER, Fluids.WATER.getTickRate(world));
        if (!state.canPlaceAt(world, pos)
                || direction == Direction.DOWN
                || direction == Direction.UP && !neighborState.isOf(ModBlocks.HYDROTHERMAL_PLUME) && isStillWater(neighborState)) {
            world.scheduleBlockTick(pos, this, 5);
        }

        return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockState blockState = world.getBlockState(pos.down());
        return blockState.isOf(ModBlocks.HYDROTHERMAL_PLUME) || blockState.isOf(ModBlocks.HYDROTHERMAL_VENT);
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return VoxelShapes.empty();
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.INVISIBLE;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(DRAG);
    }

    @Override
    public ItemStack tryDrainFluid(@Nullable PlayerEntity player, WorldAccess world, BlockPos pos, BlockState state) {
        world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL_AND_REDRAW);
        return new ItemStack(Items.WATER_BUCKET);
    }

    @Override
    public Optional<SoundEvent> getBucketFillSound() {
        return Fluids.WATER.getBucketFillSound();
    }
}

