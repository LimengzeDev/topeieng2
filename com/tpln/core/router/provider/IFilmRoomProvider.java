package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface IFilmRoomProvider : IProvider {
   public abstract fun checkFilmRoomDataAndUpload() {
   }
}
