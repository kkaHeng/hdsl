/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.text;

import android.text.InputFilter;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.widget.EditText;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// 输入框引用
public class RefEdit<V extends EditText, T extends RefEdit<V, T>>
        extends RefText<V, T> {

    public RefEdit(V view) {
        super(view);
    }

    // 设置输入类型
    public T inputType(int inputType) {
        ref().setInputType(inputType);
        return me();
    }

    // 设置 IME 选项
    public T imeOptions(int imeOptions) {
        ref().setImeOptions(imeOptions);
        return me();
    }

    // 设置最大长度
    public T maxLength(int maxLength) {
        ref().setFilters(new InputFilter[]{new InputFilter.LengthFilter(maxLength)});
        return me();
    }

    // 设置全选聚焦
    public T selectAll(boolean selectAllOnFocus) {
        ref().setSelectAllOnFocus(selectAllOnFocus);
        return me();
    }

    // 设置全选聚焦
    public T selectAll() {
        return selectAll(true);
    }

    // 设置允许输入的字符
    public T digits(CharSequence digits) {
        ref().setKeyListener(DigitsKeyListener.getInstance(digits.toString()));
        return me();
    }

    // 设置文本变化监听器
    public T onTextChange(InputListener l) {
    	ref().addTextChangedListener(l);
        return me();
    }

    public interface HEdit extends CtxProvider {

        // 直接创建输入框并配置
        default Component<EditText, RefEdit<EditText, ?>> Edit(Method<RefEdit<EditText,?>> md) {
            return Edit(new EditText(ctx()), md);
        }

        // 给定类型创建输入框并配置
        default <T extends EditText> Component<T, RefEdit<T, ?>> Edit(Class<T> clazz, Method<RefEdit<T,?>> md) {
            return Edit(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建输入框并配置(+attrs)
        default <T extends EditText> Component<T, RefEdit<T, ?>> Edit(Class<T> clazz, AttributeSet attrs, Method<RefEdit<T,?>> md) {
            return Edit(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建输入框并配置(+attrs,+defStyleAttr)
        default <T extends EditText> Component<T, RefEdit<T, ?>> Edit(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefEdit<T,?>> md) {
            return Edit(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建输入框并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends EditText> Component<T, RefEdit<T, ?>> Edit(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefEdit<T,?>> md) {
            return Edit(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定输入框并配置
        default <T extends EditText> Component<T, RefEdit<T, ?>> Edit(T view, Method<RefEdit<T, ?>> md) {
            return new Component<>(new RefEdit<>(view), md);
        }

    }

}
