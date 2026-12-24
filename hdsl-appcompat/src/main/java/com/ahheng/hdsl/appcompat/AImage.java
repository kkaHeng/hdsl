/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.widget.ImageView;

import androidx.appcompat.widget.AppCompatImageView;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.image.RefImage;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 图片引用
// 只补充 AppCompatImageView 独有的着色能力，通用属性继承自 RefImage
public class AImage<V extends ImageView, T extends AImage<V, T>> extends RefImage<V, T> {

    public AImage(V ref) {
        super(ref);
    }

    private AppCompatImageView ac() {
        return ref() instanceof AppCompatImageView ? (AppCompatImageView) ref() : null;
    }

    // 设置图片着色
    public T imageTint(ColorStateList list) {
        AppCompatImageView v = ac();
        if (v != null) v.setSupportImageTintList(list);
        return me();
    }

    // 设置图片着色
    public T imageTint(int color) {
        return imageTint(ColorStateList.valueOf(color));
    }

    // 设置图片着色模式
    public T imageTintMode(PorterDuff.Mode mode) {
        AppCompatImageView v = ac();
        if (v != null) v.setSupportImageTintMode(mode);
        return me();
    }

    public interface HAImage extends CtxProvider {

        default Component<AppCompatImageView, AImage<AppCompatImageView, ?>> AImage(
                Method<AImage<AppCompatImageView, ?>> md) {
            return AImage(new AppCompatImageView(ctx()), md);
        }

        default <T extends ImageView> Component<T, AImage<T, ?>> AImage(T view, Method<AImage<T, ?>> md) {
            return new Component<>(new AImage<>(view), md);
        }

        default <T extends ImageView> Component<T, AImage<T, ?>> AImage(Class<T> clazz, Method<AImage<T, ?>> md) {
            return AImage(HUtils.create(clazz, ctx()), md);
        }

        default <T extends ImageView> Component<T, AImage<T, ?>> AImage(Class<T> clazz, AttributeSet attrs, Method<AImage<T, ?>> md) {
            return AImage(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
