package com.tpln.module.errorsub.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tpln.module.errorsub.bean.SecondQuestionData;
import java.util.List;

public class QuestionInfoAdapter extends BaseAdapter {
   private Context context;
   private int curIndex;
   private List<SecondQuestionData> datas;
   private QuestionInfoAdapter.InfoClickListener listener;

   public QuestionInfoAdapter(Context var1, List<SecondQuestionData> var2) {
   }

   public int getCount() {
      return 0;
   }

   public Object getItem(int var1) {
      return null;
   }

   public long getItemId(int var1) {
      return (long)var1;
   }

   public View getView(int var1, View var2, ViewGroup var3) {
      return null;
   }

   public void setOnInfoClickListener(QuestionInfoAdapter.InfoClickListener var1) {
   }

   public interface InfoClickListener {
      void onClick(int var1);
   }

   class ViewHolder {
      private ImageView circle;
      private LinearLayout layout;
      private TextView question;
      final QuestionInfoAdapter this$0;

      ViewHolder(QuestionInfoAdapter var1) {
      }
   }
}
