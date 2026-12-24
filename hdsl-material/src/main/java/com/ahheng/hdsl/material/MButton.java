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
import com.ahheng.hdsl.appcompat.AText;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.button.MaterialButton;

// Material 按钮引用
// 图标、圆角、描边、水波纹是 MaterialButton 独有的
public class MButton<V extends MaterialButton, T extends MButton<V, T>> extends AText<V, T> {

    public MButton(V ref) {
        super(ref);
    }

    // 设置图标
    public T icon(Drawable drawable) {
        ref().setIcon(drawable);
        return me();
    }

    // 设置图标
    public T icon(int resId) {
        return icon(drawable(resId));
    }

    // 设置图标着色
    public T iconTint(ColorStateList list) {
        ref().setIconTint(list);
        return me();
    }

    // 设置图标着色
    public T iconTint(int color) {
        return iconTint(ColorStateList.valueOf(color));
    }

    // 设置图标与文字间距
    public T iconPadding(int padding) {
        ref().setIconPadding(padding);
        return me();
    }

    // 设置图标与文字间距。DP
    public T iconPaddingDp(float padding) {
        return iconPadding(dp2px(padding));
    }

    // 设置图标大小
    public T iconSize(int size) {
        ref().setIconSize(size);
        return me();
    }

    // 设置图标大小。DP
    public T iconSizeDp(float size) {
        return iconSize(dp2px(size));
    }

    // 设置图标在文字左侧/右侧
    public T iconGravity(int gravity) {
        ref().setIconGravity(gravity);
        return me();
    }

    // 设置圆角
    public T cornerRadius(int radius) {
        ref().setCornerRadius(radius);
        return me();
    }

    // 设置圆角。DP
    public T cornerRadiusDp(float radius) {
        return cornerRadius(dp2px(radius));
    }

    // 设置描边宽度
    public T strokeWidth(int width) {
        ref().setStrokeWidth(width);
        return me();
    }

    // 设置描边宽度。DP
    public T strokeWidthDp(float width) {
        return strokeWidth(dp2px(width));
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

    // 设置水波纹颜色
    public T rippleColor(int color) {
        ref().setRippleColor(ColorStateList.valueOf(color));
        return me();
    }

    public interface HMButton extends CtxProvider {

        default Component<MaterialButton, MButton<MaterialButton, ?>> MButton(
                Method<MButton<MaterialButton, ?>> md) {
            return MButton(new MaterialButton(ctx()), md);
        }

        default <T extends MaterialButton> Component<T, MButton<T, ?>> MButton(T view, Method<MButton<T, ?>> md) {
            return new Component<>(new MButton<>(view), md);
        }

        default <T extends MaterialButton> Component<T, MButton<T, ?>> MButton(Class<T> clazz, Method<MButton<T, ?>> md) {
            return MButton(HUtils.create(clazz, ctx()), md);
        }

        default <T extends MaterialButton> Component<T, MButton<T, ?>> MButton(Class<T> clazz, AttributeSet attrs, Method<MButton<T, ?>> md) {
            return MButton(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
