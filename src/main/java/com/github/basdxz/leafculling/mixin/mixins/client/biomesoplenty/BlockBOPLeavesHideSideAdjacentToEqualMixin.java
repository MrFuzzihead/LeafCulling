package com.github.basdxz.leafculling.mixin.mixins.client.biomesoplenty;

import static com.github.basdxz.leafculling.LeafCulling.handleHidingSidesAdjacentEqualLeaves;

import net.minecraft.block.BlockLeavesBase;
import net.minecraft.block.material.Material;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.IShearable;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import biomesoplenty.common.blocks.BlockBOPAppleLeaves;
import biomesoplenty.common.blocks.BlockBOPColorizedLeaves;
import biomesoplenty.common.blocks.BlockBOPLeaves;
import biomesoplenty.common.blocks.BlockBOPPersimmonLeaves;

@Mixin({ BlockBOPLeaves.class, BlockBOPAppleLeaves.class, BlockBOPColorizedLeaves.class,
    BlockBOPPersimmonLeaves.class })
public abstract class BlockBOPLeavesHideSideAdjacentToEqualMixin extends BlockLeavesBase implements IShearable {

    protected BlockBOPLeavesHideSideAdjacentToEqualMixin(Material material, boolean flag) {
        super(material, flag);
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
