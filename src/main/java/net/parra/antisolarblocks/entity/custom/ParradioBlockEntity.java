
package net.parra.antisolarblocks.entity.custom;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.jukebox.JukeboxManager;
import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.ItemEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SingleStackInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Clearable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.parra.antisolarblocks.block.custom.ParradioBlock;
import net.parra.antisolarblocks.entity.ModBlockEntities;

import java.util.Optional;

public class ParradioBlockEntity extends BlockEntity implements
        Clearable,
        SingleStackInventory.SingleStackBlockEntityInventory {

    public static final String RECORD_ITEM_NBT_KEY = "RecordItem";
    public static final String TICKS_SINCE_SONG_STARTED_NBT_KEY =
            "ticks_since_song_started";

    private ItemStack recordStack = ItemStack.EMPTY;
    private final JukeboxManager manager;

    public ParradioBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.PARRADIO_BE, pos, state);

        this.manager = new JukeboxManager(this::onManagerChange, pos);
    }

    public JukeboxManager getManager() {
        return this.manager;
    }

    public void onManagerChange() {
        World world = this.getWorld();

        if (world == null) {
            return;
        }

        world.updateNeighborsAlways(
                this.getPos(),
                this.getCachedState().getBlock()
        );

        this.markDirty();
    }

    private void onRecordStackChanged(boolean hasRecord) {
        World world = this.getWorld();

        if (world == null) {
            return;
        }

        BlockPos pos = this.getPos();
        BlockState state = this.getCachedState();

        if (world.getBlockState(pos).isOf(state.getBlock())) {
            world.setBlockState(
                    pos,
                    state.with(ParradioBlock.HAS_RECORD, hasRecord),
                    2
            );

            world.emitGameEvent(
                    GameEvent.BLOCK_CHANGE,
                    pos,
                    GameEvent.Emitter.of(state)
            );
        }
    }

    public void dropRecord() {
        World world = this.getWorld();

        if (world == null || world.isClient) {
            return;
        }

        ItemStack stack = this.getStack();

        if (stack.isEmpty()) {
            return;
        }

        this.emptyStack();

        Vec3d dropPos = Vec3d.add(
                this.getPos(),
                0.5,
                1.01,
                0.5
        ).addRandom(world.random, 0.7F);

        ItemEntity itemEntity = new ItemEntity(
                world,
                dropPos.getX(),
                dropPos.getY(),
                dropPos.getZ(),
                stack.copy()
        );

        itemEntity.setToDefaultPickupDelay();
        world.spawnEntity(itemEntity);
    }

    public static void tick(
            World world,
            BlockPos pos,
            BlockState state,
            ParradioBlockEntity blockEntity
    ) {
        blockEntity.getManager().tick(world, state);
    }

    public int getComparatorOutput() {
        World world = this.getWorld();

        if (world == null) {
            return 0;
        }

        return JukeboxSong.getSongEntryFromStack(
                        world.getRegistryManager(),
                        this.recordStack
                )
                .map(RegistryEntry::value)
                .map(JukeboxSong::comparatorOutput)
                .orElse(0);
    }

    @Override
    protected void readNbt(
            NbtCompound nbt,
            RegistryWrapper.WrapperLookup registryLookup
    ) {
        super.readNbt(nbt, registryLookup);

        if (nbt.contains(RECORD_ITEM_NBT_KEY, 10)) {
            this.recordStack = ItemStack.fromNbt(
                    registryLookup,
                    nbt.getCompound(RECORD_ITEM_NBT_KEY)
            ).orElse(ItemStack.EMPTY);
        } else {
            this.recordStack = ItemStack.EMPTY;
        }

        if (nbt.contains(TICKS_SINCE_SONG_STARTED_NBT_KEY, 4)) {
            JukeboxSong.getSongEntryFromStack(
                    registryLookup,
                    this.recordStack
            ).ifPresent(song ->
                    this.manager.setValues(
                            song,
                            nbt.getLong(TICKS_SINCE_SONG_STARTED_NBT_KEY)
                    )
            );
        }
    }

    @Override
    protected void writeNbt(
            NbtCompound nbt,
            RegistryWrapper.WrapperLookup registryLookup
    ) {
        super.writeNbt(nbt, registryLookup);

        if (!this.getStack().isEmpty()) {
            nbt.put(
                    RECORD_ITEM_NBT_KEY,
                    this.getStack().toNbt(registryLookup)
            );
        }

        if (this.manager.getSong() != null) {
            nbt.putLong(
                    TICKS_SINCE_SONG_STARTED_NBT_KEY,
                    this.manager.getTicksSinceSongStarted()
            );
        }
    }

    @Override
    public ItemStack getStack() {
        return this.recordStack;
    }

    @Override
    public void setStack(ItemStack stack) {
        this.recordStack = stack;

        World world = this.getWorld();

        if (world == null) {
            this.markDirty();
            return;
        }

        boolean hasRecord = !stack.isEmpty();

        Optional<RegistryEntry<JukeboxSong>> song =
                JukeboxSong.getSongEntryFromStack(
                        world.getRegistryManager(),
                        stack
                );

        this.onRecordStackChanged(hasRecord);

        if (hasRecord && song.isPresent()) {
            this.manager.startPlaying(world, song.get());
        } else {
            this.manager.stopPlaying(world, this.getCachedState());
        }

        this.markDirty();
    }

    @Override
    public int getMaxCountPerStack() {
        return 1;
    }

    @Override
    public BlockEntity asBlockEntity() {
        return this;
    }

    @Override
    public boolean isValid(int slot, ItemStack stack) {
        return slot == 0
                && stack.contains(DataComponentTypes.JUKEBOX_PLAYABLE)
                && this.getStack().isEmpty();
    }

    @Override
    public boolean canTransferTo(
            Inventory hopperInventory,
            int slot,
            ItemStack stack
    ) {
        return slot == 0 && hopperInventory.containsAny(ItemStack::isEmpty);
    }

    @VisibleForTesting
    public void setDisc(ItemStack stack) {
        this.recordStack = stack;

        World world = this.getWorld();

        if (world == null) {
            return;
        }

        JukeboxSong.getSongEntryFromStack(
                world.getRegistryManager(),
                stack
        ).ifPresent(song ->
                this.manager.setValues(song, 0L)
        );

        world.updateNeighborsAlways(
                this.getPos(),
                this.getCachedState().getBlock()
        );

        this.markDirty();
    }

    @VisibleForTesting
    public void reloadDisc() {
        World world = this.getWorld();

        if (world == null) {
            return;
        }

        JukeboxSong.getSongEntryFromStack(
                world.getRegistryManager(),
                this.getStack()
        ).ifPresent(song ->
                this.manager.startPlaying(world, song)
        );
    }
}
