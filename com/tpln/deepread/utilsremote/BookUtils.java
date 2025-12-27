package com.tpln.deepread.utilsremote

import android.content.Context
import com.readapp.basecommon.database.PutReadStatusModel
import com.tpln.deepread.database.PutReadStatusJsonModel
import com.tpln.deepread.model.DeepReadStudyViewModel
import com.tpln.deepread.model.YuSuModel
import io.realm.RealmResults
import java.util.ArrayList

object BookUtils private constructor() {
   @JvmStatic
   public BookUtils INSTANCE = new BookUtils();

   private final var bookBranch: String = ""
   private final var bookSource: String = ""
   private final var bookStartReadSentenceIndex: Int
   private final var strTeacherTaskId: String = ""
   private final var studentTaskBookId: String = ""
   private final var studentTaskId: String = ""
   private final val viewModel: DeepReadStudyViewModel = new DeepReadStudyViewModel(null, 1, null)
   private final val yuSuModels: ArrayList<YuSuModel> = new ArrayList()


   private fun createPutReadStatusModel(model: PutReadStatusModel, addpass: Boolean, mcontext: Context?): PutReadStatusJsonModel {
      return null;
   }

   private fun getBookStartReadSentenceIndex(): Int {
      return 0;
   }

   private fun getYuSuData(sentenceIndex: Array<String>, sentenceTime: Array<String>, sentenceModel: Array<String>, model: PutReadStatusModel) {
   }

   private fun setYuSuModels(yuSuModels: ArrayList<YuSuModel>, model: PutReadStatusModel) {
   }

   public fun getPutReadStatusModel(isUpLoading: Int, putReadStatusModels: RealmResults<PutReadStatusModel>, skillID: Int): String {
      return null;
   }

   public fun resetbookStartReadSentenceIndex() {
   }

   public fun setBookStartReadSentenceIndex() {
   }
}
