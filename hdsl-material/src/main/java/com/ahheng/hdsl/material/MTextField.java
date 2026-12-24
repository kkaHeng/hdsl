/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.EditText;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefLayout;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

// Material 输入框引用
// 包装 TextInputLayout，输入框本身由 Edit 取出
public class MTextField<V extends TextInputLayout, T extends MTextField<V, T>> extends RefLayout<V, T> {

    public MTextField(V ref) {
        super(ref);
    }

    // 设置提示文本
    public T hint(CharSequence hint) {
        ref().setHint(hint);
        return me();
    }

    // 设置提示文本
    public T hint(int resId) {
        ref().setHint(resId);
        return me();
    }

    // 设置提示是否浮动
    public T hintEnabled(boolean enabled) {
        ref().setHintEnabled(enabled);
        return me();
    }

    // 设置提示文字外观
    public T hintTextAppearance(int resId) {
        ref().setHintTextAppearance(resId);
        return me();
    }

    // 设置提示颜色
    public T hintColor(ColorStateList colors) {
        ref().setHintTextColor(colors);
        return me();
    }

    // 设置提示最大行数
    public T hintMaxLines(int lines) {
        ref().setHintMaxLines(lines);
        return me();
    }

    // 设置错误提示
    public T error(CharSequence error) {
        ref().setError(error);
        return me();
    }

    // 设置错误提示
    public T error(int resId) {
        ref().setError(ctx().getString(resId));
        return me();
    }

    // 清除错误提示
    public T clearError() {
        ref().setError(null);
        return me();
    }

    // 设置错误提示是否启用
    public T errorEnabled(boolean enabled) {
        ref().setErrorEnabled(enabled);
        return me();
    }

    // 设置错误文字外观
    public T errorTextAppearance(int resId) {
        ref().setErrorTextAppearance(resId);
        return me();
    }

    // 设置辅助提示
    public T helperText(CharSequence text) {
        ref().setHelperText(text);
        return me();
    }

    // 设置辅助提示是否启用
    public T helperTextEnabled(boolean enabled) {
        ref().setHelperTextEnabled(enabled);
        return me();
    }

    // 设置字数计数器是否启用
    public T counterEnabled(boolean enabled) {
        ref().setCounterEnabled(enabled);
        return me();
    }

    // 设置字数上限
    public T counterMaxLength(int max) {
        ref().setCounterMaxLength(max);
        return me();
    }

    // 设置起始图标
    public T startIcon(int resId) {
        ref().setStartIconDrawable(resId);
        return me();
    }

    // 设置起始图标
    public T startIcon(android.graphics.drawable.Drawable drawable) {
        ref().setStartIconDrawable(drawable);
        return me();
    }

    // 设置起始图标着色
    public T startIconTint(ColorStateList colors) {
        ref().setStartIconTintList(colors);
        return me();
    }

    // 设置起始图标着色
    public T startIconTint(int color) {
        return startIconTint(ColorStateList.valueOf(color));
    }

    // 设置结束图标
    public T endIcon(int resId) {
        ref().setEndIconDrawable(resId);
        return me();
    }

    // 设置结束图标
    public T endIcon(android.graphics.drawable.Drawable drawable) {
        ref().setEndIconDrawable(drawable);
        return me();
    }

    // 设置结束图标着色
    public T endIconTint(ColorStateList colors) {
        ref().setEndIconTintList(colors);
        return me();
    }

    // 设置结束图标着色
    public T endIconTint(int color) {
        return endIconTint(ColorStateList.valueOf(color));
    }

    // 设置密码可见切换图标是否启用
    public T endIconMode(int mode) {
        ref().setEndIconMode(mode);
        return me();
    }

    // 设置外框模式
    public T boxBackgroundMode(int mode) {
        ref().setBoxBackgroundMode(mode);
        return me();
    }

    // 设置外框圆角
    public T boxCornerRadius(int radius) {
        ref().setBoxCornerRadii(radius, radius, radius, radius);
        return me();
    }

    // 设置外框圆角。DP
    public T boxCornerRadiusDp(float radius) {
        return boxCornerRadius(dp2px(radius));
    }

    // 设置外框描边宽度
    public T boxStrokeWidth(int width) {
        ref().setBoxStrokeWidth(width);
        return me();
    }

    // 设置外框描边颜色
    public T boxStrokeColor(int color) {
        ref().setBoxStrokeColor(color);
        return me();
    }

    // 设置外框底色
    public T boxBackgroundColor(int color) {
        ref().setBoxBackgroundColor(color);
        return me();
    }

    // 取得内部输入框，没有就补一个
    public TextInputEditText edit() {
        EditText et = ref().getEditText();
        if (et instanceof TextInputEditText) {
            return (TextInputEditText) et;
        }
        TextInputEditText input = new TextInputEditText(ref().getContext());
        ref().addView(input);
        return input;
    }

    public interface HMTextField extends CtxProvider {

        default Component<TextInputLayout, MTextField<TextInputLayout, ?>> MTextField(
                Method<MTextField<TextInputLayout, ?>> md) {
            return MTextField(new TextInputLayout(ctx()), md);
        }

        default <T extends TextInputLayout> Component<T, MTextField<T, ?>> MTextField(
                T view, Method<MTextField<T, ?>> md) {
            return new Component<>(new MTextField<>(view), md);
        }

        default <T extends TextInputLayout> Component<T, MTextField<T, ?>> MTextField(
                Class<T> clazz, Method<MTextField<T, ?>> md) {
            return MTextField(HUtils.create(clazz, ctx()), md);
        }

        default <T extends TextInputLayout> Component<T, MTextField<T, ?>> MTextField(
                Class<T> clazz, AttributeSet attrs, Method<MTextField<T, ?>> md) {
            return MTextField(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
