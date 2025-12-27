package com.tope365.readapp.maincomponent.cinema

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.exts.ViewKt
import com.tpln.core.utils.ResourceUtils
import com.tpln.mvvm.activity.StateLessActivity
import com.tpln.refactor.R.color
import com.tpln.refactor.R.drawable
import com.tpln.refactor.R.id
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityFilmCoinRegularBinding
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics

@Route(name = "金币使用规则", path = "/maincomponent/filmdes")
class FilmCoinRegularActivity : StateLessActivity<ActivityFilmCoinRegularBinding> {
   public open fun getLayoutId(): Int {
      return layout.activity_film_coin_regular;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      var var2: TextView = (this.getBinding() as ActivityFilmCoinRegularBinding).layoutFilmCoinTitle.findViewById(id.tv_title) as TextView;
      var var1: ImageView = (this.getBinding() as ActivityFilmCoinRegularBinding).layoutFilmCoinTitle.findViewById(id.iv_back) as ImageView;
      var2.setText(ResourceUtils.getString(string.film_coin_regular_title));
      var var4: View = (this.getBinding() as ActivityFilmCoinRegularBinding).layoutFilmCoinTitle;
      var var3: Int = ResourceUtils.getColor(color.white);
      Intrinsics.d(var3);
      var4.setBackgroundColor(var3);
      var1.setBackgroundResource(drawable.icon_title_back_blue);
      ViewKt.clickDelay$default(var1, new Function1<ImageView, Unit>(this) {
         final FilmCoinRegularActivity a;

         public final void invoke(ImageView var1) {
         }
      }, 0, 0, false, 14, null);
   }
}
