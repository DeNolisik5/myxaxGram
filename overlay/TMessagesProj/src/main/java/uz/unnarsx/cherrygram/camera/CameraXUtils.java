package uz.unnarsx.cherrygram.camera;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class CameraXUtils {
    public static boolean isCurrentCameraCameraX() { return false; }
    public static boolean isCameraXSupported() { return false; }
    public static boolean isCurrentCameraNotCameraX() { return true; }
    public static boolean isCurrentCameraCamera2() { return false; }
    public static List<Size> getAvailableVideoSizes() { return new ArrayList<>(); }
    public static void loadCameraXSizes() {}
}
