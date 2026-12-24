/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.widget.CompoundButton;

import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.CompoundButtonCompat;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.text.RefCheck;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 复合按钮引用(复选框与单选框共用)
// 补充着色能力，选中、图标、文字继承自 RefCheck
public class ACheck<V extends CompoundButton, T extends ACheck<V, T>> extends RefCheck<V, T> {

    public ACheck(V ref) {
        super(ref);
    }

    // 设置按钮着色
    public T buttonTint(ColorStateList list) {
        CompoundButtonCompat.setButtonTintList(ref(), list);
        return me();
    }

    // 设置按钮着色
    public T buttonTint(int color) {
        return buttonTint(ColorStateList.valueOf(color));
    }

    // 设置按钮着色模式
    public T buttonTintMode(PorterDuff.Mode mode) {
        CompoundButtonCompat.setButtonTintMode(ref(), mode);
        return me();
    }

    public interface HACheck extends CtxProvider {

        // 复选框
        default Component<AppCompatCheckBox, ACheck<AppCompatCheckBox, ?>> ACheck(
                Method<ACheck<AppCompatCheckBox, ?>> md) {
            return ACheck(new AppCompatCheckBox(ctx()), md);
        }

        default <T extends CompoundButton> Component<T, ACheck<T, ?>> ACheck(T view, Method<ACheck<T, ?>> md) {
            return new Component<>(new ACheck<>(view), md);
        }

        default <T extends CompoundButton> Component<T, ACheck<T, ?>> ACheck(Class<T> clazz, Method<ACheck<T, ?>> md) {
            return ACheck(HUtils.create(clazz, ctx()), md);
        }

        // 单选框
        default Component<AppCompatRadioButton, ACheck<AppCompatRadioButton, ?>> ARadio(
                Method<ACheck<AppCompatRadioButton, ?>> md) {
            return ARadio(new AppCompatRadioButton(ctx()), md);
        }

        default <T extends CompoundButton> Component<T, ACheck<T, ?>> ARadio(T view, Method<ACheck<T, ?>> md) {
            return new Component<>(new ACheck<>(view), md);
        }

        default <T extends CompoundButton> Component<T, ACheck<T, ?>> ARadio(Class<T> clazz, Method<ACheck<T, ?>> md) {
            return ARadio(HUtils.create(clazz, ctx()), md);
        }

    }

}
