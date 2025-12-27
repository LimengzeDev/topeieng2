package com.tpln.deepread.adapter.holder;

import android.annotation.SuppressLint;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tpln.deepread.bean.DrSelfRankModel;
import com.tpln.deepread.databinding.DrOptionRankItemBinding;

public class DrOptionItemRankHolder extends ViewHolder {
   public static final int RANK_SIZE = 10;
   public DrOptionRankItemBinding mBinding;

   public DrOptionItemRankHolder(DrOptionRankItemBinding var1) {
   }

   public static int getResourceByBookNum(int var0) {
      return 0;
   }

   public static int getResourceByLevel(int var0) {
      return 0;
   }

   public static Pair<String, String> getSelfAnimResourceByBookNum(int var0) {
      return null;
   }

   @SuppressLint({"SetTextI18n"})
   public void bindData(DrSelfRankModel var1) {
   }
}
