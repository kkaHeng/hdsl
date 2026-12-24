/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.layout;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefLayout;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.util.HUtils;

import java.util.Objects;

// 线性布局引用
public class RefLinear <V extends LinearLayout, T extends RefLinear<V, T>>
        extends RefLayout<V, T> {

    public RefLinear(V view) {
        super(view);
    }

    // 设置方向
    public T orientation(int orientation) {
        ref().setOrientation(orientation);
        return me();
    }

    // 垂直
    public T vertical() {
        ref().setOrientation(LinearLayout.VERTICAL);
        return me();
    }

    // 水平
    public T horizontal() {
        ref().setOrientation(LinearLayout.HORIZONTAL);
        return me();
    }

    // 设置对齐方式
    public T gravity(int g) {
        ref().setGravity(g);
        return me();
    }

    // 设置权重总和
    public T weightSum(float weightSum) {
        ref().setWeightSum(weightSum);
        return me();
    }

    // 设置布局权重
    public T weight(RefView<?, ?> view, float weight) {
        return weight(Objects.requireNonNull(view, "无法给空气设置布局权重").ref(), weight);
    }

    // 设置布局权重
    public T weight(View view, float weight) {
        Objects.requireNonNull(view, "无法给空气设置布局权重");
        ViewGroup.LayoutParams pms = view.getLayoutParams();
        if (pms == null) {
            pms = new LinearLayout.LayoutParams(-2, -2);
        }
        if (!(pms instanceof LinearLayout.LayoutParams)) {
            throw new IllegalStateException("这个控件的布局参数不是 LinearLayout 的");
        }
        ((LinearLayout.LayoutParams) pms).weight = weight;
        view.setLayoutParams(pms);
        return me();
    }

    public interface HLinear extends CtxProvider {

        // 直接创建线性布局并配置
        default Component<LinearLayout, RefLinear<LinearLayout, ?>> Linear(Method<RefLinear<LinearLayout,?>> md) {
            return Linear(new LinearLayout(ctx()), md);
        }

        // 给定类型创建线性布局并配置
        default <T extends LinearLayout> Component<T, RefLinear<T, ?>> Linear(Class<T> clazz, Method<RefLinear<T,?>> md) {
            return Linear(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建线性布局并配置(+attrs)
        default <T extends LinearLayout> Component<T, RefLinear<T, ?>> Linear(Class<T> clazz, AttributeSet attrs, Method<RefLinear<T,?>> md) {
            return Linear(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建线性布局并配置(+attrs,+defStyleAttr)
        default <T extends LinearLayout> Component<T, RefLinear<T, ?>> Linear(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefLinear<T,?>> md) {
            return Linear(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建线性布局并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends LinearLayout> Component<T, RefLinear<T, ?>> Linear(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefLinear<T,?>> md) {
            return Linear(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定线性布局并配置
        default <T extends LinearLayout> Component<T, RefLinear<T, ?>> Linear(T view, Method<RefLinear<T, ?>> md) {
            return new Component<>(new RefLinear<>(view), md);
        }

    }

}
