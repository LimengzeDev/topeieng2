package com.tope365.readapp.applicationmarket.view.activity;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.readapp.common.mvvm.base.BaseFragment;
import com.tope365.readapp.applicationmarket.view.fragment.MarketListFragment;

@Route(
   name = "应用市场主界面",
   path = "/market/home"
)
public class MarketMainActivity extends BaseBlueTitleActivity {
   private MarketListFragment homeFragment;
   private BaseFragment mCurrentFragment;

   public void init() {
   }

   public void initView() {
   }

   protected void onCreate(@Nullable Bundle var1) {
   }

   protected void onResume() {
   }

   public <T extends BaseFragment> void showAndHideFrag(int var1, BaseFragment var2) {
   }
}
