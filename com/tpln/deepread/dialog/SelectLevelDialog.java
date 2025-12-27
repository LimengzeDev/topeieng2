package com.tpln.deepread.dialog

import android.content.Context
import com.tpln.deepread.adapter.ChoiceBookAdapter
import com.tpln.deepread.adapter.ChoiceLevelAdapter
import com.tpln.deepread.adapter.ChoiceLevelAreaAdapter
import com.tpln.deepread.bean.BookState
import com.tpln.deepread.bean.DrLevelState
import com.tpln.deepread.bean.Level
import com.tpln.deepread.databinding.DrDialogLevelSelectBinding
import com.tpln.view.dialog.BaseDialog
import java.util.ArrayList

class SelectLevelDialog(context: Context, levelClick: (String) -> Unit, sureClick: (String) -> Unit) : BaseDialog<DrDialogLevelSelectBinding> {
   private final var bookList: MutableList<BookState>
   private final var choiceBookAdapter: ChoiceBookAdapter?
   private final var choiceLevelAdapter: ChoiceLevelAdapter?
   private final var choiceLevelAreaAdapter: ChoiceLevelAreaAdapter?
   private final var intensiveBookId: String
   private final var levelAreaList: MutableList<DrLevelState>
   private final val levelClick: (String) -> Unit
   private final var levelList: MutableList<Level>
   private final val sureClick: (String) -> Unit


   private fun bindLevelData(index: Int) {
   }

   private fun dealLevelAreaList(it: ArrayList<DrLevelState>) {
   }

   public fun bindBookData(list: ArrayList<BookState>) {
   }

   public fun bindLevelAreaData(list: ArrayList<DrLevelState>): SelectLevelDialog {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initView(binding: DrDialogLevelSelectBinding) {
   }

   public open fun initWidthHeight() {
   }

   public fun setDialogBgResource(resourceId: Int): SelectLevelDialog {
      return null;
   }
}
