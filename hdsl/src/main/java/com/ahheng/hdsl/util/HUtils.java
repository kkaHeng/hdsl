/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

// 框架工具类
public class HUtils {

    // 参数类型
    private final static Class<?>[][] paramTypes = {
        {Context.class, AttributeSet.class, int.class, int.class},
        {Context.class, AttributeSet.class, int.class},
        {Context.class, AttributeSet.class},
        {Context.class}
    };

    // 创建 View
    public static <T extends View> T create(Class<T> clazz, Context ctx) {
        return create(clazz, ctx, null, 0, 0);
    }

    // 创建 View
    public static <T extends View> T create(Class<T> clazz, Context ctx, AttributeSet attrs) {
        return create(clazz, ctx, attrs, 0, 0);
    }

    // 创建 View
    public static <T extends View> T create(Class<T> clazz, Context ctx, AttributeSet attrs, int defStyleAttr) {
        return create(clazz, ctx, attrs, defStyleAttr, 0);
    }

    // 创建 View
    @SuppressWarnings("unchecked")
    public static <T extends View> T create(Class<T> clazz, Context ctx, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        if (ctx == null) {
            throw new IllegalArgumentException("无法利用空气创建组件");
        }
        if (clazz == null) {
            throw new IllegalArgumentException("空气不能作为组件类型");
        }

        // 按优先级尝试 View 常见的构造函数：
        Object[][] args = {
            {ctx, attrs, defStyleAttr, defStyleRes},
            {ctx, attrs, defStyleAttr},
            {ctx, attrs},
            {ctx}
        };
        NoSuchMethodException lastNotFound = null;
        // 给的参数越完整，起点越靠前：只有 defStyleRes 也会用到四参构造
        int i = 0;
        if (defStyleRes == 0) {
            i = defStyleAttr == 0 ? 2 : 1;
        }
        for (; i < paramTypes.length; i++) {
            try {
                Constructor<T> ctor = (Constructor<T>) findConstructor(clazz, paramTypes[i]);
                return ctor.newInstance(args[i]);
            } catch (NoSuchMethodException e) {
                lastNotFound = e; // 换下一种构造继续尝试
            } catch (InstantiationException e) {
                throw new IllegalArgumentException(
                        "无法创建 " + clazz.getName(), e);
            } catch (IllegalAccessException e) {
                throw new IllegalArgumentException(
                        "无法访问 " + clazz.getName(), e);
            } catch (InvocationTargetException e) {
                // 构造函数内部抛出的异常，解开一层再抛，避免把 target 异常藏起来
                Throwable cause = e.getCause() != null ? e.getCause() : e;
                throw new IllegalArgumentException(
                        "创建 " + clazz.getName() + " 时遇到问题", cause);
            } catch (SecurityException e) {
                throw new IllegalArgumentException(
                        "无法创建 " + clazz.getName(), e);
            }
        }

        throw new IllegalArgumentException(
                "找不到能用的构造方法 " + clazz.getName(), lastNotFound);
    }

    // 查找构造方法
    private static Constructor<?> findConstructor(Class<?> clazz, Class<?>... paramTypes)
            throws NoSuchMethodException {
        try {
            return clazz.getConstructor(paramTypes);
        } catch (NoSuchMethodException e) {
            Constructor<?> ctor = clazz.getDeclaredConstructor(paramTypes);
            ctor.setAccessible(true);
            return ctor;
        }
    }
}
