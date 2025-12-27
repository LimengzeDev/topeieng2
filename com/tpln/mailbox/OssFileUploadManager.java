package com.tpln.mailbox

import android.annotation.SuppressLint
import com.tpln.mailbox.model.LetterContent
import com.tpln.mailbox.model.LetterTalkContent
import com.tpln.mailbox.model.OssAuthModel
import java.util.ArrayList

object OssFileUploadManager private constructor() {
   @JvmStatic
   public OssFileUploadManager INSTANCE = new OssFileUploadManager();

   private final var directory: String = "heart_talk/mp3/"
   private final var isRunning: Boolean
   private final var letterContent: LetterContent?
   private final var letterTalkContent: LetterTalkContent?
   private final var mData: MutableList<LetterContent>? = new ArrayList()
   private final var ossAuthModel: OssAuthModel?
   private final var position: Int
   private final var prefix: String = "http"


   @JvmStatic
   fun `executeUpload$lambda-0`() {
   }

   @SuppressLint(["SimpleDateFormat"])
   private fun upload() {
   }

   public fun executeUpload(letterTalkContent: LetterTalkContent, ossAuthModel: OssAuthModel) {
   }

   public fun isRunning(): Boolean {
      return false;
   }

   public fun onDestroy() {
   }
}
