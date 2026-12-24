/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.image;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.util.HUtils;

// 图片引用
public class RefImage<V extends ImageView, T extends RefImage<V, T>>
        extends RefView<V, T> {

    public RefImage(V view) {
        super(view);
    }

    // 设置图片
    public T src(Drawable drawable) {
        ref().setImageDrawable(drawable);
        return me();
    }

    // 设置图片
    public T src(int id) {
        ref().setImageDrawable(drawable(id));
        return me();
    }

    // 设置缩放方式
    public T scaleType(ImageView.ScaleType scaleType) {
        ref().setScaleType(scaleType);
        return me();
    }

    // 设置自动调整边界
    public T adjustViewBounds(boolean adjustViewBounds) {
        ref().setAdjustViewBounds(adjustViewBounds);
        return me();
    }

    // 设置自动调整边界
    public T adjustViewBounds() {
        return adjustViewBounds(true);
    }

    // 设置裁剪内边距
    public T cropToPadding(boolean cropToPadding) {
        ref().setCropToPadding(cropToPadding);
        return me();
    }

    // 设置裁剪内边距
    public T cropToPadding() {
        return cropToPadding(true);
    }

    // 设置图片着色
    public T tint(ColorStateList list) {
        ref().setImageTintList(list);
        return me();
    }

    // 设置图片着色
    public T tint(int color) {
        return tint(ColorStateList.valueOf(color));
    }

    // 设置图片透明度。0-255
    public T imageAlpha(int alpha) {
        ref().setImageAlpha(alpha);
        return me();
    }

    // 设置最大宽度。像素
    public T maxWidth(int width) {
        ref().setMaxWidth(width);
        return me();
    }

    // 设置最大宽度。DP
    public T maxWidthDp(float width) {
        return maxWidth(dp2px(width));
    }

    // 设置最大高度。像素
    public T maxHeight(int height) {
        ref().setMaxHeight(height);
        return me();
    }

    // 设置最大高度。DP
    public T maxHeightDp(float height) {
        return maxHeight(dp2px(height));
    }

    public interface HImage extends CtxProvider {

        // 直接创建图片并配置
        default Component<ImageView, RefImage<ImageView, ?>> Image(Method<RefImage<ImageView,?>> md) {
            return Image(new ImageView(ctx()), md);
        }

        // 给定类型创建图片并配置
        default <T extends ImageView> Component<T, RefImage<T, ?>> Image(Class<T> clazz, Method<RefImage<T,?>> md) {
            return Image(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建图片并配置(+attrs)
        default <T extends ImageView> Component<T, RefImage<T, ?>> Image(Class<T> clazz, AttributeSet attrs, Method<RefImage<T,?>> md) {
            return Image(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建图片并配置(+attrs,+defStyleAttr)
        default <T extends ImageView> Component<T, RefImage<T, ?>> Image(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefImage<T,?>> md) {
            return Image(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建图片并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends ImageView> Component<T, RefImage<T, ?>> Image(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefImage<T,?>> md) {
            return Image(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定图片并配置
        default <T extends ImageView> Component<T, RefImage<T, ?>> Image(T view, Method<RefImage<T, ?>> md) {
            return new Component<>(new RefImage<>(view), md);
        }

    }

}
