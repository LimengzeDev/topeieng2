package com.tpln.module.passbook.isprint

import androidx.lifecycle.LiveData
import com.tope365.readapp.maincomponent.model.bean.ISprintDetailBean
import com.tope365.readapp.maincomponent.model.bean.MedRecords
import com.tpln.mvvm.viewmodel.BaseViewModel

class ISprintDetailViewModel(repository: ISprintRepository) : BaseViewModel {
   @JvmStatic
   public ISprintDetailViewModel.Companion Companion = new ISprintDetailViewModel.Companion(null);
   @JvmStatic
   public java.lang.String studentSprintDetail = "studentSprintDetail";

   private final val repository: ISprintRepository

   fun ISprintDetailViewModel() {
   }


   public fun getDetailDeposit(playDay: String, back: (List<MedRecords>?) -> Unit) {
   }

   public fun getStudentDetail(readDay: String, studySection: Int) {
   }

   public fun getStudentSprintDetail(readDay: String, studySection: Int) {
   }

   public fun getStudentSprintDetailData(): LiveData<ISprintDetailBean> {
      return null;
   }

   companion object Companion private constructor() {
      public const val studentSprintDetail: String

   }
}
