package net.rotgruengelb.lizard_doggo.entity;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerListener;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.rotgruengelb.lizard_doggo.ModGameRules;
import net.rotgruengelb.lizard_doggo.ModLootTables;

import java.util.List;
import java.util.UUID;

public class LizardDoggoEntity extends TamableAnimal implements ContainerListener {

	public static final Identifier LOOT_TABLE_ID = ModLootTables.LIZARD_DOGGO_FORAGE;

	private static final EntityDataAccessor<Boolean> DATA_SITTING =
			SynchedEntityData.defineId(LizardDoggoEntity.class, EntityDataSerializers.BOOLEAN);

	public static final int INVENTORY_SIZE = 5;

	private SimpleContainer inventory;

	private int forageAccumulator = 0;

	public LizardDoggoEntity(EntityType<? extends LizardDoggoEntity> entityType, Level level) {
		super(entityType, level);
		this.setTame(false, false);
		createInventory();
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Animal.createAnimalAttributes()
				.add(Attributes.MAX_HEALTH, 20.0)
				.add(Attributes.MOVEMENT_SPEED, 0.3)
				.add(Attributes.ATTACK_DAMAGE, 4.0);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(DATA_SITTING, false);
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(1, new FloatGoal(this));
		this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
		this.goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.4f));
		this.goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.0, true));
		this.goalSelector.addGoal(5, new FollowOwnerGoal(this, 1.0, 10.0f, 2.0f));
		this.goalSelector.addGoal(6, new ShyFleeGoal(this, 1.5));
		this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0));
		this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0f));
		this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));

		this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
		this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
		this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
	}

	@Override
	public void aiStep() {
		super.aiStep();

		if (!this.level().isClientSide() && this.isTame()) {
			forageAccumulator++;
			int ticksPerCheck = this.level().getGameRules().getInt(ModGameRules.LIZARD_DOGGO_FORAGE_INTERVAL);
			if (ticksPerCheck > 0 && forageAccumulator >= ticksPerCheck) {
				forageAccumulator = 0;
				tryForage();
			}
		}
	}

	private void tryForage() {
		ServerLevel serverLevel = (ServerLevel) this.level();

		boolean hasEmptySlot = false;
		for (int i = 0; i < inventory.getContainerSize(); i++) {
			if (inventory.getItem(i).isEmpty()) {
				hasEmptySlot = true;
				break;
			}
		}
		if (!hasEmptySlot) return;

		LootTable table = serverLevel.getServer().reloadableRegistries().getLootTable(LOOT_TABLE_ID);
		LootParams params = new LootParams.Builder(serverLevel)
				.withParameter(LootContextParams.THIS_ENTITY, this)
				.withParameter(LootContextParams.ORIGIN, this.position())
				.create(LootContextParamSets.GIFT);

		List<ItemStack> items = table.getRandomItems(params);
		for (ItemStack stack : items) {
			if (stack.isEmpty()) continue;
			ItemStack remaining = addItemToInventory(stack);
			if (!remaining.isEmpty()) {
				this.spawnAtLocation(remaining);
			}
			break;
		}
	}

	private ItemStack addItemToInventory(ItemStack stack) {
		for (int i = 0; i < inventory.getContainerSize(); i++) {
			ItemStack slot = inventory.getItem(i);
			if (slot.isEmpty()) {
				inventory.setItem(i, stack.copy());
				stack.setCount(0);
				return ItemStack.EMPTY;
			}
		}
		return stack;
	}

	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack itemStack = player.getItemInHand(hand);

		if (!this.isTame()) {
			if (itemStack.is(Items.SWEET_BERRIES)) {
				if (!player.getAbilities().instabuild) {
					itemStack.shrink(1);
				}
				if (!this.level().isClientSide()) {
					if (this.random.nextInt(3) == 0) {
						this.tame(player);
						this.setOrderedToSit(false);
						this.navigation.stop();
						this.setTarget(null);
						this.level().broadcastEntityEvent(this, (byte) 7);
					} else {
						this.level().broadcastEntityEvent(this, (byte) 6);
					}
				}
				return InteractionResult.SUCCESS;
			}
			return InteractionResult.PASS;
		}

		if (player.isSecondaryUseActive()) {
			return InteractionResult.SUCCESS_NO_ITEM_USED;
		}

		if (this.isOwner(player)) {
			if (!this.level().isClientSide()) {
				this.setOrderedToSit(!this.isOrderedToSit());
				this.navigation.stop();
			}
			return InteractionResult.SUCCESS_NO_ITEM_USED;
		}

		return super.mobInteract(player, hand);
	}

	@Override
	public void slotChanged(AbstractContainerMenu container, int slotIndex, ItemStack itemStack) {

	}

	@Override
	public void dataChanged(AbstractContainerMenu container, int id, int value) {

	}

	static class ShyFleeGoal extends Goal {
		private final LizardDoggoEntity entity;
		private final double speed;
		private Player fleeTarget;

		ShyFleeGoal(LizardDoggoEntity entity, double speed) {
			this.entity = entity;
			this.speed = speed;
		}

		@Override
		public boolean canUse() {
			if (entity.isTame()) return false;
			fleeTarget = entity.level().getNearestPlayer(entity, 8.0);
			return fleeTarget != null;
		}

		@Override
		public boolean canContinueToUse() {
			if (entity.isTame()) return false;
			return fleeTarget != null && entity.distanceToSqr(fleeTarget) < 10.0 * 10.0;
		}

		@Override
		public void start() {
			flee();
		}

		@Override
		public void tick() {
			flee();
		}

		private void flee() {
			if (fleeTarget == null) return;
			double dx = entity.getX() - fleeTarget.getX();
			double dz = entity.getZ() - fleeTarget.getZ();
			double len = Math.sqrt(dx * dx + dz * dz);
			if (len < 0.001) return;
			entity.getNavigation().moveTo(
					entity.getX() + (dx / len) * 8.0,
					entity.getY(),
					entity.getZ() + (dz / len) * 8.0,
					speed
			);
		}
	}

	public boolean isOrderedToSit() {
		return this.entityData.get(DATA_SITTING);
	}

	public void setOrderedToSit(boolean sitting) {
		this.entityData.set(DATA_SITTING, sitting);
	}

	private void createInventory() {
		inventory = new SimpleContainer(INVENTORY_SIZE);
		inventory.addListener(this);
	}

	public SimpleContainer getInventory() {
		return inventory;
	}

	@Override
	public void containerChanged(Container container) {
	}

	@Override
	public void addAdditionalSaveData(CompoundTag tag) {
		super.addAdditionalSaveData(tag);
		tag.putBoolean("Sitting", this.isOrderedToSit());
		tag.putInt("ForageAccumulator", forageAccumulator);

		CompoundTag inventoryTag = new CompoundTag();
		for (int i = 0; i < inventory.getContainerSize(); i++) {
			ItemStack stack = inventory.getItem(i);
			if (!stack.isEmpty()) {
				CompoundTag slotTag = new CompoundTag();
				slotTag.putByte("Slot", (byte) i);
				inventoryTag.put(String.valueOf(i), stack.save(this.registryAccess()));
			}
		}
		tag.put("Inventory", inventoryTag);
	}

	@Override
	public void readAdditionalSaveData(CompoundTag tag) {
		super.readAdditionalSaveData(tag);
		this.setOrderedToSit(tag.getBoolean("Sitting"));
		this.forageAccumulator = tag.getInt("ForageAccumulator");

		if (tag.contains("Inventory")) {
			CompoundTag inventoryTag = tag.getCompound("Inventory");
			for (int i = 0; i < inventory.getContainerSize(); i++) {
				String key = String.valueOf(i);
				if (inventoryTag.contains(key)) {
					ItemStack.parse(this.registryAccess(), inventoryTag.getCompound(key))
							.ifPresent(stack -> inventory.setItem(i, stack));
				}
			}
		}
	}

	@Override
	public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
										MobSpawnType spawnType, SpawnGroupData spawnGroupData) {
		return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return stack.is(Items.SWEET_BERRIES);
	}

	@Override
	public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
		LizardDoggoEntity baby = ModEntities.LIZARD_DOGGO.get().create(level);
		if (baby != null && this.isTame()) {
			baby.setOwnerUUID(this.getOwnerUUID());
			baby.setTame(true, true);
		}
		return baby;
	}
}
