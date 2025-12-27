package com.tpln.dub.utils

import androidx.fragment.app.FragmentActivity
import java.lang.ref.WeakReference
import java.util.LinkedList

object SpokenIpeiyinActivityManager private constructor() {
   @JvmStatic
   public SpokenIpeiyinActivityManager INSTANCE = new SpokenIpeiyinActivityManager();

   private final val mIpeiyinList: MutableList<WeakReference<FragmentActivity>?> = new LinkedList()


   public fun addSpokenIpeiyinActivitys(activity: WeakReference<FragmentActivity>?) {
   }

   public fun finishOldSpokenIpeiyinActivitys() {
   }

   public fun finishOtherEbookMainActivity() {
   }

   public fun finishSpokenIpeiyinActivity() {
   }

   public fun removeOldSpokenIpeiyinActivity(activity: WeakReference<FragmentActivity>?) {
   }
}
