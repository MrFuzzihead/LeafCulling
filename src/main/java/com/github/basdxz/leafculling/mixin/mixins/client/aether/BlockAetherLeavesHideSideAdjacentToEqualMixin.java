package com.github.basdxz.leafculling.mixin.mixins.client.aether;

import static com.github.basdxz.leafculling.LeafCulling.handleHidingSidesAdjacentEqualLeaves;

import net.minecraft.block.BlockLeaves;
import net.minecraft.world.IBlockAccess;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ com.gildedgames.the_aether.blocks.natural.BlockAetherLeaves.class,
    net.aetherteam.aether.blocks.natural.BlockAetherLeaves.class })
public abstract class BlockAetherLeavesHideSideAdjacentToEqualMixin extends BlockLeaves {

    @Inject(
        method = "shouldSideBeRendered(Lnet/minecraft/world/IBlockAccess;IIII)Z",
        at = @At(value = "HEAD"),
        cancellable = true,
        require = 1)
    private void hideSidesAdjacentToEqualBlock(IBlockAccess blockAccess, int otherXPos, int otherYPos, int otherZPos,
        int side, CallbackInfoReturnable<Boolean> cir) {
        handleHidingSidesAdjacentEqualLeaves(blockAccess, otherXPos, otherYPos, otherZPos, side, cir);
    }
}
