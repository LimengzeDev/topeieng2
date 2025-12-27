package com.tpln.core.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import com.tpln.core.R;

public class RootLayoutBindingImpl extends RootLayoutBinding {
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
      var0.put(R.id.ll_header, 1);
      var0.put(R.id.fl_root_layout_content, 2);
      var0.put(R.id.v_error, 3);
   }

   public RootLayoutBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 4, sIncludes, sViewsWithIds));
   }

   private RootLayoutBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (FrameLayout)var3[2], (LinearLayout)var3[1], new ViewStubProxy((ViewStub)var3[3]));
      LinearLayout var4 = (LinearLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag(null);
      super.vError.i(this);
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
      // 04: putfield com/tpln/core/databinding/RootLayoutBindingImpl.mDirtyFlags J
      // 07: aload 0
      // 08: monitorexit
      // 09: aload 0
      // 0a: getfield com/tpln/core/databinding/RootLayoutBinding.vError Landroidx/databinding/ViewStubProxy;
      // 0d: invokevirtual androidx/databinding/ViewStubProxy.g ()Landroidx/databinding/ViewDataBinding;
      // 10: ifnull 1d
      // 13: aload 0
      // 14: getfield com/tpln/core/databinding/RootLayoutBinding.vError Landroidx/databinding/ViewStubProxy;
      // 17: invokevirtual androidx/databinding/ViewStubProxy.g ()Landroidx/databinding/ViewDataBinding;
      // 1a: invokestatic androidx/databinding/ViewDataBinding.executeBindingsOn (Landroidx/databinding/ViewDataBinding;)V
      // 1d: return
      // 1e: astore 1
      // 1f: aload 0
      // 20: monitorexit
      // 21: aload 1
      // 22: athrow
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
      // 04: putfield com/tpln/core/databinding/RootLayoutBindingImpl.mDirtyFlags J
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
