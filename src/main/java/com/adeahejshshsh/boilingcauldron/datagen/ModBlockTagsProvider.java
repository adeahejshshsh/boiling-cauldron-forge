/*
 * 沸鼎烟火（Boiling Cauldron）
 * 文件用途：方块标签生成（麻辣烫锅热源；其余仅为 ItemTagsProvider 提供查询来源）。
 * 更新：2026-12-09 热源改为「LIT 属性 + 标签」双轨，并入森罗物语热源标签
 */
package com.adeahejshshsh.boilingcauldron.datagen;

import com.adeahejshshsh.boilingcauldron.BoilingCauldron;
import com.adeahejshshsh.boilingcauldron.tag.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup,
                                @Nullable ExistingFileHelper helper) {
        super(output, lookup, BoilingCauldron.MOD_ID, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // 带 LIT 属性的热源（营火、熔炉、森罗炉灶等）由代码直接判定，无需写进标签；
        // 这里只放没有 LIT 属性的热源，并并入森罗物语自己的热源标签。
        tag(ModTags.MALATANG_HEAT_SOURCES)
            .add(Blocks.FIRE, Blocks.SOUL_FIRE, Blocks.MAGMA_BLOCK, Blocks.LAVA)
            .addOptionalTag(TagKey.create(Registries.BLOCK,
                ResourceLocation.fromNamespaceAndPath("kaleidoscope_cookery", "heat_source_blocks_without_lit")));
    }
}
