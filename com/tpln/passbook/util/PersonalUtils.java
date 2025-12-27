package com.tpln.passbook.util

import androidx.fragment.app.Fragment
import com.alibaba.android.arouter.launcher.ARouter
import com.tpln.passbook.R
import com.tpln.passbook.net.bean.PassbookItemBean
import com.tpln.passbook.net.bean.PersonalTitleBean
import com.tpln.tpetp.provider.EtpProvider
import java.util.ArrayList

object PersonalUtils private constructor() {
   @JvmStatic
   public PersonalUtils INSTANCE = new PersonalUtils();
   @JvmStatic
   private java.lang.String[] mPassbookIds = new java.lang.String[]{
      "0", "1", "11", "22", "23", "24", "2", "3", "26", "4", "18", "5", "6", "19", "7", "8", "13", "14", "15", "16", "20", "21", "25", "9", "10", "12"
   };

   private const val MIN_CLICK_DELAY_TIME: Int = 1000
   private final var lastClickTime: Long
   private final val mPassbookIds: Array<String>
   private final val mPassbookNames: IntArray =
      new int[]{
         R.string.passbook_personal_title_total_passbook,
         R.string.passbook_personal_title_etp_passbook,
         R.string.passbook_personal_title_etp2_passbook,
         R.string.passbook_personal_title_etp3_passbook,
         R.string.passbook_personal_title_etp4_passbook,
         R.string.passbook_personal_title_etp5_passbook,
         R.string.passbook_personal_title_qim_passbook,
         R.string.passbook_personal_title_book_passbook,
         R.string.passbook_personal_title_quickest,
         R.string.passbook_personal_title_video_passbook,
         R.string.passbook_personal_title_realexam_passbook,
         R.string.passbook_personal_title_exercise_passbook,
         R.string.passbook_person_info_high_grammar,
         R.string.passbook_person_info_sharpen_ear,
         R.string.passbook_personal_title_isprint_passbookSchool,
         R.string.passbook_personal_title_isprint_passbook,
         R.string.passbook_personal_title_isprint_passbook4level,
         R.string.passbook_personal_title_isprint_passbook6level,
         R.string.passbook_personal_title_isprint_passbook_Postgraduate,
         R.string.passbook_personal_title_isprint_passbook_mba,
         R.string.passbook_personal_title_isprint_passbook_tf,
         R.string.passbook_personal_title_isprint_passbook_ys,
         R.string.passbook_person_info_listen,
         R.string.passbook_person_info_listen,
         R.string.passbook_person_info_word,
         R.string.passbook_person_info_flash_card
      }
      private final val provider: EtpProvider = ARouter.getInstance().navigation(EtpProvider.class) as EtpProvider


   private fun addRemoteOrLocalFragmentTag(list: MutableList<Int>, passBookList: List<PassbookItemBean>) {
   }

   private fun addRemoteOrLocalTitle(list: MutableList<PersonalTitleBean>, passBookList: List<PassbookItemBean>) {
   }

   private fun getLocalList(): List<PassbookItemBean> {
      return null;
   }

   private fun getPassbookList(): List<PassbookItemBean> {
      return null;
   }

   public fun addFragment(list: MutableList<Fragment>, fragmentIndex: Int) {
   }

   public fun addInfoListData(list: MutableList<PersonalTitleBean>) {
   }

   public fun getEnStudentName(): String {
      return null;
   }

   public fun getFragmentByTag(tag: Int): Fragment {
      return null;
   }

   public fun getFragmentTagList(): MutableList<Int> {
      return null;
   }

   public fun getTitleList(): ArrayList<PersonalTitleBean> {
      return null;
   }

   public fun getUserId(): String {
      return null;
   }

   public fun isFastClick(): Boolean {
      return false;
   }
}
