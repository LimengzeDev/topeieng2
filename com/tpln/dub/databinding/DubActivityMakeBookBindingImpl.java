package com.tpln.dub.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import androidx.lifecycle.LifecycleOwner;
import com.tpln.dub.R;

public class DubActivityMakeBookBindingImpl extends DubActivityMakeBookBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;
   @NonNull
   private final RelativeLayout mboundView0;

   static {
      IncludedLayouts var1 = new IncludedLayouts(15);
      sIncludes = var1;
      int var0 = R.layout.dub_layout_title;
      var1.a(0, new String[]{"dub_layout_title"}, new int[]{1}, new int[]{var0});
      SparseIntArray var2 = new SparseIntArray();
      sViewsWithIds = var2;
      var2.put(R.id.rl_play, 2);
      var2.put(R.id.iv_volume, 3);
      var2.put(R.id.iv_favorite, 4);
      var2.put(R.id.iv_start, 5);
      var2.put(R.id.iv_end, 6);
      var2.put(R.id.lv_book, 7);
      var2.put(R.id.ll_error, 8);
      var2.put(R.id.iv_net_error, 9);
      var2.put(R.id.tv_errormsg, 10);
      var2.put(R.id.ll_bookerror, 11);
      var2.put(R.id.tv_bookerrormsg, 12);
      var2.put(R.id.iv_menu_show_ll, 13);
      var2.put(R.id.iv_menu_show, 14);
   }

   public DubActivityMakeBookBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 15, sIncludes, sViewsWithIds));
   }

   private DubActivityMakeBookBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(
         var1,
         var2,
         1,
         (ImageView)var3[6],
         (ImageView)var3[4],
         (TextView)var3[14],
         (LinearLayout)var3[13],
         (ImageView)var3[9],
         (ImageView)var3[5],
         (ImageView)var3[3],
         (DubLayoutTitleBinding)var3[1],
         (LinearLayout)var3[11],
         (LinearLayout)var3[8],
         (ListView)var3[7],
         (RelativeLayout)var3[2],
         (TextView)var3[12],
         (TextView)var3[10]
      );
      this.setContainedBinding(super.layoutTitle);
      RelativeLayout var4 = (RelativeLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag(null);
      this.setRootTag(var2);
      this.invalidateAll();
   }

   private boolean onChangeLayoutTitle(DubLayoutTitleBinding param1, int param2) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: iload 2
      // 01: getstatic com/tpln/dub/BR._all I
      // 04: if_icmpne 1c
      // 07: aload 0
      // 08: monitorenter
      // 09: aload 0
      // 0a: aload 0
      // 0b: getfield com/tpln/dub/databinding/DubActivityMakeBookBindingImpl.mDirtyFlags J
      // 0e: lconst_1
      // 0f: lor
      // 10: putfield com/tpln/dub/databinding/DubActivityMakeBookBindingImpl.mDirtyFlags J
      // 13: aload 0
      // 14: monitorexit
      // 15: bipush 1
      // 16: ireturn
      // 17: astore 1
      // 18: aload 0
      // 19: monitorexit
      // 1a: aload 1
      // 1b: athrow
      // 1c: bipush 0
      // 1d: ireturn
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
      // 04: putfield com/tpln/dub/databinding/DubActivityMakeBookBindingImpl.mDirtyFlags J
      // 07: aload 0
      // 08: monitorexit
      // 09: aload 0
      // 0a: getfield com/tpln/dub/databinding/DubActivityMakeBookBinding.layoutTitle Lcom/tpln/dub/databinding/DubLayoutTitleBinding;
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
      // 03: getfield com/tpln/dub/databinding/DubActivityMakeBookBindingImpl.mDirtyFlags J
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
      // 12: getfield com/tpln/dub/databinding/DubActivityMakeBookBinding.layoutTitle Lcom/tpln/dub/databinding/DubLayoutTitleBinding;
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
      // 03: ldc2_w 2
      // 06: putfield com/tpln/dub/databinding/DubActivityMakeBookBindingImpl.mDirtyFlags J
      // 09: aload 0
      // 0a: monitorexit
      // 0b: aload 0
      // 0c: getfield com/tpln/dub/databinding/DubActivityMakeBookBinding.layoutTitle Lcom/tpln/dub/databinding/DubLayoutTitleBinding;
      // 0f: invokevirtual androidx/databinding/ViewDataBinding.invalidateAll ()V
      // 12: aload 0
      // 13: invokevirtual androidx/databinding/ViewDataBinding.requestRebind ()V
      // 16: return
      // 17: astore 1
      // 18: aload 0
      // 19: monitorexit
      // 1a: aload 1
      // 1b: athrow
   }

   protected boolean onFieldChange(int var1, Object var2, int var3) {
      return var1 != 0 ? false : this.onChangeLayoutTitle((DubLayoutTitleBinding)var2, var3);
   }

   public void setLifecycleOwner(@Nullable LifecycleOwner var1) {
      super.setLifecycleOwner(var1);
      super.layoutTitle.setLifecycleOwner(var1);
   }

   public boolean setVariable(int var1, @Nullable Object var2) {
      return true;
   }
}
