package com.tpln.view.adapter.adapterHelper

import android.animation.Animator
import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.annotation.LayoutRes
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.DiffUtil.DiffResult
import androidx.recyclerview.widget.DiffUtil.ItemCallback
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.tpln.view.adapter.adapterHelper.animation.BaseAnimation
import com.tpln.view.adapter.adapterHelper.diff.BrvahAsyncDiffer
import com.tpln.view.adapter.adapterHelper.diff.BrvahAsyncDifferConfig
import com.tpln.view.adapter.adapterHelper.listener.BaseListenerImp
import com.tpln.view.adapter.adapterHelper.listener.GridSpanSizeLookup
import com.tpln.view.adapter.adapterHelper.listener.OnItemChildClickListener
import com.tpln.view.adapter.adapterHelper.listener.OnItemChildLongClickListener
import com.tpln.view.adapter.adapterHelper.listener.OnItemClickListener
import com.tpln.view.adapter.adapterHelper.listener.OnItemLongClickListener
import com.tpln.view.adapter.adapterHelper.module.BaseDraggableModule
import com.tpln.view.adapter.adapterHelper.module.BaseLoadMoreModule
import com.tpln.view.adapter.adapterHelper.module.BaseUpFetchModule
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder
import java.lang.ref.WeakReference
import java.util.LinkedHashSet

abstract class BaseQuickAdapter<T, VH extends BaseViewHolder> : Adapter<VH>, BaseQuickAdapterModuleImp, BaseListenerImp {
   @JvmStatic
   public BaseQuickAdapter.Companion Companion = new BaseQuickAdapter.Companion(null);
   @JvmStatic
   public int EMPTY_VIEW = 268436821;
   @JvmStatic
   public int FOOTER_VIEW = 268436275;
   @JvmStatic
   public int HEADER_VIEW = 268435729;
   @JvmStatic
   public int LOAD_MORE_VIEW = 268436002;

   public final var adapterAnimation: BaseAnimation?
      internal final set(value) {
      }

   public final var animationEnable: Boolean
      internal set
   private final val childClickViewIds: LinkedHashSet<Int>
   private final val childLongClickViewIds: LinkedHashSet<Int>
   public final val context: Context
      public final get() {
         return null;
      }

   public final var data: MutableList<Any>
      internal final set(<set-?>) {
      }

   public final val draggableModule: BaseDraggableModule
      public final get() {
         return null;
      }

   public final val emptyLayout: FrameLayout?
      public final get() {
         return null;
      }

   public final val footerLayout: LinearLayout?
      public final get() {
         return null;
      }

   public final val footerLayoutCount: Int
      public final get() {
         return 0;
      }

   public final var footerViewAsFlow: Boolean
      internal set
   public final val footerViewPosition: Int
      public final get() {
         return 0;
      }

   public final var footerWithEmptyEnable: Boolean
      internal set
   public final val headerLayout: LinearLayout?
      public final get() {
         return null;
      }

   public final val headerLayoutCount: Int
      public final get() {
         return 0;
      }

   public final var headerViewAsFlow: Boolean
      internal set
   public final val headerViewPosition: Int
      public final get() {
         return 0;
      }

   public final var headerWithEmptyEnable: Boolean
      internal set
   public final var isAnimationFirstOnly: Boolean
      internal set
   public final var isUseEmpty: Boolean
      internal set
   private final val layoutResId: Int
   public final val loadMoreModule: BaseLoadMoreModule
      public final get() {
         return null;
      }

   private final var mDiffHelper: BrvahAsyncDiffer<Any>?
   private final var mDraggableModule: BaseDraggableModule?
   private final lateinit var mEmptyLayout: FrameLayout
   private final lateinit var mFooterLayout: LinearLayout
   private final lateinit var mHeaderLayout: LinearLayout
   private final var mLastPosition: Int
   internal final var mLoadMoreModule: BaseLoadMoreModule?
   private final var mOnItemChildClickListener: OnItemChildClickListener?
   private final var mOnItemChildLongClickListener: OnItemChildLongClickListener?
   private final var mOnItemClickListener: OnItemClickListener?
   private final var mOnItemLongClickListener: OnItemLongClickListener?
   internal final var mRecyclerView: RecyclerView?
   private final var mSpanSizeLookup: GridSpanSizeLookup?
   private final var mUpFetchModule: BaseUpFetchModule?
   public final var recyclerView: RecyclerView
      public final get() {
         return null;
      }

      public final set(value) {
      }

   public final val upFetchModule: BaseUpFetchModule
      public final get() {
         return null;
      }

   public final lateinit var weakRecyclerView: WeakReference<RecyclerView>

   @JvmOverloads
   open fun BaseQuickAdapter(@LayoutRes var1: Int) {
   }

