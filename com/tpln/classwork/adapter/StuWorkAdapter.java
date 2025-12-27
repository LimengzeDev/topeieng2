package com.tpln.classwork.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.classwork.entities.ETIChildBean;
import com.tpln.classwork.entities.StuWorkBean;
import java.util.ArrayList;

public class StuWorkAdapter extends Adapter<ViewHolder> {
    private static final int ITEM_TYPE_BOOK = 2;
    private static final int ITEM_TYPE_EAR = 1;
    private static final int ITEM_TYPE_ETI = 0;
    private final Context mContext;
    private final ArrayList<StuWorkBean> mTotalList;
    private OnETIClickListener onETIClickListener;

    /* renamed from: com.tpln.classwork.adapter.StuWorkAdapter$1 */
    class AnonymousClass1 implements OnClickListener {
        final /* synthetic */ StuWorkAdapter this$0;
        final /* synthetic */ ETIChildBean val$etiBean;

        AnonymousClass1(StuWorkAdapter stuWorkAdapter, ETIChildBean eTIChildBean) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    static class BHolder extends ViewHolder {
        private final FrameLayout flRoot;
        private final RecyclerView workRv;

        public BHolder(@NonNull View view) {
        }
    }

    static class EHolder extends ViewHolder {
        private final RecyclerView earRv;
        private final FrameLayout rlRoot;

        public EHolder(@NonNull View view) {
        }
    }

    public interface OnETIClickListener {
        void onEtiItemClick(ETIChildBean eTIChildBean);
    }

    static class THolder extends ViewHolder {
        private final ConstraintLayout clContent;
        private final TextView homeworkNumTv;
        private final TextView homeworkTitleTv;
        private final TextView homeworkTypeTv;
        private final ImageView ivPlay;
        private final ImageView toCompleteIv;
        private final TextView toCompleteTv;
        private final TextView tvClassroomMode;
        private final TextView tvStudyMode;

        public THolder(@NonNull View view) {
        }
    }

    public StuWorkAdapter(Context context) {
    }

    public int getItemCount() {
        return 0;
    }

    public int getItemViewType(int i) {
        return 0;
    }

    @SuppressLint({"DefaultLocale"})
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
    }

    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return null;
    }

    public void setData(ArrayList<StuWorkBean> arrayList) {
    }

    public void setOnETIClickListener(OnETIClickListener onETIClickListener) {
    }
}