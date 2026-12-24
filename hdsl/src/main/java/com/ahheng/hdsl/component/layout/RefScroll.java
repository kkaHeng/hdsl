/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.layout;

import android.util.AttributeSet;
import android.widget.ScrollView;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// 滚动布局引用
public class RefScroll<V extends ScrollView, T extends RefScroll<V, T>>
        extends RefFrame<V, T> {

    public RefScroll(V view) {
        super(view);
    }

    // 设置填满视口
    public T fill(boolean fillViewport) {
        ref().setFillViewport(fillViewport);
        return me();
    }

    // 设置填满视口
    public T fill() {
        return fill(true);
    }

    // 设置平滑滚动
    public T smoothScroll(boolean smoothScrollingEnabled) {
        ref().setSmoothScrollingEnabled(smoothScrollingEnabled);
        return me();
    }

    // 设置平滑滚动
    public T smoothScroll() {
        return smoothScroll(true);
    }

    public interface HScroll extends CtxProvider {

        // 直接创建滚动布局并配置
        default Component<ScrollView, RefScroll<ScrollView, ?>> Scroll(Method<RefScroll<ScrollView,?>> md) {
            return Scroll(new ScrollView(ctx()), md);
        }

        // 给定类型创建滚动布局并配置
        default <T extends ScrollView> Component<T, RefScroll<T, ?>> Scroll(Class<T> clazz, Method<RefScroll<T,?>> md) {
            return Scroll(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建滚动布局并配置(+attrs)
        default <T extends ScrollView> Component<T, RefScroll<T, ?>> Scroll(Class<T> clazz, AttributeSet attrs, Method<RefScroll<T,?>> md) {
            return Scroll(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建滚动布局并配置(+attrs,+defStyleAttr)
        default <T extends ScrollView> Component<T, RefScroll<T, ?>> Scroll(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefScroll<T,?>> md) {
            return Scroll(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建滚动布局并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends ScrollView> Component<T, RefScroll<T, ?>> Scroll(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefScroll<T,?>> md) {
            return Scroll(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定滚动布局并配置
        default <T extends ScrollView> Component<T, RefScroll<T, ?>> Scroll(T view, Method<RefScroll<T, ?>> md) {
            return new Component<>(new RefScroll<>(view), md);
        }

    }

}
