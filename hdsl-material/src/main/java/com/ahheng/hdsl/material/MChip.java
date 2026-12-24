/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.appcompat.ACheck;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.chip.Chip;

// Material 纸片引用
public class MChip<V extends Chip, T extends MChip<V, T>> extends ACheck<V, T> {

    public MChip(V ref) {
        super(ref);
    }

    // 设置纸片文字
    public T chipText(CharSequence text) {
        ref().setChipText(text);
        return me();
    }

    // 设置纸片底色
    public T chipBackgroundColor(int color) {
        ref().setChipBackgroundColor(ColorStateList.valueOf(color));
        return me();
    }

    // 设置纸片底色
    public T chipBackgroundColor(ColorStateList colors) {
        ref().setChipBackgroundColor(colors);
        return me();
    }

    // 设置纸片圆角
    public T chipCornerRadius(float radius) {
        ref().setChipCornerRadius(radius);
        return me();
    }

    // 设置纸片圆角。DP
    public T chipCornerRadiusDp(float radius) {
        return chipCornerRadius(dpToPx(radius));
    }

    // 设置纸片描边宽度
    public T chipStrokeWidth(float width) {
        ref().setChipStrokeWidth(width);
        return me();
    }

    // 设置纸片描边宽度。DP
    public T chipStrokeWidthDp(float width) {
        return chipStrokeWidth(dpToPx(width));
    }

    // 设置纸片描边颜色
    public T chipStrokeColor(int color) {
        ref().setChipStrokeColor(ColorStateList.valueOf(color));
        return me();
    }

    // 设置纸片最小高度
    public T chipMinHeight(float height) {
        ref().setChipMinHeight(height);
        return me();
    }

    // 设置纸片起始内边距
    public T chipStartPadding(float padding) {
        ref().setChipStartPadding(padding);
        return me();
    }

    // 设置纸片结束内边距
    public T chipEndPadding(float padding) {
        ref().setChipEndPadding(padding);
        return me();
    }

    // 设置纸片图标
    public T chipIcon(Drawable drawable) {
        ref().setChipIcon(drawable);
        return me();
    }

    // 设置纸片图标
    public T chipIcon(int resId) {
        return chipIcon(drawable(resId));
    }

    // 设置纸片图标着色
    public T chipIconTint(ColorStateList colors) {
        ref().setChipIconTint(colors);
        return me();
    }

    // 设置纸片图标着色
    public T chipIconTint(int color) {
        return chipIconTint(ColorStateList.valueOf(color));
    }

    // 设置纸片图标大小
    public T chipIconSize(float size) {
        ref().setChipIconSize(size);
        return me();
    }

    // 设置纸片图标可见
    public T chipIconVisible(boolean visible) {
        ref().setChipIconVisible(visible);
        return me();
    }

    // 设置关闭图标
    public T closeIcon(Drawable drawable) {
        ref().setCloseIcon(drawable);
        return me();
    }

    // 设置关闭图标
    public T closeIcon(int resId) {
        return closeIcon(drawable(resId));
    }

    // 设置关闭图标着色
    public T closeIconTint(ColorStateList colors) {
        ref().setCloseIconTint(colors);
        return me();
    }

    // 设置关闭图标着色
    public T closeIconTint(int color) {
        return closeIconTint(ColorStateList.valueOf(color));
    }

    // 设置关闭图标大小
    public T closeIconSize(float size) {
        ref().setCloseIconSize(size);
        return me();
    }

    // 设置关闭图标可见
    public T closeIconVisible(boolean visible) {
        ref().setCloseIconVisible(visible);
        return me();
    }

    // 设置点击关闭图标的监听
    public T onCloseClick(android.view.View.OnClickListener listener) {
        ref().setOnCloseIconClickListener(listener);
        return me();
    }

    // 设置纸片是否可选中
    public T chipCheckable(boolean checkable) {
        ref().setCheckable(checkable);
        return me();
    }

    public interface HMChip extends CtxProvider {

        default Component<Chip, MChip<Chip, ?>> MChip(Method<MChip<Chip, ?>> md) {
            return MChip(new Chip(ctx()), md);
        }

        default <T extends Chip> Component<T, MChip<T, ?>> MChip(T view, Method<MChip<T, ?>> md) {
            return new Component<>(new MChip<>(view), md);
        }

        default <T extends Chip> Component<T, MChip<T, ?>> MChip(Class<T> clazz, Method<MChip<T, ?>> md) {
            return MChip(HUtils.create(clazz, ctx()), md);
        }

        default <T extends Chip> Component<T, MChip<T, ?>> MChip(Class<T> clazz, AttributeSet attrs, Method<MChip<T, ?>> md) {
            return MChip(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
