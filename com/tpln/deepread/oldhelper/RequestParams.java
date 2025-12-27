package com.tpln.deepread.oldhelper

object RequestParams private constructor() {
   @JvmStatic
   public RequestParams INSTANCE = new RequestParams();

   public const val KBookID: String = "bookId"
   public const val KCurrentTime: String = "currentTime"
   public const val KFavoriteSentenceID: String = "favoriteSentenceId"
   public const val KFeedbackContent: String = "feedbackContent"
   public const val KOralFeedbackReasonID: String = "oralFeedbackReasonId"
   public const val KOralID: String = "oralId"
   public const val KSentenceIndex: String = "sentenceIndex"
   public const val KSkipReasonID: String = "skipReasonId"

}