   @JvmOverloads
   open fun BaseQuickAdapter(@LayoutRes var1: Int, var2: MutableList<T>?) {
   }

   private fun addAnimation(holder: ViewHolder) {
   }

   @JvmStatic
   fun `bindViewClickListener$lambda-13$lambda-12$lambda-11`(var0: BaseViewHolder, var1: BaseQuickAdapter, var2: View): Boolean {
      return false;
   }

   @JvmStatic
   fun `bindViewClickListener$lambda-8$lambda-7`(var0: BaseViewHolder, var1: BaseQuickAdapter, var2: View): Boolean {
      return false;
   }

   private fun checkModule() {
   }

   private fun createBaseGenericKInstance(z: Class<*>, view: View): Any? {
      return null;
   }

   private fun getInstancedGenericKClass(z: Class<*>): Class<*>? {
      return null;
   }

   public fun addChildClickViewIds(viewIds: IntArray) {
   }

   public fun addChildLongClickViewIds(viewIds: IntArray) {
   }

   public open fun addData(position: Int, data: Any) {
   }

   public open fun addData(position: Int, newData: Collection<Any>) {
   }

   public open fun addData(data: Any) {
   }

   public open fun addData(newData: Collection<Any>) {
   }

   override fun addDraggableModule(var1: BaseQuickAdapter<?, ?>): BaseDraggableModule {
      return null;
   }

   @JvmOverloads
   fun addFooterView(var1: View): Int {
      return 0;
   }

   @JvmOverloads
   fun addFooterView(var1: View, var2: Int): Int {
      return 0;
   }

   @JvmOverloads
   public fun addFooterView(view: View, index: Int, orientation: Int): Int {
      return 0;
   }

   @JvmOverloads
   fun addHeaderView(var1: View): Int {
      return 0;
   }

   @JvmOverloads
   fun addHeaderView(var1: View, var2: Int): Int {
      return 0;
   }

   @JvmOverloads
   public fun addHeaderView(view: View, index: Int, orientation: Int): Int {
      return 0;
   }

   override fun addLoadMoreModule(var1: BaseQuickAdapter<?, ?>): BaseLoadMoreModule {
      return null;
   }

   override fun addUpFetchModule(var1: BaseQuickAdapter<?, ?>): BaseUpFetchModule {
      return null;
   }

   protected open fun bindViewClickListener(viewHolder: Any, viewType: Int) {
   }

   protected fun compatibilityDataSizeChanged(size: Int) {
   }

   protected abstract fun convert(holder: Any, item: Any, position: Int) {
   }

   protected open fun convert(holder: Any, item: Any, payloads: List<Any>) {
   }

   protected open fun createBaseViewHolder(view: View): Any {
      return null;
   }

   protected open fun createBaseViewHolder(parent: ViewGroup, layoutResId: Int): Any {
      return null;
   }

   public fun getChildClickViewIds(): LinkedHashSet<Int> {
      return null;
   }

   public fun getChildLongClickViewIds(): LinkedHashSet<Int> {
      return null;
   }

   public open fun getClickDelayTime(): Int {
      return 0;
   }

   protected open fun getDefItemCount(): Int {
      return 0;
   }

   protected open fun getDefItemViewType(position: Int): Int {
      return 0;
   }

   @Deprecated(message = "User getDiffer()", replaceWith = @ReplaceWith(expression = "getDiffer()", imports = []))
   public fun getDiffHelper(): BrvahAsyncDiffer<Any> {
      return null;
   }

   public fun getDiffer(): BrvahAsyncDiffer<Any> {
      return null;
   }

   public open fun getItem(position: Int): Any {
      return null;
   }

   public open fun getItemCount(): Int {
      return 0;
   }

   public open fun getItemId(position: Int): Long {
      return (long)var1;
   }

   public open fun getItemOrNull(position: Int): Any? {
      return null;
   }

   public open fun getItemPosition(item: Any?): Int {
      return 0;
   }

   public open fun getItemViewType(position: Int): Int {
      return 0;
   }

   public fun getOnItemChildClickListener(): OnItemChildClickListener? {
      return null;
   }

   public fun getOnItemChildLongClickListener(): OnItemChildLongClickListener? {
      return null;
   }

   public fun getOnItemClickListener(): OnItemClickListener? {
      return null;
   }

   public fun getOnItemLongClickListener(): OnItemLongClickListener? {
      return null;
   }

   public fun getViewByPosition(position: Int, viewId: Int): View? {
      return null;
   }

   public fun hasEmptyView(): Boolean {
      return false;
   }

   public fun hasFooterLayout(): Boolean {
      return false;
   }

   public fun hasHeaderLayout(): Boolean {
      return false;
   }

