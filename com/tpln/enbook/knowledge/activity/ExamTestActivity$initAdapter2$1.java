package com.tpln.enbook.knowledge.activity;

import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tpln.enbook.knowledge.bean.ExamTestModel1.ExerciseListBean;
import com.tpln.enbook.knowledge.helper.DefaultItemTouchHelpCallback.OnItemTouchCallbackListener;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001a\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\nH\u0016¨\u0006\u0010"}, d2 = {"com/tpln/enbook/knowledge/activity/ExamTestActivity$initAdapter2$1", "Lcom/tpln/enbook/knowledge/helper/DefaultItemTouchHelpCallback$OnItemTouchCallbackListener;", "clearView", "", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onMove", "", "srcViewHolder", "srcPosition", "", "targetPosition", "onSelectedChanged", "actionState", "onSwiped", "adapterPosition", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ExamTestActivity.kt */
public final class ExamTestActivity$initAdapter2$1 implements OnItemTouchCallbackListener {
    final /* synthetic */ List<ExerciseListBean> $exerciseList;
    final /* synthetic */ ExamTestActivity this$0;

    ExamTestActivity$initAdapter2$1(List<? extends ExerciseListBean> list, ExamTestActivity examTestActivity) {
    }

    public void clearView(@NotNull ViewHolder viewHolder) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0002
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public boolean onMove(@org.jetbrains.annotations.NotNull androidx.recyclerview.widget.RecyclerView.ViewHolder r4, int r5, int r6) {
        /*
        r3 = this;
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tpln.enbook.knowledge.activity.ExamTestActivity$initAdapter2$1.onMove(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, int):boolean");
    }

    public void onSelectedChanged(@Nullable ViewHolder viewHolder, int i) {
    }

    public void onSwiped(int i) {
    }
}