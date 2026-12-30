package com.acertainyoyo.bunnymod.breed;

import com.acertainyoyo.bunnymod.BunnyMod;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biome;
import org.jetbrains.annotations.Nullable;

import java.util.Locale;

public enum RabbitBreed {
	// 1-11: Lop-eared breeds (1 = Holland Lop, also triggered when naming a bunny "Olive"!)
	HOLLAND_LOP(1, "holland_lop", "Holland Lop", EarType.LOP, 0.86F, false, false),
	MINI_LOP(2, "mini_lop", "Mini Lop", EarType.LOP, 0.94F, false, false),
	FRENCH_LOP(3, "french_lop", "French Lop", EarType.LONG_LOP, 1.20F, false, false),
	ENGLISH_LOP(4, "english_lop", "English Lop", EarType.LONG_LOP, 1.15F, false, false),
	AMERICAN_FUZZY_LOP(5, "american_fuzzy_lop", "American Fuzzy Lop", EarType.LOP, 0.88F, false, true),
	VELVETEEN_LOP(6, "velveteen_lop", "Velveteen Lop", EarType.LONG_LOP, 1.02F, false, false),
	PLUSH_LOP(7, "plush_lop", "Plush Lop", EarType.LOP, 0.86F, false, false),
	CASHMERE_LOP(8, "cashmere_lop", "Cashmere Lop", EarType.LOP, 0.92F, false, true),
	DWARF_LOP(9, "dwarf_lop", "Dwarf Lop", EarType.LOP, 0.88F, false, false),
	GERMAN_LOP(10, "german_lop", "German Lop", EarType.LOP, 1.08F, false, false),
	MEISSNER_LOP(11, "meissner_lop", "Meissner Lop", EarType.LOP, 1.06F, false, false),

	// 12-19: Dwarf & Petite breeds
	NETHERLAND_DWARF(12, "netherland_dwarf", "Netherland Dwarf", EarType.DWARF, 0.74F, false, false),
	BRITANNIA_PETITE(13, "britannia_petite", "Britannia Petite", EarType.DWARF, 0.75F, false, false),
	DWARF_HOTOT(14, "dwarf_hotot", "Dwarf Hotot", EarType.DWARF, 0.76F, false, false),
	DWARF_PAPILLON(15, "dwarf_papillon", "Dwarf Papillon", EarType.DWARF, 0.80F, false, false),
	JERSEY_WOOLY(16, "jersey_wooly", "Jersey Wooly", EarType.DWARF, 0.78F, false, true),
	LIONHEAD(17, "lionhead", "Lionhead", EarType.DWARF, 0.82F, true, false),
	POLISH(18, "polish", "Polish", EarType.DWARF, 0.80F, false, false),
	HIMALAYAN(19, "himalayan", "Himalayan", EarType.DWARF, 0.86F, false, false),

	// 20-27: Giant & Tall-Eared breeds
	FLEMISH_GIANT(20, "flemish_giant", "Flemish Giant", EarType.TALL, 1.36F, false, false),
	CONTINENTAL_GIANT(21, "continental_giant", "Continental Giant", EarType.TALL, 1.40F, false, false),
	CHECKERED_GIANT(22, "checkered_giant", "Checkered Giant", EarType.TALL, 1.32F, false, false),
	GIANT_CHINCHILLA(23, "giant_chinchilla", "Giant Chinchilla", EarType.TALL, 1.30F, false, false),
	GIANT_PAPILLON(24, "giant_papillon", "Giant Papillon", EarType.TALL, 1.28F, false, false),
	GIANT_ANGORA(25, "giant_angora", "Giant Angora", EarType.TALL, 1.26F, true, true),
	BLANC_DE_BOUSCAT(26, "blanc_de_bouscat", "Blanc de Bouscat", EarType.TALL, 1.24F, false, false),
	BELGIAN_HARE(27, "belgian_hare", "Belgian Hare", EarType.TALL, 1.18F, false, false),

	// 28-30: Angora Wool breeds
	ENGLISH_ANGORA(28, "english_angora", "English Angora", EarType.STANDARD, 0.96F, true, true),
	FRENCH_ANGORA(29, "french_angora", "French Angora", EarType.STANDARD, 1.05F, false, true),
	SATIN_ANGORA(30, "satin_angora", "Satin Angora", EarType.STANDARD, 1.02F, false, true),

