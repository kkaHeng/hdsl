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
import com.google.android.material.appbar.AppBarLayout;

// Material 应用栏引用
public class MAppBar<V extends AppBarLayout, T extends MAppBar<V, T>> extends RefLayout<V, T> {

    public MAppBar(V ref) {
        super(ref);
    }

    // 设置状态栏前景颜色
    public T statusBarForegroundColor(int color) {
        ref().setStatusBarForegroundColor(color);
        return me();
    }

    // 清除状态栏前景
    public T clearStatusBarForeground() {
        ref().setStatusBarForeground(null);
        return me();
    }

    // 设置收起状态
    public T expanded(boolean expanded, boolean animate) {
        ref().setExpanded(expanded, animate);
        return me();
    }

    // 设置收起状态
    public T expanded(boolean expanded) {
        return expanded(expanded, true);
    }

    public interface HMAppBar extends CtxProvider {

        default Component<AppBarLayout, MAppBar<AppBarLayout, ?>> MAppBar(
                Method<MAppBar<AppBarLayout, ?>> md) {
            return MAppBar(new AppBarLayout(ctx()), md);
        }

        default <T extends AppBarLayout> Component<T, MAppBar<T, ?>> MAppBar(
                T view, Method<MAppBar<T, ?>> md) {
            return new Component<>(new MAppBar<>(view), md);
        }

        default <T extends AppBarLayout> Component<T, MAppBar<T, ?>> MAppBar(
                Class<T> clazz, Method<MAppBar<T, ?>> md) {
            return MAppBar(HUtils.create(clazz, ctx()), md);
        }

        default <T extends AppBarLayout> Component<T, MAppBar<T, ?>> MAppBar(
                Class<T> clazz, AttributeSet attrs, Method<MAppBar<T, ?>> md) {
            return MAppBar(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
