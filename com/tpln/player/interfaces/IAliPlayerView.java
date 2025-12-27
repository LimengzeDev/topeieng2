package com.tpln.player.interfaces

import com.aliyun.player.bean.InfoBean

interface IAliPlayerView : IPlayerView {
   public abstract fun onInfo(infoBean: InfoBean) {
   }
}
