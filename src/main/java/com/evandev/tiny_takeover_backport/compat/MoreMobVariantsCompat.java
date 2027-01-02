package com.evandev.tiny_takeover_backport.compat;

import net.minecraft.client.renderer.entity.layers.RenderLayer;

import java.util.Set;

public class MoreMobVariantsCompat {
    private static final Set<String> ADULT_ONLY_LAYERS = Set.of(
            "com.github.nyuppo.client.renderer.entity.layers.PigMudLayer",
            "com.github.nyuppo.client.renderer.entity.layers.ShearedWoolColorLayer",
            "com.github.nyuppo.client.renderer.entity.layers.SheepHornsLayer",
            "com.github.nyuppo.client.render.entity.feature.PigMudFeatureRenderer",
            "com.github.nyuppo.client.render.entity.feature.ShearedWoolColorFeatureRenderer",
            "com.github.nyuppo.client.render.entity.feature.SheepHornsFeatureRenderer"
    );

    public static boolean isAdultOnlyLayer(RenderLayer<?, ?> layer) {
        return ADULT_ONLY_LAYERS.contains(layer.getClass().getName());
    }
}
