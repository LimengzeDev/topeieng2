package com.tpln.module.errorsub.adapter.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tpln.module.errorsub.adapter.QuestionAdapter;

public class ExpandableViewHoldersUtil {
   public static int EXPANDABLE_TYPE_CLOSE;
   public static int EXPANDABLE_TYPE_NULL;
   public static int EXPANDABLE_TYPE_OPEN;

   public static void closeH(QuestionAdapter var0, ViewHolder var1, View var2, boolean var3) {
   }

   public static void openH(QuestionAdapter var0, ViewHolder var1, View var2, boolean var3) {
   }

   public interface Expandable {
      void expand(boolean var1);

      View getExpandView(QuestionAdapter.MainViewHolder var1, int var2, int var3);
   }

   public static class KeepOneH<VH extends ViewHolder & ExpandableViewHoldersUtil.Expandable> {
      private int _opened;
      private QuestionAdapter adapter;

      public void bind(VH var1, int var2, QuestionAdapter var3) {
      }

      public void toggle(VH var1, int var2) {
      }
   }
}
