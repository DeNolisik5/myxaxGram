package uz.unnarsx.cherrygram.preferences.tabs;

import android.content.Context;
import android.widget.FrameLayout;

import org.telegram.ui.ActionBar.Theme;

import java.util.ArrayList;

/** Stub for a class missing from the public Cherrygram source at the pinned commit. */
public class MainTabsPreviewCell extends FrameLayout {

    public static class Tab {
        public int id;
        public String title;
        public int icon;
        public Tab(int id, String title, int icon) { this.id = id; this.title = title; this.icon = icon; }
    }

    public MainTabsPreviewCell(Context context) {
        super(context);
    }

    public void setEditMode(boolean editMode) {}
    public void setOnTabsChangedListener(Runnable listener) {}
    public void setOnTabsChangedListener(Object listener) {}
    public void setTabs(ArrayList<?> tabs, Context context, Theme.ResourcesProvider resourcesProvider, int currentAccount, boolean b1, boolean b2) {}
    public void setTabs(ArrayList<Tab> tabs) {}
}
