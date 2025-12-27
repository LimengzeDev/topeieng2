package com.tpln.dub.databinding;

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
import androidx.lifecycle.LifecycleOwner;
import com.tpln.dub.R;
import com.tpln.dub.view.AchievementLayoutView;
import com.tpln.dub.widget.NoScrollViewPager;
import com.tpln.dub.widget.PagerSlidingTabStrip;

public class DubActivityEbookOtherMainBindingImpl extends DubActivityEbookOtherMainBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;
   @Nullable
   private final DubLayoutEbookOtherBgBinding mboundView0;
   @NonNull
   private final RelativeLayout mboundView01;

   static {
      IncludedLayouts var1 = new IncludedLayouts(22);
      sIncludes = var1;
      int var0 = R.layout.dub_layout_ebook_other_bg;
      var1.a(0, new String[]{"dub_layout_ebook_other_bg"}, new int[]{1}, new int[]{var0});
      SparseIntArray var2 = new SparseIntArray();
      sViewsWithIds = var2;
      var2.put(R.id.rl_title_1, 2);
      var2.put(R.id.iv_photo, 3);
      var2.put(R.id.ll_name_area, 4);
      var2.put(R.id.tv_name, 5);
      var2.put(R.id.tv_address, 6);
      var2.put(R.id.tv_address_match, 7);
      var2.put(R.id.achView, 8);
      var2.put(R.id.ll_Fans, 9);
      var2.put(R.id.tv_follow_me, 10);
      var2.put(R.id.tv_follow_me_content, 11);
      var2.put(R.id.ll_Follow, 12);
      var2.put(R.id.tv_follow, 13);
      var2.put(R.id.tv_follow_content, 14);
      var2.put(R.id.viewpager, 15);
      var2.put(R.id.PagerSlidingTab, 16);
      var2.put(R.id.ll_error, 17);
      var2.put(R.id.iv_net_error, 18);
      var2.put(R.id.tv_errormsg, 19);
      var2.put(R.id.iv_back, 20);
      var2.put(R.id.tv_guanzhu, 21);
   }

   public DubActivityEbookOtherMainBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 22, sIncludes, sViewsWithIds));
   }

   private DubActivityEbookOtherMainBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(
         var1,
         var2,
         0,
         (PagerSlidingTabStrip)var3[16],
         (AchievementLayoutView)var3[8],
         (ImageView)var3[20],
         (ImageView)var3[18],
         (ImageView)var3[3],
         (LinearLayout)var3[17],
         (LinearLayout)var3[9],
         (LinearLayout)var3[12],
         (RelativeLayout)var3[4],
         (RelativeLayout)var3[2],
         (TextView)var3[6],
         (TextView)var3[7],
         (TextView)var3[19],
         (TextView)var3[13],
         (TextView)var3[14],
         (TextView)var3[10],
         (TextView)var3[11],
         (TextView)var3[21],
         (TextView)var3[5],
         (NoScrollViewPager)var3[15]
      );
      DubLayoutEbookOtherBgBinding var4 = (DubLayoutEbookOtherBgBinding)var3[1];
      this.mboundView0 = var4;
      this.setContainedBinding(var4);
      RelativeLayout var5 = (RelativeLayout)var3[0];
      this.mboundView01 = var5;
      var5.setTag(null);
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
      // 03: lconst_0
      // 04: putfield com/tpln/dub/databinding/DubActivityEbookOtherMainBindingImpl.mDirtyFlags J
      // 07: aload 0
      // 08: monitorexit
      // 09: aload 0
      // 0a: getfield com/tpln/dub/databinding/DubActivityEbookOtherMainBindingImpl.mboundView0 Lcom/tpln/dub/databinding/DubLayoutEbookOtherBgBinding;
      // 0d: invokestatic androidx/databinding/ViewDataBinding.executeBindingsOn (Landroidx/databinding/ViewDataBinding;)V
      // 10: return
      // 11: astore 1
      // 12: aload 0
      // 13: monitorexit
      // 14: aload 1
      // 15: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean hasPendingBindings() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label114: {
         try {
            if (this.mDirtyFlags != 0L) {
               // $VF: monitorexit
               return true;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label114;
         }

         try {
            // $VF: monitorexit
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var14 = false;
            break label114;
         }

         if (this.mboundView0.hasPendingBindings()) {
            return true;
         }

         return false;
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
      // 04: putfield com/tpln/dub/databinding/DubActivityEbookOtherMainBindingImpl.mDirtyFlags J
      // 07: aload 0
      // 08: monitorexit
      // 09: aload 0
      // 0a: getfield com/tpln/dub/databinding/DubActivityEbookOtherMainBindingImpl.mboundView0 Lcom/tpln/dub/databinding/DubLayoutEbookOtherBgBinding;
      // 0d: invokevirtual androidx/databinding/ViewDataBinding.invalidateAll ()V
      // 10: aload 0
      // 11: invokevirtual androidx/databinding/ViewDataBinding.requestRebind ()V
      // 14: return
      // 15: astore 1
      // 16: aload 0
      // 17: monitorexit
      // 18: aload 1
      // 19: athrow
   }

   protected boolean onFieldChange(int var1, Object var2, int var3) {
      return false;
   }

   public void setLifecycleOwner(@Nullable LifecycleOwner var1) {
      super.setLifecycleOwner(var1);
      this.mboundView0.setLifecycleOwner(var1);
   }

   public boolean setVariable(int var1, @Nullable Object var2) {
      return true;
   }
}
