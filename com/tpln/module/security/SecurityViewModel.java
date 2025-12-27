package com.tpln.module.security

import com.tpln.mvvm.viewmodel.BaseViewModel

class SecurityViewModel(securityRepository: SecurityRepository) : BaseViewModel {
   private final val securityRepository: SecurityRepository

   fun SecurityViewModel() {
   }


   public fun getRegionCountry(pageNo: Int, callback: (SecurityPhoneData?) -> Unit) {
   }
}
