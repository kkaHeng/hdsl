/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.layout;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefLayout;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.util.HUtils;

import java.util.Objects;

// 空布局引用
public class RefFrame<V extends FrameLayout, T extends RefFrame<V, T>>
        extends RefLayout<V, T> {

    public RefFrame(V view) {
        super(view);
    }

    // 设置布局对齐方式
    public T gravity(RefView<?, ?> view, int gravity) {
    	return gravity(Objects.requireNonNull(view, "不能设置空气的布局对齐方式").ref(), gravity);
    }

    // 设置布局对齐方式
    public T gravity(View view, int gravity) {
        Objects.requireNonNull(view, "不能设置空气的布局对齐方式");
        ViewGroup.LayoutParams pms = view.getLayoutParams();
        if (pms == null) {
            pms = new FrameLayout.LayoutParams(-2, -2);
        }
        if (!(pms instanceof FrameLayout.LayoutParams)) {
            throw new IllegalStateException("这个控件的布局参数不是 FrameLayout 的");
        }
        ((FrameLayout.LayoutParams) pms).gravity = gravity;
        view.setLayoutParams(pms);
        return me();
    }

    public interface HFrame extends CtxProvider {

        // 直接创建帧布局并配置
        default Component<FrameLayout, RefFrame<FrameLayout, ?>> Frame(Method<RefFrame<FrameLayout,?>> md) {
            return Frame(new FrameLayout(ctx()), md);
        }

        // 给定类型创建帧布局并配置
        default <T extends FrameLayout> Component<T, RefFrame<T, ?>> Frame(Class<T> clazz, Method<RefFrame<T,?>> md) {
            return Frame(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建帧布局并配置(+attrs)
        default <T extends FrameLayout> Component<T, RefFrame<T, ?>> Frame(Class<T> clazz, AttributeSet attrs, Method<RefFrame<T,?>> md) {
            return Frame(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建帧布局并配置(+attrs,+defStyleAttr)
        default <T extends FrameLayout> Component<T, RefFrame<T, ?>> Frame(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefFrame<T,?>> md) {
            return Frame(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建帧布局并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends FrameLayout> Component<T, RefFrame<T, ?>> Frame(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefFrame<T,?>> md) {
            return Frame(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定帧布局并配置
        default <T extends FrameLayout> Component<T, RefFrame<T, ?>> Frame(T view, Method<RefFrame<T, ?>> md) {
            return new Component<>(new RefFrame<>(view), md);
        }

    }

}
