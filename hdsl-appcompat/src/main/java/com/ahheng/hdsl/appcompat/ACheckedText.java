/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.util.AttributeSet;
import android.widget.CheckedTextView;

import androidx.appcompat.widget.AppCompatCheckedTextView;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.text.RefText;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 可选中文本引用
public class ACheckedText<V extends CheckedTextView, T extends ACheckedText<V, T>> extends RefText<V, T> {

    public ACheckedText(V ref) {
        super(ref);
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

    // 切换选中
    public T toggle() {
        ref().toggle();
        return me();
    }

    // 设置选中标记着色
    public T checkMarkTint(int color) {
        ref().setCheckMarkTintList(android.content.res.ColorStateList.valueOf(color));
        return me();
    }

    public interface HACheckedText extends CtxProvider {

        default Component<AppCompatCheckedTextView, ACheckedText<AppCompatCheckedTextView, ?>> ACheckedText(
                Method<ACheckedText<AppCompatCheckedTextView, ?>> md) {
            return ACheckedText(new AppCompatCheckedTextView(ctx()), md);
        }

        default <T extends CheckedTextView> Component<T, ACheckedText<T, ?>> ACheckedText(
                T view, Method<ACheckedText<T, ?>> md) {
            return new Component<>(new ACheckedText<>(view), md);
        }

        default <T extends CheckedTextView> Component<T, ACheckedText<T, ?>> ACheckedText(
                Class<T> clazz, Method<ACheckedText<T, ?>> md) {
            return ACheckedText(HUtils.create(clazz, ctx()), md);
        }

        default <T extends CheckedTextView> Component<T, ACheckedText<T, ?>> ACheckedText(
                Class<T> clazz, AttributeSet attrs, Method<ACheckedText<T, ?>> md) {
            return ACheckedText(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
