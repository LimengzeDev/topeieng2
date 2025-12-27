package com.tpln.netty.activity

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.tpln.core.utils.LDBus
import com.tpln.netty.TpNetty
import com.tpln.netty.R.id
import com.tpln.netty.R.layout
import com.tpln.netty.util.NetUti
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

class LogActivity : AppCompatActivity {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val dataList: MutableList<String>
   private final var lastTime: Long
   private final lateinit var logList: RecyclerView


   private fun initRecyclerView() {
      var var1: View = this.findViewById(id.logList);
      Intrinsics.f(var1, "findViewById(R.id.logList)");
      var var2: RecyclerView = var1 as RecyclerView;
      this.logList = var1 as RecyclerView;
      if (var2 != null) {
         var2.setLayoutManager(new LinearLayoutManager(this));
         if (this.logList != null) {
            this.logList.setAdapter(new LogActivity.TextListAdapter(this.dataList));
         } else {
            Intrinsics.x("logList");
            throw null;
         }
      } else {
         Intrinsics.x("logList");
         throw null;
      }
   }

   @SuppressLint(["NotifyDataSetChanged", "ClickableViewAccessibility"])
   private fun registLogObs() {
      LDBus.INSTANCE.multiObservers(this, "netty-log", new Function1<Object, Unit>(this) {
         final LogActivity this$0;

         public final void invoke(@NotNull Object var1) {
         }
      });
      if (this.logList != null) {
         this.logList.setOnTouchListener(new com.tpln.netty.activity.a(this));
      } else {
         Intrinsics.x("logList");
         throw null;
      }
   }

   @JvmStatic
   fun `registLogObs$lambda-0`(var0: LogActivity, var1: View, var2: MotionEvent): Boolean {
      Intrinsics.g(var0, "this$0");
      var0.lastTime = System.currentTimeMillis();
      return false;
   }

   fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
      super.onCreate(var1);
      NetUti.INSTANCE.setNeedSendLogByLDbus(true);
      this.setContentView(layout.netty_log_activity);
      this.initRecyclerView();
      this.registLogObs();
   }

   protected open fun onDestroy() {
      super.onDestroy();
      NetUti.INSTANCE.setNeedSendLogByLDbus(false);
      LDBus.INSTANCE.remove("netty-log");
      this.dataList.clear();
   }

   protected open fun onResume() {
      super.onResume();
      TpNetty.INSTANCE.checkAndReConnect();
   }

   class TextListAdapter(dataList: MutableList<String>) : Adapter<LogActivity.TextListAdapter.TextViewHolder> {
      private final val dataList: MutableList<String>


      public open fun getItemCount(): Int {
         return 0;
      }

      @SuppressLint(["SetTextI18n"])
      public open fun onBindViewHolder(holder: com.tpln.netty.activity.LogActivity.TextListAdapter.TextViewHolder, position: Int) {
      }

      public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): com.tpln.netty.activity.LogActivity.TextListAdapter.TextViewHolder {
         return null;
      }

      inner class TextViewHolder(itemView: View) : ViewHolder {
         LogActivity.TextListAdapter this$0;

         public final val textPosition: TextView
         public final val textView: TextView

      }
   }
}
