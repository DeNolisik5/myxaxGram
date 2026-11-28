package uz.unnarsx.cherrygram.camera;

import android.content.Context;
import android.widget.FrameLayout;

import org.telegram.ui.ActionBar.Theme;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class CherryZoomSliderView extends FrameLayout {
    public static class ZoomController {}

    public interface OnPresetSelectedListener { void onPresetSelected(float zoom); }

    public CherryZoomSliderView(Context context, Theme.ResourcesProvider resourcesProvider, boolean b) {
        super(context);
    }
    public void hideImmediately() {}
    public void setLiquidGlassBackground(Object a, Object b) {}
    public void setExposureCompensation(float value) {}
    public void setExposureCompensation(Float value) {}
    public boolean isExposureCompensationSupported() { return false; }
    public boolean isInitiated() { return false; }
    public void collapse() {}
    public void setOnPresetSelectedListener(OnPresetSelectedListener l) {}
    public void setOnPresetSelectedListener(Object l) {}
    public void setMaxWidth(int w) {}
    public void setMaxHeight(int h) {}
    public void unbindCamera() {}
    public void bindCamera(Object c) {}
    public void bindCamera(ZoomController c) {}
    public int getDisplayOrientation() { return 0; }
    public android.util.Size getDisplaySize() { return new android.util.Size(1280,720); }
    public float getMainExposureValue() { return 0f; }
    public void setMainFront(boolean front) {}
    public void setOnMainCameraChanged(Runnable l) {}
    public void setOnMainCameraChanged(Object l) {}
    public void setOnError(Runnable l) {}
    public void setOnError(Object l) {}
    public void destroy() {}
    public void scaleZoom(float scale) {}
    public void prepareForCameraChange() {}
    public void loadCameraXSizes() {}
    public void release() {}
    public int getCameraXFpsRange() { return 30; }
    public void focusToPoint(int x, int y, boolean animate) {}
    public void begin(int a, boolean b) {}
    public void closeCamera() {}
    public void checkFlash(Object v) {}
    public boolean isCamera60Fps() { return false; }
}
