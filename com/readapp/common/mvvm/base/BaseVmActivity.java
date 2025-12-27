package com.readapp.common.mvvm.base;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentTransaction;
import com.readapp.basecommon.commonutils.router.ARouterUtils;
import com.readapp.basecommon.listener.OnDialogClickListener;
import com.readapp.basecommon.ui.BaseCommonActivity;
import com.readapp.basecommon.widget.BaseDialog;
import com.readapp.basecommon.widget.DialogInterface;
import com.readapp.basecommon.widget.DialogInterface.onDialogAccpetClickListener;
import com.readapp.basecommon.widget.DialogInterface.onDialogCancelClickListener;
import com.readapp.basecommonnet.interfaces.OnDismissListener;
import com.readapp.basecommonnet.retrofit.HttpResponseManager;
import com.readapp.common.mvvm.fragment.EmptyFragment;
import com.readapp.common.mvvm.fragment.NetErrorFragment;
import com.readapp.common.mvvm.listener.OnGrantsListener;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.ToastUtils;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.databinding.ActivityBaseBinding;
import com.tpln.view.dialog.BaseLoadingDialog;

public abstract class BaseVmActivity extends BaseCommonActivity {
   public static final int PERMISSION_CODE_INIT = 4010;
   private static final String TAG = BaseVmActivity.class.getName();
   public ActivityBaseBinding baseBinding;
   protected BaseLoadingDialog baseLoadingDialog;
   private BaseDialog mBaseDialog;
   protected int mCurrentWhat;
   private EmptyFragment mEmptyFragment;
   private NetErrorFragment mNetErrorFragment;
   private final OnGrantsListener mOnGrantsListener;
   public OnClickListener parentOnClickListener = new OnClickListener(this) {
      final BaseVmActivity this$0;

      @SensorsDataInstrumented
      public void onClick(View var1) {
      }
   };
   private int what;

   public BaseVmActivity() {
      this.mOnGrantsListener = new OnGrantsListener(this) {
         final BaseVmActivity this$0;

         public void onFailListener(int var1) {
         }

         public void onSuccessListener(int var1) {
         }
      };
   }

   private boolean checkPermissionAllGranted(String[] var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (ContextCompat.checkSelfPermission(this, var1[var2]) != 0) {
            return false;
         }
      }

