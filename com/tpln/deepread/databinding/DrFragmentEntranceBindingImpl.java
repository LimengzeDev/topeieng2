package com.tpln.deepread.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.deepread.BR;
import com.tpln.deepread.R;

public class DrFragmentEntranceBindingImpl extends DrFragmentEntranceBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;
   private DrFragmentEntranceBindingImpl.OnClickListenerImpl mListenerOnClickAndroidViewViewOnClickListener;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.topPopBg, 6);
      var0.put(R.id.contentPopBg, 7);
      var0.put(R.id.tv_dr_choose_title, 8);
      var0.put(R.id.sv_dp_content_parent, 9);
      var0.put(R.id.tv_dp_content, 10);
      var0.put(R.id.rel_entrance_attention_content, 11);
      var0.put(R.id.ll_content, 12);
      var0.put(R.id.tv_desc1, 13);
      var0.put(R.id.tv_desc2, 14);
      var0.put(R.id.tv_desc3, 15);
      var0.put(R.id.tv_desc4, 16);
      var0.put(R.id.ll_bottom, 17);
      var0.put(R.id.rel_load_simple, 18);
      var0.put(R.id.iv_load, 19);
   }

   public DrFragmentEntranceBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 20, sIncludes, sViewsWithIds));
   }

   private DrFragmentEntranceBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(
         var1,
         var2,
         0,
         (RelativeLayout)var3[0],
         (LinearLayout)var3[7],
         (ImageView)var3[2],
         (ImageView)var3[1],
         (ImageView)var3[19],
         (TextView)var3[5],
         (LinearLayout)var3[17],
         (LinearLayout)var3[12],
         (RelativeLayout)var3[11],
         (RelativeLayout)var3[18],
         (ScrollView)var3[9],
         (ImageView)var3[6],
         (TextView)var3[13],
         (TextView)var3[14],
         (TextView)var3[15],
         (TextView)var3[16],
         (TextView)var3[10],
         (TextView)var3[8],
         (TextView)var3[4],
         (TextView)var3[3]
      );
      super.containerLayout.setTag(null);
      super.ivAttentionVoice.setTag(null);
      super.ivEntranceVoice.setTag(null);
      super.jump.setTag(null);
      super.tvLetGo.setTag(null);
      super.tvStartDp.setTag(null);
      this.setRootTag(var2);
      this.invalidateAll();
   }

   protected void executeBindings() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/tpln/deepread/databinding/DrFragmentEntranceBindingImpl.mDirtyFlags J
      // 06: lstore 2
      // 07: aload 0
      // 08: lconst_0
      // 09: putfield com/tpln/deepread/databinding/DrFragmentEntranceBindingImpl.mDirtyFlags J
      // 0c: aload 0
      // 0d: monitorexit
      // 0e: aconst_null
      // 0f: astore 5
      // 11: aload 0
      // 12: getfield com/tpln/deepread/databinding/DrFragmentEntranceBinding.mListener Landroid/view/View$OnClickListener;
      // 15: astore 6
      // 17: lload 2
      // 18: ldc2_w 3
      // 1b: land
      // 1c: lconst_0
      // 1d: lcmp
      // 1e: istore 1
      // 1f: aload 5
      // 21: astore 4
      // 23: iload 1
      // 24: ifeq 57
      // 27: aload 5
      // 29: astore 4
      // 2b: aload 6
      // 2d: ifnull 57
      // 30: aload 0
      // 31: getfield com/tpln/deepread/databinding/DrFragmentEntranceBindingImpl.mListenerOnClickAndroidViewViewOnClickListener Lcom/tpln/deepread/databinding/DrFragmentEntranceBindingImpl$OnClickListenerImpl;
      // 34: astore 5
      // 36: aload 5
      // 38: astore 4
      // 3a: aload 5
      // 3c: ifnonnull 4e
      // 3f: new com/tpln/deepread/databinding/DrFragmentEntranceBindingImpl$OnClickListenerImpl
      // 42: dup
      // 43: invokespecial com/tpln/deepread/databinding/DrFragmentEntranceBindingImpl$OnClickListenerImpl.<init> ()V
      // 46: astore 4
      // 48: aload 0
      // 49: aload 4
      // 4b: putfield com/tpln/deepread/databinding/DrFragmentEntranceBindingImpl.mListenerOnClickAndroidViewViewOnClickListener Lcom/tpln/deepread/databinding/DrFragmentEntranceBindingImpl$OnClickListenerImpl;
      // 4e: aload 4
      // 50: aload 6
      // 52: invokevirtual com/tpln/deepread/databinding/DrFragmentEntranceBindingImpl$OnClickListenerImpl.setValue (Landroid/view/View$OnClickListener;)Lcom/tpln/deepread/databinding/DrFragmentEntranceBindingImpl$OnClickListenerImpl;
      // 55: astore 4
      // 57: iload 1
      // 58: ifeq 88
      // 5b: aload 0
      // 5c: getfield com/tpln/deepread/databinding/DrFragmentEntranceBinding.ivAttentionVoice Landroid/widget/ImageView;
      // 5f: aload 4
      // 61: invokevirtual android/widget/ImageView.setOnClickListener (Landroid/view/View$OnClickListener;)V
      // 64: aload 0
      // 65: getfield com/tpln/deepread/databinding/DrFragmentEntranceBinding.ivEntranceVoice Landroid/widget/ImageView;
      // 68: aload 4
      // 6a: invokevirtual android/widget/ImageView.setOnClickListener (Landroid/view/View$OnClickListener;)V
      // 6d: aload 0
      // 6e: getfield com/tpln/deepread/databinding/DrFragmentEntranceBinding.jump Landroid/widget/TextView;
      // 71: aload 4
      // 73: invokevirtual android/widget/TextView.setOnClickListener (Landroid/view/View$OnClickListener;)V
      // 76: aload 0
      // 77: getfield com/tpln/deepread/databinding/DrFragmentEntranceBinding.tvLetGo Landroid/widget/TextView;
      // 7a: aload 4
      // 7c: invokevirtual android/widget/TextView.setOnClickListener (Landroid/view/View$OnClickListener;)V
      // 7f: aload 0
      // 80: getfield com/tpln/deepread/databinding/DrFragmentEntranceBinding.tvStartDp Landroid/widget/TextView;
      // 83: aload 4
      // 85: invokevirtual android/widget/TextView.setOnClickListener (Landroid/view/View$OnClickListener;)V
      // 88: return
      // 89: astore 4
      // 8b: aload 0
      // 8c: monitorexit
      // 8d: aload 4
      // 8f: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean hasPendingBindings() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            if (this.mDirtyFlags != 0L) {
               // $VF: monitorexit
               return true;
            }

            // $VF: monitorexit
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label97;
         }

         label90:
         try {
            return false;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var14 = false;
            break label90;
         }
      }

      while (true) {
         Throwable var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var15 = false;
            continue;
         }
      }
   }

   public void invalidateAll() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: ldc2_w 2
      // 06: putfield com/tpln/deepread/databinding/DrFragmentEntranceBindingImpl.mDirtyFlags J
      // 09: aload 0
      // 0a: monitorexit
      // 0b: aload 0
      // 0c: invokevirtual androidx/databinding/ViewDataBinding.requestRebind ()V
      // 0f: return
      // 10: astore 1
      // 11: aload 0
      // 12: monitorexit
      // 13: aload 1
      // 14: athrow
   }

   protected boolean onFieldChange(int var1, Object var2, int var3) {
      return false;
   }

   @Override
   public void setListener(@Nullable OnClickListener param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 1
      // 02: putfield com/tpln/deepread/databinding/DrFragmentEntranceBinding.mListener Landroid/view/View$OnClickListener;
      // 05: aload 0
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 0
      // 09: getfield com/tpln/deepread/databinding/DrFragmentEntranceBindingImpl.mDirtyFlags J
      // 0c: lconst_1
      // 0d: lor
      // 0e: putfield com/tpln/deepread/databinding/DrFragmentEntranceBindingImpl.mDirtyFlags J
      // 11: aload 0
      // 12: monitorexit
      // 13: aload 0
      // 14: getstatic com/tpln/deepread/BR.listener I
      // 17: invokevirtual androidx/databinding/BaseObservable.notifyPropertyChanged (I)V
      // 1a: aload 0
      // 1b: invokespecial androidx/databinding/ViewDataBinding.requestRebind ()V
      // 1e: return
      // 1f: astore 1
      // 20: aload 0
      // 21: monitorexit
      // 22: aload 1
      // 23: athrow
   }

   public boolean setVariable(int var1, @Nullable Object var2) {
      boolean var3;
      if (BR.listener == var1) {
         this.setListener((OnClickListener)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static class OnClickListenerImpl implements OnClickListener {
      private OnClickListener value;

      @SensorsDataInstrumented
      public void onClick(View var1) {
      }

      public DrFragmentEntranceBindingImpl.OnClickListenerImpl setValue(OnClickListener var1) {
         return null;
      }
   }
}
