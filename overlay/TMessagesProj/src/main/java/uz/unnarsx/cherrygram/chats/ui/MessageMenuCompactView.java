package uz.unnarsx.cherrygram.chats.ui;

import android.content.Context;
import android.widget.FrameLayout;

import org.telegram.messenger.MessageObject;
import org.telegram.ui.ChatActivity;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class MessageMenuCompactView extends FrameLayout {

    public MessageMenuCompactView(Context context) {
        super(context);
    }

    public MessageMenuCompactView(ChatActivity chatActivity, MessageObject message, int a,
                                  boolean b1, boolean b2, boolean b3, boolean b4,
                                  boolean b5, boolean b6, boolean b7) {
        super(chatActivity != null && chatActivity.getContext() != null
                ? chatActivity.getContext() : chatActivity.getParentActivity());
    }

    public static boolean allowCompactStyle() {
        return false;
    }
}
