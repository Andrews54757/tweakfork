package com.github.andrews54757.tweakfork;

public final class SelectiveRendering {
    private SelectiveRendering() {}

    // Both real and fake worlds return section coordinates, including negative
    // ones below Y=0. Convert once before adding the block's local Y (0..15).
    public static int sectionBottom(int section) {
        return section << 4;
    }
}
