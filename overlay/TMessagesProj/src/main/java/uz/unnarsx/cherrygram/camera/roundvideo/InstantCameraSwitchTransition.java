package uz.unnarsx.cherrygram.camera.roundvideo;

import android.content.Context;
import android.view.View;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class InstantCameraSwitchTransition extends View {
    public InstantCameraSwitchTransition(Context context) { super(context); }
    public InstantCameraSwitchTransition(Context context, Object... args) { super(context); }
    public InstantCameraSwitchTransition(int a) { super(null); }
    public boolean isActive() { return false; }
    public boolean onCameraFrame(int texture) { return false; }
    public boolean render(int texture) { return true; }
    public boolean isWaitingForCamera() { return false; }
    public int getNextFrameDelayMs() { return 16; }
    public void destroy() {}
    public boolean begin(int texture, boolean toFront) { return false; }
    public void cancel() {}
}
