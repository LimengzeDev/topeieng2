package com.tpln.realexam.mba.image;

import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiBarStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.realexam.databinding.TpRealexamActivityImageDetailPagerBinding;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "查看图片页", path = "/mbarealexam/imagePager")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0018\u0019B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016R\u0014\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0000X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\r8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/tpln/realexam/mba/image/ImagePagerActivity;", "Lcom/tpln/mvvm/activity/UiBarStateActivity;", "Lcom/tpln/realexam/databinding/TpRealexamActivityImageDetailPagerBinding;", "()V", "mAdapter", "Lcom/tpln/realexam/mba/image/ImagePagerActivity$ImagePagerAdapter;", "pagerPosition", "", "text", "", "urls", "Ljava/util/ArrayList;", "Lcom/tpln/realexam/mba/image/MbaLocalMediaImg;", "Lkotlin/collections/ArrayList;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initArgus", "", "initData", "initObserve", "initView", "setNavigationBarBgRes", "setTextTitle", "Companion", "ImagePagerAdapter", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ImagePagerActivity.kt */
public final class ImagePagerActivity extends UiBarStateActivity<TpRealexamActivityImageDetailPagerBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    public static final String EXTRA_IMAGE_INDEX = "image_index";
    @NotNull
    public static final String EXTRA_IMAGE_URLS = "image_urls";
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private ImagePagerAdapter mAdapter;
    @Autowired(name = "image_index")
    @JvmField
    public int pagerPosition;
    @NotNull
    private String text;
    @Autowired(name = "image_urls")
    @Nullable
    @JvmField
    public ArrayList<MbaLocalMediaImg> urls;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/tpln/realexam/mba/image/ImagePagerActivity$Companion;", "", "()V", "EXTRA_IMAGE_INDEX", "", "EXTRA_IMAGE_URLS", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: ImagePagerActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0016R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tpln/realexam/mba/image/ImagePagerActivity$ImagePagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "imgList", "Ljava/util/ArrayList;", "Lcom/tpln/realexam/mba/image/MbaLocalMediaImg;", "Lkotlin/collections/ArrayList;", "(Lcom/tpln/realexam/mba/image/ImagePagerActivity;Landroidx/fragment/app/FragmentManager;Ljava/util/ArrayList;)V", "getImgList", "()Ljava/util/ArrayList;", "setImgList", "(Ljava/util/ArrayList;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: ImagePagerActivity.kt */
    private final class ImagePagerAdapter extends FragmentStatePagerAdapter {
        @NotNull
        private ArrayList<MbaLocalMediaImg> imgList;
        final /* synthetic */ ImagePagerActivity this$0;

        public ImagePagerAdapter(@NotNull ImagePagerActivity imagePagerActivity, @NotNull FragmentManager fragmentManager, ArrayList<MbaLocalMediaImg> arrayList) {
        }

        public int getCount() {
            return 0;
        }

        @NotNull
        public final ArrayList<MbaLocalMediaImg> getImgList() {
            return null;
        }

        @NotNull
        public Object getItem(int i) {
            return null;
        }

        public final void setImgList(@NotNull ArrayList<MbaLocalMediaImg> arrayList) {
        }
    }

    public static final /* synthetic */ void access$setText$p(ImagePagerActivity imagePagerActivity, String str) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public int setNavigationBarBgRes() {
        return 0;
    }

    public int setTextTitle() {
        return 0;
    }
}