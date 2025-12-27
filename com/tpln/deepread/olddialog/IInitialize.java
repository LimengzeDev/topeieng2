package com.tpln.deepread.olddialog

interface IInitialize {
   public val contentHeaderViewId: Int
      public abstract get() {
      }

   public val contentViewId: Int
      public abstract get() {
      }


   public abstract fun findViews() {
   }

   public abstract fun initData() {
   }

   public abstract fun initTitleBar() {
   }

   public abstract fun setViewsValue() {
   }
}
