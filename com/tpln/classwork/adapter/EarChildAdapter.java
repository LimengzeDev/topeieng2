package com.tpln.classwork.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.classwork.entities.EarChildBean;
import com.tpln.classwork.entities.StuWorkBean;
import java.util.ArrayList;
import java.util.List;

public class EarChildAdapter extends Adapter<CHolder> {
    private final Context mContext;
    private OnEarCompleteListener onEarCompleteListener;
    private StuWorkBean parentBean;
    private final ArrayList<EarChildBean> subList;

    /* renamed from: com.tpln.classwork.adapter.EarChildAdapter$1 */
    class AnonymousClass1 implements OnClickListener {
        final /* synthetic */ EarChildAdapter this$0;
        final /* synthetic */ EarChildBean val$cBean;

        AnonymousClass1(EarChildAdapter earChildAdapter, EarChildBean earChildBean) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    static class CHolder extends ViewHolder {
        private final ConstraintLayout clContent;
        private final ImageView ivToComplete;
        private final ImageView ivToCompleteArrow;
        private final TextView tvClassroomMode;
        private final TextView tvHomeworkNum;
        private final TextView tvHomeworkTitle;
        private final TextView tvHomeworkType;
        private final TextView tvStudyMode;
        private final TextView tvToComplete;

        public CHolder(@NonNull View view) {
        }
    }

    public interface OnEarCompleteListener {
        void onEarClick(EarChildBean earChildBean);
    }

    public EarChildAdapter(Context context) {
    }

    public void addData(StuWorkBean stuWorkBean, List<EarChildBean> list) {
    }

    public int getItemCount() {
        return 0;
    }

    @SuppressLint({"DefaultLocale"})
    public void onBindViewHolder(@NonNull CHolder cHolder, int i) {
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return null;
    }

    public void setOnEarCompleteListener(OnEarCompleteListener onEarCompleteListener) {
    }
}