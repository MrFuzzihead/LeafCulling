package com.github.basdxz.leafculling.mixin.mixins.client.thaumcraft;

import static com.github.basdxz.leafculling.LeafCulling.handleHidingSidesAdjacentEqualLeaves;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.IShearable;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import thaumcraft.common.blocks.BlockMagicalLeaves;

@Mixin(BlockMagicalLeaves.class)
public abstract class BlockMagicalLeavesLeavesHideSideAdjacentToEqualMixin extends Block implements IShearable {

    protected BlockMagicalLeavesLeavesHideSideAdjacentToEqualMixin(Material material) {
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
