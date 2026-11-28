package uz.unnarsx.cherrygram.camera.roundvideo;

import android.content.Context;
import android.graphics.SurfaceTexture;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class VideoMessagesHelper {
    public static final VideoMessagesHelper INSTANCE = new VideoMessagesHelper();
    public static VideoMessagesHelper getInstance() { return INSTANCE; }

    public uz.unnarsx.cherrygram.camera.CameraXController cameraXController;

    public boolean isRoundVideo() { return false; }
    public void setRoundVideo(boolean v) {}

    public void showExposureControls(Object view, boolean show) {}
    public void checkFlash(Object view) {}
    public void createSingleCameraX(Object view, SurfaceTexture texture) {}
    public void destroyCameraX(Object view) {}
    public void updateCameraXFlash(Object view) {}
    public void switchCameraX(Object view) {}
    public void createDualCameraX(Object view, SurfaceTexture[] textures) {}
    public boolean createFlashConfigurator(Object view) { return false; }
    public void destroy() {}
    public void bindCamera(Object controller) {}
    public boolean isWaitingForCamera() { return false; }
    public Object getController() { return cameraXController; }
    public static boolean isCamera60Fps() { return false; }
    public static java.util.List<android.util.Size> getAvailableVideoSizes() { return new java.util.ArrayList<>(); }
    public boolean isExposureCompensationSupported() { return false; }
    public void setExposureCompensation(float v) {}
    public void setExposureCompensation(Float v) {}
    public void prepareCameraSwitch(Object view) {}
    public static android.util.Range<Integer> getCameraXFpsRange() { return new android.util.Range<>(30, 30); }
    public android.util.Range<Integer> getCameraXFpsRangeInstance() { return new android.util.Range<>(30, 30); }
}
