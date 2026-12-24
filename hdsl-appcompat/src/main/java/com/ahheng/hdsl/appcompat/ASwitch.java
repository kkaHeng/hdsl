/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

import androidx.appcompat.widget.SwitchCompat;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.text.RefCheck;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 开关引用
// 轨道、滑块、开关文字是 SwitchCompat 独有的，其余继承自 RefCheck
public class ASwitch<V extends SwitchCompat, T extends ASwitch<V, T>> extends RefCheck<V, T> {

    public ASwitch(V ref) {
        super(ref);
    }

    // 设置轨道
    public T track(Drawable drawable) {
        ref().setTrackDrawable(drawable);
        return me();
    }

    // 设置轨道
    public T track(int resId) {
        return track(drawable(resId));
    }

    // 设置轨道着色
    public T trackTint(ColorStateList list) {
        ref().setTrackTintList(list);
        return me();
    }

    // 设置轨道着色
    public T trackTint(int color) {
        return trackTint(ColorStateList.valueOf(color));
    }

    // 设置轨道着色模式
    public T trackTintMode(PorterDuff.Mode mode) {
        ref().setTrackTintMode(mode);
        return me();
    }

    // 设置滑块
    public T thumb(Drawable drawable) {
        ref().setThumbDrawable(drawable);
        return me();
    }

    // 设置滑块
    public T thumb(int resId) {
        return thumb(drawable(resId));
    }

    // 设置滑块着色
    public T thumbTint(ColorStateList list) {
        ref().setThumbTintList(list);
        return me();
    }

    // 设置滑块着色
    public T thumbTint(int color) {
        return thumbTint(ColorStateList.valueOf(color));
    }

    // 设置滑块着色模式
    public T thumbTintMode(PorterDuff.Mode mode) {
        ref().setThumbTintMode(mode);
        return me();
    }

    // 设置开启时文字
    public T textOn(CharSequence text) {
        ref().setTextOn(text);
        return me();
    }

    // 设置关闭时文字
    public T textOff(CharSequence text) {
        ref().setTextOff(text);
        return me();
    }

    // 设置是否显示开关文字
    public T showText(boolean show) {
        ref().setShowText(show);
        return me();
    }

    // 设置是否显示开关文字
    public T showText() {
        return showText(true);
    }

    // 设置文字与开关的间距
    public T switchPadding(int padding) {
        ref().setSwitchPadding(padding);
        return me();
    }

    // 设置文字与开关的间距。DP
    public T switchPaddingDp(float padding) {
        return switchPadding(dp2px(padding));
    }

    // 设置开关最小宽度
    public T switchMinWidth(int width) {
        ref().setSwitchMinWidth(width);
        return me();
    }

    // 设置开关最小宽度。DP
    public T switchMinWidthDp(float width) {
        return switchMinWidth(dp2px(width));
    }

    // 设置滑块文字内边距
    public T thumbTextPadding(int padding) {
        ref().setThumbTextPadding(padding);
        return me();
    }

    // 设置滑块文字内边距。DP
    public T thumbTextPaddingDp(float padding) {
        return thumbTextPadding(dp2px(padding));
    }

    // 设置是否分离轨道与文字
    public T splitTrack(boolean split) {
        ref().setSplitTrack(split);
        return me();
    }

    // 设置开关文字外观
    public T switchTextAppearance(int resId) {
        ref().setSwitchTextAppearance(ctx(), resId);
        return me();
    }

    // 设置开关文字字体
    public T switchTypeface(Typeface typeface) {
        ref().setSwitchTypeface(typeface);
        return me();
    }

    // 设置开关文字字体与样式
    public T switchTypeface(Typeface typeface, int style) {
        ref().setSwitchTypeface(typeface, style);
        return me();
    }

    public interface HASwitch extends CtxProvider {

        default Component<SwitchCompat, ASwitch<SwitchCompat, ?>> ASwitch(
                Method<ASwitch<SwitchCompat, ?>> md) {
            return ASwitch(new SwitchCompat(ctx()), md);
        }

        default <T extends SwitchCompat> Component<T, ASwitch<T, ?>> ASwitch(T view, Method<ASwitch<T, ?>> md) {
            return new Component<>(new ASwitch<>(view), md);
        }

        default <T extends SwitchCompat> Component<T, ASwitch<T, ?>> ASwitch(Class<T> clazz, Method<ASwitch<T, ?>> md) {
            return ASwitch(HUtils.create(clazz, ctx()), md);
        }

        default <T extends SwitchCompat> Component<T, ASwitch<T, ?>> ASwitch(Class<T> clazz, AttributeSet attrs, Method<ASwitch<T, ?>> md) {
            return ASwitch(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
