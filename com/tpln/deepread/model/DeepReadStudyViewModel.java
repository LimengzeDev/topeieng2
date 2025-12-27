package com.tpln.deepread.model

import com.tpln.deepread.repository.DeepReadStudyRepository
import com.tpln.mvvm.viewmodel.BaseViewModel
import java.util.ArrayList

class DeepReadStudyViewModel(drRepository: DeepReadStudyRepository) : BaseViewModel {
   @JvmStatic
   public DeepReadStudyViewModel.Companion Companion = new DeepReadStudyViewModel.Companion(null);
   @JvmStatic
   private java.lang.String DR_FAVORITE_SENTENCE_LIST = "dr_favorite_sentence_list";
   @JvmStatic
   private java.lang.String DR_PUT_READLOG = "dr_put_readlog";
   @JvmStatic
   private java.lang.String DR_STUDENT_BOOK = "dr_student_book";
   @JvmStatic
   private java.lang.String DR_STUDENT_CLICK = "dr_student_click";
   @JvmStatic
   private java.lang.String DR_STUDENT_INSERT = "dr_student_insert";
   @JvmStatic
   private java.lang.String DR_TRANSLATE_RESPONSE = "dr_translate_respose";
   @JvmStatic
   private java.lang.String DR_UPLOAD_READLOG = "dr_upload_readlog";
   @JvmStatic
   private java.lang.String DR_WORD_SEARCH = "dr_word_search";

   private final val drRepository: DeepReadStudyRepository

   fun DeepReadStudyViewModel() {
   }


   public fun getClassificationInsert(bookId: String, functionType: Int, classificationEntityList: ArrayList<YuSuModel>) {
   }

   public fun putReadStatus(cryptoStr: String, isXkb: Boolean, loadingStr: Int?) {
   }

   public fun studentFavoriteBook(bookId: String) {
   }

   public fun studentFavoriteSentence(bookId: String) {
   }

   public fun studentFavoriteSentenceInsert(array: Array<Pair<String, Any>>) {
   }

   public fun studentWordClick(array: Array<Pair<String, Any>>) {
   }

   public fun translateWordResponse(array: Array<Pair<String, Any>>) {
   }

   public fun uploadReadLog(cryptoStr: String, isXkb: Boolean, loadingStr: Int?) {
   }

   companion object Companion private constructor() {
      public final val DR_FAVORITE_SENTENCE_LIST: String
      public final val DR_PUT_READLOG: String
      public final val DR_STUDENT_BOOK: String
      public final val DR_STUDENT_CLICK: String
      public final val DR_STUDENT_INSERT: String
      public final val DR_TRANSLATE_RESPONSE: String
      public final val DR_UPLOAD_READLOG: String
      public final val DR_WORD_SEARCH: String

   }
}