      return true;
   }

   protected void checkPermissions() {
      if (MdmUtils.Companion.isTCLOpenSilentAndPhone()) {
         this.checkPermissions(
            new String[]{
               "android.permission.READ_PHONE_STATE",
               "android.permission.WRITE_EXTERNAL_STORAGE",
               "android.permission.READ_EXTERNAL_STORAGE",
               "android.permission.RECORD_AUDIO",
               "android.permission.WRITE_CONTACTS",
               "android.permission.READ_CONTACTS",
               "android.permission.READ_CALL_LOG",
               "android.permission.WRITE_CALL_LOG"
            }
         );
      } else {
         this.checkPermissions(
            new String[]{
               "android.permission.READ_PHONE_STATE",
               "android.permission.WRITE_EXTERNAL_STORAGE",
               "android.permission.READ_EXTERNAL_STORAGE",
               "android.permission.RECORD_AUDIO"
            }
         );
      }
   }

   public void checkPermissions(int var1, String[] var2) {
      this.what = var1;
      if (VERSION.SDK_INT >= 23) {
         if (!this.checkPermissionAllGranted(var2)) {
            ActivityCompat.requestPermissions(this, var2, var1);
         } else {
            this.mOnGrantsListener.onSuccessListener(var1);
         }
      } else {
         this.mOnGrantsListener.onSuccessListener(var1);
      }
   }

   protected void checkPermissions(String[] var1) {
      this.checkPermissions(4010, var1);
   }

   public void disPross() {
      BaseLoadingDialog var1 = this.baseLoadingDialog;
      if (var1 != null) {
         var1.dismiss();
      }
   }

   public void hide() {
      try {
         if (this.isFinishing()) {
            return;
         }

         this.hideLoadFragment();
         if (this.mEmptyFragment != null) {
            FragmentTransaction var1 = this.getSupportFragmentManager().l();
            var1.g(null);
            var1.r(this.mEmptyFragment);
            var1.j();
         }

         if (this.mNetErrorFragment != null) {
            FragmentTransaction var3 = this.getSupportFragmentManager().l();
            var3.g(null);
            var3.r(this.mNetErrorFragment);
            var3.j();
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public void hideEmpty() {
      if (!this.isFinishing()) {
         try {
            if (this.mEmptyFragment != null) {
               FragmentTransaction var1 = this.getSupportFragmentManager().l();
               var1.r(this.mEmptyFragment);
               var1.j();
            }
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      }
   }

   public void hideLoadFragment() {
      try {
         if (this.isFinishing()) {
            return;
         }

         this.disPross();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public void hideNetError() {
      if (!this.isFinishing()) {
         try {
            if (this.mNetErrorFragment != null) {
               FragmentTransaction var1 = this.getSupportFragmentManager().l();
               var1.g(null);
               var1.r(this.mNetErrorFragment);
               var1.j();
            }
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void hidePop() {
      Exception var10000;
      label32: {
         BaseDialog var1;
         try {
            var1 = this.mBaseDialog;
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label32;
         }

         if (var1 != null) {
            try {
               if (var1.isShowing()) {
                  this.mBaseDialog.dismiss();
               }
            } catch (Exception var3) {
               var10000 = var3;
               boolean var6 = false;
               break label32;
            }
         }

         try {
            this.mBaseDialog = null;
            return;
         } catch (Exception var2) {
            var10000 = var2;
            boolean var7 = false;
         }
      }

      Exception var5 = var10000;
      var5.printStackTrace();
   }

   public abstract void init();

   public boolean isLoadShowing() {
      BaseLoadingDialog var2 = this.baseLoadingDialog;
      boolean var1;
      if (var2 != null && var2.isShowing()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isNetErrorVisible() {
      NetErrorFragment var1 = this.mNetErrorFragment;
      return var1 != null && var1.isVisible();
   }

   public boolean isPopShowing() {
      BaseDialog var2 = this.mBaseDialog;
      boolean var1;
      if (var2 != null && var2.isShowing()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void missPermission() {
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      ActivityBaseBinding var2 = (ActivityBaseBinding)DataBindingUtil.k(this, layout.activity_base);
      this.baseBinding = var2;
      var2.relParent.removeAllViews();
      this.mCurrentWhat = 4010;
      this.baseLoadingDialog = new BaseLoadingDialog(this);
   }

   protected void onDestroy() {
      try {
         this.hide();
         this.hidePop();
         HttpResponseManager.getInstance().remveRequest(this);
         super.onDestroy();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
      super.onRequestPermissionsResult(var1, var2, var3);
      if (var1 == this.what && VERSION.SDK_INT >= 23) {
         if (!this.checkPermissionAllGranted(var2)) {
            this.mOnGrantsListener.onFailListener(this.what);
         } else {
            this.mOnGrantsListener.onSuccessListener(this.what);
         }
      }
   }

   @SuppressLint({"MissingSuperCall"})
   protected void onSaveInstanceState(Bundle var1) {
   }

   public boolean setHasWL() {
      return false;
   }

   public void showDialog(String var1, String var2, String var3, OnDialogClickListener var4) {
      if (this.mBaseDialog != null) {
         this.mBaseDialog = null;
      }

      this.mBaseDialog = new BaseDialog().create(this).showTitle(false).setContent(var1);
      if (!TextUtils.isEmpty(var2)) {
         this.mBaseDialog.setAccept(var2, new onDialogAccpetClickListener(this, var4) {
            final BaseVmActivity this$0;
            final OnDialogClickListener val$mOnDialogClickListener;

            public void accept(Object var1, DialogInterface var2) {
            }
         });
      }

      if (!TextUtils.isEmpty(var3)) {
         this.mBaseDialog.setCancel(var3, new onDialogCancelClickListener(this, var4) {
            final BaseVmActivity this$0;
            final OnDialogClickListener val$mOnDialogClickListener;

            public void cancel(Object var1, DialogInterface var2) {
            }
         });
      }

      this.mBaseDialog.show();
   }

   public void showEmpty(int var1, int var2, String var3) {
      this.showEmpty(var1, var2, var3, 100, drawable.icon_empty_normal);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void showEmpty(int var1, int var2, String var3, int var4, int var5) {
      Exception var10000;
      label42: {
         try {
            if (this.isFinishing()) {
               return;
            }
         } catch (Exception var10) {
            var10000 = var10;
            boolean var10001 = false;
            break label42;
         }

         EmptyFragment var6;
         try {
            this.hideLoadFragment();
            var6 = this.mEmptyFragment;
         } catch (Exception var9) {
            var10000 = var9;
            boolean var15 = false;
            break label42;
         }

         if (var6 != null) {
            try {
               if (var6.isAdded()) {
                  FragmentTransaction var13 = this.getSupportFragmentManager().l();
                  var13.r(this.mEmptyFragment);
                  var13.j();
                  this.getSupportFragmentManager().d0();
               }
            } catch (Exception var8) {
               var10000 = var8;
               boolean var16 = false;
               break label42;
            }
         }

         try {
            var6 = new EmptyFragment();
            this.mEmptyFragment = var6;
            var6.setEmptyDesc(var2, var3, var4, var5);
            FragmentTransaction var12 = this.getSupportFragmentManager().l();
            var12.s(var1, this.mEmptyFragment);
            var12.j();
            return;
         } catch (Exception var7) {
            var10000 = var7;
            boolean var17 = false;
         }
      }

      Exception var11 = var10000;
      var11.printStackTrace();
   }

   public void showEmpty(int var1, String var2) {
      this.showEmpty(var1, -1, var2, 100, drawable.icon_empty_normal);
   }

   public void showLoadDialog(int var1, String var2) {
      this.showLoadFragment(var1, 110, 200, var2);
   }

   public void showLoadDialog(String var1) {
      this.showLoadDialog(-1, var1);
   }

   @Deprecated
   public void showLoadFragment(int var1, int var2, int var3, int var4, String var5) {
      if (!this.isFinishing()) {
         try {
            this.baseLoadingDialog.show(var5, false);
            if (this.baseLoadingDialog.isShowing()) {
               this.baseLoadingDialog.updateText(var5);
            }
         } catch (Exception var6) {
            this.disPross();
            var6.printStackTrace();
         }
      }
   }

   @Deprecated
   public void showLoadFragment(int var1, int var2, int var3, String var4) {
      this.showLoadFragment(id.rel_content, var1, var2, var3, var4);
   }

   public void showLoadFragment(int var1, String var2) {
      this.showLoadFragment(var1, 100, 200, var2);
   }

   public void showLoadUpload(String var1) {
      this.showLoadFragment(-1, 110, 210, var1);
   }

   public void showNetError(int var1, int var2) {
      this.showNetError(var1, var2, this.parentOnClickListener);
   }

   public void showNetError(int param1, int param2, OnClickListener param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: invokevirtual android/app/Activity.isFinishing ()Z
      // 06: istore 4
      // 08: iload 4
      // 0a: ifeq 10
      // 0d: aload 0
      // 0e: monitorexit
      // 0f: return
      // 10: aload 0
      // 11: invokevirtual com/readapp/common/mvvm/base/BaseVmActivity.hideLoadFragment ()V
      // 14: aload 0
      // 15: getfield com/readapp/common/mvvm/base/BaseVmActivity.mNetErrorFragment Lcom/readapp/common/mvvm/fragment/NetErrorFragment;
      // 18: astore 5
      // 1a: aload 5
      // 1c: ifnull 48
      // 1f: aload 5
      // 21: invokevirtual androidx/fragment/app/Fragment.isAdded ()Z
      // 24: ifeq 48
      // 27: aload 0
      // 28: invokevirtual androidx/fragment/app/FragmentActivity.getSupportFragmentManager ()Landroidx/fragment/app/FragmentManager;
      // 2b: invokevirtual androidx/fragment/app/FragmentManager.l ()Landroidx/fragment/app/FragmentTransaction;
      // 2e: astore 5
      // 30: aload 5
      // 32: aload 0
      // 33: getfield com/readapp/common/mvvm/base/BaseVmActivity.mNetErrorFragment Lcom/readapp/common/mvvm/fragment/NetErrorFragment;
      // 36: invokevirtual androidx/fragment/app/FragmentTransaction.r (Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction;
      // 39: pop
      // 3a: aload 5
      // 3c: invokevirtual androidx/fragment/app/FragmentTransaction.j ()I
      // 3f: pop
      // 40: aload 0
      // 41: invokevirtual androidx/fragment/app/FragmentActivity.getSupportFragmentManager ()Landroidx/fragment/app/FragmentManager;
      // 44: invokevirtual androidx/fragment/app/FragmentManager.d0 ()Z
      // 47: pop
      // 48: new com/readapp/common/mvvm/fragment/NetErrorFragment
      // 4b: astore 5
      // 4d: aload 5
      // 4f: invokespecial com/readapp/common/mvvm/fragment/NetErrorFragment.<init> ()V
      // 52: aload 0
      // 53: aload 5
      // 55: putfield com/readapp/common/mvvm/base/BaseVmActivity.mNetErrorFragment Lcom/readapp/common/mvvm/fragment/NetErrorFragment;
      // 58: aload 5
      // 5a: iload 2
      // 5b: aload 3
      // 5c: invokevirtual com/readapp/common/mvvm/fragment/NetErrorFragment.setOnClickListener (ILandroid/view/View$OnClickListener;)V
      // 5f: aload 0
      // 60: invokevirtual androidx/fragment/app/FragmentActivity.getSupportFragmentManager ()Landroidx/fragment/app/FragmentManager;
      // 63: invokevirtual androidx/fragment/app/FragmentManager.l ()Landroidx/fragment/app/FragmentTransaction;
      // 66: astore 3
      // 67: aload 3
      // 68: iload 1
      // 69: aload 0
      // 6a: getfield com/readapp/common/mvvm/base/BaseVmActivity.mNetErrorFragment Lcom/readapp/common/mvvm/fragment/NetErrorFragment;
      // 6d: invokevirtual androidx/fragment/app/FragmentTransaction.a (ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction;
      // 70: pop
      // 71: aload 3
      // 72: invokevirtual androidx/fragment/app/FragmentTransaction.j ()I
      // 75: pop
      // 76: goto 7e
      // 79: astore 3
      // 7a: aload 3
      // 7b: invokevirtual java/lang/Exception.printStackTrace ()V
      // 7e: aload 0
      // 7f: monitorexit
      // 80: return
      // 81: astore 3
      // 82: aload 0
      // 83: monitorexit
      // 84: aload 3
      // 85: athrow
   }

   public void showPopOk(String var1, OnDismissListener var2) {
      if (!this.isFinishing()) {
         this.runOnUiThread(new Runnable(this, var1, var2) {
            final BaseVmActivity this$0;
            final String val$desc;
            final OnDismissListener val$onDismissListener;

            @Override
            public void run() {
            }
         });
      }
   }

   public void showToast(String var1) {
      ToastUtils.show(this, var1);
   }

   public <T> void startActivity(Class<T> var1) {
      this.startActivity(var1, null);
   }

   public <T> void startActivity(Class<T> var1, Bundle var2) {
      Intent var3 = new Intent(this, var1);
      if (var2 != null) {
         var3.putExtras(var2);
      }

      this.startActivity(var3);
   }

   public void startActivity(String var1, Bundle var2) {
      ARouterUtils.toActivity(this, var1, var2);
   }
}