	// 31-53: Classic Patterned, Shaded, Rex & Heritage breeds
	DUTCH(31, "dutch", "Dutch", EarType.STANDARD, 0.96F, false, false),
	CALIFORNIAN(32, "californian", "Californian", EarType.STANDARD, 1.08F, false, false),
	HARLEQUIN(33, "harlequin", "Harlequin", EarType.STANDARD, 1.00F, false, false),
	TRICOLOR(34, "tricolor", "Tri-Color", EarType.STANDARD, 1.00F, false, false),
	ENGLISH_SPOT(35, "english_spot", "English Spot", EarType.STANDARD, 1.04F, false, false),
	RHINELANDER(36, "rhinelander", "Rhinelander", EarType.STANDARD, 1.06F, false, false),
	BLANC_DE_HOTOT(37, "blanc_de_hotot", "Blanc de Hotot", EarType.STANDARD, 1.10F, false, false),
	MINI_REX(38, "mini_rex", "Mini Rex", EarType.STANDARD, 0.88F, false, false),
	STANDARD_REX(39, "standard_rex", "Standard Rex", EarType.STANDARD, 1.08F, false, false),
	MINI_SATIN(40, "mini_satin", "Mini Satin", EarType.STANDARD, 0.88F, false, false),
	SATIN(41, "satin", "Satin", EarType.STANDARD, 1.10F, false, false),
	NEW_ZEALAND(42, "new_zealand", "New Zealand", EarType.STANDARD, 1.12F, false, false),
	AMERICAN(43, "american", "American", EarType.STANDARD, 1.10F, false, false),
	AMERICAN_SABLE(44, "american_sable", "American Sable", EarType.STANDARD, 1.08F, false, false),
	AMERICAN_CHINCHILLA(45, "american_chinchilla", "American Chinchilla", EarType.STANDARD, 1.10F, false, false),
	STANDARD_CHINCHILLA(46, "standard_chinchilla", "Standard Chinchilla", EarType.STANDARD, 0.94F, false, false),
	SILVER_FOX(47, "silver_fox", "Silver Fox", EarType.STANDARD, 1.12F, false, false),
	SILVER_MARTEN(48, "silver_marten", "Silver Marten", EarType.STANDARD, 1.02F, false, false),
	TAN(49, "tan", "Tan", EarType.STANDARD, 0.92F, false, false),
	HAVANA(50, "havana", "Havana", EarType.STANDARD, 0.94F, false, false),
	LILAC(51, "lilac", "Lilac", EarType.STANDARD, 0.96F, false, false),
	PALOMINO(52, "palomino", "Palomino", EarType.STANDARD, 1.08F, false, false),
	CREME_DARGENT(53, "creme_dargent", "Creme d'Argent", EarType.STANDARD, 1.08F, false, false);

	public enum EarType {
		LOP,
		LONG_LOP,
		DWARF,
		STANDARD,
		TALL
	}

	private static final RabbitBreed[] VALUES = values();
	private static final RabbitBreed[] BY_ID = new RabbitBreed[VALUES.length + 1];
	private static final RabbitBreed[] NATURAL_VALUES;

	private static final RabbitBreed[] SNOWY_FAVORITES = {
		DWARF_HOTOT, HIMALAYAN, CALIFORNIAN, BLANC_DE_HOTOT, BLANC_DE_BOUSCAT,
		GIANT_ANGORA, ENGLISH_ANGORA, JERSEY_WOOLY, GIANT_CHINCHILLA, AMERICAN_CHINCHILLA,
		STANDARD_CHINCHILLA, SILVER_FOX, SILVER_MARTEN, CASHMERE_LOP, PLUSH_LOP
	};

	private static final RabbitBreed[] WARM_FAVORITES = {
		ENGLISH_LOP, BELGIAN_HARE, PALOMINO, NEW_ZEALAND,
		CREME_DARGENT, SATIN_ANGORA, FRENCH_ANGORA, MINI_SATIN, LIONHEAD,
		HARLEQUIN, TRICOLOR, DWARF_LOP, STANDARD_REX, TAN
	};

