/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.text;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioButton;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// 复合按钮引用
public class RefCheck<V extends CompoundButton, T extends RefCheck<V, T>>
        extends RefText<V, T> {

    public RefCheck(V view) {
        super(view);
    }

    // 设置选中
    public T checked(boolean checked) {
        ref().setChecked(checked);
        return me();
    }

    // 设置选中
    public T checked() {
        return checked(true);
    }

    // 切换选中
    public T toggle() {
        ref().toggle();
        return me();
    }

    // 设置按钮图标
    public T buttonIcon(Drawable drawable) {
        ref().setButtonDrawable(drawable);
        return me();
    }

    // 设置按钮图标
    public T buttonIcon(int id) {
        ref().setButtonDrawable(drawable(id));
        return me();
    }

    // 设置按钮着色
    public T buttonTint(ColorStateList list) {
        ref().setButtonTintList(list);
        return me();
    }

    // 设置按钮着色
    public T buttonTint(int color) {
        return buttonTint(ColorStateList.valueOf(color));
    }

    // 设置选中监听
    public T onCheckedChange(CompoundButton.OnCheckedChangeListener listener) {
        ref().setOnCheckedChangeListener(listener);
        return me();
    }

    public interface HCheck extends CtxProvider {

        // 直接创建勾选框并配置
        default Component<CheckBox, RefCheck<CheckBox, ?>> Check(Method<RefCheck<CheckBox,?>> md) {
            return Check(new CheckBox(ctx()), md);
        }

        // 给定类型创建勾选框并配置
        default <T extends CompoundButton> Component<T, RefCheck<T, ?>> Check(Class<T> clazz, Method<RefCheck<T,?>> md) {
            return Check(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建勾选框并配置(+attrs)
        default <T extends CompoundButton> Component<T, RefCheck<T, ?>> Check(Class<T> clazz, AttributeSet attrs, Method<RefCheck<T,?>> md) {
            return Check(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建勾选框并配置(+attrs,+defStyleAttr)
        default <T extends CompoundButton> Component<T, RefCheck<T, ?>> Check(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefCheck<T,?>> md) {
            return Check(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建勾选框并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends CompoundButton> Component<T, RefCheck<T, ?>> Check(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefCheck<T,?>> md) {
            return Check(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定勾选框并配置
        default <T extends CompoundButton> Component<T, RefCheck<T, ?>> Check(T view, Method<RefCheck<T, ?>> md) {
            return new Component<>(new RefCheck<>(view), md);
        }

        // 直接创建单选框并配置
        default Component<RadioButton, RefCheck<RadioButton, ?>> Radio(Method<RefCheck<RadioButton,?>> md) {
            return Radio(new RadioButton(ctx()), md);
        }

        // 给定类型创建单选框并配置
        default <T extends RadioButton> Component<T, RefCheck<T, ?>> Radio(Class<T> clazz, Method<RefCheck<T,?>> md) {
            return Radio(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建单选框并配置(+attrs)
        default <T extends RadioButton> Component<T, RefCheck<T, ?>> Radio(Class<T> clazz, AttributeSet attrs, Method<RefCheck<T,?>> md) {
            return Radio(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建单选框并配置(+attrs,+defStyleAttr)
        default <T extends RadioButton> Component<T, RefCheck<T, ?>> Radio(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefCheck<T,?>> md) {
            return Radio(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建单选框并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends RadioButton> Component<T, RefCheck<T, ?>> Radio(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefCheck<T,?>> md) {
            return Radio(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定单选框并配置
        default <T extends RadioButton> Component<T, RefCheck<T, ?>> Radio(T view, Method<RefCheck<T, ?>> md) {
            return new Component<>(new RefCheck<>(view), md);
        }

    }

}
