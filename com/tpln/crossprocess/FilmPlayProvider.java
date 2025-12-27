package com.tpln.crossprocess

import com.alibaba.android.arouter.facade.template.IProvider

interface FilmPlayProvider : IProvider {
   public abstract fun startFilmPlayActivity(seasonId: String, episodeIndex: String, episodeId: String) {
   }
}
