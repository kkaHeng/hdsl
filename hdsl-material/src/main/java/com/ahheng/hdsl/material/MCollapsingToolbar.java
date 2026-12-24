/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefLayout;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.appbar.CollapsingToolbarLayout;

// Material 折叠工具栏引用
public class MCollapsingToolbar<V extends CollapsingToolbarLayout, T extends MCollapsingToolbar<V, T>>
        extends RefLayout<V, T> {

    public MCollapsingToolbar(V ref) {
        super(ref);
    }

    // 设置标题
    public T title(CharSequence title) {
        ref().setTitle(title);
        return me();
    }

    // 设置折叠模式
    public T collapsedTitleGravity(int gravity) {
        ref().setCollapsedTitleGravity(gravity);
        return me();
    }

    // 设置展开时标题位置
    public T expandedTitleGravity(int gravity) {
        ref().setExpandedTitleGravity(gravity);
        return me();
    }

    // 设置折叠后标题颜色
    public T collapsedTitleColor(int color) {
        ref().setCollapsedTitleTextColor(color);
        return me();
    }

    // 设置展开时标题颜色
    public T expandedTitleColor(int color) {
        ref().setExpandedTitleColor(color);
        return me();
    }

    // 设置折叠后遮罩颜色
    public T contentScrimColor(int color) {
        ref().setContentScrimColor(color);
        return me();
    }

    // 设置状态栏遮罩颜色
    public T statusBarScrimColor(int color) {
        ref().setStatusBarScrimColor(color);
        return me();
    }

    // 设置折叠时工具栏是否固定
    public T titleEnabled(boolean enabled) {
        ref().setTitleEnabled(enabled);
        return me();
    }

    public interface HMCollapsingToolbar extends CtxProvider {

        default Component<CollapsingToolbarLayout, MCollapsingToolbar<CollapsingToolbarLayout, ?>> MCollapsingToolbar(
                Method<MCollapsingToolbar<CollapsingToolbarLayout, ?>> md) {
            return MCollapsingToolbar(new CollapsingToolbarLayout(ctx()), md);
        }

        default <T extends CollapsingToolbarLayout> Component<T, MCollapsingToolbar<T, ?>> MCollapsingToolbar(
                T view, Method<MCollapsingToolbar<T, ?>> md) {
            return new Component<>(new MCollapsingToolbar<>(view), md);
        }

        default <T extends CollapsingToolbarLayout> Component<T, MCollapsingToolbar<T, ?>> MCollapsingToolbar(
                Class<T> clazz, Method<MCollapsingToolbar<T, ?>> md) {
            return MCollapsingToolbar(HUtils.create(clazz, ctx()), md);
        }

        default <T extends CollapsingToolbarLayout> Component<T, MCollapsingToolbar<T, ?>> MCollapsingToolbar(
                Class<T> clazz, AttributeSet attrs, Method<MCollapsingToolbar<T, ?>> md) {
            return MCollapsingToolbar(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
