package com.tpln.mvvm.bean

sealed class PageState protected constructor() {
   object LoadMore private constructor() : PageState {
      @JvmStatic
      public PageState.LoadMore INSTANCE = new PageState.LoadMore();

   }

   object Refresh private constructor() : PageState {
      @JvmStatic
      public PageState.Refresh INSTANCE = new PageState.Refresh();

   }

   object Start private constructor() : PageState {
      @JvmStatic
      public PageState.Start INSTANCE = new PageState.Start();

   }
}
