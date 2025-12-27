package com.tpln.view.adapter.adapterHelper.diff;

import android.os.Handler;
import androidx.recyclerview.widget.DiffUtil.DiffResult;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001/B%\u0012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u001b\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00132\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J%\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00028\u00002\b\u0010\u001f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010 J\u0006\u0010!\u001a\u00020\u0013J(\u0010\"\u001a\u00020\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J \u0010(\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u0013\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u000e\u0010,\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000eJ\u0014\u0010-\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\nJ$\u0010.\u001a\u00020\u00132\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0007R\u0018\u0010\u0003\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDiffer;", "T", "Lcom/tpln/view/adapter/adapterHelper/diff/DifferImp;", "adapter", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "config", "Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDifferConfig;", "(Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDifferConfig;)V", "mListeners", "", "Lcom/tpln/view/adapter/adapterHelper/diff/ListChangeListener;", "mMainThreadExecutor", "Ljava/util/concurrent/Executor;", "mMaxScheduledGeneration", "", "mUpdateCallback", "Landroidx/recyclerview/widget/ListUpdateCallback;", "sMainThreadExecutor", "addData", "", "data", "(Ljava/lang/Object;)V", "index", "(ILjava/lang/Object;)V", "addList", "list", "", "addListListener", "listener", "changeData", "newData", "payload", "(ILjava/lang/Object;Ljava/lang/Object;)V", "clearAllListListener", "latchList", "newList", "diffResult", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "commitCallback", "Ljava/lang/Runnable;", "onCurrentListChanged", "previousList", "remove", "t", "removeAt", "removeListListener", "submitList", "MainThreadExecutor", "view_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: BrvahAsyncDiffer.kt */
public final class BrvahAsyncDiffer<T> implements DifferImp<T> {
    @NotNull
    private final BaseQuickAdapter<T, ?> adapter;
    @NotNull
    private final BrvahAsyncDifferConfig<T> config;
    @NotNull
    private final List<ListChangeListener<T>> mListeners;
    @NotNull
    private Executor mMainThreadExecutor;
    private int mMaxScheduledGeneration;
    @NotNull
    private final ListUpdateCallback mUpdateCallback;
    @NotNull
    private final Executor sMainThreadExecutor;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDiffer$MainThreadExecutor;", "Ljava/util/concurrent/Executor;", "()V", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "execute", "", "command", "Ljava/lang/Runnable;", "view_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: BrvahAsyncDiffer.kt */
    private static final class MainThreadExecutor implements Executor {
        @NotNull
        private final Handler mHandler;

        public void execute(@NotNull Runnable runnable) {
        }

        @NotNull
        public final Handler getMHandler() {
            return null;
        }
    }

    public BrvahAsyncDiffer(@NotNull BaseQuickAdapter<T, ?> baseQuickAdapter, @NotNull BrvahAsyncDifferConfig<T> brvahAsyncDifferConfig) {
    }

    public static /* synthetic */ void a(BrvahAsyncDiffer brvahAsyncDiffer, int i, List list, DiffResult diffResult, Runnable runnable) {
    }

    public static /* synthetic */ void b(BrvahAsyncDiffer brvahAsyncDiffer, List list, List list2, int i, Runnable runnable) {
    }

    private final void latchList(List<T> list, DiffResult diffResult, Runnable runnable) {
    }

    private final void onCurrentListChanged(List<? extends T> list, Runnable runnable) {
    }

    public static /* synthetic */ void submitList$default(BrvahAsyncDiffer brvahAsyncDiffer, List list, Runnable runnable, int i, Object obj) {
    }

    /* renamed from: submitList$lambda-1 */
    private static final void m477submitList$lambda-1(BrvahAsyncDiffer brvahAsyncDiffer, List list, List list2, int i, Runnable runnable) {
    }

    /* renamed from: submitList$lambda-1$lambda-0 */
    private static final void m478submitList$lambda-1$lambda-0(BrvahAsyncDiffer brvahAsyncDiffer, int i, List list, DiffResult diffResult, Runnable runnable) {
    }

    public final void addData(int i, T t) {
    }

    public final void addData(T t) {
    }

    public final void addList(@Nullable List<? extends T> list) {
    }

    public void addListListener(@NotNull ListChangeListener<T> listChangeListener) {
    }

    public final void changeData(int i, T t, @Nullable T t2) {
    }

    public final void clearAllListListener() {
    }

    public final void remove(T t) {
    }

    public final void removeAt(int i) {
    }

    public final void removeListListener(@NotNull ListChangeListener<T> listChangeListener) {
    }

    @JvmOverloads
    public final void submitList(@Nullable List<T> list) {
    }

    @JvmOverloads
    public final void submitList(@Nullable List<T> list, @Nullable Runnable runnable) {
    }
}