/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.util.AttributeSet;
import android.widget.AutoCompleteTextView;
import android.widget.ListAdapter;

import androidx.appcompat.widget.AppCompatAutoCompleteTextView;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.text.RefEdit;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 自动补全输入框引用
public class AAutoComplete<V extends AutoCompleteTextView, T extends AAutoComplete<V, T>>
        extends RefEdit<V, T> {

    public AAutoComplete(V ref) {
        super(ref);
    }

    // 设置候选适配器
    public <A extends ListAdapter & android.widget.Filterable> T adapter(A adapter) {
        ref().setAdapter(adapter);
        return me();
    }

    // 设置提示条数下限
    public T threshold(int threshold) {
        ref().setThreshold(threshold);
        return me();
    }

    // 设置下拉宽度
    public T dropDownWidth(int width) {
        ref().setDropDownWidth(width);
        return me();
    }

    // 设置下拉高度
    public T dropDownHeight(int height) {
        ref().setDropDownHeight(height);
        return me();
    }

    // 设置下拉背景
    public T dropDownBackground(int resId) {
        ref().setDropDownBackgroundResource(resId);
        return me();
    }

    // 设置每次输入都重新过滤
    public T thresholdAlwaysVisible() {
        ref().setThreshold(1);
        return me();
    }

    // 显示下拉候选
    // 会创建 PopupWindow，控件必须已挂到窗口，构建期调用会抛 BadTokenException
    public T showDropDown() {
        ref().showDropDown();
        return me();
    }

    // 收起下拉候选
    public T dismissDropDown() {
        ref().dismissDropDown();
        return me();
    }

    public interface HAAutoComplete extends CtxProvider {

        default Component<AppCompatAutoCompleteTextView, AAutoComplete<AppCompatAutoCompleteTextView, ?>> AAutoComplete(
                Method<AAutoComplete<AppCompatAutoCompleteTextView, ?>> md) {
            return AAutoComplete(new AppCompatAutoCompleteTextView(ctx()), md);
        }

        default <T extends AutoCompleteTextView> Component<T, AAutoComplete<T, ?>> AAutoComplete(
                T view, Method<AAutoComplete<T, ?>> md) {
            return new Component<>(new AAutoComplete<>(view), md);
        }

        default <T extends AutoCompleteTextView> Component<T, AAutoComplete<T, ?>> AAutoComplete(
                Class<T> clazz, Method<AAutoComplete<T, ?>> md) {
            return AAutoComplete(HUtils.create(clazz, ctx()), md);
        }

        default <T extends AutoCompleteTextView> Component<T, AAutoComplete<T, ?>> AAutoComplete(
                Class<T> clazz, AttributeSet attrs, Method<AAutoComplete<T, ?>> md) {
            return AAutoComplete(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
