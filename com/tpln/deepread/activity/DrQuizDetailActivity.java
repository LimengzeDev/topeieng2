package com.tpln.deepread.activity

import android.content.res.Resources
import android.text.SpannableString
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.deepread.bean.ChoiceItem
import com.tpln.deepread.bean.cache.DrQuizData
import com.tpln.deepread.databinding.DrActivityQuizDetailBinding
import com.tpln.deepread.fragment.DrQuizResultFragment
import com.tpln.mvvm.activity.StateLessActivity
import kotlin.jvm.internal.Intrinsics

@Route(name = "精读quiz详情界面", path = "/deepread/quiz_detail")
class DrQuizDetailActivity : StateLessActivity<DrActivityQuizDetailBinding> {
   @JvmStatic
   public DrQuizDetailActivity.Companion Companion = new DrQuizDetailActivity.Companion(null);
   @JvmStatic
   private java.lang.String TAG;

   private final var bookID: String?
   private final var bookName: String?
   private final var keyMemory: String?
   private final var mEntrance: Boolean
   private final val mOnItemChangeListener: com.tpln.deepread.activity.DrQuizDetailActivity.OnItemChangeListener
   private final var mPassGuide: Boolean
   private final var mRightRate: Int
   private final var mVideoDuration: Int
   private final var quizQuestions: MutableList<ChoiceItem>?
   private final var resultFragment: DrQuizResultFragment?
   private final var studentID: String?

   @JvmStatic
   fun {
      var var0: java.lang.String = DrQuizDetailActivity.class.getSimpleName();
      Intrinsics.f(var0, "DrQuizDetailActivity::class.java.simpleName");
      TAG = var0;
   }


   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun getResources(): Resources {
      return null;
   }

   public fun init() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun onBackPressed() {
   }

   protected open fun onDestroy() {
   }

   companion object Companion private constructor() {
      private final val TAG: String


      public fun covertToSingLine(text: String?, selectCount: Int): SpannableString {
         return null;
      }

      public fun getRealString(count: Int): String {
         return null;
      }
   }

   interface OnItemChangeListener {
      public abstract fun onChange(status: String?, selecCount: Int) {
      }

      public abstract fun onSubmit(drQuizData: DrQuizData) {
      }
   }
}
