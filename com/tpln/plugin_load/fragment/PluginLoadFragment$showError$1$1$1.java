package com.tpln.plugin_load.fragment;

import android.widget.TextView;
import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.plugin_load.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginLoadFragment.kt */
final class PluginLoadFragment$showError$1$1$1 extends Lambda implements Function1<TextView, Unit> {
    final /* synthetic */ Function0<Unit> $click;
    final /* synthetic */ PluginLoadFragment this$0;

    public final void invoke(@NotNull TextView textView) {
        ReflectUtils.g(textView, "it");
        PluginLoadFragment.showLoading$default(this.this$0, R.string.dialog_loading_tips, 0, 2, null);
        Function0 function0 = this.$click;
        if (function0 == null) {
            this.this$0.showPluginView();
        } else {
            function0.invoke();
        }
    }

    PluginLoadFragment$showError$1$1$1(PluginLoadFragment pluginLoadFragment, Function0<Unit> function0) {
        this.this$0 = pluginLoadFragment;
        this.$click = function0;
        super(1);
    }
}