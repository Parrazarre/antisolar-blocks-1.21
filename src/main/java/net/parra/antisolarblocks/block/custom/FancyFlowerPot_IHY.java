package net.parra.antisolarblocks.block.custom;

import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.tick.ScheduledTickView;
import net.parra.antisolarblocks.block.ModBlocks;

import java.util.List;
import java.util.Map;

public class FancyFlowerPot_IHY extends Block {
    public static final MapCodec<FancyFlowerPot_IHY> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(Registries.BLOCK.getCodec().fieldOf("fancy_potted_indigo_hyacinth").forGetter(block -> block.content), createSettingsCodec())
                    .apply(instance, FancyFlowerPot_IHY::new)
    );
    private static final Map<Block, Block> CONTENT_TO_POTTED = Maps.<Block, Block>newHashMap();
    public static final float field_31095 = 3.0F;
    protected static final VoxelShape SHAPE_1 = Block.createCuboidShape(1.0, 0.0, 1.0, 4.0, 3.0, 3.0);
    protected static final VoxelShape SHAPE_2 = Block.createCuboidShape(1.0, 0.0, 3.0, 3.0, 3.0, 4.0);

    protected static final VoxelShape SHAPE_3 = Block.createCuboidShape(12.0, 0.0, 1.0, 15.0, 3.0, 3.0);
    protected static final VoxelShape SHAPE_4 = Block.createCuboidShape(13.0, 0.0, 3.0, 15.0, 3.0, 4.0);

    protected static final VoxelShape SHAPE_5 = Block.createCuboidShape(1.0, 0.0, 13.0, 4.0, 3.0, 15.0);
    protected static final VoxelShape SHAPE_6 = Block.createCuboidShape(1.0, 0.0, 12.0, 3.0, 3.0, 15.0);

    protected static final VoxelShape SHAPE_7 = Block.createCuboidShape(12.0, 0.0, 13.0, 15.0, 3.0, 15.0);
    protected static final VoxelShape SHAPE_8 = Block.createCuboidShape(13.0, 0.0, 12.0, 15.0, 3.0, 15.0);

    protected static final VoxelShape SHAPE_9 = Block.createCuboidShape(1.0, 3.0, 1.0, 15.0, 3.2, 15.0);

    protected static final VoxelShape SHAPE_10 = Block.createCuboidShape(1.0, 3.2, 1.0, 2.0, 10.0, 15.0);
    protected static final VoxelShape SHAPE_11 = Block.createCuboidShape(1.0, 3.2, 1.0, 15.0, 10.0, 2.0);
    protected static final VoxelShape SHAPE_12 = Block.createCuboidShape(14.0, 3.2, 1.0, 15.0, 10.0, 15.0);
    protected static final VoxelShape SHAPE_13 = Block.createCuboidShape(1.0, 3.2, 14.0, 15.0, 10.0, 15.0);
    protected static final VoxelShape SHAPE = VoxelShapes.union(
            SHAPE_1, SHAPE_2, SHAPE_3, SHAPE_4, SHAPE_5, SHAPE_6, SHAPE_7, SHAPE_8, SHAPE_9, SHAPE_10, SHAPE_11, SHAPE_12, SHAPE_13
    );
    public final Block content;

    @Override
    public MapCodec<FancyFlowerPot_IHY> getCodec() {
        return CODEC;
    }

    public FancyFlowerPot_IHY(Block content, Settings settings) {
        super(settings);
        this.content = content;
        CONTENT_TO_POTTED.put(content, this);
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        BlockState blockState = (stack.getItem() instanceof BlockItem blockItem
                ? (Block)CONTENT_TO_POTTED.getOrDefault(blockItem.getBlock(), Blocks.AIR)
                : Blocks.AIR)
                .getDefaultState();
        if (blockState.isAir()) {
            return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
        } else if (!this.isEmpty()) {
            return ActionResult.CONSUME;
        } else {
            world.setBlockState(pos, blockState, Block.NOTIFY_ALL);
            world.emitGameEvent(player, GameEvent.BLOCK_CHANGE, pos);
            player.incrementStat(Stats.POT_FLOWER);
            stack.decrementUnlessCreative(1, player);
            return ActionResult.SUCCESS;
        }
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (this.isEmpty()) {
            return ActionResult.CONSUME;
        } else {
            ItemStack itemStack = new ItemStack(this.content);
            if (!player.giveItemStack(itemStack)) {
                player.dropItem(itemStack, false);
            }

            world.setBlockState(pos, ModBlocks.FANCY_INDIGO_HYACINTH_POT.getDefaultState(), Block.NOTIFY_ALL);
            world.emitGameEvent(player, GameEvent.BLOCK_CHANGE, pos);
            return ActionResult.SUCCESS;
        }
    }

    @Override
    public ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean b) {
        return this.isEmpty() ? super.getPickStack(world, pos, state, b) : new ItemStack(this.content);
    }

    private boolean isEmpty() {
        return this.content == Blocks.AIR;
    }


    protected BlockState getStateForNeighborUpdate(
            BlockState state, WorldAccess world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random
    ) {
        return direction == Direction.DOWN && !state.canPlaceAt(world, pos)
                ? Blocks.AIR.getDefaultState()
                : super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
    }

    public Block getContent() {
        return this.content;
    }

    @Override
    protected boolean canPathfindThrough(BlockState state, NavigationType type) {
        return false;
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType options) {
        tooltip.add(Text.translatable("tooltip.antisolarblocks.info.fancy_pot"));
        super.appendTooltip(stack, context, tooltip, options);
    }
}