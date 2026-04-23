package com.github.basdxz.leafculling.mixin.plugin;

import static com.falsepattern.lib.mixin.IMixin.PredicateHelpers.always;
import static com.falsepattern.lib.mixin.IMixin.PredicateHelpers.require;
import static com.falsepattern.lib.mixin.IMixin.Side.CLIENT;
import static com.github.basdxz.leafculling.mixin.plugin.TargetedMod.AETHER;
import static com.github.basdxz.leafculling.mixin.plugin.TargetedMod.BIOMES_O_PLENTY;
import static com.github.basdxz.leafculling.mixin.plugin.TargetedMod.CHISEL;
import static com.github.basdxz.leafculling.mixin.plugin.TargetedMod.FORESTRY;
import static com.github.basdxz.leafculling.mixin.plugin.TargetedMod.KORE_SAMPLE;
import static com.github.basdxz.leafculling.mixin.plugin.TargetedMod.MINEFACTORY_RELOADED;
import static com.github.basdxz.leafculling.mixin.plugin.TargetedMod.THAUMCRAFT;

import java.util.List;
import java.util.function.Predicate;

import com.falsepattern.lib.mixin.IMixin;
import com.falsepattern.lib.mixin.ITargetedMod;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Mixin implements IMixin {

    /**
     * Vanilla
     */
    BlockLeavesBaseHideSideAdjacentToEqualMixin(CLIENT, always(),
        "minecraft.BlockLeavesBaseHideSideAdjacentToEqualMixin"),
    /**
     * Chisel
     */
    BlockLeafHideSideAdjacentToEqualMixin(CLIENT, require(CHISEL), "chisel.BlockLeafHideSideAdjacentToEqualMixin"),
    /**
     * Biomes O' Plenty
     */
    BlockBOPLeavesHideSideAdjacentToEqualMixin(CLIENT, require(BIOMES_O_PLENTY),
        "biomesoplenty.BlockBOPLeavesHideSideAdjacentToEqualMixin"),
    /**
     * Forestry
     */
    BlockForestryLeavesHideSideAdjacentToEqualMixin(CLIENT, require(FORESTRY),
        "forestry.BlockForestryLeavesHideSideAdjacentToEqualMixin"),
    /**
     * Minefactory Reloaded
     */
    BlockRubberLeavesHideSideAdjacentToEqualMixin(CLIENT, require(MINEFACTORY_RELOADED),
        "minefactoryreloaded.BlockRubberLeavesHideSideAdjacentToEqualMixin"),
    /**
     * The Aether
     */
    BlockAetherLeavesHideSideAdjacentToEqualMixin(CLIENT, require(AETHER),
        "aether.BlockAetherLeavesHideSideAdjacentToEqualMixin"),
    /**
     * Thaumcraft
     */
    BlockMagicalLeavesLeavesHideSideAdjacentToEqualMixin(CLIENT, require(THAUMCRAFT),
        "thaumcraft.BlockMagicalLeavesLeavesHideSideAdjacentToEqualMixin"),
    /**
     * Kore Sample
     */
    LeavesBlockHideSideAdjacentToEqualMixin(CLIENT, require(KORE_SAMPLE),
        "koresample.LeavesBlockHideSideAdjacentToEqualMixin"),;

    private final Side side;
    private final Predicate<List<ITargetedMod>> filter;
    private final String mixin;
}
