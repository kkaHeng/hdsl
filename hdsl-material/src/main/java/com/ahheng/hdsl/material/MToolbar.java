/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.appcompat.AToolbar;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.appbar.MaterialToolbar;

// Material 工具栏引用
// MaterialToolbar 在 Toolbar 之上补充了导航图标的着色与居中标题
public class MToolbar<V extends MaterialToolbar, T extends MToolbar<V, T>> extends AToolbar<V, T> {

    public MToolbar(V ref) {
        super(ref);
    }

    // 设置标题是否居中
    public T titleCentered(boolean centered) {
        ref().setTitleCentered(centered);
        return me();
    }

    // 设置标题居中
    public T titleCentered() {
        return titleCentered(true);
    }

    // 设置副标题是否居中
    public T subtitleCentered(boolean centered) {
        ref().setSubtitleCentered(centered);
        return me();
    }

    // 设置副标题居中
    public T subtitleCentered() {
        return subtitleCentered(true);
    }

    // 设置导航图标着色
    public T navigationIconTint(int color) {
        ref().setNavigationIconTint(color);
        return me();
    }

    // 设置 Logo 缩放方式
    public T logoScaleType(android.widget.ImageView.ScaleType scaleType) {
        ref().setLogoScaleType(scaleType);
        return me();
    }

    // 设置 Logo 自动调整边界
    public T logoAdjustViewBounds(boolean adjust) {
        ref().setLogoAdjustViewBounds(adjust);
        return me();
    }

    public interface HMToolbar extends CtxProvider {

        default Component<MaterialToolbar, MToolbar<MaterialToolbar, ?>> MToolbar(
                Method<MToolbar<MaterialToolbar, ?>> md) {
            return MToolbar(new MaterialToolbar(ctx()), md);
        }

        default <T extends MaterialToolbar> Component<T, MToolbar<T, ?>> MToolbar(T view, Method<MToolbar<T, ?>> md) {
            return new Component<>(new MToolbar<>(view), md);
        }

        default <T extends MaterialToolbar> Component<T, MToolbar<T, ?>> MToolbar(Class<T> clazz, Method<MToolbar<T, ?>> md) {
            return MToolbar(HUtils.create(clazz, ctx()), md);
        }

        default <T extends MaterialToolbar> Component<T, MToolbar<T, ?>> MToolbar(Class<T> clazz, AttributeSet attrs, Method<MToolbar<T, ?>> md) {
            return MToolbar(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
