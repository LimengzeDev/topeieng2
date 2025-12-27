package com.tpln.dailystory.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import androidx.lifecycle.LifecycleOwner;
import com.tpln.dailystory.R;
import com.tpln.webview.TPWebView;

public class ActivityStoryListenWebBindingImpl extends ActivityStoryListenWebBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;
   @NonNull
   private final ConstraintLayout mboundView0;

   static {
      IncludedLayouts var1 = new IncludedLayouts(46);
      sIncludes = var1;
      int var0 = R.layout.title_bar_top;
      var1.a(0, new String[]{"title_bar_top"}, new int[]{1}, new int[]{var0});
      SparseIntArray var2 = new SparseIntArray();
      sViewsWithIds = var2;
      var2.put(R.id.tv_favorites, 2);
      var2.put(R.id.rl_story, 3);
      var2.put(R.id.rl_listen_and_see, 4);
      var2.put(R.id.tv_story_title, 5);
      var2.put(R.id.rl_listen_and_see_play, 6);
      var2.put(R.id.tv_listen_and_see_play, 7);
      var2.put(R.id.tv_listen_and_see_position, 8);
      var2.put(R.id.webView, 9);
      var2.put(R.id.rl_weberror, 10);
      var2.put(R.id.ll_weberror, 11);
      var2.put(R.id.iv_net_error, 12);
      var2.put(R.id.tv_weberrormsg, 13);
      var2.put(R.id.cl_see_control, 14);
      var2.put(R.id.ll_see_favorite, 15);
      var2.put(R.id.iv_see_favorite, 16);
      var2.put(R.id.ll_see_zan, 17);
      var2.put(R.id.iv_see_zan, 18);
      var2.put(R.id.tv_see_zan, 19);
      var2.put(R.id.ll_see_cai, 20);
      var2.put(R.id.iv_see_cai, 21);
      var2.put(R.id.tv_see_cai, 22);
      var2.put(R.id.rl_listen_only, 23);
      var2.put(R.id.iv_image, 24);
      var2.put(R.id.tv_book_name, 25);
      var2.put(R.id.ll_control, 26);
      var2.put(R.id.ll_show_text, 27);
      var2.put(R.id.ll_favorite, 28);
      var2.put(R.id.iv_favorite, 29);
      var2.put(R.id.ll_up, 30);
      var2.put(R.id.iv_zan, 31);
      var2.put(R.id.tv_zan, 32);
      var2.put(R.id.ll_down, 33);
      var2.put(R.id.iv_cai, 34);
      var2.put(R.id.tv_cai, 35);
      var2.put(R.id.tv_current_position, 36);
      var2.put(R.id.tv_total_position, 37);
      var2.put(R.id.rl_seekbar, 38);
      var2.put(R.id.seekbar, 39);
      var2.put(R.id.iv_story_before, 40);
      var2.put(R.id.iv_story_play, 41);
      var2.put(R.id.iv_story_next, 42);
      var2.put(R.id.tv_write, 43);
      var2.put(R.id.ll_error, 44);
      var2.put(R.id.tv_errormsg, 45);
   }

   public ActivityStoryListenWebBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 46, sIncludes, sViewsWithIds));
   }

   private ActivityStoryListenWebBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(
         var1,
         var2,
         1,
         (ConstraintLayout)var3[14],
         (AppCompatImageView)var3[34],
         (AppCompatImageView)var3[29],
         (AppCompatImageView)var3[24],
         (AppCompatImageView)var3[12],
         (AppCompatImageView)var3[21],
         (AppCompatImageView)var3[16],
         (AppCompatImageView)var3[18],
         (AppCompatImageView)var3[40],
         (AppCompatImageView)var3[42],
         (AppCompatImageView)var3[41],
         (AppCompatImageView)var3[31],
         (LinearLayout)var3[26],
         (LinearLayout)var3[33],
         (LinearLayout)var3[44],
         (LinearLayout)var3[28],
         (LinearLayout)var3[20],
         (LinearLayout)var3[15],
         (LinearLayout)var3[17],
         (LinearLayout)var3[27],
         (LinearLayout)var3[30],
         (LinearLayout)var3[11],
         (RelativeLayout)var3[4],
         (RelativeLayout)var3[6],
         (RelativeLayout)var3[23],
         (RelativeLayout)var3[38],
         (RelativeLayout)var3[3],
         (RelativeLayout)var3[10],
         (SeekBar)var3[39],
         (TextView)var3[25],
         (TextView)var3[35],
         (TextView)var3[36],
         (TextView)var3[45],
         (TextView)var3[2],
         (AppCompatImageView)var3[7],
         (TextView)var3[8],
         (TextView)var3[22],
         (TextView)var3[19],
         (TextView)var3[5],
         (TextView)var3[37],
         (TextView)var3[13],
         (TextView)var3[43],
         (TextView)var3[32],
         (TitleBarTopBinding)var3[1],
         (TPWebView)var3[9]
      );
      ConstraintLayout var4 = (ConstraintLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag(null);
      this.setContainedBinding(super.vTitleBar);
      this.setRootTag(var2);
      this.invalidateAll();
   }

   private boolean onChangeVTitleBar(TitleBarTopBinding param1, int param2) {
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
      // 01: getstatic com/tpln/dailystory/BR._all I
      // 04: if_icmpne 1c
      // 07: aload 0
      // 08: monitorenter
      // 09: aload 0
      // 0a: aload 0
      // 0b: getfield com/tpln/dailystory/databinding/ActivityStoryListenWebBindingImpl.mDirtyFlags J
      // 0e: lconst_1
      // 0f: lor
      // 10: putfield com/tpln/dailystory/databinding/ActivityStoryListenWebBindingImpl.mDirtyFlags J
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
      // 04: putfield com/tpln/dailystory/databinding/ActivityStoryListenWebBindingImpl.mDirtyFlags J
      // 07: aload 0
      // 08: monitorexit
      // 09: aload 0
      // 0a: getfield com/tpln/dailystory/databinding/ActivityStoryListenWebBinding.vTitleBar Lcom/tpln/dailystory/databinding/TitleBarTopBinding;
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

         if (super.vTitleBar.hasPendingBindings()) {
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
      // 03: ldc2_w 2
      // 06: putfield com/tpln/dailystory/databinding/ActivityStoryListenWebBindingImpl.mDirtyFlags J
      // 09: aload 0
      // 0a: monitorexit
      // 0b: aload 0
      // 0c: getfield com/tpln/dailystory/databinding/ActivityStoryListenWebBinding.vTitleBar Lcom/tpln/dailystory/databinding/TitleBarTopBinding;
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
      return var1 != 0 ? false : this.onChangeVTitleBar((TitleBarTopBinding)var2, var3);
   }

   public void setLifecycleOwner(@Nullable LifecycleOwner var1) {
      super.setLifecycleOwner(var1);
      super.vTitleBar.setLifecycleOwner(var1);
   }

   public boolean setVariable(int var1, @Nullable Object var2) {
      return true;
   }
}
