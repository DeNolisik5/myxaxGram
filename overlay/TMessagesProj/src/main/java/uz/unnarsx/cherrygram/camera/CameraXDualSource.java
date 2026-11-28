package uz.unnarsx.cherrygram.camera;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.Size;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class CameraXDualSource {

    public CameraXDualSource(Context context, boolean frontface) {}

    public static int estimateDisplaySize() { return 720; }

    public static boolean isDualSupported(Context context) { return false; }

    public Session open(boolean front, SurfaceTexture surfaceTexture, Object callback) { return null; }

    public void close() {}

    public static class Session {
        public Size getResolution() { return new Size(720, 1280); }
        public void close() {}
    }
    public void setOnMainCameraChanged(Runnable r) {}
    public void setOnMainCameraChanged(Object r) {}
    public float getMainExposureValue() { return 0f; }
    public void setOnError(Runnable r) {}
    public void setOnError(Object r) {}
    public Object getController() { return null; }
}
