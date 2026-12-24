/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.content.res.ColorStateList;
import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

// Material 扩展浮动按钮引用
// ExtendedFloatingActionButton 继承 MaterialButton，属性与 MButton 一致
public class MExtendedFab<V extends ExtendedFloatingActionButton, T extends MExtendedFab<V, T>>
        extends MButton<V, T> {

    public MExtendedFab(V ref) {
        super(ref);
    }

    // 设置展开状态
    public T extended(boolean extended) {
        ref().setExtended(extended);
        return me();
    }

    // 设置展开状态
    public T extended() {
        return extended(true);
    }

    // 设置展开前的图标着色
    public T iconTint(ColorStateList colors) {
        ref().setIconTint(colors);
        return me();
    }

    // 设置展开前的图标着色
    public T iconTint(int color) {
        return iconTint(ColorStateList.valueOf(color));
    }

    public interface HMExtendedFab extends CtxProvider {

        default Component<ExtendedFloatingActionButton, MExtendedFab<ExtendedFloatingActionButton, ?>> MExtendedFab(
                Method<MExtendedFab<ExtendedFloatingActionButton, ?>> md) {
            return MExtendedFab(new ExtendedFloatingActionButton(ctx()), md);
        }

        default <T extends ExtendedFloatingActionButton> Component<T, MExtendedFab<T, ?>> MExtendedFab(
                T view, Method<MExtendedFab<T, ?>> md) {
            return new Component<>(new MExtendedFab<>(view), md);
        }

        default <T extends ExtendedFloatingActionButton> Component<T, MExtendedFab<T, ?>> MExtendedFab(
                Class<T> clazz, Method<MExtendedFab<T, ?>> md) {
            return MExtendedFab(HUtils.create(clazz, ctx()), md);
        }

        default <T extends ExtendedFloatingActionButton> Component<T, MExtendedFab<T, ?>> MExtendedFab(
                Class<T> clazz, AttributeSet attrs, Method<MExtendedFab<T, ?>> md) {
            return MExtendedFab(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
