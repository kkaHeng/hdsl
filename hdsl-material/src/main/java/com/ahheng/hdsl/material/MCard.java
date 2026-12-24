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
import com.ahheng.hdsl.ref.RefLayout;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.card.MaterialCardView;

// Material 卡片引用
public class MCard<V extends MaterialCardView, T extends MCard<V, T>> extends RefLayout<V, T> {

    public MCard(V ref) {
        super(ref);
    }

    // 设置卡片底色
    public T cardBackground(int color) {
        ref().setCardBackgroundColor(color);
        return me();
    }

    // 设置卡片底色
    public T cardBackground(ColorStateList colors) {
        ref().setCardBackgroundColor(colors);
        return me();
    }

    // 设置圆角半径
    public T cornerRadius(int radius) {
        ref().setRadius(radius);
        return me();
    }

    // 设置圆角半径。DP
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
        ref().setStrokeColor(color);
        return me();
    }

    // 设置描边颜色
    public T strokeColor(ColorStateList colors) {
        ref().setStrokeColor(colors);
        return me();
    }

    // 设置阴影高度
    public T cardElevation(float elevation) {
        ref().setCardElevation(elevation);
        return me();
    }

    // 设置阴影高度。DP
    public T cardElevationDp(float elevation) {
        return cardElevation(dpToPx(elevation));
    }

    // 设置可选中
    public T checkable(boolean checkable) {
        ref().setCheckable(checkable);
        return me();
    }

    // 设置可选中
    public T checkable() {
        return checkable(true);
    }

    // 设置选中状态
    public T checked(boolean checked) {
        ref().setChecked(checked);
        return me();
    }

    // 设置选中状态
    public T checked() {
        return checked(true);
    }

    // 设置选中图标
    public T checkedIcon(int resId) {
        ref().setCheckedIconResource(resId);
        return me();
    }

    // 设置选中图标着色
    public T checkedIconTint(int color) {
        ref().setCheckedIconTint(ColorStateList.valueOf(color));
        return me();
    }

    // 设置点击水波纹颜色
    public T rippleColor(int color) {
        ref().setRippleColor(ColorStateList.valueOf(color));
        return me();
    }

    public interface HMCard extends CtxProvider {

        default Component<MaterialCardView, MCard<MaterialCardView, ?>> MCard(
                Method<MCard<MaterialCardView, ?>> md) {
            return MCard(new MaterialCardView(ctx()), md);
        }

        default <T extends MaterialCardView> Component<T, MCard<T, ?>> MCard(T view, Method<MCard<T, ?>> md) {
            return new Component<>(new MCard<>(view), md);
        }

        default <T extends MaterialCardView> Component<T, MCard<T, ?>> MCard(Class<T> clazz, Method<MCard<T, ?>> md) {
            return MCard(HUtils.create(clazz, ctx()), md);
        }

        default <T extends MaterialCardView> Component<T, MCard<T, ?>> MCard(Class<T> clazz, AttributeSet attrs, Method<MCard<T, ?>> md) {
            return MCard(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
