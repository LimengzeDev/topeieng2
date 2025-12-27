package com.tpln.deepread.olddialog

import android.content.Context

abstract class BaseDialogMoreBt : MatchScreenDialog {
   protected final var mOnMoreDialogClickListener: com.tpln.deepread.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener?
      internal set

   open fun BaseDialogMoreBt(var1: Context?) {
   }

   public fun setOnDialogClickListener(listener: com.tpln.deepread.olddialog.BaseDialogMoreBt.OnMoreDialogClickListener?) {
   }

   interface OnMoreDialogClickListener {
      public abstract fun onDialogClick(event: com.tpln.deepread.olddialog.BaseDialogMoreBt.TMoreDialogClickEvent?, `object`: Any?) {
      }
   }

   enum class TMoreDialogClickEvent {
      @JvmStatic
      btneight,
      @JvmStatic
      btnfive,
      @JvmStatic
      btnfour,
      @JvmStatic
      btnone,
      @JvmStatic
      btnseven,
      @JvmStatic
      btnsix,
      @JvmStatic
      btnthree,
      @JvmStatic
      btntwo;
      @JvmStatic
      private BaseDialogMoreBt.TMoreDialogClickEvent[] $VALUES = $values();

   }
}
