package uz.unnarsx.cherrygram.camera;

import android.util.Size;
import androidx.camera.video.Quality;
import java.util.HashMap;
import java.util.Map;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class CameraXUtils {
    public static boolean isCurrentCameraCameraX() { return false; }
    public static boolean isCameraXSupported() { return false; }
    public static boolean isCurrentCameraNotCameraX() { return true; }
    public static boolean isCurrentCameraCamera2() { return false; }
    public static Map<Quality, Size> getAvailableVideoSizes() { return new HashMap<>(); }
    public static void loadCameraXSizes() {}
}
