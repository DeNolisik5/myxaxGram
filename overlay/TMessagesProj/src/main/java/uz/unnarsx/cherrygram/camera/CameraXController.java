package uz.unnarsx.cherrygram.camera;

import android.content.Context;
import android.util.Size;

import androidx.annotation.IntDef;

import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class CameraXController {

    public static final int EFFECT_NONE = 0;
    public static final int CAMERA_NONE = 0;
    public static final int CAMERA_WIDE = 1;
    public static final int CAMERA_NIGHT = 2;
    public static final int CAMERA_HDR = 3;
    public static final int CAMERA_AUTO = 4;
    public static final int CAMERA_ASPECT_RATIO_SELECTOR = 5;

    @IntDef({EFFECT_NONE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface EffectFacing {}

    public static class CameraLifecycle {
        public boolean isDestroyed() { return true; }
        public void start() {}
        public void pause() {}
    }

    public static boolean hasGoodCamera(Context context) { return false; }

    public boolean isInitiated() { return false; }
    public void bindUseCasesKeepingZoom() {}
    public String setNextFlashMode() { return "off"; }
    public String getCurrentFlashMode() { return "off"; }
    public boolean isFlashAvailable() { return false; }
    public void setZoom(float value) {}
    public float resetZoom() { return 1f; }
    public boolean isAvailableHdrMode() { return false; }
    public boolean isAvailableWideMode() { return false; }
    public boolean isAvailableNightMode() { return false; }
    public boolean isAvailableAutoMode() { return false; }
    public boolean isExposureCompensationSupported() { return false; }
    public void setExposureCompensation(float value) {}
    public void focusToPoint(int x, int y, boolean animate) {}
    public Size getPreviewSize() { return new Size(1280, 720); }
    public void recordVideo(File path, boolean mirrorThumb, Object onStop) {}
    public void stopVideoRecording(boolean abandon) {}
    public void takePicture(File file, Runnable onTake) { if (onTake != null) onTake.run(); }

    public void setTorchEnabled(boolean enabled) {}
    public void scaleZoom(float scale) {}
    public void prepareForCameraChange() {}
    public boolean isFrontface() { return false; }
    public CameraXController getController() { return this; }
    public void switchCamera() {}
    public void unbindCamera() {}
    public void setUltraWideStartAllowed(boolean allowed) {}
    public void setPreviewRotation(int rotation) {}
    public void setMaxWidth(int w) {}
    public void setMaxHeight(int h) {}
    public void setMainFront(boolean front) {}
    public void setFrontFace(boolean front) {}
    public void setCaptureRotation(int rotation) {}
    public void setCameraEffect(int effect) {}
    public void release() {}
    public void loadCameraXSizes() {}
    public boolean isCameraReady() { return false; }
    public boolean hasFrontFaceCamera() { return false; }
    public float getZoomRatio() { return 1f; }
    public float getMaxZoomRatio() { return 1f; }
    public float getMainExposureValue() { return 0f; }
    public Size getDisplaySize() { return new Size(1280, 720); }
    public void hideImmediately() {}
    public void setOnPresetSelectedListener(Object l) {}
    public void setOnMainCameraChanged(Object l) {}
    public void setOnError(Object l) {}
    public void setLiquidGlassBackground(Object a, Object b) {}
}
