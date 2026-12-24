/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.content.res.ColorStateList;
import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.appcompat.AImage;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.imageview.ShapeableImageView;

// Material 可塑图片引用
// 补充圆角、描边等形状属性
public class MShapeImage<V extends ShapeableImageView, T extends MShapeImage<V, T>>
        extends AImage<V, T> {

    public MShapeImage(V ref) {
        super(ref);
    }

    // 设置统一圆角
    public T cornerRadius(float radius) {
        ref().setShapeAppearanceModel(
                ref().getShapeAppearanceModel().toBuilder().setAllCornerSizes(radius).build());
        return me();
    }

    // 设置统一圆角。DP
    public T cornerRadiusDp(float radius) {
        return cornerRadius(dpToPx(radius));
    }

    // 设置描边宽度
    public T strokeWidth(float width) {
        ref().setStrokeWidth(width);
        return me();
    }

    // 设置描边宽度。DP
    public T strokeWidthDp(float width) {
        return strokeWidth(dpToPx(width));
    }

    // 设置描边颜色
    public T strokeColor(int color) {
        ref().setStrokeColor(ColorStateList.valueOf(color));
        return me();
    }

    // 设置描边颜色
    public T strokeColor(ColorStateList colors) {
        ref().setStrokeColor(colors);
        return me();
    }

    // 设置内容内边距
    public T contentPadding(int left, int top, int right, int bottom) {
        ref().setContentPadding(left, top, right, bottom);
        return me();
    }

    // 设置内容内边距。DP
    public T contentPaddingDp(float left, float top, float right, float bottom) {
        return contentPadding(dp2px(left), dp2px(top), dp2px(right), dp2px(bottom));
    }

    public interface HMShapeImage extends CtxProvider {

        default Component<ShapeableImageView, MShapeImage<ShapeableImageView, ?>> MShapeImage(
                Method<MShapeImage<ShapeableImageView, ?>> md) {
            return MShapeImage(new ShapeableImageView(ctx()), md);
        }

        default <T extends ShapeableImageView> Component<T, MShapeImage<T, ?>> MShapeImage(
                T view, Method<MShapeImage<T, ?>> md) {
            return new Component<>(new MShapeImage<>(view), md);
        }

        default <T extends ShapeableImageView> Component<T, MShapeImage<T, ?>> MShapeImage(
                Class<T> clazz, Method<MShapeImage<T, ?>> md) {
            return MShapeImage(HUtils.create(clazz, ctx()), md);
        }

        default <T extends ShapeableImageView> Component<T, MShapeImage<T, ?>> MShapeImage(
                Class<T> clazz, AttributeSet attrs, Method<MShapeImage<T, ?>> md) {
            return MShapeImage(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
