/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.content.res.ColorStateList;
import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

// Material 浮动按钮引用
public class MFab<V extends FloatingActionButton, T extends MFab<V, T>> extends RefView<V, T> {

    public MFab(V ref) {
        super(ref);
    }

    // 设置图标
    public T src(int resId) {
        ref().setImageResource(resId);
        return me();
    }

    // 设置图标着色
    public T imageTint(ColorStateList colors) {
        ref().setSupportImageTintList(colors);
        return me();
    }

    // 设置图标着色
    public T imageTint(int color) {
        return imageTint(ColorStateList.valueOf(color));
    }

    // 设置背景着色
    public T backgroundTint(ColorStateList colors) {
        ref().setSupportBackgroundTintList(colors);
        return me();
    }

    // 设置背景着色
    public T backgroundTint(int color) {
        return backgroundTint(ColorStateList.valueOf(color));
    }

    // 设置水波纹颜色
    public T rippleColor(int color) {
        ref().setRippleColor(ColorStateList.valueOf(color));
        return me();
    }

    // 设置圆角
    public T cornerRadius(int radius) {
        ref().setShapeAppearanceModel(
                ref().getShapeAppearanceModel().toBuilder()
                        .setAllCornerSizes(radius).build());
        return me();
    }

    // 设置圆角。DP
    public T cornerRadiusDp(float radius) {
        return cornerRadius(dp2px(radius));
    }

    // 设置尺寸
    public T size(int size) {
        ref().setSize(size);
        return me();
    }

    public interface HMFab extends CtxProvider {

        default Component<FloatingActionButton, MFab<FloatingActionButton, ?>> MFab(
                Method<MFab<FloatingActionButton, ?>> md) {
            return MFab(new FloatingActionButton(ctx()), md);
        }

        default <T extends FloatingActionButton> Component<T, MFab<T, ?>> MFab(
                T view, Method<MFab<T, ?>> md) {
            return new Component<>(new MFab<>(view), md);
        }

        default <T extends FloatingActionButton> Component<T, MFab<T, ?>> MFab(
                Class<T> clazz, Method<MFab<T, ?>> md) {
            return MFab(HUtils.create(clazz, ctx()), md);
        }

        default <T extends FloatingActionButton> Component<T, MFab<T, ?>> MFab(
                Class<T> clazz, AttributeSet attrs, Method<MFab<T, ?>> md) {
            return MFab(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
