/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.util.AttributeSet;
import android.widget.Button;

import androidx.appcompat.widget.AppCompatButton;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 按钮引用
// 独有属性(自动字号、复合图形着色、表情兼容)继承自 AText
public class AButton<V extends Button, T extends AButton<V, T>> extends AText<V, T> {

    public AButton(V ref) {
        super(ref);
    }

    // 设置文本是否全大写
    public T allCaps(boolean allCaps) {
        ref().setAllCaps(allCaps);
        return me();
    }

    // 设置文本全大写
    public T allCaps() {
        return allCaps(true);
    }

    public interface HAButton extends CtxProvider {

        default Component<AppCompatButton, AButton<AppCompatButton, ?>> AButton(
                Method<AButton<AppCompatButton, ?>> md) {
            return AButton(new AppCompatButton(ctx()), md);
        }

        default <T extends Button> Component<T, AButton<T, ?>> AButton(T view, Method<AButton<T, ?>> md) {
            return new Component<>(new AButton<>(view), md);
        }

        default <T extends Button> Component<T, AButton<T, ?>> AButton(Class<T> clazz, Method<AButton<T, ?>> md) {
            return AButton(HUtils.create(clazz, ctx()), md);
        }

        default <T extends Button> Component<T, AButton<T, ?>> AButton(Class<T> clazz, AttributeSet attrs, Method<AButton<T, ?>> md) {
            return AButton(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
