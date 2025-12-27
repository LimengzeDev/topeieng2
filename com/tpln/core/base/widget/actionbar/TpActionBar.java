package com.tpln.core.base.widget.actionbar

import android.graphics.drawable.Drawable
import android.view.View
import android.view.ViewGroup
import android.view.View.OnClickListener
import android.widget.ImageView
import android.widget.TextView

class TpActionBar(headerContent: ViewGroup, title: String?, leftText: String?, leftIcon: Drawable?, rightText: String?, rightIcon: Drawable?) {
   private final var header: View
   private final var leftImageView: ImageView
   private final var leftTextView: TextView
   private final var rightImageView: ImageView
   private final var rightTextView: TextView
   private final var titleTextView: TextView


   public fun get(): View {
      return null;
   }

   public fun getLeftBackView(): TextView {
      return null;
   }

   public fun getRightView(): TextView {
      return null;
   }

   public fun getTitleView(): TextView {
      return null;
   }

   public fun gone() {
   }

   public fun onLeftBackClick(onClickListener: OnClickListener?): TpActionBar {
      return null;
   }

   public fun onLeftIconClick(onClickListener: OnClickListener?): TpActionBar {
      return null;
   }

   public fun onRightClick(onClickListener: OnClickListener?): TpActionBar {
      return null;
   }

   public fun onRightIconClick(onClickListener: OnClickListener?): TpActionBar {
      return null;
   }

   class Builder(headerContent: ViewGroup) {
      private final val headerContent: ViewGroup
      private final var leftClick: OnClickListener?
      private final var leftIcon: Drawable?
      private final var leftIcon2: Drawable?
      private final var leftIcon2Click: OnClickListener?
      private final var leftIconClick: OnClickListener?
      private final var leftText: String?
      private final var rightClick: OnClickListener?
      private final var rightIcon: Drawable?
      private final var rightIconClick: OnClickListener?
      private final var rightText: String?
      private final var title: String?
      private final var titleCustomerView: View?


      public fun build(): TpActionBar {
         return null;
      }

      public fun leftIcon(resId: Int, click: OnClickListener): com.tpln.core.base.widget.actionbar.TpActionBar.Builder {
         return null;
      }

      public fun leftIcon2(resId: Int, click: OnClickListener): com.tpln.core.base.widget.actionbar.TpActionBar.Builder {
         return null;
      }

      public fun leftText(text: String, click: OnClickListener): com.tpln.core.base.widget.actionbar.TpActionBar.Builder {
         return null;
      }

      public fun rightIcon(resId: Int, click: OnClickListener): com.tpln.core.base.widget.actionbar.TpActionBar.Builder {
         return null;
      }

      public fun rightText(text: String, click: OnClickListener): com.tpln.core.base.widget.actionbar.TpActionBar.Builder {
         return null;
      }

      public fun title(title: Int): com.tpln.core.base.widget.actionbar.TpActionBar.Builder {
         return null;
      }

      public fun titleCustomer(titleView: View): com.tpln.core.base.widget.actionbar.TpActionBar.Builder {
         return null;
      }
   }
}
