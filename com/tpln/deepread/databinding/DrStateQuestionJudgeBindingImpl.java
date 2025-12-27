package com.tpln.deepread.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.deepread.BR;
import com.tpln.deepread.R;

public class DrStateQuestionJudgeBindingImpl extends DrStateQuestionJudgeBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;
   private DrStateQuestionJudgeBindingImpl.OnClickListenerImpl mListenerOnClickAndroidViewViewOnClickListener;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.tv_qustion_title, 3);
      var0.put(R.id.ll_content, 4);
      var0.put(R.id.iv_question_desc, 5);
   }

   public DrStateQuestionJudgeBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 6, sIncludes, sViewsWithIds));
   }

   private DrStateQuestionJudgeBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ImageView)var3[5], (LinearLayout)var3[4], (RelativeLayout)var3[0], (TextView)var3[2], (TextView)var3[3], (TextView)var3[1]);
      super.relJudge.setTag(null);
      super.tvFalse.setTag(null);
      super.tvTrue.setTag(null);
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
      // 03: getfield com/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl.mDirtyFlags J
      // 06: lstore 2
      // 07: aload 0
      // 08: lconst_0
      // 09: putfield com/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl.mDirtyFlags J
      // 0c: aload 0
      // 0d: monitorexit
      // 0e: aconst_null
      // 0f: astore 5
      // 11: aload 0
      // 12: getfield com/tpln/deepread/databinding/DrStateQuestionJudgeBinding.mListener Landroid/view/View$OnClickListener;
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
      // 31: getfield com/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl.mListenerOnClickAndroidViewViewOnClickListener Lcom/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl$OnClickListenerImpl;
      // 34: astore 5
      // 36: aload 5
      // 38: astore 4
      // 3a: aload 5
      // 3c: ifnonnull 4e
      // 3f: new com/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl$OnClickListenerImpl
      // 42: dup
      // 43: invokespecial com/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl$OnClickListenerImpl.<init> ()V
      // 46: astore 4
      // 48: aload 0
      // 49: aload 4
      // 4b: putfield com/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl.mListenerOnClickAndroidViewViewOnClickListener Lcom/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl$OnClickListenerImpl;
      // 4e: aload 4
      // 50: aload 6
      // 52: invokevirtual com/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl$OnClickListenerImpl.setValue (Landroid/view/View$OnClickListener;)Lcom/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl$OnClickListenerImpl;
      // 55: astore 4
      // 57: iload 1
      // 58: ifeq 6d
      // 5b: aload 0
      // 5c: getfield com/tpln/deepread/databinding/DrStateQuestionJudgeBinding.tvFalse Landroid/widget/TextView;
      // 5f: aload 4
      // 61: invokevirtual android/widget/TextView.setOnClickListener (Landroid/view/View$OnClickListener;)V
      // 64: aload 0
      // 65: getfield com/tpln/deepread/databinding/DrStateQuestionJudgeBinding.tvTrue Landroid/widget/TextView;
      // 68: aload 4
      // 6a: invokevirtual android/widget/TextView.setOnClickListener (Landroid/view/View$OnClickListener;)V
      // 6d: return
      // 6e: astore 4
      // 70: aload 0
      // 71: monitorexit
      // 72: aload 4
      // 74: athrow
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
      // 06: putfield com/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl.mDirtyFlags J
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
      // 02: putfield com/tpln/deepread/databinding/DrStateQuestionJudgeBinding.mListener Landroid/view/View$OnClickListener;
      // 05: aload 0
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 0
      // 09: getfield com/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl.mDirtyFlags J
      // 0c: lconst_1
      // 0d: lor
      // 0e: putfield com/tpln/deepread/databinding/DrStateQuestionJudgeBindingImpl.mDirtyFlags J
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

      public DrStateQuestionJudgeBindingImpl.OnClickListenerImpl setValue(OnClickListener var1) {
         return null;
      }
   }
}
