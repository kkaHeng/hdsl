/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.appcompat.AText;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.textview.MaterialTextView;

// Material 文本框引用
// 属性与 AppCompat 文本框一致，这里只做类型入口
public class MText<V extends MaterialTextView, T extends MText<V, T>> extends AText<V, T> {

    public MText(V ref) {
        super(ref);
    }

    public interface HMText extends CtxProvider {

        default Component<MaterialTextView, MText<MaterialTextView, ?>> MText(
                Method<MText<MaterialTextView, ?>> md) {
            return MText(new MaterialTextView(ctx()), md);
        }

        default <T extends MaterialTextView> Component<T, MText<T, ?>> MText(
                T view, Method<MText<T, ?>> md) {
            return new Component<>(new MText<>(view), md);
        }

        default <T extends MaterialTextView> Component<T, MText<T, ?>> MText(
                Class<T> clazz, Method<MText<T, ?>> md) {
            return MText(HUtils.create(clazz, ctx()), md);
        }

        default <T extends MaterialTextView> Component<T, MText<T, ?>> MText(
                Class<T> clazz, AttributeSet attrs, Method<MText<T, ?>> md) {
            return MText(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
