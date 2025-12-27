package com.tpln.mailbox.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Handler
import android.view.View
import android.view.View.OnClickListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.mailbox.databinding.LetterActivityWriteBinding
import com.tpln.mailbox.fragment.LetterRecordingFragment
import com.tpln.mailbox.fragment.SendContactsFragment
import com.tpln.mailbox.model.ContactBean
import com.tpln.mailbox.model.OssAuthModel
import com.tpln.mailbox.provider.PluginSkipProvider
import com.tpln.mailbox.utils.SaveDraftDebounce
import com.tpln.mailbox.utils.SoftKeyboardObserver
import com.tpln.mailbox.view.RichTextEditor.OnRichTextEditor
import com.tpln.mailbox.viewmodel.MailBoxViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.Success
import com.tpln.view.widget.note.SynObserver.OnSynController
import java.util.ArrayList

@Route(name = "写信,写日有所思，编辑日有所思", path = "/letterbox/mail_write")
open class LetterWriteActivity : BaseLetterBoxActivity<LetterActivityWriteBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val SAVE_DRAFT_DELAY_MS: Long
   private final var cacheMap: MutableMap<Int, ContactBean?>
   private final var dataStr: String?
   private final val gType: Int
      private final get() {
         return 0;
      }

   private final val isEdit: Boolean
      private final get() {
         return false;
      }

   private final var isLetterList: Boolean
   private final var isPreviewImage: Boolean
   private final var isSelectContacts: Boolean
   private final var keyboardHeightProvider: SoftKeyboardObserver?
   private final var listContacts: ArrayList<ContactBean>
   private final val mGetParentListModel: ContactBean?
      private final get() {
         return null;
      }

   private final var mLetterRecordingFragment: LetterRecordingFragment?
   private final val mOnClickListener: OnClickListener
   private final val mOnSoftKeyboardChangeListener: <unrepresentable>
   private final val mOnSynController: OnSynController
   private final val mOnTextWatcher: OnRichTextEditor
   public final val mSynHandler: Handler
   private final val pageType: Int
      private final get() {
         return 0;
      }

   protected final val pluginProvider: PluginSkipProvider?
      protected final get() {
         return null;
      }

   private final val saveDraftDebounce: SaveDraftDebounce
   private final var selectMap: MutableMap<Int, ContactBean?>
   private final var sendContactsFragment: SendContactsFragment?
   private final var softHeight: Int
   private final var strAddresseeID: StringBuilder
   private final var strAddresseeType: StringBuilder
   private final val viewModel: MailBoxViewModel
      private final get() {
         return null;
      }



   private fun closeGame() {
   }

   @JvmStatic
   fun `closeGame$lambda-10`(var0: LetterWriteActivity) {
   }

   private fun deviationBottom(isShow: Boolean) {
   }

   @JvmStatic
   fun `init$lambda-0`(var0: LetterWriteActivity) {
   }

   @JvmStatic
   fun `init$lambda-1`(var0: LetterWriteActivity) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: LetterWriteActivity, var1: Success) {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: LetterWriteActivity, var1: Success) {
   }

   @JvmStatic
   fun `initObserve$lambda-5`(var0: LetterWriteActivity, var1: Pair) {
   }

   @JvmStatic
   fun `initObserve$lambda-6`(var0: LetterWriteActivity, var1: Success) {
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: LetterWriteActivity, var1: Error) {
   }

   @SuppressLint(["SetTextI18n"])
   private fun loadContacts(size: Int) {
   }

   private fun requestGold(kind: Int) {
   }

   private fun requestInsert() {
   }

   private fun requestUpload(ossAuthModel: OssAuthModel) {
   }

   @JvmStatic
   fun `saveDraftDebounce$lambda-11`(var0: LetterWriteActivity) {
   }

   private fun saveDraftIfNecessary() {
   }

   private fun showGoldDialog(msg: String, goldNum: Int) {
   }

   private fun showSendContacts() {
   }

   open fun `_$_clearFindViewByIdCache`() {
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public fun init() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   protected open fun onPostResume() {
   }

   public fun showRecodingFragment() {
   }
}
