package uz.unnarsx.cherrygram.chats.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;

import org.telegram.messenger.MessageObject;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatScrimPopupContainerLayout;
import org.telegram.ui.Components.ReactionsContainerLayout;

/**
 * Stub for a class missing from the public Cherrygram source at the pinned
 * commit. Methods return safe defaults so the app compiles; advanced message
 * menu customisations provided by that class are disabled.
 */
public class MessageMenuHelper {

    private static final MessageMenuHelper[] Instance = new MessageMenuHelper[UserConfig.MAX_ACCOUNT_COUNT];

    public static MessageMenuHelper getInstance(int currentAccount) {
        MessageMenuHelper local = Instance[currentAccount];
        if (local == null) {
            synchronized (MessageMenuHelper.class) {
                local = Instance[currentAccount];
                if (local == null) {
                    local = Instance[currentAccount] = new MessageMenuHelper();
                }
            }
        }
        return local;
    }

    public boolean allowNewMessageMenu() {
        return false;
    }

    public boolean allowNewMessageMenu(MessageObject messageObject) {
        return false;
    }

    public boolean showDivider() {
        return false;
    }

    public boolean showCustomDivider(boolean value) {
        return false;
    }

    public long getCloseAnimationDuration() {
        return 220;
    }

    public void drawCopyInChat(Canvas canvas, View view) {
    }

    public void checkBlur(Activity activity, boolean b1, boolean b2, float r) {}
    public void checkBlur(Activity activity, boolean b1, boolean b2, float r, boolean b3) {}

    public void createMenu(ChatActivity fragment, View cell, ChatScrimPopupContainerLayout scrimPopupContainerLayout,
                           ReactionsContainerLayout reactionsLayout, MessageObject messageObject,
                           ActionBarPopupWindow.ActionBarPopupWindowLayout popupLayout) {
    }

    public void hideMessageView(View view, ChatActivity fragment, ChatActivity.ChatActivityAdapter adapter,
                                MessageObject messageObject, Activity parentActivity, boolean value) {
    }

    public void hideMessageView(View view, ChatActivity fragment, ChatActivity.ChatActivityAdapter adapter,
                                MessageObject messageObject, Activity parentActivity, boolean value, boolean animated) {
    }

    public void runAfterMenuClosed(Runnable runnable) {
        if (runnable != null) runnable.run();
    }

    public static boolean isMenuOnRight(View view, MessageObject messageObject) {
        return false;
    }

    public static int getMessageMenuBackgroundColor(Theme.ResourcesProvider resourcesProvider) {
        return Theme.getColor(Theme.key_actionBarDefaultSubmenuBackground, resourcesProvider);
    }

    public static int getMessageMenuGapColor(Theme.ResourcesProvider resourcesProvider) {
        return Theme.getColor(Theme.key_actionBarDefaultSubmenuSeparator, resourcesProvider);
    }

    public static class MaxHeightLinearLayout extends LinearLayout {
        public MaxHeightLinearLayout(Context context) {
            super(context);
        }
        public void setMaxWidth(int maxWidth) {}
        public void setMaxHeight(int maxHeight) {}
    }
}
