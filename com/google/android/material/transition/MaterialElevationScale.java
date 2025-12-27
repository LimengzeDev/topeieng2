package com.google.android.material.transition;

public final class MaterialElevationScale extends MaterialVisibility<ScaleProvider> {
    private static final float DEFAULT_SCALE = 0.85f;
    private final boolean growing;

    private static ScaleProvider createPrimaryAnimatorProvider(boolean z) {
        ScaleProvider materialElevationScale = new MaterialElevationScale(z);
        materialElevationScale.setOutgoingEndScale(DEFAULT_SCALE);
        materialElevationScale.setIncomingStartScale(DEFAULT_SCALE);
        return materialElevationScale;
    }

    public MaterialElevationScale(boolean z) {
        super(createPrimaryAnimatorProvider(z), createSecondaryAnimatorProvider());
        this.growing = z;
    }

    private static VisibilityAnimatorProvider createSecondaryAnimatorProvider() {
        return new FadeProvider();
    }

    public boolean isGrowing() {
        return this.growing;
    }
}