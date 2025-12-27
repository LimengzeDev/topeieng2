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
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.dub.R;
import com.tpln.dub.video.view.SpokenIpeiyinScrollView;
import com.tpln.dub.video.view.SpokenVideoView;
import com.tpln.dub.video.view.WrapContentListView;

public class DubActivityVideoVideoListBindingImpl extends DubActivityVideoVideoListBinding {
   @Nullable
   private static final IncludedLayouts sIncludes;
   @Nullable
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags = -1L;
   @NonNull
   private final RelativeLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.ll_list_error, 1);
      var0.put(R.id.ll_error, 2);
      var0.put(R.id.iv_net_error, 3);
      var0.put(R.id.tv_errormsg, 4);
      var0.put(R.id.video_view, 5);
      var0.put(R.id.iv_back, 6);
      var0.put(R.id.scrollView, 7);
      var0.put(R.id.rl_title1, 8);
      var0.put(R.id.iv_report, 9);
      var0.put(R.id.tv_video_title, 10);
      var0.put(R.id.iv_photo, 11);
      var0.put(R.id.tv_name, 12);
      var0.put(R.id.tv_address, 13);
      var0.put(R.id.tv_fannum, 14);
      var0.put(R.id.tv_guanzhu, 15);
      var0.put(R.id.ll_guanzhu_all, 16);
      var0.put(R.id.tv_guanzhu_num, 17);
      var0.put(R.id.rv_attention, 18);
      var0.put(R.id.tv_divider, 19);
      var0.put(R.id.ll_rank, 20);
      var0.put(R.id.rl_rank, 21);
      var0.put(R.id.iv_title_rank, 22);
      var0.put(R.id.tv_rank_num, 23);
      var0.put(R.id.lv_rank, 24);
      var0.put(R.id.ll_empty, 25);
      var0.put(R.id.tv_emptymsg, 26);
      var0.put(R.id.ll_rank_1, 27);
      var0.put(R.id.iv_title_rank2, 28);
      var0.put(R.id.tv_rank_num_1, 29);
      var0.put(R.id.rl_start_mux, 30);
      var0.put(R.id.ll_zan, 31);
      var0.put(R.id.iv_zan, 32);
      var0.put(R.id.tv_zan_num, 33);
      var0.put(R.id.ll_shoucang, 34);
      var0.put(R.id.iv_shoucang, 35);
      var0.put(R.id.tv_start_mux, 36);
   }

   public DubActivityVideoVideoListBindingImpl(@Nullable DataBindingComponent var1, @NonNull View var2) {
      this(var1, var2, ViewDataBinding.mapBindings(var1, var2, 37, sIncludes, sViewsWithIds));
   }

   private DubActivityVideoVideoListBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(
         var1,
         var2,
         0,
         (ImageView)var3[6],
         (ImageView)var3[3],
         (ImageView)var3[11],
         (ImageView)var3[9],
         (ImageView)var3[35],
         (ImageView)var3[22],
         (ImageView)var3[28],
         (ImageView)var3[32],
         (LinearLayout)var3[25],
         (LinearLayout)var3[2],
         (LinearLayout)var3[16],
         (LinearLayout)var3[1],
         (RelativeLayout)var3[20],
         (RelativeLayout)var3[27],
         (LinearLayout)var3[34],
         (LinearLayout)var3[31],
         (WrapContentListView)var3[24],
         (RelativeLayout)var3[21],
         (RelativeLayout)var3[30],
         (RelativeLayout)var3[8],
         (RecyclerView)var3[18],
         (SpokenIpeiyinScrollView)var3[7],
         (TextView)var3[13],
         (TextView)var3[19],
         (TextView)var3[26],
         (TextView)var3[4],
         (TextView)var3[14],
         (TextView)var3[15],
         (TextView)var3[17],
         (TextView)var3[12],
         (TextView)var3[23],
         (TextView)var3[29],
         (TextView)var3[36],
         (TextView)var3[10],
         (TextView)var3[33],
         (SpokenVideoView)var3[5]
      );
      RelativeLayout var4 = (RelativeLayout)var3[0];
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
      // 4: putfield com/tpln/dub/databinding/DubActivityVideoVideoListBindingImpl.mDirtyFlags J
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
      // 04: putfield com/tpln/dub/databinding/DubActivityVideoVideoListBindingImpl.mDirtyFlags J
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
