package com.tpln.core.utils

import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.Spinner
import android.widget.TextView
import android.widget.AdapterView.OnItemSelectedListener
import androidx.databinding.BindingAdapter
import androidx.databinding.BindingConversion
import androidx.databinding.InverseBindingListener

object BindingUtil private constructor() {
   @JvmStatic
   public BindingUtil INSTANCE = new BindingUtil();


   @BindingConversion
   @JvmStatic
   public fun convertNullToString(content: String?): String {
      return null;
   }

   @BindingAdapter(requireAll = false, value = ["listAdapter", "list"])
   @JvmStatic
   public fun <T : BaseAdapter?> initRecycler(view: ListView?, adapter: T?, list: MutableList<*>?) {
   }

   @BindingAdapter(["loadImage"])
   @JvmStatic
   public fun loadImage(imageView: ImageView, url: String?) {
   }

   @BindingAdapter(requireAll = false, value = ["spinnerBeanAttrChanged", "spinnerItemSelectListener"])
   @JvmStatic
   public open fun setSpinnerBeanChangedListener(spinner: Spinner?, listener0: InverseBindingListener?, listener1: OnItemSelectedListener?) {
   }

   @BindingAdapter(requireAll = false, value = ["textColorString"])
   @JvmStatic
   public fun setTextColor(view: TextView, textcolor: String?) {
   }
}
