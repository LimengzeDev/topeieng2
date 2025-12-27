package com.tope365.readapp.maincomponent.cinema;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tope365.readapp.maincomponent.cinema.adapter.FilmHistoryAdapter;
import com.tope365.readapp.maincomponent.cinema.bean.Film;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.refactor.databinding.ActivityFilmHistoryBinding;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0006\u0010\u001a\u001a\u00020\u001bR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/tope365/readapp/maincomponent/cinema/FilmHistoryActivity;", "Lcom/tope365/readapp/maincomponent/cinema/BaseWeekFilmActivity;", "Lcom/tpln/refactor/databinding/ActivityFilmHistoryBinding;", "Lcom/tope365/readapp/maincomponent/cinema/bean/Film;", "()V", "mFilmAdapter", "Lcom/tope365/readapp/maincomponent/cinema/adapter/FilmHistoryAdapter;", "getMFilmAdapter", "()Lcom/tope365/readapp/maincomponent/cinema/adapter/FilmHistoryAdapter;", "setMFilmAdapter", "(Lcom/tope365/readapp/maincomponent/cinema/adapter/FilmHistoryAdapter;)V", "selectFilms", "", "getSelectFilms", "()Ljava/util/List;", "setSelectFilms", "(Ljava/util/List;)V", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "getEmptyText", "", "getLayoutId", "initView", "", "isShowBottom", "", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "历史记录", path = "/maincomponent/filmhistory")
/* compiled from: FilmHistoryActivity.kt */
public final class FilmHistoryActivity extends BaseWeekFilmActivity<ActivityFilmHistoryBinding, Film> {
    @NotNull
    private List<Film> j;
    @NotNull
    private FilmHistoryAdapter k;

    @NotNull
    public final FilmHistoryAdapter E() {
        return null;
    }

    public final boolean F() {
        return false;
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    @NotNull
    public XRecyclerView bindXRecyclerView() {
        return null;
    }

    public int getEmptyText() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initView() {
    }
}