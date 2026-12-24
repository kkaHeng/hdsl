/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.text;

import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.Switch;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// 开关引用
public class RefSwitch<V extends Switch, T extends RefSwitch<V, T>>
        extends RefCheck<V, T> {

    public RefSwitch(V view) {
        super(view);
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

    // 设置轨道着色
    public T trackTint(ColorStateList list) {
        ref().setTrackTintList(list);
        return me();
    }

    // 设置轨道着色
    public T trackTint(int color) {
        return trackTint(ColorStateList.valueOf(color));
    }

    // 设置显示文字
    public T showText(boolean showText) {
        ref().setShowText(showText);
        return me();
    }

    // 设置显示文字
    public T showText() {
        return showText(true);
    }

    // 设置最小宽度。像素
    public T switchMinWidth(int width) {
        ref().setSwitchMinWidth(width);
        return me();
    }

    // 设置最小宽度。DP
    public T switchMinWidthDp(float width) {
        return switchMinWidth(dp2px(width));
    }

    // 设置开关内边距。像素
    public T switchPadding(int padding) {
        ref().setSwitchPadding(padding);
        return me();
    }

    // 设置开关内边距。DP
    public T switchPaddingDp(float padding) {
        return switchPadding(dp2px(padding));
    }

    public interface HSwitch extends CtxProvider {

        // 直接创建开关并配置
        default Component<Switch, RefSwitch<Switch, ?>> Switch(Method<RefSwitch<Switch,?>> md) {
            return Switch(new Switch(ctx()), md);
        }

        // 给定类型创建开关并配置
        default <T extends Switch> Component<T, RefSwitch<T, ?>> Switch(Class<T> clazz, Method<RefSwitch<T,?>> md) {
            return Switch(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建开关并配置(+attrs)
        default <T extends Switch> Component<T, RefSwitch<T, ?>> Switch(Class<T> clazz, AttributeSet attrs, Method<RefSwitch<T,?>> md) {
            return Switch(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建开关并配置(+attrs,+defStyleAttr)
        default <T extends Switch> Component<T, RefSwitch<T, ?>> Switch(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefSwitch<T,?>> md) {
            return Switch(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建开关并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends Switch> Component<T, RefSwitch<T, ?>> Switch(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefSwitch<T,?>> md) {
            return Switch(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定开关并配置
        default <T extends Switch> Component<T, RefSwitch<T, ?>> Switch(T view, Method<RefSwitch<T, ?>> md) {
            return new Component<>(new RefSwitch<>(view), md);
        }

    }

}
