package embinmc.mod.poosmp.datagen;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import embinmc.mod.poosmp.item.component.PooComponents;
import net.minecraft.advancements.*;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SpecialShapedBuilder implements RecipeBuilder {
    private final HolderGetter<Item> items;
    private final RecipeCategory category;
    private final ItemStackTemplate result;
    private final List<String> rows = Lists.newArrayList();
    private final Map<Character, Ingredient> key = Maps.newLinkedHashMap();
    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
    private @Nullable String group;
    private boolean showNotification = true;

    protected SpecialShapedBuilder(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result) {
        this.items = items;
        this.category = category;
        this.result = new ItemStackTemplate(
            result.item(), result.count(),
            DataComponentPatch.builder()
                .set(PooComponents.FROM_CREATIVE, false)
                .build()
        );
    }

    @Override
    public @NonNull SpecialShapedBuilder unlockedBy(@NonNull String string, @NonNull Criterion<?> criterion) {
        this.advancementBuilder.unlockedBy(string, criterion);
        return this;
    }

    @Override
    public @NonNull SpecialShapedBuilder group(@Nullable String string) {
        this.group = string;
        return this;
    }

    @Override
    public @Nullable ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(this.result);
    }

    public SpecialShapedBuilder define(Character character, TagKey<Item> tagKey) {
        return this.define(character, Ingredient.of(this.items.getOrThrow(tagKey)));
    }

    public SpecialShapedBuilder define(Character character, ItemLike itemLike) {
        return this.define(character, Ingredient.of(itemLike));
    }

    public SpecialShapedBuilder define(Character character, ResourceKey<Item> itemKey) {
        return this.define(character, Ingredient.of(this.items.getOrThrow(itemKey).value()));
    }

    public SpecialShapedBuilder define(Character character, Ingredient ingredient) {
        if (this.key.containsKey(character)) {
            throw new IllegalArgumentException("Symbol '" + character + "' is already defined!");
        }

        if (character == ' ') {
            throw new IllegalArgumentException("Symbol ' ' (whitespace) is reserved and cannot be defined");
        }

        this.key.put(character, ingredient);
        return this;
    }

    public SpecialShapedBuilder pattern(String string) {
        if (!this.rows.isEmpty() && string.length() != this.rows.get(0).length()) {
            throw new IllegalArgumentException("Pattern must be the same width on every line!");
        }

        this.rows.add(string);
        return this;
    }

    public SpecialShapedBuilder showNotification(boolean bl) {
        this.showNotification = bl;
        return this;
    }

    @Override
    public void save(@NonNull RecipeOutput output, @NonNull ResourceKey<Recipe<?>> resourceKey) {
        ShapedRecipePattern pattern = ShapedRecipePattern.of(this.key, this.rows);
        ShapedRecipe recipe = new ShapedRecipe(
            RecipeBuilder.createCraftingCommonInfo(this.showNotification), RecipeBuilder.createCraftingBookInfo(this.category, this.group), pattern, this.result
        );
        output.accept(resourceKey, recipe, this.advancementBuilder.build(output, resourceKey, this.category));
    }
}
