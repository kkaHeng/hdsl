/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.appcompat.ASwitch;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.switchmaterial.SwitchMaterial;

// Material 开关引用
// 属性与 SwitchCompat 一致，这里只做类型入口
public class MSwitch<V extends SwitchMaterial, T extends MSwitch<V, T>> extends ASwitch<V, T> {

    public MSwitch(V ref) {
        super(ref);
    }

    public interface HMSwitch extends CtxProvider {

        default Component<SwitchMaterial, MSwitch<SwitchMaterial, ?>> MSwitch(
                Method<MSwitch<SwitchMaterial, ?>> md) {
            return MSwitch(new SwitchMaterial(ctx()), md);
        }

        default <T extends SwitchMaterial> Component<T, MSwitch<T, ?>> MSwitch(
                T view, Method<MSwitch<T, ?>> md) {
            return new Component<>(new MSwitch<>(view), md);
        }

        default <T extends SwitchMaterial> Component<T, MSwitch<T, ?>> MSwitch(
                Class<T> clazz, Method<MSwitch<T, ?>> md) {
            return MSwitch(HUtils.create(clazz, ctx()), md);
        }

        default <T extends SwitchMaterial> Component<T, MSwitch<T, ?>> MSwitch(
                Class<T> clazz, AttributeSet attrs, Method<MSwitch<T, ?>> md) {
            return MSwitch(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
