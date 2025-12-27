package com.tpln.module.orx

import android.app.Activity
import android.content.Context
import android.os.Bundle
import com.alibaba.android.arouter.facade.Postcard
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.tope365.readapp.logincomponent.model.bean.GameModel
import com.tpln.core.router.provider.DubProvider
import com.tpln.core.router.provider.IEtpMatchProvider
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.module.home.HomeViewModel
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.Nullable

@Route(name = "配音组件赛事游戏provider页", path = "/maincomponent/dub/game/etp/provider")
class EtpMathProviderImpl : IEtpMatchProvider {
   public final val dubProvider: DubProvider? by LazyKt.b(<unrepresentable>.INSTANCE)
      public final get() {
         return this.dubProvider$delegate.getValue() as DubProvider;
      }

   private final val mViewModel: HomeViewModel = new HomeViewModel(null, null, 3, null)


   public open fun init(context: Context?) {
   }

   public open fun openRace(gameUrl: String, serviceId: String) {
      Intrinsics.g(var1, "gameUrl");
      Intrinsics.g(var2, "serviceId");
      this.mViewModel.getETPStatus(new Function1<GameModel, Unit>(var1) {
         final java.lang.String $gameUrl;

         public final void invoke(@Nullable GameModel var1) {
         }
      });
   }

   public open fun openTalentShowH5Voice(activity: Activity, url: String, webTitle: String) {
      Intrinsics.g(var1, "activity");
      Intrinsics.g(var2, "url");
      Intrinsics.g(var3, "webTitle");
      RaceJumperKt.toTalentShowH5Voice(var2, var3);
   }

   public open fun openVideo(activity: Activity, isFrom: String, url: String, webTitle: String) {
      Intrinsics.g(var1, "activity");
      Intrinsics.g(var2, "isFrom");
      Intrinsics.g(var3, "url");
      Intrinsics.g(var4, "webTitle");
      RaceJumperKt.toRaceVideo(var2, var3, var4);
   }

   public open fun switchVideo(): Boolean {
      return InternationalConfig.getStatus("oral");
   }

   public open fun toDubBook(activity: Activity) {
      Intrinsics.g(var1, "activity");
      var var2: DubProvider = this.getDubProvider();
      if (var2 != null) {
         var2.matchJumpBook(var1);
      }
   }

   public open fun toDubMain(activity: Activity) {
      Intrinsics.g(var1, "activity");
      var var2: Postcard = ARouter.getInstance().build("/dub/circle/ebookmain");
      var var3: Bundle = new Bundle();
      var3.putBoolean("dub_from_math", true);
      var2.with(var3).navigation();
   }

   public open fun toDubOtherMain(activity: Activity) {
      Intrinsics.g(var1, "activity");
      var var2: Postcard = ARouter.getInstance().build("/dub/circle/ebookothermain");
      var var3: Bundle = new Bundle();
      var3.putBoolean("dub_from_math", true);
      var2.with(var3).navigation();
   }

   public open fun toDubVideo(activity: Activity) {
      Intrinsics.g(var1, "activity");
      var var2: DubProvider = this.getDubProvider();
      if (var2 != null) {
         var2.mathJumpVideo(var1);
      }
   }
}
