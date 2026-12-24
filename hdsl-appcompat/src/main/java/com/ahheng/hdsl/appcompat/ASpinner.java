/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.util.AttributeSet;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

import androidx.appcompat.widget.AppCompatSpinner;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 下拉框引用
public class ASpinner<V extends Spinner, T extends ASpinner<V, T>> extends RefView<V, T> {

    public ASpinner(V ref) {
        super(ref);
    }

    // 设置数据适配器
    public T adapter(SpinnerAdapter adapter) {
        ref().setAdapter(adapter);
        return me();
    }

    // 设置选中项
    public T selection(int position) {
        ref().setSelection(position);
        return me();
    }

    // 设置选中项
    public T selection(int position, boolean animate) {
        ref().setSelection(position, animate);
        return me();
    }

    // 设置下拉横向偏移
    public T dropDownHorizontalOffset(int offset) {
        ref().setDropDownHorizontalOffset(offset);
        return me();
    }

    // 设置下拉纵向偏移
    public T dropDownVerticalOffset(int offset) {
        ref().setDropDownVerticalOffset(offset);
        return me();
    }

    // 设置下拉宽度
    public T dropDownWidth(int width) {
        ref().setDropDownWidth(width);
        return me();
    }

    // 设置选中监听
    public T onItemSelected(android.widget.AdapterView.OnItemSelectedListener listener) {
        ref().setOnItemSelectedListener(listener);
        return me();
    }

    public interface HASpinner extends CtxProvider {

        default Component<AppCompatSpinner, ASpinner<AppCompatSpinner, ?>> ASpinner(
                Method<ASpinner<AppCompatSpinner, ?>> md) {
            return ASpinner(new AppCompatSpinner(ctx()), md);
        }

        default <T extends Spinner> Component<T, ASpinner<T, ?>> ASpinner(
                T view, Method<ASpinner<T, ?>> md) {
            return new Component<>(new ASpinner<>(view), md);
        }

        default <T extends Spinner> Component<T, ASpinner<T, ?>> ASpinner(
                Class<T> clazz, Method<ASpinner<T, ?>> md) {
            return ASpinner(HUtils.create(clazz, ctx()), md);
        }

        default <T extends Spinner> Component<T, ASpinner<T, ?>> ASpinner(
                Class<T> clazz, AttributeSet attrs, Method<ASpinner<T, ?>> md) {
            return ASpinner(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
