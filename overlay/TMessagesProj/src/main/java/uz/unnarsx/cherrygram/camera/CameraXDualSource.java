package uz.unnarsx.cherrygram.camera;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.Size;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class CameraXDualSource {

    public CameraXDualSource(Context context, boolean frontface) {}

    public static org.telegram.messenger.camera.Size estimateDisplaySize() { return new org.telegram.messenger.camera.Size(720, 1280); }

    public static boolean isDualSupported(Context context) { return false; }

    public Session open(boolean front, SurfaceTexture surfaceTexture, Object callback) { return null; }

    public void close() {}

    public static class Session extends org.telegram.messenger.camera.CameraSessionWrapper {
        public Session() { super(); }
        public android.util.Size getResolution() { return new android.util.Size(720, 1280); }
        public org.telegram.messenger.camera.Size getDisplaySize() { return new org.telegram.messenger.camera.Size(720, 1280); }
        public void destroy(boolean async, Runnable before, Runnable after) { if (after != null) after.run(); }
        public void close() {}
    }
    public void setOnMainCameraChanged(Runnable r) {}
    public void setOnMainCameraChanged(Object r) {}
    public float getMainExposureValue() { return 0f; }
    public void setOnError(Runnable r) {}
    public void setOnError(Object r) {}
    public uz.unnarsx.cherrygram.camera.CameraXController getController() { return null; }
    public void release() {}
    public void setMainFront(boolean front) {}
    public interface OpenCallback { void onOpen(Session session); }
    public Session open(boolean front, SurfaceTexture surfaceTexture, OpenCallback callback) { return null; }
}
