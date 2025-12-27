package com.tpln.enbook;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.enbook.databinding.EnbookListActivityLayoutBinding;
import com.tpln.enbook.readBook.adapter.ViewPagerAdapter;
import com.tpln.mvvm.activity.StateLessActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\tH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/tpln/enbook/BookListActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/enbook/databinding/EnbookListActivityLayoutBinding;", "()V", "viewPagerAdapter", "Lcom/tpln/enbook/readBook/adapter/ViewPagerAdapter;", "getLayoutId", "", "initArgus", "", "initData", "initObserve", "initView", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "书籍功能列表", path = "/enBookARouterTest/list")
/* compiled from: BookListActivity.kt */
public final class BookListActivity extends StateLessActivity<EnbookListActivityLayoutBinding> {
    @Nullable
    private ViewPagerAdapter viewPagerAdapter;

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
}