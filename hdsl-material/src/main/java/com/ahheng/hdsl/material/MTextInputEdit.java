/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.appcompat.AEdit;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

// Material 输入框内容控件引用
// 与 MTextField 配合使用，负责文字、提示、图标等输入框本体属性
public class MTextInputEdit<V extends TextInputEditText, T extends MTextInputEdit<V, T>>
        extends AEdit<V, T> {

    public MTextInputEdit(V ref) {
        super(ref);
    }

    // 设置获得焦点时把布局滚动到可见区域
    public T layoutFocusedRectEnabled(boolean enabled) {
        ref().setTextInputLayoutFocusedRectEnabled(enabled);
        return me();
    }

    public interface HMTextInputEdit extends CtxProvider {

        default Component<TextInputEditText, MTextInputEdit<TextInputEditText, ?>> MTextInputEdit(
                Method<MTextInputEdit<TextInputEditText, ?>> md) {
            return MTextInputEdit(new TextInputEditText(ctx()), md);
        }

        default <T extends TextInputEditText> Component<T, MTextInputEdit<T, ?>> MTextInputEdit(
                T view, Method<MTextInputEdit<T, ?>> md) {
            return new Component<>(new MTextInputEdit<>(view), md);
        }

        default <T extends TextInputEditText> Component<T, MTextInputEdit<T, ?>> MTextInputEdit(
                Class<T> clazz, Method<MTextInputEdit<T, ?>> md) {
            return MTextInputEdit(HUtils.create(clazz, ctx()), md);
        }

        default <T extends TextInputEditText> Component<T, MTextInputEdit<T, ?>> MTextInputEdit(
                Class<T> clazz, AttributeSet attrs, Method<MTextInputEdit<T, ?>> md) {
            return MTextInputEdit(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
