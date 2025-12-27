package com.tpln.passbook.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import androidx.recyclerview.widget.RecyclerView;
import com.flyco.tablayout.SegmentTabLayout;
import com.tpln.passbook.R;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public class FragmentPassbookBindingImpl extends FragmentPassbookBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;
   @NonNull
   private final LinearLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.personal_passBook_rl_header, 1);
      var0.put(R.id.passBookCardBg, 2);
      var0.put(R.id.ivAvatar, 3);
      var0.put(R.id.tvNickName, 4);
      var0.put(R.id.llCunZhe1, 5);
      var0.put(R.id.tvReadTimeTotal, 6);
      var0.put(R.id.tvReadTime, 7);
      var0.put(R.id.liReadWordTotal, 8);
      var0.put(R.id.tvReadWordTotal, 9);
      var0.put(R.id.tvReadWordNum, 10);
      var0.put(R.id.llCunZhe3, 11);
      var0.put(R.id.tvReadBookTotal, 12);
      var0.put(R.id.tvReadBook, 13);
      var0.put(R.id.llTestAccuracy, 14);
      var0.put(R.id.tvTestAccuracy, 15);
      var0.put(R.id.fgPersonalInfoTvCorrectRate, 16);
      var0.put(R.id.tablayoutSunMoon, 17);
      var0.put(R.id.rvEnSprintTag, 18);
      var0.put(R.id.tvRowTitle0, 19);
      var0.put(R.id.tvRowTitle1, 20);
      var0.put(R.id.CLRowTitle2, 21);
      var0.put(R.id.tvRowTitle2, 22);
      var0.put(R.id.ivTitle2, 23);
      var0.put(R.id.tvRowTitle3, 24);
      var0.put(R.id.tvRowTitle4, 25);
      var0.put(R.id.tvRowTitle5, 26);
      var0.put(R.id.tvRowTitle6, 27);
      var0.put(R.id.rvList, 28);
      var0.put(R.id.tvDataEmpty, 29);
      var0.put(R.id.llError, 30);
      var0.put(R.id.personal_passBook_tv_retry, 31);
   }

   public FragmentPassbookBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 32, sIncludes, sViewsWithIds));
   }

   private FragmentPassbookBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(
         var1,
         var2,
         0,
         (LinearLayout)var3[21],
         (TextView)var3[16],
         (ImageView)var3[3],
         (ImageView)var3[23],
         (LinearLayout)var3[8],
         (LinearLayout)var3[5],
         (LinearLayout)var3[11],
         (LinearLayout)var3[30],
         (LinearLayout)var3[14],
         (ImageView)var3[2],
         (RelativeLayout)var3[1],
         (TextView)var3[31],
         (RecyclerView)var3[18],
         (XRecyclerView)var3[28],
         (SegmentTabLayout)var3[17],
         (TextView)var3[29],
         (TextView)var3[4],
         (TextView)var3[13],
         (TextView)var3[12],
         (TextView)var3[7],
         (TextView)var3[6],
         (TextView)var3[10],
         (TextView)var3[9],
         (TextView)var3[19],
         (TextView)var3[20],
         (TextView)var3[22],
         (TextView)var3[24],
         (TextView)var3[25],
         (TextView)var3[26],
         (TextView)var3[27],
         (TextView)var3[15]
      );
      LinearLayout var4 = (LinearLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag(null);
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
      // 4: putfield com/tpln/passbook/databinding/FragmentPassbookBindingImpl.mDirtyFlags J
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
      // 03: lconst_1
      // 04: putfield com/tpln/passbook/databinding/FragmentPassbookBindingImpl.mDirtyFlags J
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
