package com.tpln.module.classwork

import android.app.Activity
import android.content.Context
import com.alibaba.android.arouter.facade.annotation.Route
import com.tope365.readapp.plugin.net.PluginViewModel
import com.tpln.classwork.TaskProvider
import com.tpln.classwork.entities.GEVideoInfo
import com.tpln.classwork.entities.TaskInfo
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.network.entity.Result
import com.tpln.plugin_load.bean.PluginBean
import com.tpln.refactor.R.string
import com.tpln.view.databinding.DialogLoadingLayoutBinding
import com.tpln.view.dialog.LoadingDialog
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(path = "/maincomponent/task_impl")
class TaskProviderImpl : TaskProvider {
   public final val mViewModel: PluginViewModel = new PluginViewModel(null, 1, null)


   public open fun init(context: Context?) {
   }

   public open fun toMed(activity: Activity, taskInfo: TaskInfo, geVideoInfo: GEVideoInfo) {
      Intrinsics.g(var1, "activity");
      Intrinsics.g(var2, "taskInfo");
      Intrinsics.g(var3, "geVideoInfo");
      if (!InternationalConfig.getStatus("medModel")) {
         UIExtsKt.toast(var1, string.student_task_no_med_permission);
      } else {
         var var4: LoadingDialog = new LoadingDialog(var1, null, <unrepresentable>.INSTANCE, 2, null);
         var4.setCancelable(false);
         var4.setCanceledOnTouchOutside(false);
         (var4.getBinding() as DialogLoadingLayoutBinding).loadingTv.setText(ResourceUtils.getString(string.loading_resources));
         var4.show();
         this.mViewModel.getPluginByPackage("com.tpln.plugin.grindingears", new Function1<PluginBean, Unit>(var4, var3, var2, var1) {
            final Activity $activity;
            final GEVideoInfo $geVideoInfo;
            final LoadingDialog $mLoadingDialog;
            final TaskInfo $taskInfo;

            public final void invoke(@Nullable PluginBean var1) {
            }
         }, new Function1<Result.Error<PluginBean>, Unit>(var4, var1) {
            final Activity $activity;
            final LoadingDialog $mLoadingDialog;

            public final void invoke(@NotNull Result.Error<PluginBean> var1) {
            }
         });
      }
   }
}
