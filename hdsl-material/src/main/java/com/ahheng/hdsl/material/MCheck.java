/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.appcompat.ACheck;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.checkbox.MaterialCheckBox;

// Material 复选框引用
// 属性与 AppCompat 复选框一致，这里只做类型入口
public class MCheck<V extends MaterialCheckBox, T extends MCheck<V, T>> extends ACheck<V, T> {

    public MCheck(V ref) {
        super(ref);
    }

    public interface HMCheck extends CtxProvider {

        default Component<MaterialCheckBox, MCheck<MaterialCheckBox, ?>> MCheck(
                Method<MCheck<MaterialCheckBox, ?>> md) {
            return MCheck(new MaterialCheckBox(ctx()), md);
        }

        default <T extends MaterialCheckBox> Component<T, MCheck<T, ?>> MCheck(
                T view, Method<MCheck<T, ?>> md) {
            return new Component<>(new MCheck<>(view), md);
        }

        default <T extends MaterialCheckBox> Component<T, MCheck<T, ?>> MCheck(
                Class<T> clazz, Method<MCheck<T, ?>> md) {
            return MCheck(HUtils.create(clazz, ctx()), md);
        }

        default <T extends MaterialCheckBox> Component<T, MCheck<T, ?>> MCheck(
                Class<T> clazz, AttributeSet attrs, Method<MCheck<T, ?>> md) {
            return MCheck(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