   public open fun isClickShowTips(): Boolean {
      return false;
   }

   protected open fun isFixedViewType(type: Int): Boolean {
      return false;
   }

   public open fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
   }

   public open fun onBindViewHolder(holder: Any, position: Int) {
   }

   public open fun onBindViewHolder(holder: Any, position: Int, payloads: MutableList<Any>) {
   }

   protected open fun onCreateDefViewHolder(parent: ViewGroup, viewType: Int): Any {
      return null;
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Any {
      return null;
   }

   public open fun onDetachedFromRecyclerView(recyclerView: RecyclerView) {
   }

   protected open fun onItemViewHolderCreated(viewHolder: Any, viewType: Int) {
   }

   public open fun onViewAttachedToWindow(holder: Any) {
   }

   @Deprecated(message = "Please use removeAt()", replaceWith = @ReplaceWith(expression = "removeAt(position)", imports = []))
   public open fun remove(position: Int) {
   }

   public open fun remove(data: Any) {
   }

   public fun removeAllFooterView() {
   }

   public fun removeAllHeaderView() {
   }

   public open fun removeAt(position: Int) {
   }

   public fun removeEmptyView() {
   }

   public fun removeFooterView(footer: View) {
   }

   public fun removeHeaderView(header: View) {
   }

   @Deprecated(message = "Please use setData()", replaceWith = @ReplaceWith(expression = "setData(newData)", imports = []))
   public open fun replaceData(newData: Collection<Any>) {
   }

   public fun setAnimationWithDefault(animationType: com.tpln.view.adapter.adapterHelper.BaseQuickAdapter.AnimationType) {
   }

   public open fun setData(index: Int, data: Any) {
   }

   public fun setDiffCallback(diffCallback: ItemCallback<Any>) {
   }

   public fun setDiffConfig(config: BrvahAsyncDifferConfig<Any>) {
   }

   public open fun setDiffNewData(diffResult: DiffResult, list: MutableList<Any>) {
   }

   public open fun setDiffNewData(list: MutableList<Any>?) {
   }

   public fun setEmptyView(layoutResId: Int) {
   }

   public fun setEmptyView(emptyView: View) {
   }

   @JvmOverloads
   fun setFooterView(var1: View): Int {
      return 0;
   }

   @JvmOverloads
   fun setFooterView(var1: View, var2: Int): Int {
      return 0;
   }

   @JvmOverloads
   public fun setFooterView(view: View, index: Int, orientation: Int): Int {
      return 0;
   }

   protected open fun setFullSpan(holder: ViewHolder) {
   }

   public override fun setGridSpanSizeLookup(spanSizeLookup: GridSpanSizeLookup?) {
   }

   @JvmOverloads
   fun setHeaderView(var1: View): Int {
      return 0;
   }

   @JvmOverloads
   fun setHeaderView(var1: View, var2: Int): Int {
      return 0;
   }

   @JvmOverloads
   public fun setHeaderView(view: View, index: Int, orientation: Int): Int {
      return 0;
   }

   public open fun setList(list: Collection<Any>?) {
   }

   @Deprecated(message = "Please use setNewInstance(), This method will be removed in the next version", replaceWith = @ReplaceWith(expression = "setNewInstance(data)", imports = []))
   public open fun setNewData(data: MutableList<Any>?) {
   }

   public open fun setNewInstance(list: MutableList<Any>?) {
   }

   protected open fun setOnItemChildClick(v: View, position: Int) {
   }

   public override fun setOnItemChildClickListener(listener: OnItemChildClickListener?) {
   }

   protected open fun setOnItemChildLongClick(v: View, position: Int): Boolean {
      return false;
   }

   public override fun setOnItemChildLongClickListener(listener: OnItemChildLongClickListener?) {
   }

   protected open fun setOnItemClick(v: View, position: Int) {
   }

   public override fun setOnItemClickListener(listener: OnItemClickListener?) {
   }

   protected open fun setOnItemLongClick(v: View, position: Int): Boolean {
      return false;
   }

   public override fun setOnItemLongClickListener(listener: OnItemLongClickListener?) {
   }

   protected open fun startAnim(anim: Animator, index: Int) {
   }

   enum class AnimationType {
      @JvmStatic
      AlphaIn,
      @JvmStatic
      ScaleIn,
      @JvmStatic
      SlideInBottom,
      @JvmStatic
      SlideInLeft,
      @JvmStatic
      SlideInRight;
      @JvmStatic
      private BaseQuickAdapter.AnimationType[] $VALUES = $values();

   }

   companion object Companion private constructor() {
      public const val EMPTY_VIEW: Int
      public const val FOOTER_VIEW: Int
      public const val HEADER_VIEW: Int
      public const val LOAD_MORE_VIEW: Int

   }
}
