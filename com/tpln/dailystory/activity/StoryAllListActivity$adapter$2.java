package com.tpln.dailystory.activity;

import android.annotation.SuppressLint;
import com.tpln.dailystory.databinding.ItemStoryAllBinding;
import com.tpln.dailystory.model.StoryInfo;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/tpln/dailystory/activity/StoryAllListActivity$adapter$2$1", "invoke", "()Lcom/tpln/dailystory/activity/StoryAllListActivity$adapter$2$1;"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: StoryAllListActivity.kt */
final class StoryAllListActivity$adapter$2 extends Lambda implements Function0<AnonymousClass1> {
    final /* synthetic */ StoryAllListActivity this$0;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0017¨\u0006\n"}, d2 = {"com/tpln/dailystory/activity/StoryAllListActivity$adapter$2$1", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/dailystory/model/StoryInfo;", "Lcom/tpln/dailystory/databinding/ItemStoryAllBinding;", "bindOtherViewIfNeed", "", "binding", "t", "position", "", "dailystory_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: StoryAllListActivity.kt */
    /* renamed from: com.tpln.dailystory.activity.StoryAllListActivity$adapter$2$1 */
    public static final class AnonymousClass1 extends BaseRVSimpleAdapter<StoryInfo, ItemStoryAllBinding> {
        final /* synthetic */ StoryAllListActivity this$0;

        AnonymousClass1(StoryAllListActivity storyAllListActivity, int i) {
        }

        @SuppressLint({"SetTextI18n"})
        public void bindOtherViewIfNeed(@NotNull ItemStoryAllBinding itemStoryAllBinding, @NotNull StoryInfo storyInfo, int i) {
        }
    }

    StoryAllListActivity$adapter$2(StoryAllListActivity storyAllListActivity) {
    }

    public final AnonymousClass1 invoke() {
        return null;
    }
}