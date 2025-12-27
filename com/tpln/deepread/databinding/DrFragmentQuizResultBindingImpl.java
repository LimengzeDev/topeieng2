package com.tpln.deepread.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.deepread.BR;
import com.tpln.deepread.R;
import com.tpln.deepread.question.circlebar.CircleBar;
import com.tpln.deepread.view.StartsViewThree;

public class DrFragmentQuizResultBindingImpl extends DrFragmentQuizResultBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.rl_okey, 2);
      var0.put(R.id.tv_okey, 3);
      var0.put(R.id.rl_dr_quiz_container, 4);
      var0.put(R.id.passTxt, 5);
      var0.put(R.id.startsView, 6);
      var0.put(R.id.ll_result, 7);
      var0.put(R.id.tv_quiz_state, 8);
      var0.put(R.id.startsRule, 9);
      var0.put(R.id.dr_circle_bar_shadow, 10);
      var0.put(R.id.circle_bar, 11);
      var0.put(R.id.tv_right, 12);
      var0.put(R.id.rightIcon, 13);
      var0.put(R.id.rightTxt, 14);
      var0.put(R.id.wrongIcon, 15);
      var0.put(R.id.wrongTxt, 16);
      var0.put(R.id.ll_count, 17);
      var0.put(R.id.iv_dr_quiz_icon, 18);
      var0.put(R.id.tv_dr_quiz_icon_plus, 19);
      var0.put(R.id.tv_gold, 20);
      var0.put(R.id.v_dr_fragment_quiz_result_line, 21);
      var0.put(R.id.iv_quiz_time_icon, 22);
      var0.put(R.id.tv_time, 23);
      var0.put(R.id.ll_desc, 24);
      var0.put(R.id.iv_voice, 25);
      var0.put(R.id.tv_result_desc, 26);
      var0.put(R.id.rv_quiz_result, 27);
      var0.put(R.id.rel_load_simple, 28);
      var0.put(R.id.imageView3, 29);
      var0.put(R.id.constraintLayout2, 30);
      var0.put(R.id.tv_dialog_title, 31);
      var0.put(R.id.linearLayout, 32);
      var0.put(R.id.btn_dialog_cancel, 33);
      var0.put(R.id.btn_dialog_confirm, 34);
   }

   public DrFragmentQuizResultBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 35, sIncludes, sViewsWithIds));
   }

   private DrFragmentQuizResultBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(
         var1,
         var2,
         0,
         (Button)var3[33],
         (Button)var3[34],
         (CircleBar)var3[11],
         (ConstraintLayout)var3[30],
         (ImageView)var3[10],
         (ImageView)var3[29],
         (ImageView)var3[18],
         (ImageView)var3[22],
         (ImageView)var3[25],
         (LinearLayout)var3[32],
         (RelativeLayout)var3[17],
         (LinearLayout)var3[24],
         (LinearLayout)var3[7],
         (TextView)var3[5],
         (RelativeLayout)var3[0],
         (RelativeLayout)var3[28],
         (ImageView)var3[13],
         (TextView)var3[14],
         (RelativeLayout)var3[4],
         (RelativeLayout)var3[2],
         (RecyclerView)var3[27],
         (ImageView)var3[9],
         (StartsViewThree)var3[6],
         (TextView)var3[1],
         (TextView)var3[31],
         (TextView)var3[19],
         (TextView)var3[20],
         (TextView)var3[3],
         (TextView)var3[8],
         (TextView)var3[26],
         (ConstraintLayout)var3[12],
         (TextView)var3[23],
         (View)var3[21],
         (ImageView)var3[15],
         (TextView)var3[16]
      );
      super.relContentResult.setTag(null);
      super.tvDialogContent.setTag(null);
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
      // 03: getfield com/tpln/deepread/databinding/DrFragmentQuizResultBindingImpl.mDirtyFlags J
      // 06: lstore 1
      // 07: aload 0
      // 08: lconst_0
      // 09: putfield com/tpln/deepread/databinding/DrFragmentQuizResultBindingImpl.mDirtyFlags J
      // 0c: aload 0
      // 0d: monitorexit
      // 0e: aload 0
      // 0f: getfield com/tpln/deepread/databinding/DrFragmentQuizResultBinding.mText Ljava/lang/String;
      // 12: astore 3
      // 13: lload 1
      // 14: ldc2_w 3
      // 17: land
      // 18: lconst_0
      // 19: lcmp
      // 1a: ifeq 28
      // 1d: aload 0
      // 1e: getfield com/tpln/deepread/databinding/DrFragmentQuizResultBinding.tvDialogContent Landroid/widget/TextView;
      // 21: aload 3
      // 22: invokestatic com/tpln/core/utils/BindingUtil.convertNullToString (Ljava/lang/String;)Ljava/lang/String;
      // 25: invokestatic androidx/databinding/adapters/TextViewBindingAdapter.d (Landroid/widget/TextView;Ljava/lang/CharSequence;)V
      // 28: return
      // 29: astore 3
      // 2a: aload 0
      // 2b: monitorexit
      // 2c: aload 3
      // 2d: athrow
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
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label97;
         }

         label91:
         try {
            // $VF: monitorexit
            return false;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var14 = false;
            break label91;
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
      // 06: putfield com/tpln/deepread/databinding/DrFragmentQuizResultBindingImpl.mDirtyFlags J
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
   public void setText(@Nullable String param1) {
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
      // 02: putfield com/tpln/deepread/databinding/DrFragmentQuizResultBinding.mText Ljava/lang/String;
      // 05: aload 0
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 0
      // 09: getfield com/tpln/deepread/databinding/DrFragmentQuizResultBindingImpl.mDirtyFlags J
      // 0c: lconst_1
      // 0d: lor
      // 0e: putfield com/tpln/deepread/databinding/DrFragmentQuizResultBindingImpl.mDirtyFlags J
      // 11: aload 0
      // 12: monitorexit
      // 13: aload 0
      // 14: getstatic com/tpln/deepread/BR.text I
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
      if (BR.text == var1) {
         this.setText((String)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
