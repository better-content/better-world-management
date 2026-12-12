package com.bettercontent.betterworldmanagement.mixin;

import com.mojang.datafixers.util.Pair;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Redirect only new TerraBlender placements, never registry entries or saved palettes. */
@Pseudo
@Mixin(targets = "com.hollingsworth.arsnouveau.common.world.biome.ArchwoodRegion", remap = false)
public abstract class ArchwoodRegionMixin {
    @ModifyVariable(method = "addBiomes", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> betterworldmanagement$vexing(
            Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> output, Registry<Biome> registry,
            Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> original) {
        var vexing = ResourceKey.create(Registries.BIOME, new ResourceLocation("better_world_management", "vexing_forest"));
        if (!registry.containsKey(vexing.location())) return output;
        var mixed = ResourceKey.create(Registries.BIOME, new ResourceLocation("ars_nouveau", "archwood_forest"));
        return entry -> output.accept(entry.getSecond().equals(mixed) ? Pair.of(entry.getFirst(), vexing) : entry);
    }
}
