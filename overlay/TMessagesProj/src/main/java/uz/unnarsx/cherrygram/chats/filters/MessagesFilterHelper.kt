package uz.unnarsx.cherrygram.chats.filters

import org.telegram.messenger.MessageObject
import org.telegram.tgnet.TLRPC

/**
 * Stub for a class missing from the public Cherrygram source at the pinned
 * commit. Provides no-op defaults so the app compiles.
 */
object MessagesFilterHelper {
    @JvmStatic
    fun shouldBlockMessage(messageObject: MessageObject?): Boolean = false

    @JvmStatic
    fun addSpoilerEntities(messageObject: MessageObject?): ArrayList<TLRPC.MessageEntity> {
        return messageObject?.messageOwner?.entities ?: ArrayList()
    }

    @JvmStatic
    fun addSpoilerEntities(
        messageObject: MessageObject?,
        entities: ArrayList<TLRPC.MessageEntity>?,
        text: CharSequence?
    ): ArrayList<TLRPC.MessageEntity> {
        return entities ?: ArrayList()
    }

    @JvmStatic
    fun spoilerText(messageObject: MessageObject?, text: CharSequence?): String {
        return text?.toString() ?: ""
    }

    @JvmStatic
    fun spoilerText(messageObject: MessageObject?, text: String?): String {
        return text ?: ""
    }

    @JvmStatic
    fun getExcludedList(): ArrayList<Long> = ArrayList()

    @JvmStatic
    fun getExcludedChatsCount(): Int = 0

    @JvmStatic
    fun getArrayList(list: ArrayList<Long>?): ArrayList<String> = ArrayList()

    @JvmStatic
    fun saveArrayList(values: ArrayList<String>?, target: ArrayList<Long>?) {}
}
