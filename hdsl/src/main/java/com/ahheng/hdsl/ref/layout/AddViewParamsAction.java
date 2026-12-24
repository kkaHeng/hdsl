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

// 添加控件操作。布局参数版
// 组合：
// addView(View, LayoutParams)
// addView(View, LayoutParams, Method)
// addView(Class, LayoutParams)
// addView(Class, LayoutParams, Method)
// addView(Component, LayoutParams)
public interface AddViewParamsAction <V extends ViewGroup, T extends AddViewParamsAction<V, T>>
        extends Reference<V>, ReturnMe<V, T>, CtxProvider {

    // 添加一个控件
    default T view(View view, ViewGroup.LayoutParams params) {
        ref().addView(view, params);
        return me();
    }

    // 添加一个控件，并且配置属性
    default <R extends View> T view(R view, ViewGroup.LayoutParams params, Method<RefView<R, ?>> method) {
        Objects.requireNonNull(view, "无法给空气配置属性");
        Objects.requireNonNull(method, "无法执行空气");
        ref().addView(view, params);
        method.call(new RefView<>(view));
        return me();
    }

    // 创建添加一个控件
    default T view(Class<? extends View> clazz, ViewGroup.LayoutParams params) {
        return view(HUtils.create(clazz, ctx()), params);
    }

    // 创建添加一个控件，并且配置属性
    default <R extends View> T view(Class<R> clazz, ViewGroup.LayoutParams params, Method<RefView<R, ?>> method) {
        Objects.requireNonNull(method, "无法执行空气");
        return view(HUtils.create(clazz, ctx()), params, method);
    }

    // 添加一个布局
    default T layout(ViewGroup layout, ViewGroup.LayoutParams params) {
        ref().addView(layout, params);
        return me();
    }

    // 添加一个布局，并且配置属性
    default <R extends ViewGroup> T layout(R layout, ViewGroup.LayoutParams params, Method<RefLayout<R, ?>> method) {
        Objects.requireNonNull(layout, "无法给空气配置属性");
        Objects.requireNonNull(method, "无法执行空气");
        ref().addView(layout, params);
        method.call(new RefLayout<>(layout));
        return me();
    }

    // 创建添加一个布局
    default T layout(Class<? extends ViewGroup> clazz, ViewGroup.LayoutParams params) {
        return layout(HUtils.create(clazz, ctx()), params);
    }

    // 创建添加一个布局，并且配置属性
    default <R extends ViewGroup> T layout(Class<R> clazz, ViewGroup.LayoutParams params, Method<RefLayout<R, ?>> method) {
        Objects.requireNonNull(method, "无法执行空气");
        return layout(HUtils.create(clazz, ctx()), params, method);
    }

    // 添加一个组件并配置属性
    default T add(Component view, ViewGroup.LayoutParams params) {
        // 先挂载，再执行
        ref().addView(view.ref(), params);
        view.get();
        return me();
    }

}
