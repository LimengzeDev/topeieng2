package com.tpln.dailystory.activity;

import android.annotation.SuppressLint;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.dailystory.databinding.ItemStoryFavoriteBinding;
import com.tpln.dailystory.model.StoryInfo;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/tpln/dailystory/activity/StoryFavoriteListActivity$adapter$2$1", "invoke", "()Lcom/tpln/dailystory/activity/StoryFavoriteListActivity$adapter$2$1;"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: StoryFavoriteListActivity.kt */
final class StoryFavoriteListActivity$adapter$2 extends Lambda implements Function0<AnonymousClass1> {
    final /* synthetic */ StoryFavoriteListActivity this$0;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0017¨\u0006\n"}, d2 = {"com/tpln/dailystory/activity/StoryFavoriteListActivity$adapter$2$1", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/dailystory/model/StoryInfo;", "Lcom/tpln/dailystory/databinding/ItemStoryFavoriteBinding;", "bindOtherViewIfNeed", "", "binding", "t", "position", "", "dailystory_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: StoryFavoriteListActivity.kt */
    /* renamed from: com.tpln.dailystory.activity.StoryFavoriteListActivity$adapter$2$1 */
    public static final class AnonymousClass1 extends BaseRVSimpleAdapter<StoryInfo, ItemStoryFavoriteBinding> {
        final /* synthetic */ StoryFavoriteListActivity this$0;

        AnonymousClass1(StoryFavoriteListActivity storyFavoriteListActivity, int i) {
        }

        public static /* synthetic */ void a(StoryFavoriteListActivity storyFavoriteListActivity, StoryInfo storyInfo, int i, View view) {
        }

        @SensorsDataInstrumented
        /* renamed from: bindOtherViewIfNeed$lambda-0 */
        private static final void m109bindOtherViewIfNeed$lambda-0(StoryFavoriteListActivity storyFavoriteListActivity, StoryInfo storyInfo, int i, View view) {
        }

        @SuppressLint({"SetTextI18n"})
        public void bindOtherViewIfNeed(@NotNull ItemStoryFavoriteBinding itemStoryFavoriteBinding, @NotNull StoryInfo storyInfo, int i) {
        }
    }

    StoryFavoriteListActivity$adapter$2(StoryFavoriteListActivity storyFavoriteListActivity) {
    }

    public final AnonymousClass1 invoke() {
        return null;
    }
}