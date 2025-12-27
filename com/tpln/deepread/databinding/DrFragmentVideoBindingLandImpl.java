package com.tpln.deepread.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import com.tpln.deepread.R;
import com.tpln.deepread.alarm.ExamAlarmView;
import com.tpln.deepread.view.PlayerControllerView;

public class DrFragmentVideoBindingLandImpl extends DrFragmentVideoBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.rel_container, 1);
      var0.put(R.id.playerControllerView, 2);
      var0.put(R.id.view_bottom_holder, 3);
      var0.put(R.id.answerLayout, 4);
      var0.put(R.id.questionBg, 5);
      var0.put(R.id.questionBg2, 6);
      var0.put(R.id.question, 7);
      var0.put(R.id.tv_submit, 8);
      var0.put(R.id.tv_quiz, 9);
      var0.put(R.id.goldImg, 10);
      var0.put(R.id.goldNum, 11);
      var0.put(R.id.viewAlarm, 12);
      var0.put(R.id.goHome, 13);
      var0.put(R.id.rel_container_layer, 14);
      var0.put(R.id.iv_status_bg, 15);
      var0.put(R.id.iv_tx_status, 16);
      var0.put(R.id.goldLabLayout, 17);
      var0.put(R.id.goldLabImg, 18);
      var0.put(R.id.goldLabTxt, 19);
   }

   public DrFragmentVideoBindingLandImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 20, sIncludes, sViewsWithIds));
   }

   private DrFragmentVideoBindingLandImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(
         var1,
         var2,
         0,
         (ConstraintLayout)var3[4],
         (ImageView)var3[13],
         (ImageView)var3[10],
         (ImageView)var3[18],
         (ConstraintLayout)var3[17],
         (TextView)var3[19],
         (TextView)var3[11],
         (ImageView)var3[15],
         (ImageView)var3[16],
         (PlayerControllerView)var3[2],
         (FrameLayout)var3[7],
         (View)var3[5],
         (View)var3[6],
         (RelativeLayout)var3[1],
         (RelativeLayout)var3[14],
         (RelativeLayout)var3[0],
         (TextView)var3[9],
         (TextView)var3[8],
         (ExamAlarmView)var3[12],
         (View)var3[3]
      );
      super.relContent.setTag(null);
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
      // 0: aload 0
      // 1: monitorenter
      // 2: aload 0
      // 3: lconst_0
      // 4: putfield com/tpln/deepread/databinding/DrFragmentVideoBindingLandImpl.mDirtyFlags J
      // 7: aload 0
      // 8: monitorexit
      // 9: return
      // a: astore 1
      // b: aload 0
      // c: monitorexit
      // d: aload 1
      // e: athrow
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
      // 03: lconst_1
      // 04: putfield com/tpln/deepread/databinding/DrFragmentVideoBindingLandImpl.mDirtyFlags J
      // 07: aload 0
      // 08: monitorexit
      // 09: aload 0
      // 0a: invokevirtual androidx/databinding/ViewDataBinding.requestRebind ()V
      // 0d: return
      // 0e: astore 1
      // 0f: aload 0
      // 10: monitorexit
      // 11: aload 1
      // 12: athrow
   }

   protected boolean onFieldChange(int var1, Object var2, int var3) {
      return false;
   }

   public boolean setVariable(int var1, @Nullable Object var2) {
      return true;
   }
}
