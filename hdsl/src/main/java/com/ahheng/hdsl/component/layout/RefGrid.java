/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.layout;

import android.util.AttributeSet;
import android.widget.GridLayout;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefLayout;
import com.ahheng.hdsl.util.HUtils;

// 网格布局引用
public class RefGrid<V extends GridLayout, T extends RefGrid<V, T>>
        extends RefLayout<V, T> {

    public RefGrid(V view) {
        super(view);
    }

    // 设置列数
    public T columnCount(int count) {
        ref().setColumnCount(count);
        return me();
    }

    // 设置行数
    public T rowCount(int count) {
        ref().setRowCount(count);
        return me();
    }

    // 设置方向
    public T orientation(int orientation) {
        ref().setOrientation(orientation);
        return me();
    }

    // 垂直
    public T vertical() {
        return orientation(GridLayout.VERTICAL);
    }

    // 水平
    public T horizontal() {
        return orientation(GridLayout.HORIZONTAL);
    }

    // 设置对齐模式
    public T alignment(int alignmentMode) {
        ref().setAlignmentMode(alignmentMode);
        return me();
    }

    // 设置使用默认边距
    public T defaultMargins(boolean useDefaultMargins) {
        ref().setUseDefaultMargins(useDefaultMargins);
        return me();
    }

    // 设置使用默认边距
    public T defaultMargins() {
        return defaultMargins(true);
    }

    public interface HGrid extends CtxProvider {

        // 直接创建网格布局并配置
        default Component<GridLayout, RefGrid<GridLayout, ?>> Grid(Method<RefGrid<GridLayout,?>> md) {
            return Grid(new GridLayout(ctx()), md);
        }

        // 给定类型创建网格布局并配置
        default <T extends GridLayout> Component<T, RefGrid<T, ?>> Grid(Class<T> clazz, Method<RefGrid<T,?>> md) {
            return Grid(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建网格布局并配置(+attrs)
        default <T extends GridLayout> Component<T, RefGrid<T, ?>> Grid(Class<T> clazz, AttributeSet attrs, Method<RefGrid<T,?>> md) {
            return Grid(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建网格布局并配置(+attrs,+defStyleAttr)
        default <T extends GridLayout> Component<T, RefGrid<T, ?>> Grid(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefGrid<T,?>> md) {
            return Grid(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建网格布局并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends GridLayout> Component<T, RefGrid<T, ?>> Grid(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefGrid<T,?>> md) {
            return Grid(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定网格布局并配置
        default <T extends GridLayout> Component<T, RefGrid<T, ?>> Grid(T view, Method<RefGrid<T, ?>> md) {
            return new Component<>(new RefGrid<>(view), md);
        }

    }

}
