package uz.unnarsx.cherrygram.core.ui.folders

import android.content.Context
import android.view.View
import android.view.ViewGroup
import org.telegram.ui.ActionBar.Theme

/**
 * Stub for a class missing from the public Cherrygram source at the pinned
 * commit. Folder-layout features backed by this helper are disabled.
 */
object FoldersHelper {
    @JvmStatic
    fun moveFoldersToBottom(): Boolean = false

    @JvmStatic
    fun getFloatingButtonsOffset(view: View?): Float = 0f

    @JvmStatic
    fun updateFoldersOffset(fragment: Any?, onlySelect: Boolean) {}

    @JvmStatic
    fun setupFilterTabs(
        context: Context?,
        contentView: ViewGroup?,
        filterTabsView: Any?,
        resourceProvider: Theme.ResourcesProvider?,
        glassFactory: Any?,
        fadeFactory: Any?,
        onlySelect: Boolean
    ) {}

    @JvmStatic
    fun blur3_InvalidateBlur(
        fragment: Any?,
        capture: Any?,
        positionActionBar: Any?,
        positionFolders: Any?,
        positionMainTabs: Any?,
        positions: Any?,
        noiseSuppressor: Any?
    ) {}
}
