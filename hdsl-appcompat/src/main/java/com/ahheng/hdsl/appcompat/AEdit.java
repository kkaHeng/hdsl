/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.util.AttributeSet;
import android.widget.EditText;

import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.OnReceiveContentListener;
import androidx.core.view.ViewCompat;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.text.RefEdit;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 输入框引用
// 补充内容接收能力，其余继承自 RefEdit
public class AEdit<V extends EditText, T extends AEdit<V, T>> extends RefEdit<V, T> {

    public AEdit(V ref) {
        super(ref);
    }

    // 设置内容接收监听（富文本粘贴、图片拖入等）
    public T contentReceiver(String[] mimeTypes, OnReceiveContentListener listener) {
        ViewCompat.setOnReceiveContentListener(ref(), mimeTypes, listener);
        return me();
    }

    // 设置内容接收监听，默认接收文本、图片、HTML
    // Android 不允许通配符以 * 开头，必须显式列出具体类型
    public T contentReceiver(OnReceiveContentListener listener) {
        return contentReceiver(new String[]{
                "text/*", "image/*", "application/xhtml+xml"
        }, listener);
    }

    public interface HAEdit extends CtxProvider {

        default Component<AppCompatEditText, AEdit<AppCompatEditText, ?>> AEdit(
                Method<AEdit<AppCompatEditText, ?>> md) {
            return AEdit(new AppCompatEditText(ctx()), md);
        }

        default <T extends EditText> Component<T, AEdit<T, ?>> AEdit(T view, Method<AEdit<T, ?>> md) {
            return new Component<>(new AEdit<>(view), md);
        }

        default <T extends EditText> Component<T, AEdit<T, ?>> AEdit(Class<T> clazz, Method<AEdit<T, ?>> md) {
            return AEdit(HUtils.create(clazz, ctx()), md);
        }

        default <T extends EditText> Component<T, AEdit<T, ?>> AEdit(Class<T> clazz, AttributeSet attrs, Method<AEdit<T, ?>> md) {
            return AEdit(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
