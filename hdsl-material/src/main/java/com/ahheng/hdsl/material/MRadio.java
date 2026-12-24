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
import com.google.android.material.radiobutton.MaterialRadioButton;

// Material 单选框引用
// 属性与 AppCompat 单选框一致，这里只做类型入口
public class MRadio<V extends MaterialRadioButton, T extends MRadio<V, T>> extends ACheck<V, T> {

    public MRadio(V ref) {
        super(ref);
    }

    public interface HMRadio extends CtxProvider {

        default Component<MaterialRadioButton, MRadio<MaterialRadioButton, ?>> MRadio(
                Method<MRadio<MaterialRadioButton, ?>> md) {
            return MRadio(new MaterialRadioButton(ctx()), md);
        }

        default <T extends MaterialRadioButton> Component<T, MRadio<T, ?>> MRadio(
                T view, Method<MRadio<T, ?>> md) {
            return new Component<>(new MRadio<>(view), md);
        }

        default <T extends MaterialRadioButton> Component<T, MRadio<T, ?>> MRadio(
                Class<T> clazz, Method<MRadio<T, ?>> md) {
            return MRadio(HUtils.create(clazz, ctx()), md);
        }

        default <T extends MaterialRadioButton> Component<T, MRadio<T, ?>> MRadio(
                Class<T> clazz, AttributeSet attrs, Method<MRadio<T, ?>> md) {
            return MRadio(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
