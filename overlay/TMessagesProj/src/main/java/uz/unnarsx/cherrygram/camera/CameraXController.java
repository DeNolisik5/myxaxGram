package uz.unnarsx.cherrygram.camera;

import androidx.annotation.IntDef;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class CameraXController {

    public static final int EFFECT_NONE = 0;

    @IntDef({EFFECT_NONE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface EffectFacing {}

    public static class CameraLifecycle {}
}
