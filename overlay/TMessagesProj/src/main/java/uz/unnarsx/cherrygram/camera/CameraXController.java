package uz.unnarsx.cherrygram.camera;

import android.content.Context;
import android.util.Size;

import androidx.annotation.IntDef;

import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class CameraXController {

    public CameraXController() {}
    public CameraXController(CameraLifecycle lifecycle, androidx.camera.core.MeteringPointFactory mpf, androidx.camera.core.Preview.SurfaceProvider sp) {}
    public interface InitCallback { void onInit(); }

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

    public static class CameraLifecycle implements androidx.lifecycle.LifecycleOwner {
        private final androidx.lifecycle.LifecycleRegistry registry = new androidx.lifecycle.LifecycleRegistry(this);
        public CameraLifecycle() {
            registry.setCurrentState(androidx.lifecycle.Lifecycle.State.CREATED);
        }
        @Override
        public androidx.lifecycle.Lifecycle getLifecycle() { return registry; }
        public boolean isDestroyed() { return registry.getCurrentState() == androidx.lifecycle.Lifecycle.State.DESTROYED; }
        public void start() { registry.setCurrentState(androidx.lifecycle.Lifecycle.State.RESUMED); }
        public void pause() { registry.setCurrentState(androidx.lifecycle.Lifecycle.State.STARTED); }
    }

    public static boolean hasGoodCamera(Context context) { return false; }

    public boolean isInitiated() { return false; }
    public void bindUseCasesKeepingZoom() {}
    public int setNextFlashMode() { return 0; }
    public int getCurrentFlashMode() { return 0; }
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
    public boolean isCamera60Fps() { return false; }
    public void scaleZoom(float scale) {}
    public void prepareForCameraChange() {}
    public void destroy() {}
    public void bindCamera(Object c) {}
    public boolean isWaitingForCamera() { return false; }
    public void loadCameraXSizes() {}
    public void checkFlash(Object v) {}
    public void render(int a) {}
    public void cancel() {}
    public void initCamera(android.content.Context ctx, boolean b, Runnable cb) { if (cb != null) cb.run(); }
    public void initCamera(android.content.Context ctx, boolean b, Object cb) {}
    public void onCameraFrame(int a) {}
    public boolean isActive() { return false; }
    public int getNextFrameDelayMs() { return 16; }
    public int getCameraXFpsRange() { return 30; }
    public int getCameraEffect() { return 0; }
    public float getMainExposureValue() { return 0f; }
    public android.util.Size getDisplaySize() { return new android.util.Size(1280,720); }
    public int getDisplayOrientation() { return 0; }
    public java.util.List<android.util.Size> getAvailableVideoSizes() { return new java.util.ArrayList<>(); }
    public void closeCamera() {}
    public void setZoomRatio(float r) {}
    public void prepareCameraSwitch(Object v) {}
    public void begin(int a, boolean b) {}
    public void setOnSurfaceTextureUpdated(Object l) {}
}
