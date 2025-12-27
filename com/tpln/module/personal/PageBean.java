package com.tpln.module.personal

class PageBean<T>(total: Int, pageSize: Int, size: Int, list: List<Any>?) {
   public final val list: List<Any>?
   public final val pageSize: Int
   public final val size: Int
   public final val total: Int

}
