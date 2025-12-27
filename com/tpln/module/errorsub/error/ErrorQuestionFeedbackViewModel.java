package com.tpln.module.errorsub.error

import androidx.lifecycle.MutableLiveData
import com.tpln.module.errorsub.bean.ErrorQuestionEntity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.BaseModel
import com.tpln.network.entity.Result
import java.util.HashMap

class ErrorQuestionFeedbackViewModel(repository: ErrorQuestionFeedbackRepository) : BaseViewModel {
   @JvmStatic
   public ErrorQuestionFeedbackViewModel.Companion Companion = new ErrorQuestionFeedbackViewModel.Companion(null);
   @JvmStatic
   public java.lang.String ERROR_QUESTION_FEEDBACK_QUESTION_LIST_KEY = "error_question_feedback_question_list_key";
   @JvmStatic
   public java.lang.String ERROR_QUESTION_FEEDBACK_SUBMIT_KEY = "error_question_feedback_submit_key";

   private final val repository: ErrorQuestionFeedbackRepository

   fun ErrorQuestionFeedbackViewModel() {
   }


   public fun getQuestionList(questionType: Int, error: (Result<*>) -> Unit) {
   }

   public fun questionList(): MutableLiveData<ErrorQuestionEntity> {
      return null;
   }

   public fun submitError(param: HashMap<String, String>) {
   }

   public fun submitState(): MutableLiveData<BaseModel<Any>> {
      return null;
   }

   companion object Companion private constructor() {
      public const val ERROR_QUESTION_FEEDBACK_QUESTION_LIST_KEY: String
      public const val ERROR_QUESTION_FEEDBACK_SUBMIT_KEY: String

   }
}