	static {
		java.util.List<RabbitBreed> natural = new java.util.ArrayList<>(VALUES.length);
		for (RabbitBreed breed : VALUES) {
			BY_ID[breed.id] = breed;
			if (breed != HOLLAND_LOP) {
				natural.add(breed);
			}
		}
		NATURAL_VALUES = natural.toArray(RabbitBreed[]::new);
	}

	private final int id;
	private final String slug;
	private final String displayName;
	private final EarType earType;
	private final float scale;
	private final boolean hasMane;
	private final boolean hasWool;
	private final Identifier adultTexture;
	private final Identifier babyTexture;
	private final String translationKey;

	RabbitBreed(int id, String slug, String displayName, EarType earType, float scale, boolean hasMane, boolean hasWool) {
		this.id = id;
		this.slug = slug;
		this.displayName = displayName;
		this.earType = earType;
		this.scale = scale;
		this.hasMane = hasMane;
		this.hasWool = hasWool;
		this.adultTexture = Identifier.fromNamespaceAndPath(BunnyMod.MOD_ID, "textures/entity/rabbit/" + slug + ".png");
		this.babyTexture = Identifier.fromNamespaceAndPath(BunnyMod.MOD_ID, "textures/entity/rabbit/" + slug + "_baby.png");
		this.translationKey = "bunnymod.breed." + slug;
	}

	public int getId() {
		return this.id;
	}

	public String getSlug() {
		return this.slug;
	}

	public String getDisplayName() {
		return this.displayName;
	}

	public EarType getEarType() {
		return this.earType;
	}

	public float getScale() {
		return this.scale;
	}

	public boolean hasMane() {
		return this.hasMane;
	}

	public boolean hasWool() {
		return this.hasWool;
	}

	public Identifier getAdultTexture() {
		return this.adultTexture;
	}

	public Identifier getBabyTexture() {
		return this.babyTexture;
	}

	public Component getTranslatedName() {
		return Component.translatable(this.translationKey);
	}

	public static int totalBreeds() {
		return VALUES.length;
	}

	@Nullable
	public static RabbitBreed byId(int id) {
		if (id < 1 || id >= BY_ID.length) {
			return null;
		}
		return BY_ID[id];
	}

	public static boolean isOliveName(@Nullable Component customName) {
		if (customName == null) {
			return false;
		}
		String stripped = ChatFormatting.stripFormatting(customName.getString());
		return stripped != null && stripped.trim().toLowerCase(Locale.ROOT).equals("olive");
	}

	public static boolean isSecretOnly(RabbitBreed breed) {
		return breed == HOLLAND_LOP;
	}

	public static RabbitBreed pickNaturalBreed(LevelAccessor level, BlockPos pos, RandomSource random) {
		// Olive (Holland Lop) is strictly nametag-only and never spawns naturally!
		// 65% chance to pick uniformly from all natural breeds, 35% biome-flavored bonus.
		if (random.nextFloat() < 0.35F) {
			Holder<Biome> biome = level.getBiome(pos);
			if (biome.is(BiomeTags.SPAWNS_WHITE_RABBITS)) {
				return SNOWY_FAVORITES[random.nextInt(SNOWY_FAVORITES.length)];
			}
			if (biome.is(BiomeTags.SPAWNS_GOLD_RABBITS)) {
				return WARM_FAVORITES[random.nextInt(WARM_FAVORITES.length)];
			}
		}
		return NATURAL_VALUES[random.nextInt(NATURAL_VALUES.length)];
	}

	public static RabbitBreed pickOffspringBreed(int parentAId, int parentBId, RandomSource random) {
		RabbitBreed a = byId(parentAId);
		RabbitBreed b = byId(parentBId);
		if (isSecretOnly(a)) {
			a = null;
		}
		if (isSecretOnly(b)) {
			b = null;
		}
		// 10% chance of discovering a random new natural breed mutation when breeding (never Olive/Holland Lop!)
		if (random.nextInt(10) == 0 || (a == null && b == null)) {
			return NATURAL_VALUES[random.nextInt(NATURAL_VALUES.length)];
		}
		if (a != null && b != null) {
			return random.nextBoolean() ? a : b;
		}
		return a != null ? a : b;
	}
}
