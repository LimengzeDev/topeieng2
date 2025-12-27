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

public class DubActivityEbookFollowListBindingImpl extends DubActivityEbookFollowListBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;
   @NonNull
   private final RelativeLayout mboundView0;

   static {
      IncludedLayouts var3 = new IncludedLayouts(11);
      sIncludes = var3;
      int var0 = R.layout.dub_layout_ebook_bg;
      int var1 = R.layout.dub_layout_ebook_other_bg;
      int var2 = R.layout.dub_layout_title;
      var3.a(0, new String[]{"dub_layout_ebook_bg", "dub_layout_ebook_other_bg", "dub_layout_title"}, new int[]{1, 2, 3}, new int[]{var0, var1, var2});
      SparseIntArray var4 = new SparseIntArray();
      sViewsWithIds = var4;
      var4.put(R.id.tv_total, 4);
      var4.put(R.id.listview, 5);
      var4.put(R.id.ll_empty, 6);
      var4.put(R.id.tv_emptymsg, 7);
      var4.put(R.id.ll_error, 8);
      var4.put(R.id.iv_net_error, 9);
      var4.put(R.id.tv_errormsg, 10);
   }

   public DubActivityEbookFollowListBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 11, sIncludes, sViewsWithIds));
   }

   private DubActivityEbookFollowListBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(
         var1,
         var2,
         3,
         (DubLayoutEbookOtherBgBinding)var3[2],
         (DubLayoutEbookBgBinding)var3[1],
         (ImageView)var3[9],
         (DubLayoutTitleBinding)var3[3],
         (ListView)var3[5],
         (LinearLayout)var3[6],
         (LinearLayout)var3[8],
         (TextView)var3[7],
         (TextView)var3[10],
         (TextView)var3[4]
      );
      this.setContainedBinding(super.bgOther);
      this.setContainedBinding(super.bgSelf);
      this.setContainedBinding(super.layoutTitle);
      RelativeLayout var4 = (RelativeLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag(null);
      this.setRootTag(var2);
      this.invalidateAll();
   }

   private boolean onChangeBgOther(DubLayoutEbookOtherBgBinding param1, int param2) {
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
      // 04: if_icmpne 1e
      // 07: aload 0
      // 08: monitorenter
      // 09: aload 0
      // 0a: aload 0
      // 0b: getfield com/tpln/dub/databinding/DubActivityEbookFollowListBindingImpl.mDirtyFlags J
      // 0e: ldc2_w 4
      // 11: lor
      // 12: putfield com/tpln/dub/databinding/DubActivityEbookFollowListBindingImpl.mDirtyFlags J
      // 15: aload 0
      // 16: monitorexit
      // 17: bipush 1
      // 18: ireturn
      // 19: astore 1
      // 1a: aload 0
      // 1b: monitorexit
      // 1c: aload 1
      // 1d: athrow
      // 1e: bipush 0
      // 1f: ireturn
   }

   private boolean onChangeBgSelf(DubLayoutEbookBgBinding param1, int param2) {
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
      // 0b: getfield com/tpln/dub/databinding/DubActivityEbookFollowListBindingImpl.mDirtyFlags J
      // 0e: lconst_1
      // 0f: lor
      // 10: putfield com/tpln/dub/databinding/DubActivityEbookFollowListBindingImpl.mDirtyFlags J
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
      // 04: if_icmpne 1e
      // 07: aload 0
      // 08: monitorenter
      // 09: aload 0
      // 0a: aload 0
      // 0b: getfield com/tpln/dub/databinding/DubActivityEbookFollowListBindingImpl.mDirtyFlags J
      // 0e: ldc2_w 2
      // 11: lor
      // 12: putfield com/tpln/dub/databinding/DubActivityEbookFollowListBindingImpl.mDirtyFlags J
      // 15: aload 0
      // 16: monitorexit
      // 17: bipush 1
      // 18: ireturn
      // 19: astore 1
      // 1a: aload 0
      // 1b: monitorexit
      // 1c: aload 1
      // 1d: athrow
      // 1e: bipush 0
      // 1f: ireturn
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
      // 04: putfield com/tpln/dub/databinding/DubActivityEbookFollowListBindingImpl.mDirtyFlags J
      // 07: aload 0
      // 08: monitorexit
      // 09: aload 0
      // 0a: getfield com/tpln/dub/databinding/DubActivityEbookFollowListBinding.bgSelf Lcom/tpln/dub/databinding/DubLayoutEbookBgBinding;
      // 0d: invokestatic androidx/databinding/ViewDataBinding.executeBindingsOn (Landroidx/databinding/ViewDataBinding;)V
      // 10: aload 0
      // 11: getfield com/tpln/dub/databinding/DubActivityEbookFollowListBinding.bgOther Lcom/tpln/dub/databinding/DubLayoutEbookOtherBgBinding;
      // 14: invokestatic androidx/databinding/ViewDataBinding.executeBindingsOn (Landroidx/databinding/ViewDataBinding;)V
      // 17: aload 0
      // 18: getfield com/tpln/dub/databinding/DubActivityEbookFollowListBinding.layoutTitle Lcom/tpln/dub/databinding/DubLayoutTitleBinding;
      // 1b: invokestatic androidx/databinding/ViewDataBinding.executeBindingsOn (Landroidx/databinding/ViewDataBinding;)V
      // 1e: return
      // 1f: astore 1
      // 20: aload 0
      // 21: monitorexit
      // 22: aload 1
      // 23: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean hasPendingBindings() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label134: {
         try {
            if (this.mDirtyFlags != 0L) {
               // $VF: monitorexit
               return true;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label134;
         }

         try {
            // $VF: monitorexit
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var14 = false;
            break label134;
         }

         if (super.bgSelf.hasPendingBindings()) {
            return true;
         }

         if (super.bgOther.hasPendingBindings()) {
            return true;
         }

         if (super.layoutTitle.hasPendingBindings()) {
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
      // 03: ldc2_w 8
      // 06: putfield com/tpln/dub/databinding/DubActivityEbookFollowListBindingImpl.mDirtyFlags J
      // 09: aload 0
      // 0a: monitorexit
      // 0b: aload 0
      // 0c: getfield com/tpln/dub/databinding/DubActivityEbookFollowListBinding.bgSelf Lcom/tpln/dub/databinding/DubLayoutEbookBgBinding;
      // 0f: invokevirtual androidx/databinding/ViewDataBinding.invalidateAll ()V
      // 12: aload 0
      // 13: getfield com/tpln/dub/databinding/DubActivityEbookFollowListBinding.bgOther Lcom/tpln/dub/databinding/DubLayoutEbookOtherBgBinding;
      // 16: invokevirtual androidx/databinding/ViewDataBinding.invalidateAll ()V
      // 19: aload 0
      // 1a: getfield com/tpln/dub/databinding/DubActivityEbookFollowListBinding.layoutTitle Lcom/tpln/dub/databinding/DubLayoutTitleBinding;
      // 1d: invokevirtual androidx/databinding/ViewDataBinding.invalidateAll ()V
      // 20: aload 0
      // 21: invokevirtual androidx/databinding/ViewDataBinding.requestRebind ()V
      // 24: return
      // 25: astore 1
      // 26: aload 0
      // 27: monitorexit
      // 28: aload 1
      // 29: athrow
   }

   protected boolean onFieldChange(int var1, Object var2, int var3) {
      if (var1 != 0) {
         if (var1 != 1) {
            return var1 != 2 ? false : this.onChangeBgOther((DubLayoutEbookOtherBgBinding)var2, var3);
         } else {
            return this.onChangeLayoutTitle((DubLayoutTitleBinding)var2, var3);
         }
      } else {
         return this.onChangeBgSelf((DubLayoutEbookBgBinding)var2, var3);
      }
   }

   public void setLifecycleOwner(@Nullable LifecycleOwner var1) {
      super.setLifecycleOwner(var1);
      super.bgSelf.setLifecycleOwner(var1);
      super.bgOther.setLifecycleOwner(var1);
      super.layoutTitle.setLifecycleOwner(var1);
   }

   public boolean setVariable(int var1, @Nullable Object var2) {
      return true;
   }
}
