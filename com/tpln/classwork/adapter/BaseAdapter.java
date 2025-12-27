package com.tpln.classwork.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tpln.classword.databinding.FootviewBinding;
import java.util.List;

public class BaseAdapter<T> extends Adapter<ViewHolder> {
   protected static final int LOAD_COMPLETE = 100;
   public static final int LOAD_EMPTY_FOOTER = 103;
   public static final int LOAD_ING = 101;
   public static final int LOAD_OTHERS = 104;
   public static final int LOAD_OVER = 102;
   protected static final int TYPE_FOOTER = 1;
   protected static final int TYPE_NORMAL = 0;
   protected BaseAdapter.OnItemDeleteClickListener<T> deleteClickListener;
   protected LayoutInflater inflater;
   protected int loadType;
   public Context mContext;
   protected List<T> mDatas;
   protected BaseAdapter.OnItemClickListener<T> onItemClickListener;

   public BaseAdapter(Context var1) {
   }

   public BaseAdapter(Context var1, List<T> var2) {
   }

   public int currentLoadType() {
      return 0;
   }

   public List<T> getDatas() {
      return null;
   }

   public T getIndexEntity(int var1) {
      return null;
   }

   public int getItemCount() {
      return 0;
   }

   public int getItemViewType(int var1) {
      return 0;
   }

   public T getLastEntity() {
      return null;
   }

   public void onBindViewHolder(ViewHolder var1, int var2) {
   }

   public ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      return null;
   }

   public void setDatas(int var1, List<T> var2) {
   }

   public void setDatas(List<T> var1) {
   }

   public void setDeleteClickListener(BaseAdapter.OnItemDeleteClickListener var1) {
   }

   public void setOnItemClickListener(BaseAdapter.OnItemClickListener var1) {
   }

   public void showLoadding() {
   }

   public static class FootLoadHolder extends ViewHolder {
      public FootviewBinding binding;

      public FootLoadHolder(View var1) {
      }
   }

   public interface OnItemClickListener<T> {
      void onItemClickListener(int var1, T var2);
   }

   public interface OnItemDeleteClickListener<T> {
      void onItemDeleteClickListener(int var1, T var2);
   }
}
