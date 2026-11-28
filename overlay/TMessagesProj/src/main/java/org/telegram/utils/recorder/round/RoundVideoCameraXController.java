package org.telegram.utils.recorder.round;

import android.content.Context;

import androidx.annotation.NonNull;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class RoundVideoCameraXController extends RoundVideoCameraSource {
    public RoundVideoCameraXController(Object... args) {}

    public uz.unnarsx.cherrygram.camera.CherryZoomSliderView.ZoomController getZoomController() { return null; }
    public uz.unnarsx.cherrygram.camera.CameraXController getCameraXController() { return null; }
    public boolean isCurrentCameraCameraX() { return false; }
    public void destroy() {}
    public void cancel() {}
    public void render(int a) {}
    public void onCameraFrame(int a) {}
    public boolean isActive() { return false; }
    public int getNextFrameDelayMs() { return 16; }
    public int getCameraXFpsRange() { return 30; }
    public int getCameraEffect() { return 0; }
    public void initCamera(Context context, boolean b, Object cb) {}
    public void setZoomRatio(float r) {}
    public void unbindCamera() {}
    public void focusToPoint(float x, float y) {}

    @Override
    void startSegment(@NonNull RoundVideoMp4Writer writer, long timelineOffsetUs, @NonNull RoundVideoSession.CameraFacing facing) {}

    @Override
    boolean setCameraFacing(@NonNull RoundVideoSession.CameraFacing facing) { return false; }

    @Override
    boolean setZoom(float progress) { return false; }

    @Override
    boolean setTorchEnabled(boolean enabled) { return false; }

    @Override
    boolean stopSegment() { return false; }

    @Override
    public void release() {}
}
