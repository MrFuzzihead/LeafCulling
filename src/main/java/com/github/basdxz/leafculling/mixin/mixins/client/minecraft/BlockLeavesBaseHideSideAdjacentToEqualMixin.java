package com.github.basdxz.leafculling.mixin.mixins.client.minecraft;

import static com.github.basdxz.leafculling.LeafCulling.handleHidingSidesAdjacentEqualLeaves;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLeavesBase;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockLeavesBase.class)
public abstract class BlockLeavesBaseHideSideAdjacentToEqualMixin extends Block {

    protected BlockLeavesBaseHideSideAdjacentToEqualMixin(Material material) {
        super(material);
    }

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
