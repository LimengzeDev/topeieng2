package com.tpln.module.errorsub.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.module.errorsub.adapter.widget.ExpandableViewHoldersUtil;
import com.tpln.module.errorsub.bean.QuestionData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QuestionAdapter extends Adapter<QuestionAdapter.MainViewHolder> {
   private Map<String, String> cashContent;
   private String content;
   private Context context;
   private int curIndex;
   private List<QuestionData> datas;
   private boolean isInit;
   ExpandableViewHoldersUtil.KeepOneH<QuestionAdapter.MainViewHolder> keepOne;
   private RecyclerView scrollView;
   private String studentFeedbackQuestionID;
   private ViewGroup vp;

   public QuestionAdapter(Context var1, RecyclerView var2) {
   }

   @RequiresApi(
      api = 23
   )
   public QuestionAdapter(Context var1, List<QuestionData> var2, RecyclerView var3) {
   }

   private void addQuestionViewList(LinearLayout var1, int var2) {
   }

   private void addQuestionViewModel(LinearLayout var1, int var2) {
   }

   private void hideKey() {
   }

   private void showKey() {
   }

   public void finish() {
   }

   public int getItemCount() {
      return 0;
   }

   public HashMap<String, String> getSubmitData() {
      return null;
   }

   public void onBindViewHolder(QuestionAdapter.MainViewHolder var1, int var2) {
   }

   public QuestionAdapter.MainViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      return null;
   }

   public void setData(List<QuestionData> var1) {
   }

   public void setFresh() {
   }

   public class MainViewHolder extends ViewHolder implements OnClickListener, ExpandableViewHoldersUtil.Expandable {
      public final LinearLayout infos;
      public final ImageView ivSelect;
      public final RelativeLayout layoutQuestion;
      final QuestionAdapter this$0;
      public final TextView tvNumber;
      public final TextView tvQuestion;

      public MainViewHolder(QuestionAdapter var1, ViewGroup var2) {
      }

      public void bind(int var1) {
      }

      @Override
      public void expand(boolean var1) {
      }

      @Override
      public View getExpandView(QuestionAdapter.MainViewHolder var1, int var2, int var3) {
         return null;
      }

      @SensorsDataInstrumented
      public void onClick(View var1) {
      }
   }
}
