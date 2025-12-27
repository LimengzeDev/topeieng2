package com.tope365.readapp.skilllevel.en;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.common.mvvm.adapter.BaseAdapter.OnItemClickListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tope365.readapp.maincomponent.utils.manager.EvaRequestManager;
import com.tpln.refactor.R.string;
import com.tpln.refactor.databinding.ActivityEvaHistoryBinding;
import java.util.List;
import s.h.e.l.l.C;

@Route(
   name = "美国功力值评测历史记录",
   path = "/maincomponent/eva_history"
)
public class EvaluationHistoryActivity extends BaseBlueTitleActivity {
   private ActivityEvaHistoryBinding a;
   private EvaHistoryAdapter b;
   private LinearLayoutManager c;
   private int d = 1;
   private int e = 0;
   private OnScrollListener f = new OnScrollListener(this) {
      final EvaluationHistoryActivity a;

      public void onScrollStateChanged(RecyclerView var1, int var2) {
      }

      public void onScrolled(RecyclerView var1, int var2, int var3) {
      }
   };
   private OnItemClickListener<EvaHistory> g = new OnItemClickListener<EvaHistory>(this) {
      final EvaluationHistoryActivity a;

      public void a(int var1, EvaHistory var2) {
      }
   };
   private OnServerResponseListener h = new OnServerResponseListener<List<EvaHistory>>(this) {
      final EvaluationHistoryActivity a;

      public void error(int var1, Throwable var2) {
      }

      public void reTry(int var1) {
      }

      public void success(int var1, boolean var2, BaseModel<List<EvaHistory>> var3) {
      }
   };

   static {
      C.i(167772187);
   }

   private void loadPage() {
      EvaRequestManager.e().b(this, this.d, this.h);
   }

   public void init() {
      this.showLoadDialog(this.getString(string.data_isdoing));
      this.d = 1;
      this.loadPage();
   }

   protected native void onCreate(Bundle var1);
}
