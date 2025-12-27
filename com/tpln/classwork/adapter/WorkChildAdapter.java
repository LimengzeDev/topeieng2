package com.tpln.classwork.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.classwork.entities.StuWorkBean;
import com.tpln.classwork.entities.WorkChildBean;
import java.util.ArrayList;
import java.util.List;

public class WorkChildAdapter extends Adapter<CHolder> {
    private StuWorkBean parentBean;
    private final ArrayList<WorkChildBean> subList;

    /* renamed from: com.tpln.classwork.adapter.WorkChildAdapter$1 */
    class AnonymousClass1 implements OnClickListener {
        final /* synthetic */ WorkChildAdapter this$0;
        final /* synthetic */ Context val$context;

        AnonymousClass1(WorkChildAdapter workChildAdapter, Context context) {
        }

        @SensorsDataInstrumented
        public void onClick(View view) {
        }
    }

    static class CHolder extends ViewHolder {
        private final ImageView ivArrow;
        private final ImageView ivToComplete;
        private final TextView tvClassroomMode;
        private final TextView tvCompleteTo;
        private final TextView tvHomeworkNum;
        private final TextView tvHomeworkTitle;
        private final TextView tvHomeworkType;
        private final TextView tvStudyMode;

        public CHolder(@NonNull View view) {
        }
    }

    public void addData(StuWorkBean stuWorkBean, List<WorkChildBean> list) {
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
}