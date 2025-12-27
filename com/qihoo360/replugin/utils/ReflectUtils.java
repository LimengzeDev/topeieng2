package com.qihoo360.replugin.utils;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

public final class ReflectUtils {
    /* JADX WARNING: Removed duplicated region for block: B:20:? A:{SYNTHETIC, Splitter: B:5:0x000e, ExcHandler: java.lang.NoSuchFieldException (unused java.lang.NoSuchFieldException)} */
    /* JADX WARNING: Missing block: B:21:?, code:
            return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void j(Field field) {
        Validate.a(field != null, "The field must not be null", new Object[0]);
        try {
            if (Modifier.isFinal(field.getModifiers())) {
                Field declaredField = Field.class.getDeclaredField("modifiers");
                int isAccessible = declaredField.isAccessible() ^ 1;
                if (isAccessible != 0) {
                    declaredField.setAccessible(true);
                }
                try {
                    declaredField.setInt(field, field.getModifiers() & -17);
                    if (isAccessible != 0) {
                        declaredField.setAccessible(false);
                    }
                } catch (Throwable th) {
                    if (isAccessible != 0) {
                        declaredField.setAccessible(false);
                    }
                }
            }
        } catch (NoSuchFieldException unused) {
        }
    }

    public static List<Field> a(Class<?> cls) {
        Validate.a(cls != null, "The class must not be null", new Object[0]);
        ArrayList arrayList = new ArrayList();
        Class cls2;
        while (cls2 != null) {
            for (Object add : cls2.getDeclaredFields()) {
                arrayList.add(add);
            }
            cls2 = cls2.getSuperclass();
        }
        return arrayList;
    }

    public static Field c(Class<?> cls, String str) {
        Class cls2 = cls;
        while (cls2 != null) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                k(declaredField, true);
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls2 = cls2.getSuperclass();
            }
        }
        Field field = null;
        for (Class field2 : cls.getInterfaces()) {
            try {
                Field field3 = field2.getField(str);
                Validate.a(field == null, "Reference to field %s is ambiguous relative to %s; a matching field exists on two or more implemented interfaces.", str, cls);
                field = field3;
            } catch (NoSuchFieldException unused2) {
            }
        }
        return field;
    }

    public static Method d(Class<?> cls, String str, Class<?>... clsArr) {
        Class cls2 = cls;
        while (cls2 != null) {
            try {
                Method declaredMethod = cls2.getDeclaredMethod(str, clsArr);
                k(declaredMethod, true);
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
                cls2 = cls2.getSuperclass();
            }
        }
        Method method = null;
        for (Class method2 : cls.getInterfaces()) {
            try {
                Method method3 = method2.getMethod(str, clsArr);
                Validate.a(method == null, "Reference to field %s is ambiguous relative to %s; a matching field exists on two or more implemented interfaces.", str, cls);
                method = method3;
            } catch (NoSuchMethodException unused2) {
            }
        }
        return method;
    }

    public static Object e(ClassLoader classLoader, String str, String str2, Object obj, Class<?>[] clsArr, Object... objArr) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        if (obj == null) {
            return null;
        }
        Class cls = Class.forName(str, false, classLoader);
        if (cls != null) {
            Method method = cls.getMethod(str2, clsArr);
            if (method != null) {
                method.setAccessible(true);
                return method.invoke(obj, objArr);
            }
        }
        return null;
    }

    public static Object f(Class<?> cls, Object obj, String str) throws IllegalAccessException, NoSuchFieldException {
        return h(c(cls, str), obj);
    }

    public static void k(AccessibleObject accessibleObject, boolean z) {
        if (accessibleObject.isAccessible() != z) {
            accessibleObject.setAccessible(z);
        }
    }

    public static void l(Class<?> cls, Object obj, String str, Object obj2) throws NoSuchFieldException, IllegalAccessException {
        n(c(cls, str), obj, obj2);
    }

    public static Class<?> b(String str) throws ClassNotFoundException {
        return Class.forName(str);
    }

    public static Object g(Object obj, String str) throws IllegalAccessException, NoSuchFieldException {
        return f(obj.getClass(), obj, str);
    }

    public static Object h(Field field, Object obj) throws IllegalAccessException {
        return field.get(obj);
    }

    public static Object i(Class<?> cls, String str) throws NoSuchFieldException, IllegalAccessException {
        return f(cls, null, str);
    }

    public static void m(Object obj, String str, Object obj2) throws NoSuchFieldException, IllegalAccessException {
        l(obj.getClass(), obj, str, obj2);
    }

    public static void n(Field field, Object obj, Object obj2) throws IllegalAccessException {
        field.set(obj, obj2);
    }
}