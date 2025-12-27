package com.tpln.crashlib.crash;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tpln.crashlib.tool.OnItemClickListener;
import java.io.File;
import java.util.List;

public class CrashInfoAdapter extends Adapter<ViewHolder> {
   private Context context;
   private List<File> fileList;
   private LayoutInflater layoutInflater;
   private OnItemClickListener mOnItemClickLitener;

   public CrashInfoAdapter(Context var1, List<File> var2) {
   }

   public int getItemCount() {
      return 0;
   }

   public void onBindViewHolder(ViewHolder var1, @SuppressLint({"RecyclerView"}) int var2) {
   }

   public ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      return null;
   }

   public void setOnItemClickLitener(OnItemClickListener var1) {
   }

   public void updateDatas(List<File> var1) {
   }

   static class MyViewHolder extends ViewHolder {
      private TextView tv_path;
      private TextView tv_title;

      public MyViewHolder(View var1) {
      }
   }
}
