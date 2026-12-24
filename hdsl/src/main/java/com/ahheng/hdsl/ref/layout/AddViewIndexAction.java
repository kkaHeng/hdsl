/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.ref.layout;

import android.view.View;
import android.view.ViewGroup;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.ReturnMe;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefLayout;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.ref.Reference;
import com.ahheng.hdsl.util.HUtils;

import java.util.Objects;

// 添加控件操作。索引版
// 组合：
// addView(View, int)
// addView(View, int, Method)
// addView(Class, int)
// addView(Class, int, Method)
// addView(Component, int)
public interface AddViewIndexAction <V extends ViewGroup, T extends AddViewIndexAction<V, T>>
        extends Reference<V>, ReturnMe<V, T>, CtxProvider {

    // 添加一个控件
    default T view(View view, int index) {
        ref().addView(view, index);
        return me();
    }

    // 添加一个控件，并且配置属性
    default <R extends View> T view(R view, int index, Method<RefView<R, ?>> method) {
        Objects.requireNonNull(view, "无法给空气配置属性");
        Objects.requireNonNull(method, "无法执行空气");
        ref().addView(view, index);
        method.call(new RefView<>(view));
        return me();
    }

    // 创建添加一个控件
    default T view(Class<? extends View> clazz, int index) {
        return view(HUtils.create(clazz, ctx()), index);
    }

    // 创建添加一个控件，并且配置属性
    default <R extends View> T view(Class<R> clazz, int index, Method<RefView<R, ?>> method) {
        Objects.requireNonNull(method, "无法执行空气");
        return view(HUtils.create(clazz, ctx()), index, method);
    }

    // 添加一个布局
    default T layout(ViewGroup layout, int index) {
        ref().addView(layout, index);
        return me();
    }

    // 添加一个布局，并且配置属性
    default <R extends ViewGroup> T layout(R layout, int index, Method<RefLayout<R, ?>> method) {
        Objects.requireNonNull(layout, "无法给空气配置属性");
        Objects.requireNonNull(method, "无法执行空气");
        ref().addView(layout, index);
        method.call(new RefLayout<>(layout));
        return me();
    }

    // 创建添加一个布局
    default T layout(Class<? extends ViewGroup> clazz, int index) {
        return layout(HUtils.create(clazz, ctx()), index);
    }

    // 创建添加一个布局，并且配置属性
    default <R extends ViewGroup> T layout(Class<R> clazz, int index, Method<RefLayout<R, ?>> method) {
        Objects.requireNonNull(method, "无法执行空气");
        return layout(HUtils.create(clazz, ctx()), index, method);
    }

    // 添加一个组件并配置属性
    default T add(Component view, int index) {
        // 先挂载，再执行
        ref().addView(view.ref(), index);
        view.get();
        return me();
    }

}
