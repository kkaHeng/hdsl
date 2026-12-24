/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

import android.util.AttributeSet;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefLayout;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.chip.ChipGroup;

// Material 纸片组引用
public class MChipGroup<V extends ChipGroup, T extends MChipGroup<V, T>> extends RefLayout<V, T> {

    public MChipGroup(V ref) {
        super(ref);
    }

    // 设置单选
    public T singleSelection(boolean single) {
        ref().setSingleSelection(single);
        return me();
    }

    // 设置单选
    public T singleSelection() {
        return singleSelection(true);
    }

    // 选中指定纸片
    public T check(int id) {
        ref().check(id);
        return me();
    }

    // 清除选中
    public T clearCheck() {
        ref().clearCheck();
        return me();
    }

    // 设置横向间距
    public T chipSpacingHorizontal(int spacing) {
        ref().setChipSpacingHorizontal(spacing);
        return me();
    }

    // 设置横向间距。DP
    public T chipSpacingHorizontalDp(float spacing) {
        return chipSpacingHorizontal(dp2px(spacing));
    }

    // 设置纵向间距
    public T chipSpacingVertical(int spacing) {
        ref().setChipSpacingVertical(spacing);
        return me();
    }

    // 设置纵向间距。DP
    public T chipSpacingVerticalDp(float spacing) {
        return chipSpacingVertical(dp2px(spacing));
    }

    // 设置换行方式
    public T flexWrap(int wrap) {
        ref().setFlexWrap(wrap);
        return me();
    }

    // 设置选中变化监听
    public T onCheckedChange(ChipGroup.OnCheckedStateChangeListener listener) {
        ref().setOnCheckedStateChangeListener(listener);
        return me();
    }

    public interface HMChipGroup extends CtxProvider {

        default Component<ChipGroup, MChipGroup<ChipGroup, ?>> MChipGroup(
                Method<MChipGroup<ChipGroup, ?>> md) {
            return MChipGroup(new ChipGroup(ctx()), md);
        }

        default <T extends ChipGroup> Component<T, MChipGroup<T, ?>> MChipGroup(
                T view, Method<MChipGroup<T, ?>> md) {
            return new Component<>(new MChipGroup<>(view), md);
        }

        default <T extends ChipGroup> Component<T, MChipGroup<T, ?>> MChipGroup(
                Class<T> clazz, Method<MChipGroup<T, ?>> md) {
            return MChipGroup(HUtils.create(clazz, ctx()), md);
        }

        default <T extends ChipGroup> Component<T, MChipGroup<T, ?>> MChipGroup(
                Class<T> clazz, AttributeSet attrs, Method<MChipGroup<T, ?>> md) {
            return MChipGroup(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
