package ru.method.linkenvisuals.punchy.client.render;

import java.util.Set;
import net.minecraft.block.AbstractChestBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CarpetBlock;
import net.minecraft.block.PressurePlateBlock;
import net.minecraft.block.TorchBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BlockItem;
import net.minecraft.item.BoatItem;
import net.minecraft.item.BowItem;
import net.minecraft.item.BucketItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.EntityBucketItem;
import net.minecraft.item.FishingRodItem;
import net.minecraft.item.FlintAndSteelItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.item.MinecartItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.item.SpyglassItem;
import net.minecraft.item.TridentItem;
import net.minecraft.item.consume.UseAction;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EmptyBlockView;
import ru.method.linkenvisuals.punchy.client.renderer.layer.PlayerArmModelLayer;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;

public final class ToolKindResolver {
  private static final TagKey<Item> SPEAR_TAG = TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "spears"));
  private static final TagKey<Item> BUILDING_BLOCKS_TAG = TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "building_blocks"));
  private static final TagKey<Item> COLORED_BLOCKS_TAG = TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "colored_blocks"));
  private static final TagKey<Item> NATURAL_BLOCKS_TAG = TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "natural_blocks"));
  private static final TagKey<Item> FUNCTIONAL_BLOCKS_TAG = TagKey.of(
    RegistryKeys.ITEM, Identifier.of("minecraft", "functional_blocks")
  );
  private static final TagKey<Item> FISHING_RODS_TAG = TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "fishing_rods"));
  private static final Set<Item> REDSTONE_COMPONENTS = Set.of(
    Items.REDSTONE,
    Items.REDSTONE_BLOCK,
    Items.REDSTONE_TORCH,
    Items.REPEATER,
    Items.COMPARATOR,
    Items.REDSTONE_LAMP,
    Items.OBSERVER,
    Items.LEVER,
    Items.DISPENSER,
    Items.DROPPER,
    Items.NOTE_BLOCK,
    Items.DAYLIGHT_DETECTOR,
    Items.TRIPWIRE_HOOK,
    Items.TARGET,
    Items.HOPPER,
    Items.PISTON,
    Items.STICKY_PISTON,
    Items.LIGHTNING_ROD,
    Items.POWERED_RAIL,
    Items.DETECTOR_RAIL,
    Items.ACTIVATOR_RAIL,
    Items.SCULK_SENSOR,
    Items.CALIBRATED_SCULK_SENSOR
  );

  private ToolKindResolver() {
  }

  private static boolean isRedstoneComponent(Item item) {
    return REDSTONE_COMPONENTS.contains(item);
  }

  private static boolean isCreatureBucket(Item item) {
    return item == Items.AXOLOTL_BUCKET
      || item == Items.TROPICAL_FISH_BUCKET
      || item == Items.PUFFERFISH_BUCKET
      || item == Items.COD_BUCKET
      || item == Items.SALMON_BUCKET
      || item == Items.TADPOLE_BUCKET;
  }

  private static boolean isBucket(Item item) {
    if (item == null) {
      return false;
    } else if (item instanceof EntityBucketItem) {
      return true;
    } else if (item instanceof BucketItem) {
      return true;
    } else {
      Identifier id = Registries.ITEM.getId(item);
      return id != null && id.getPath().contains("bucket");
    }
  }

  private static boolean isMinecart(Item item) {
    return item instanceof MinecartItem;
  }

  private static boolean isBoat(Item item) {
    return item instanceof BoatItem;
  }

  private static boolean isButtonOrPlate(BlockItem blockItem) {
    Block block = blockItem.getBlock();
    return block instanceof ButtonBlock || block instanceof PressurePlateBlock;
  }

  private static boolean isTrapdoor(BlockItem blockItem) {
    return blockItem.getBlock() instanceof TrapdoorBlock;
  }

  private static boolean isCarpet(BlockItem blockItem) {
    return blockItem.getBlock() instanceof CarpetBlock;
  }

  private static boolean isBed(BlockItem blockItem) {
    return blockItem.getBlock() instanceof BedBlock;
  }

  private static boolean isChest(BlockItem blockItem) {
    return blockItem.getBlock() instanceof AbstractChestBlock;
  }

  private static boolean isCopperLantern(Item item) {
    Identifier id = Registries.ITEM.getId(item);
    return id != null && id.getPath().contains("copper_lantern");
  }

  private static boolean isFullCube(BlockItem blockItem) {
    BlockState state = blockItem.getBlock().getDefaultState();
    return state.isFullCube(EmptyBlockView.INSTANCE, BlockPos.ORIGIN)
      && Block.isShapeFullCube(state.getCollisionShape(EmptyBlockView.INSTANCE, BlockPos.ORIGIN));
  }

  private static boolean isSpearStack(ItemStack stack) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else if (ToolTuning.getSpecificCustomAnimation(stack) != null) {
      return false;
    } else if (stack.getItem() instanceof TridentItem) {
      return false;
    } else {
      return stack.isIn(SPEAR_TAG) ? true : stack.getUseAction() == UseAction.SPEAR;
    }
  }

  private static boolean isFishingRodStack(ItemStack stack) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else if (stack.isIn(FISHING_RODS_TAG)) {
      return true;
    } else {
      Item item = stack.getItem();
      return item != Items.CARROT_ON_A_STICK && item != Items.WARPED_FUNGUS_ON_A_STICK ? item instanceof FishingRodItem : true;
    }
  }

  public static VanillaFirstPersonItemLayer.ToolKind resolveItemKind(ItemStack stack, VanillaFirstPersonItemLayer.ToolKind fallback) {
    if (stack != null && !stack.isEmpty()) {
      VanillaFirstPersonItemLayer.ToolKind overridden = ToolTuning.resolveOverriddenKind(stack);
      if (overridden != null) {
        return overridden;
      } else {
        Item item = stack == null ? null : stack.getItem();
        if (item == null) {
          return fallback;
        } else if (stack.isIn(ItemTags.SWORDS)) {
          return VanillaFirstPersonItemLayer.ToolKind.SWORD;
        } else if (stack.isIn(ItemTags.AXES)) {
          return VanillaFirstPersonItemLayer.ToolKind.AXE;
        } else if (stack.isIn(ItemTags.PICKAXES)) {
          return VanillaFirstPersonItemLayer.ToolKind.PICKAXE;
        } else if (stack.isIn(ItemTags.SHOVELS)) {
          return VanillaFirstPersonItemLayer.ToolKind.SHOVEL;
        } else if (stack.isIn(ItemTags.HOES)) {
          return VanillaFirstPersonItemLayer.ToolKind.HOE;
        } else if (isSpearStack(stack)) {
          return VanillaFirstPersonItemLayer.ToolKind.SPEAR;
        } else if (stack.get(DataComponentTypes.FOOD) != null) {
          return VanillaFirstPersonItemLayer.ToolKind.FOOD;
        } else if (item == Items.LANTERN || item == Items.SOUL_LANTERN || isCopperLantern(item)) {
          return VanillaFirstPersonItemLayer.ToolKind.LANTERN;
        } else if (isCreatureBucket(item)) {
          return VanillaFirstPersonItemLayer.ToolKind.CREATURE_BUCKET;
        } else if (isBucket(item)) {
          return VanillaFirstPersonItemLayer.ToolKind.BUCKET;
        } else if (isMinecart(item)) {
          return VanillaFirstPersonItemLayer.ToolKind.MINECART;
        } else if (isBoat(item)) {
          return VanillaFirstPersonItemLayer.ToolKind.BOAT;
        } else if (item instanceof BowItem) {
          return VanillaFirstPersonItemLayer.ToolKind.BOW;
        } else if (item == Items.ARROW) {
          return VanillaFirstPersonItemLayer.ToolKind.ARROW;
        } else if (item instanceof CrossbowItem) {
          return VanillaFirstPersonItemLayer.ToolKind.CROSSBOW;
        } else if (item instanceof ShieldItem) {
          return VanillaFirstPersonItemLayer.ToolKind.SHIELD;
        } else if (isFishingRodStack(stack)) {
          return VanillaFirstPersonItemLayer.ToolKind.FISHING_ROD;
        } else if (item instanceof TridentItem) {
          return VanillaFirstPersonItemLayer.ToolKind.TRIDENT;
        } else if (item instanceof SpyglassItem) {
          return VanillaFirstPersonItemLayer.ToolKind.SPYGLASS;
        } else if (item instanceof FlintAndSteelItem) {
          return VanillaFirstPersonItemLayer.ToolKind.FLINT;
        } else if (item instanceof MaceItem) {
          return VanillaFirstPersonItemLayer.ToolKind.MACE;
        } else if (item instanceof BlockItem blockItem) {
          if (blockItem.getBlock() instanceof TorchBlock) {
            return VanillaFirstPersonItemLayer.ToolKind.TORCH;
          } else if (isChest(blockItem)) {
            return VanillaFirstPersonItemLayer.ToolKind.CHEST;
          } else if (isButtonOrPlate(blockItem)) {
            return VanillaFirstPersonItemLayer.ToolKind.BUTTON_PLATE;
          } else if (isTrapdoor(blockItem)) {
            return VanillaFirstPersonItemLayer.ToolKind.TRAPDOOR;
          } else if (isCarpet(blockItem)) {
            return VanillaFirstPersonItemLayer.ToolKind.CARPET;
          } else if (isBed(blockItem)) {
            return VanillaFirstPersonItemLayer.ToolKind.BED;
          } else if (isFullCube(blockItem)) {
            return VanillaFirstPersonItemLayer.ToolKind.FULL_BLOCK;
          } else if (stack.isIn(BUILDING_BLOCKS_TAG)) {
            return VanillaFirstPersonItemLayer.ToolKind.BUILDING_BLOCKS;
          } else if (stack.isIn(COLORED_BLOCKS_TAG)) {
            return VanillaFirstPersonItemLayer.ToolKind.COLORED_BLOCKS;
          } else if (stack.isIn(NATURAL_BLOCKS_TAG)) {
            return VanillaFirstPersonItemLayer.ToolKind.NATURAL_BLOCKS;
          } else {
            return stack.isIn(FUNCTIONAL_BLOCKS_TAG)
              ? VanillaFirstPersonItemLayer.ToolKind.FUNCTIONAL_BLOCKS
              : VanillaFirstPersonItemLayer.ToolKind.BLOCK;
          }
        } else {
          return isRedstoneComponent(item) ? VanillaFirstPersonItemLayer.ToolKind.REDSTONE : VanillaFirstPersonItemLayer.ToolKind.INGREDIENT;
        }
      }
    } else {
      return VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND;
    }
  }

  public static PlayerArmModelLayer.ToolKind resolveArmKind(ItemStack stack, PlayerArmModelLayer.ToolKind fallback) {
    if (stack != null && !stack.isEmpty()) {
      VanillaFirstPersonItemLayer.ToolKind itemKind = resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
      if (itemKind != null) {
        try {
          return PlayerArmModelLayer.ToolKind.valueOf(itemKind.name());
        } catch (IllegalArgumentException var4) {
        }
      }

      Item item = stack == null ? null : stack.getItem();
      if (item == null) {
        return fallback;
      } else if (stack.isIn(ItemTags.SWORDS)) {
        return PlayerArmModelLayer.ToolKind.SWORD;
      } else if (stack.isIn(ItemTags.AXES)) {
        return PlayerArmModelLayer.ToolKind.AXE;
      } else if (stack.isIn(ItemTags.PICKAXES)) {
        return PlayerArmModelLayer.ToolKind.PICKAXE;
      } else if (stack.isIn(ItemTags.SHOVELS)) {
        return PlayerArmModelLayer.ToolKind.SHOVEL;
      } else if (stack.isIn(ItemTags.HOES)) {
        return PlayerArmModelLayer.ToolKind.HOE;
      } else if (isSpearStack(stack)) {
        return PlayerArmModelLayer.ToolKind.SPEAR;
      } else if (stack.get(DataComponentTypes.FOOD) != null) {
        return PlayerArmModelLayer.ToolKind.FOOD;
      } else if (item instanceof BowItem) {
        return PlayerArmModelLayer.ToolKind.BOW;
      } else if (item instanceof CrossbowItem) {
        return PlayerArmModelLayer.ToolKind.CROSSBOW;
      } else if (item instanceof ShieldItem) {
        return PlayerArmModelLayer.ToolKind.SHIELD;
      } else if (item instanceof TridentItem) {
        return PlayerArmModelLayer.ToolKind.TRIDENT;
      } else if (item instanceof MaceItem) {
        return PlayerArmModelLayer.ToolKind.MACE;
      } else {
        return item instanceof BlockItem ? PlayerArmModelLayer.ToolKind.BLOCK : fallback;
      }
    } else {
      return PlayerArmModelLayer.ToolKind.EMPTY_HAND;
    }
  }
}
