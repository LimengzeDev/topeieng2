package com.tpln.plugin_load.slient;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.model.PluginInfo;
import com.tpln.plugin_load.R;
import com.tpln.plugin_load.utils.PluginDownloadListener;
import com.tpln.view.dialog.BaseLoadingDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.slient.PluginManager$loadPluginInSDCard$2", f = "PluginManager.kt", i = {0}, l = {413}, m = "invokeSuspend", n = {"dialog"}, s = {"L$0"})
/* compiled from: PluginManager.kt */
final class PluginManager$loadPluginInSDCard$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ String $pluginPackage;
    private /* synthetic */ Object L$0;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PluginDownloadListener access$getDownloadListener;
        BaseLoadingDialog baseLoadingDialog;
        Object d = IntrinsicsKt.d();
        int i = this.label;
        if (i == 0) {
            ResultKt.b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            boolean isPluginInstalled = RePlugin.isPluginInstalled(this.$pluginPackage);
            PluginManager pluginManager = PluginManager.INSTANCE;
            final BaseLoadingDialog access$showLoadingDialogIfNeeded = pluginManager.showLoadingDialogIfNeeded();
            if (StringsKt.t(this.$filePath, ".apk", false, 2, null)) {
                pluginManager.updateDialogText(access$showLoadingDialogIfNeeded, R.string.dialog_decompressing_resources, new String[0]);
                if (new UniqueKeyTreeMap(this.$filePath).exists()) {
                    access$getDownloadListener = pluginManager.getDownloadListener();
                    if (access$getDownloadListener != null) {
                        access$getDownloadListener.onPreload(this.$pluginPackage);
                    }
                    Deferred b = BuildersKt.b(coroutineScope, Dispatchers.b(), null, new PluginManager$loadPluginInSDCard$2$install$1(this.$filePath, null), 2, null);
                    this.L$0 = access$showLoadingDialogIfNeeded;
                    this.label = 1;
                    obj = b.await(this);
                    if (obj == d) {
                        return d;
                    }
                    baseLoadingDialog = access$showLoadingDialogIfNeeded;
                } else {
                    if (isPluginInstalled) {
                        pluginManager.showLoadingDialog(access$showLoadingDialogIfNeeded, R.string.dialog_loading_tips);
                        access$getDownloadListener = pluginManager.getDownloadListener();
                        if (access$getDownloadListener != null) {
                            access$getDownloadListener.onCompleted(this.$pluginPackage);
                        }
                    } else {
                        BuildersKt.d(CoroutineScopeKt.a(Dispatchers.c()), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                            int label;

                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                IntrinsicsKt.d();
                                if (this.label == 0) {
                                    ResultKt.b(obj);
                                    BaseLoadingDialog baseLoadingDialog = access$showLoadingDialogIfNeeded;
                                    if (baseLoadingDialog != null) {
                                        baseLoadingDialog.show("插件安装包不存在！", true);
                                    }
                                    return Unit.a;
                                }
                                throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
                            }

                            @NotNull
                            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                return /* anonymous class already generated */;
                            }

                            @Nullable
                            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                            }
                        }, 3, null);
                    }
                    return Unit.a;
                }
            }
            BuildersKt.d(CoroutineScopeKt.a(Dispatchers.c()), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    IntrinsicsKt.d();
                    if (this.label == 0) {
                        ResultKt.b(obj);
                        BaseLoadingDialog baseLoadingDialog = access$showLoadingDialogIfNeeded;
                        if (baseLoadingDialog != null) {
                            baseLoadingDialog.show("请检查文件格式！", true);
                        }
                        return Unit.a;
                    }
                    throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return /* anonymous class already generated */;
                }

                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                }
            }, 3, null);
            return Unit.a;
        } else if (i == 1) {
            baseLoadingDialog = (BaseLoadingDialog) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
        }
        if (((PluginInfo) obj) != null) {
            PluginManager pluginManager2 = PluginManager.INSTANCE;
            pluginManager2.showLoadingDialog(baseLoadingDialog, R.string.dialog_loading_tips);
            access$getDownloadListener = pluginManager2.getDownloadListener();
            if (access$getDownloadListener != null) {
                access$getDownloadListener.onCompleted(this.$pluginPackage);
            }
        } else {
            BuildersKt.d(CoroutineScopeKt.a(Dispatchers.c()), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    IntrinsicsKt.d();
                    if (this.label == 0) {
                        ResultKt.b(obj);
                        BaseLoadingDialog baseLoadingDialog = baseLoadingDialog;
                        if (baseLoadingDialog != null) {
                            baseLoadingDialog.show("插件安装失败！", true);
                        }
                        return Unit.a;
                    }
                    throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return /* anonymous class already generated */;
                }

                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                }
            }, 3, null);
        }
        return Unit.a;
    }

    PluginManager$loadPluginInSDCard$2(String str, String str2, Continuation<? super PluginManager$loadPluginInSDCard$2> continuation) {
        this.$pluginPackage = str;
        this.$filePath = str2;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PluginManager$loadPluginInSDCard$2 pluginManager$loadPluginInSDCard$2 = new PluginManager$loadPluginInSDCard$2(this.$pluginPackage, this.$filePath, continuation);
        pluginManager$loadPluginInSDCard$2.L$0 = obj;
        return pluginManager$loadPluginInSDCard$2;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PluginManager$loadPluginInSDCard$2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}