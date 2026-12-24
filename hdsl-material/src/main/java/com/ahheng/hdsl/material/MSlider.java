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
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.slider.LabelFormatter;
import com.google.android.material.slider.Slider;

// Material 滑块引用
public class MSlider<V extends Slider, T extends MSlider<V, T>> extends RefView<V, T> {

    public MSlider(V ref) {
        super(ref);
    }

    // 设置当前值
    public T value(float value) {
        ref().setValue(value);
        return me();
    }

    // 设置取值下限
    public T valueFrom(float from) {
        ref().setValueFrom(from);
        return me();
    }

    // 设置取值上限
    public T valueTo(float to) {
        ref().setValueTo(to);
        return me();
    }

    // 设置方向
    public T orientation(int orientation) {
        ref().setOrientation(orientation);
        return me();
    }

    // 设置是否居中
    public T centered(boolean centered) {
        ref().setCentered(centered);
        return me();
    }

    // 设置滑块图标
    public T thumb(Drawable drawable) {
        ref().setCustomThumbDrawable(drawable);
        return me();
    }

    // 设置滑块图标
    public T thumb(int resId) {
        ref().setCustomThumbDrawable(resId);
        return me();
    }

    // 设置标签显示方式
    public T labelBehavior(int behavior) {
        ref().setLabelBehavior(behavior);
        return me();
    }

    // 设置标签格式化
    public T labelFormatter(LabelFormatter formatter) {
        ref().setLabelFormatter(formatter);
        return me();
    }

    // 设置轨道激活颜色
    public T trackActiveTint(ColorStateList colors) {
        ref().setTrackActiveTintList(colors);
        return me();
    }

    // 设置轨道未激活颜色
    public T trackInactiveTint(ColorStateList colors) {
        ref().setTrackInactiveTintList(colors);
        return me();
    }

    // 设置滑块颜色
    public T thumbTint(ColorStateList colors) {
        ref().setThumbTintList(colors);
        return me();
    }

    // 设置轨道圆角
    public T trackCornerSize(int size) {
        ref().setTrackCornerSize(size);
        return me();
    }

    // 设置值变化监听
    public T onValueChange(Slider.OnChangeListener listener) {
        ref().addOnChangeListener(listener);
        return me();
    }

    // 清除值变化监听
    public T clearOnValueChange() {
        ref().clearOnChangeListeners();
        return me();
    }

    public interface HMSlider extends CtxProvider {

        default Component<Slider, MSlider<Slider, ?>> MSlider(Method<MSlider<Slider, ?>> md) {
            return MSlider(new Slider(ctx()), md);
        }

        default <T extends Slider> Component<T, MSlider<T, ?>> MSlider(T view, Method<MSlider<T, ?>> md) {
            return new Component<>(new MSlider<>(view), md);
        }

        default <T extends Slider> Component<T, MSlider<T, ?>> MSlider(Class<T> clazz, Method<MSlider<T, ?>> md) {
            return MSlider(HUtils.create(clazz, ctx()), md);
        }

        default <T extends Slider> Component<T, MSlider<T, ?>> MSlider(Class<T> clazz, AttributeSet attrs, Method<MSlider<T, ?>> md) {
            return MSlider(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
