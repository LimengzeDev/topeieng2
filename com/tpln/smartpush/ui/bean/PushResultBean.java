package com.tpln.smartpush.ui.bean

import kotlin.jvm.internal.Intrinsics

data class PushResultBean(age_group: String,
   age_scope: String,
   level_group: String,
   level_scope: String,
   module: String,
   module_type: Int,
   pass_number: Int,
   pass_upper_number: String,
   remark: String,
   rule_id: String,
   studentId: String,
   time_long: String,
   upper_time: String,
   recommendMode: Int,
   isSkipButton: Int,
   isPlannerUser: Int
) {
   public final val age_group: String
   public final val age_scope: String
   public final val isPlannerUser: Int
   public final val isSkipButton: Int
   public final val level_group: String
   public final val level_scope: String
   public final val module: String
   public final val module_type: Int
   public final val pass_number: Int
   public final val pass_upper_number: String
   public final val recommendMode: Int
   public final val remark: String
   public final val rule_id: String
   public final val studentId: String
   public final val time_long: String
   public final val upper_time: String

   init {
      Intrinsics.g(var1, "age_group");
      Intrinsics.g(var2, "age_scope");
      Intrinsics.g(var3, "level_group");
      Intrinsics.g(var4, "level_scope");
      Intrinsics.g(var5, "module");
      Intrinsics.g(var8, "pass_upper_number");
      Intrinsics.g(var9, "remark");
      Intrinsics.g(var10, "rule_id");
      Intrinsics.g(var11, "studentId");
      Intrinsics.g(var12, "time_long");
      Intrinsics.g(var13, "upper_time");
      super();
      this.age_group = var1;
      this.age_scope = var2;
      this.level_group = var3;
      this.level_scope = var4;
      this.module = var5;
      this.module_type = var6;
      this.pass_number = var7;
      this.pass_upper_number = var8;
      this.remark = var9;
      this.rule_id = var10;
      this.studentId = var11;
      this.time_long = var12;
      this.upper_time = var13;
      this.recommendMode = var14;
      this.isSkipButton = var15;
      this.isPlannerUser = var16;
   }

   public operator fun component1(): String {
      return this.age_group;
   }

   public operator fun component10(): String {
      return this.rule_id;
   }

   public operator fun component11(): String {
      return this.studentId;
   }

   public operator fun component12(): String {
      return this.time_long;
   }

   public operator fun component13(): String {
      return this.upper_time;
   }

   public operator fun component14(): Int {
      return this.recommendMode;
   }

   public operator fun component15(): Int {
      return this.isSkipButton;
   }

   public operator fun component16(): Int {
      return this.isPlannerUser;
   }

   public operator fun component2(): String {
      return this.age_scope;
   }

   public operator fun component3(): String {
      return this.level_group;
   }

   public operator fun component4(): String {
      return this.level_scope;
   }

   public operator fun component5(): String {
      return this.module;
   }

   public operator fun component6(): Int {
      return this.module_type;
   }

   public operator fun component7(): Int {
      return this.pass_number;
   }

   public operator fun component8(): String {
      return this.pass_upper_number;
   }

   public operator fun component9(): String {
      return this.remark;
   }

   public fun copy(
      age_group: String,
      age_scope: String,
      level_group: String,
      level_scope: String,
      module: String,
      module_type: Int,
      pass_number: Int,
      pass_upper_number: String,
      remark: String,
      rule_id: String,
      studentId: String,
      time_long: String,
      upper_time: String,
      recommendMode: Int,
      isSkipButton: Int,
      isPlannerUser: Int
   ): PushResultBean {
      Intrinsics.g(var1, "age_group");
      Intrinsics.g(var2, "age_scope");
      Intrinsics.g(var3, "level_group");
      Intrinsics.g(var4, "level_scope");
      Intrinsics.g(var5, "module");
      Intrinsics.g(var8, "pass_upper_number");
      Intrinsics.g(var9, "remark");
      Intrinsics.g(var10, "rule_id");
      Intrinsics.g(var11, "studentId");
      Intrinsics.g(var12, "time_long");
      Intrinsics.g(var13, "upper_time");
      return new PushResultBean(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is PushResultBean) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.age_group, var1.age_group)) {
            return false;
         } else if (!Intrinsics.b(this.age_scope, var1.age_scope)) {
            return false;
         } else if (!Intrinsics.b(this.level_group, var1.level_group)) {
            return false;
         } else if (!Intrinsics.b(this.level_scope, var1.level_scope)) {
            return false;
         } else if (!Intrinsics.b(this.module, var1.module)) {
            return false;
         } else if (this.module_type != var1.module_type) {
            return false;
         } else if (this.pass_number != var1.pass_number) {
            return false;
         } else if (!Intrinsics.b(this.pass_upper_number, var1.pass_upper_number)) {
            return false;
         } else if (!Intrinsics.b(this.remark, var1.remark)) {
            return false;
         } else if (!Intrinsics.b(this.rule_id, var1.rule_id)) {
            return false;
         } else if (!Intrinsics.b(this.studentId, var1.studentId)) {
            return false;
         } else if (!Intrinsics.b(this.time_long, var1.time_long)) {
            return false;
         } else if (!Intrinsics.b(this.upper_time, var1.upper_time)) {
            return false;
         } else if (this.recommendMode != var1.recommendMode) {
            return false;
         } else if (this.isSkipButton != var1.isSkipButton) {
            return false;
         } else {
            return this.isPlannerUser == var1.isPlannerUser;
         }
      }
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     (
                                                                              (
                                                                                       (
                                                                                                (
                                                                                                         (
                                                                                                                  (
                                                                                                                           (
                                                                                                                                    this.age_group.hashCode()
                                                                                                                                          * 31
                                                                                                                                       + this.age_scope
                                                                                                                                          .hashCode()
                                                                                                                                 )
                                                                                                                                 * 31
                                                                                                                              + this.level_group.hashCode()
                                                                                                                        )
                                                                                                                        * 31
                                                                                                                     + this.level_scope.hashCode()
                                                                                                               )
                                                                                                               * 31
                                                                                                            + this.module.hashCode()
                                                                                                      )
                                                                                                      * 31
                                                                                                   + this.module_type
                                                                                             )
                                                                                             * 31
                                                                                          + this.pass_number
                                                                                    )
                                                                                    * 31
                                                                                 + this.pass_upper_number.hashCode()
                                                                           )
                                                                           * 31
                                                                        + this.remark.hashCode()
                                                                  )
                                                                  * 31
                                                               + this.rule_id.hashCode()
                                                         )
                                                         * 31
                                                      + this.studentId.hashCode()
                                                )
                                                * 31
                                             + this.time_long.hashCode()
                                       )
                                       * 31
                                    + this.upper_time.hashCode()
                              )
                              * 31
                           + this.recommendMode
                     )
                     * 31
                  + this.isSkipButton
            )
            * 31
         + this.isPlannerUser;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("PushResultBean(age_group=");
      var1.append(this.age_group);
      var1.append(", age_scope=");
      var1.append(this.age_scope);
      var1.append(", level_group=");
      var1.append(this.level_group);
      var1.append(", level_scope=");
      var1.append(this.level_scope);
      var1.append(", module=");
      var1.append(this.module);
      var1.append(", module_type=");
      var1.append(this.module_type);
      var1.append(", pass_number=");
      var1.append(this.pass_number);
      var1.append(", pass_upper_number=");
      var1.append(this.pass_upper_number);
      var1.append(", remark=");
      var1.append(this.remark);
      var1.append(", rule_id=");
      var1.append(this.rule_id);
      var1.append(", studentId=");
      var1.append(this.studentId);
      var1.append(", time_long=");
      var1.append(this.time_long);
      var1.append(", upper_time=");
      var1.append(this.upper_time);
      var1.append(", recommendMode=");
      var1.append(this.recommendMode);
      var1.append(", isSkipButton=");
      var1.append(this.isSkipButton);
      var1.append(", isPlannerUser=");
      var1.append(this.isPlannerUser);
      var1.append(')');
      return var1.toString();
   }
}
