
package net.parra.antisolarblocks.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.stat.Stats;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.parra.antisolarblocks.entity.ModBlockEntities;
import net.parra.antisolarblocks.entity.custom.ParradioBlockEntity;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ParradioBlock extends BlockWithEntity {

    public static final MapCodec<ParradioBlock> CODEC =
            createCodec(ParradioBlock::new);

    public static final EnumProperty<Direction> FACING =
            Properties.HORIZONTAL_FACING;

    public static final BooleanProperty HAS_RECORD =
            Properties.HAS_RECORD;

    protected static final VoxelShape Z_AXIS_SHAPE =
            Block.createCuboidShape(1.0, 0.0, 4.5, 15.0, 7.0, 11.5);

    protected static final VoxelShape X_AXIS_SHAPE =
            Block.createCuboidShape(4.5, 0.0, 1.0, 11.5, 7.0, 15.0);

    public ParradioBlock(AbstractBlock.Settings settings) {
        super(settings);

        setDefaultState(getStateManager().getDefaultState()
                .with(HAS_RECORD, false)
                .with(FACING, Direction.NORTH));
    }

    @Override
    public MapCodec<ParradioBlock> getCodec() {
        return CODEC;
    }

    @Override
    public void onPlaced(
            World world,
            BlockPos pos,
            BlockState state,
            @Nullable LivingEntity placer,
            ItemStack itemStack
    ) {
        super.onPlaced(world, pos, state, placer, itemStack);

        NbtComponent nbtComponent = itemStack.getOrDefault(
                DataComponentTypes.BLOCK_ENTITY_DATA,
                NbtComponent.DEFAULT
        );

        if (nbtComponent.contains("RecordItem")) {
            world.setBlockState(pos, state.with(HAS_RECORD, true), 2);
        }
    }

    @Override
    protected ActionResult onUse(
            BlockState state,
            World world,
            BlockPos pos,
            PlayerEntity player,
            BlockHitResult hit
    ) {
        if (state.get(HAS_RECORD)) {
            BlockEntity blockEntity = world.getBlockEntity(pos);

            if (blockEntity instanceof ParradioBlockEntity parradioBlockEntity) {
                parradioBlockEntity.dropRecord();
                return ActionResult.SUCCESS;
            }
        }

        return ActionResult.PASS;
    }

    @Override
    protected ActionResult onUseWithItem(
            ItemStack stack,
            BlockState state,
            World world,
            BlockPos pos,
            PlayerEntity player,
            Hand hand,
            BlockHitResult hit
    ) {
        if (state.get(HAS_RECORD)) {
            return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
        }

        if (!stack.contains(DataComponentTypes.JUKEBOX_PLAYABLE)) {
            return ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
        }

        if (!world.isClient) {
            ItemStack disc = stack.splitUnlessCreative(1, player);

            if (world.getBlockEntity(pos) instanceof ParradioBlockEntity radio) {
                radio.setStack(disc);

                world.emitGameEvent(
                        GameEvent.BLOCK_CHANGE,
                        pos,
                        GameEvent.Emitter.of(player, state)
                );
            }

            player.incrementStat(Stats.PLAY_RECORD);
        }

        return ActionResult.SUCCESS;
    }

    @Override
    protected void onStateReplaced(
            BlockState state,
            World world,
            BlockPos pos,
            BlockState newState,
            boolean moved
    ) {
        if (!state.isOf(newState.getBlock())) {
            BlockEntity blockEntity = world.getBlockEntity(pos);

            if (blockEntity instanceof ParradioBlockEntity parradioBlockEntity) {
                parradioBlockEntity.dropRecord();
            }

            super.onStateReplaced(state, world, pos, newState, moved);
        }
    }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new ParradioBlockEntity(pos, state);
    }

    @Override
    public boolean emitsRedstonePower(BlockState state) {
        return true;
    }

    @Override
    public int getWeakRedstonePower(
            BlockState state,
            BlockView world,
            BlockPos pos,
            Direction direction
    ) {
        BlockEntity blockEntity = world.getBlockEntity(pos);

        if (blockEntity instanceof ParradioBlockEntity parradioBlockEntity) {
            if (parradioBlockEntity.getManager().isPlaying()) {
                return 15;
            }
        }

        return 0;
    }

    @Override
    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    @Override
    protected int getComparatorOutput(
            BlockState state,
            World world,
            BlockPos pos
    ) {
        BlockEntity blockEntity = world.getBlockEntity(pos);

        if (blockEntity instanceof ParradioBlockEntity parradioBlockEntity) {
            return parradioBlockEntity.getComparatorOutput();
        }

        return 0;
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    protected void appendProperties(
            StateManager.Builder<Block, BlockState> builder
    ) {
        builder.add(HAS_RECORD, FACING);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            World world,
            BlockState state,
            BlockEntityType<T> type
    ) {
        if (!state.get(HAS_RECORD)) {
            return null;
        }

        return validateTicker(
                type,
                ModBlockEntities.PARRADIO_BE,
                ParradioBlockEntity::tick
        );
    }

    @Override
    protected VoxelShape getOutlineShape(
            BlockState state,
            BlockView world,
            BlockPos pos,
            ShapeContext context
    ) {
        Direction direction = state.get(FACING);

        return direction.getAxis() == Direction.Axis.X
                ? X_AXIS_SHAPE
                : Z_AXIS_SHAPE;
    }

    @Nullable
    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return getDefaultState().with(
                FACING,
                ctx.getHorizontalPlayerFacing()
        );
    }

    @Override
    protected BlockState rotate(
            BlockState state,
            BlockRotation rotation
    ) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    @Override
    protected BlockState mirror(
            BlockState state,
            BlockMirror mirror
    ) {
        return state.rotate(mirror.getRotation(state.get(FACING)));
    }

    @Override
    public void appendTooltip(
            ItemStack stack,
            Item.TooltipContext context,
            List<Text> tooltip,
            TooltipType options
    ) {
        tooltip.add(Text.translatable("tooltip.antisolarblocks.wearable.head"));
        super.appendTooltip(stack, context, tooltip, options);
    }
}
