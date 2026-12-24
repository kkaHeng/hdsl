/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.widget.ImageButton;

import androidx.appcompat.widget.AppCompatImageButton;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.image.RefImage;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 图标按钮引用
// 补充图片与背景着色，其余继承自 RefImage
public class AImageButton<V extends ImageButton, T extends AImageButton<V, T>> extends RefImage<V, T> {

    public AImageButton(V ref) {
        super(ref);
    }

    private AppCompatImageButton ac() {
        return ref() instanceof AppCompatImageButton ? (AppCompatImageButton) ref() : null;
    }

    // 设置图片着色
    public T imageTint(ColorStateList list) {
        AppCompatImageButton v = ac();
        if (v != null) v.setSupportImageTintList(list);
        return me();
    }

    // 设置图片着色
    public T imageTint(int color) {
        return imageTint(ColorStateList.valueOf(color));
    }

    // 设置图片着色模式
    public T imageTintMode(PorterDuff.Mode mode) {
        AppCompatImageButton v = ac();
        if (v != null) v.setSupportImageTintMode(mode);
        return me();
    }

    // 设置背景着色
    public T backgroundTint(ColorStateList list) {
        AppCompatImageButton v = ac();
        if (v != null) v.setSupportBackgroundTintList(list);
        return me();
    }

    // 设置背景着色
    public T backgroundTint(int color) {
        return backgroundTint(ColorStateList.valueOf(color));
    }

    public interface HAImageButton extends CtxProvider {

        default Component<AppCompatImageButton, AImageButton<AppCompatImageButton, ?>> AImageButton(
                Method<AImageButton<AppCompatImageButton, ?>> md) {
            return AImageButton(new AppCompatImageButton(ctx()), md);
        }

        default <T extends ImageButton> Component<T, AImageButton<T, ?>> AImageButton(
                T view, Method<AImageButton<T, ?>> md) {
            return new Component<>(new AImageButton<>(view), md);
        }

        default <T extends ImageButton> Component<T, AImageButton<T, ?>> AImageButton(
                Class<T> clazz, Method<AImageButton<T, ?>> md) {
            return AImageButton(HUtils.create(clazz, ctx()), md);
        }

        default <T extends ImageButton> Component<T, AImageButton<T, ?>> AImageButton(
                Class<T> clazz, AttributeSet attrs, Method<AImageButton<T, ?>> md) {
            return AImageButton(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
