package com.tpln.orx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.tpln.orx.BR;
import com.tpln.orx.R;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public class OrxActivityOperatingActivitiesBindingImpl extends OrxActivityOperatingActivitiesBinding {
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
      var0.put(R.id.iv_back, 2);
      var0.put(R.id.tv_title, 3);
   }

   public OrxActivityOperatingActivitiesBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 4, sIncludes, sViewsWithIds));
   }

   private OrxActivityOperatingActivitiesBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ImageView)var3[2], (XRecyclerView)var3[1], (TextView)var3[3]);
      LinearLayout var4 = (LinearLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag(null);
      super.rvList.setTag(null);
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
      // 03: getfield com/tpln/orx/databinding/OrxActivityOperatingActivitiesBindingImpl.mDirtyFlags J
      // 06: lstore 1
      // 07: aload 0
      // 08: lconst_0
      // 09: putfield com/tpln/orx/databinding/OrxActivityOperatingActivitiesBindingImpl.mDirtyFlags J
      // 0c: aload 0
      // 0d: monitorexit
      // 0e: aload 0
      // 0f: getfield com/tpln/orx/databinding/OrxActivityOperatingActivitiesBinding.mOperatingManager Landroidx/recyclerview/widget/RecyclerView$LayoutManager;
      // 12: astore 3
      // 13: lload 1
      // 14: ldc2_w 3
      // 17: land
      // 18: lconst_0
      // 19: lcmp
      // 1a: ifeq 25
      // 1d: aload 0
      // 1e: getfield com/tpln/orx/databinding/OrxActivityOperatingActivitiesBinding.rvList Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;
      // 21: aload 3
      // 22: invokevirtual com/tpln/view/widget/xrecyclerview/XRecyclerView.setLayoutManager (Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V
      // 25: return
      // 26: astore 3
      // 27: aload 0
      // 28: monitorexit
      // 29: aload 3
      // 2a: athrow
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
      // 06: putfield com/tpln/orx/databinding/OrxActivityOperatingActivitiesBindingImpl.mDirtyFlags J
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
   public void setOperatingManager(@Nullable LayoutManager param1) {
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
      // 02: putfield com/tpln/orx/databinding/OrxActivityOperatingActivitiesBinding.mOperatingManager Landroidx/recyclerview/widget/RecyclerView$LayoutManager;
      // 05: aload 0
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 0
      // 09: getfield com/tpln/orx/databinding/OrxActivityOperatingActivitiesBindingImpl.mDirtyFlags J
      // 0c: lconst_1
      // 0d: lor
      // 0e: putfield com/tpln/orx/databinding/OrxActivityOperatingActivitiesBindingImpl.mDirtyFlags J
      // 11: aload 0
      // 12: monitorexit
      // 13: aload 0
      // 14: getstatic com/tpln/orx/BR.operatingManager I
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
      if (BR.operatingManager == var1) {
         this.setOperatingManager((LayoutManager)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
