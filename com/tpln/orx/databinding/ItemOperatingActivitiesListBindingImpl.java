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
import com.tpln.orx.BR;
import com.tpln.orx.R;
import com.tpln.orx.operating.bean.OperatingActivitiesItem;

public class ItemOperatingActivitiesListBindingImpl extends ItemOperatingActivitiesListBinding {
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
      var0.put(R.id.iv_activities, 4);
   }

   public ItemOperatingActivitiesListBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 5, sIncludes, sViewsWithIds));
   }

   private ItemOperatingActivitiesListBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ImageView)var3[4], (TextView)var3[3], (TextView)var3[1], (TextView)var3[2]);
      LinearLayout var4 = (LinearLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag(null);
      super.tvDes.setTag(null);
      super.tvTime.setTag(null);
      super.tvTitle.setTag(null);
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
      // 03: getfield com/tpln/orx/databinding/ItemOperatingActivitiesListBindingImpl.mDirtyFlags J
      // 06: lstore 2
      // 07: aload 0
      // 08: lconst_0
      // 09: putfield com/tpln/orx/databinding/ItemOperatingActivitiesListBindingImpl.mDirtyFlags J
      // 0c: aload 0
      // 0d: monitorexit
      // 0e: aload 0
      // 0f: getfield com/tpln/orx/databinding/ItemOperatingActivitiesListBinding.mActivitiesItem Lcom/tpln/orx/operating/bean/OperatingActivitiesItem;
      // 12: astore 5
      // 14: aconst_null
      // 15: astore 4
      // 17: lload 2
      // 18: ldc2_w 3
      // 1b: land
      // 1c: lconst_0
      // 1d: lcmp
      // 1e: istore 1
      // 1f: iload 1
      // 20: ifeq 40
      // 23: aload 5
      // 25: ifnull 40
      // 28: aload 5
      // 2a: invokevirtual com/tpln/orx/operating/bean/OperatingActivitiesItem.getActivitiesCreateTimeStr ()Ljava/lang/String;
      // 2d: astore 6
      // 2f: aload 5
      // 31: invokevirtual com/tpln/orx/operating/bean/OperatingActivitiesItem.getActivitiesStartTimeStr ()Ljava/lang/String;
      // 34: astore 4
      // 36: aload 5
      // 38: invokevirtual com/tpln/orx/operating/bean/OperatingActivitiesItem.getTitle ()Ljava/lang/String;
      // 3b: astore 5
      // 3d: goto 46
      // 40: aconst_null
      // 41: astore 6
      // 43: aconst_null
      // 44: astore 5
      // 46: iload 1
      // 47: ifeq 6e
      // 4a: aload 0
      // 4b: getfield com/tpln/orx/databinding/ItemOperatingActivitiesListBinding.tvDes Landroid/widget/TextView;
      // 4e: aload 4
      // 50: invokestatic com/tpln/core/utils/BindingUtil.convertNullToString (Ljava/lang/String;)Ljava/lang/String;
      // 53: invokestatic androidx/databinding/adapters/TextViewBindingAdapter.d (Landroid/widget/TextView;Ljava/lang/CharSequence;)V
      // 56: aload 0
      // 57: getfield com/tpln/orx/databinding/ItemOperatingActivitiesListBinding.tvTime Landroid/widget/TextView;
      // 5a: aload 6
      // 5c: invokestatic com/tpln/core/utils/BindingUtil.convertNullToString (Ljava/lang/String;)Ljava/lang/String;
      // 5f: invokestatic androidx/databinding/adapters/TextViewBindingAdapter.d (Landroid/widget/TextView;Ljava/lang/CharSequence;)V
      // 62: aload 0
      // 63: getfield com/tpln/orx/databinding/ItemOperatingActivitiesListBinding.tvTitle Landroid/widget/TextView;
      // 66: aload 5
      // 68: invokestatic com/tpln/core/utils/BindingUtil.convertNullToString (Ljava/lang/String;)Ljava/lang/String;
      // 6b: invokestatic androidx/databinding/adapters/TextViewBindingAdapter.d (Landroid/widget/TextView;Ljava/lang/CharSequence;)V
      // 6e: return
      // 6f: astore 4
      // 71: aload 0
      // 72: monitorexit
      // 73: aload 4
      // 75: athrow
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
      // 06: putfield com/tpln/orx/databinding/ItemOperatingActivitiesListBindingImpl.mDirtyFlags J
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
   public void setActivitiesItem(@Nullable OperatingActivitiesItem param1) {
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
      // 02: putfield com/tpln/orx/databinding/ItemOperatingActivitiesListBinding.mActivitiesItem Lcom/tpln/orx/operating/bean/OperatingActivitiesItem;
      // 05: aload 0
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 0
      // 09: getfield com/tpln/orx/databinding/ItemOperatingActivitiesListBindingImpl.mDirtyFlags J
      // 0c: lconst_1
      // 0d: lor
      // 0e: putfield com/tpln/orx/databinding/ItemOperatingActivitiesListBindingImpl.mDirtyFlags J
      // 11: aload 0
      // 12: monitorexit
      // 13: aload 0
      // 14: getstatic com/tpln/orx/BR.activitiesItem I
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
      if (BR.activitiesItem == var1) {
         this.setActivitiesItem((OperatingActivitiesItem)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
