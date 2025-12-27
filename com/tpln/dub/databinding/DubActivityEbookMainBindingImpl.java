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

public class DubActivityEbookMainBindingImpl extends DubActivityEbookMainBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;
   @Nullable
   private final DubLayoutEbookBgBinding mboundView0;
   @NonNull
   private final RelativeLayout mboundView01;

   static {
      IncludedLayouts var1 = new IncludedLayouts(21);
      sIncludes = var1;
      int var0 = R.layout.dub_layout_ebook_bg;
      var1.a(0, new String[]{"dub_layout_ebook_bg"}, new int[]{1}, new int[]{var0});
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
   }

   public DubActivityEbookMainBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 21, sIncludes, sViewsWithIds));
   }

   private DubActivityEbookMainBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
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
         (TextView)var3[5],
         (NoScrollViewPager)var3[15]
      );
      DubLayoutEbookBgBinding var4 = (DubLayoutEbookBgBinding)var3[1];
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
      // 04: putfield com/tpln/dub/databinding/DubActivityEbookMainBindingImpl.mDirtyFlags J
      // 07: aload 0
      // 08: monitorexit
      // 09: aload 0
      // 0a: getfield com/tpln/dub/databinding/DubActivityEbookMainBindingImpl.mboundView0 Lcom/tpln/dub/databinding/DubLayoutEbookBgBinding;
      // 0d: invokestatic androidx/databinding/ViewDataBinding.executeBindingsOn (Landroidx/databinding/ViewDataBinding;)V
      // 10: return
      // 11: astore 1
      // 12: aload 0
      // 13: monitorexit
      // 14: aload 1
      // 15: athrow
   }

   public boolean hasPendingBindings() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/tpln/dub/databinding/DubActivityEbookMainBindingImpl.mDirtyFlags J
      // 06: lconst_0
      // 07: lcmp
      // 08: ifeq 0f
      // 0b: aload 0
      // 0c: monitorexit
      // 0d: bipush 1
      // 0e: ireturn
      // 0f: aload 0
      // 10: monitorexit
      // 11: aload 0
      // 12: getfield com/tpln/dub/databinding/DubActivityEbookMainBindingImpl.mboundView0 Lcom/tpln/dub/databinding/DubLayoutEbookBgBinding;
      // 15: invokevirtual androidx/databinding/ViewDataBinding.hasPendingBindings ()Z
      // 18: ifeq 1d
      // 1b: bipush 1
      // 1c: ireturn
      // 1d: bipush 0
      // 1e: ireturn
      // 1f: astore 1
      // 20: aload 0
      // 21: monitorexit
      // 22: aload 1
      // 23: athrow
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
      // 04: putfield com/tpln/dub/databinding/DubActivityEbookMainBindingImpl.mDirtyFlags J
      // 07: aload 0
      // 08: monitorexit
      // 09: aload 0
      // 0a: getfield com/tpln/dub/databinding/DubActivityEbookMainBindingImpl.mboundView0 Lcom/tpln/dub/databinding/DubLayoutEbookBgBinding;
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
