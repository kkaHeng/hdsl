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
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.util.HUtils;
import com.google.android.material.progressindicator.BaseProgressIndicator;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.progressindicator.LinearProgressIndicator;

// Material 进度指示器引用
// 补充轨道厚度、指示条颜色、轨道圆角等 Material 独有属性
public class MProgress<V extends BaseProgressIndicator<?>, T extends MProgress<V, T>>
        extends RefView<V, T> {

    public MProgress(V ref) {
        super(ref);
    }

    // 设置进度值
    public T progress(int progress) {
        ref().setProgress(progress);
        return me();
    }

    // 设置是否不确定进度
    public T indeterminate(boolean indeterminate) {
        ref().setIndeterminate(indeterminate);
        return me();
    }

    // 设置是否显示
    public T visibility(boolean visible) {
        ref().setVisibility(visible ? android.view.View.VISIBLE : android.view.View.GONE);
        return me();
    }

    // 设置轨道厚度
    public T trackThickness(int thickness) {
        ref().setTrackThickness(thickness);
        return me();
    }

    // 设置轨道厚度。DP
    public T trackThicknessDp(float thickness) {
        return trackThickness(dp2px(thickness));
    }

    // 设置指示条颜色
    public T indicatorColor(int... colors) {
        ref().setIndicatorColor(colors);
        return me();
    }

    // 设置轨道颜色
    public T trackColor(int color) {
        ref().setTrackColor(color);
        return me();
    }

    // 设置轨道圆角
    public T trackCornerRadius(int radius) {
        ref().setTrackCornerRadius(radius);
        return me();
    }

    // 设置指示条与轨道的间隙
    public T indicatorTrackGap(int size) {
        ref().setIndicatorTrackGapSize(size);
        return me();
    }

    // 设置显示与隐藏动画
    public T hideAnimationBehavior(int behavior) {
        ref().setHideAnimationBehavior(behavior);
        return me();
    }

    // 设置显示动画
    public T showAnimationBehavior(int behavior) {
        ref().setShowAnimationBehavior(behavior);
        return me();
    }

    public interface HMProgress extends CtxProvider {

        // 圆形进度
        default Component<CircularProgressIndicator, MProgress<CircularProgressIndicator, ?>> MCircularProgress(
                Method<MProgress<CircularProgressIndicator, ?>> md) {
            return MCircularProgress(new CircularProgressIndicator(ctx()), md);
        }

        default <T extends CircularProgressIndicator> Component<T, MProgress<T, ?>> MCircularProgress(
                T view, Method<MProgress<T, ?>> md) {
            return new Component<>(new MProgress<>(view), md);
        }

        // 线性进度
        default Component<LinearProgressIndicator, MProgress<LinearProgressIndicator, ?>> MLinearProgress(
                Method<MProgress<LinearProgressIndicator, ?>> md) {
            return MLinearProgress(new LinearProgressIndicator(ctx()), md);
        }

        default <T extends LinearProgressIndicator> Component<T, MProgress<T, ?>> MLinearProgress(
                T view, Method<MProgress<T, ?>> md) {
            return new Component<>(new MProgress<>(view), md);
        }

        default <T extends BaseProgressIndicator<?>> Component<T, MProgress<T, ?>> MProgress(
                Class<T> clazz, Method<MProgress<T, ?>> md) {
            return MProgress(HUtils.create(clazz, ctx()), md);
        }

        default <T extends BaseProgressIndicator<?>> Component<T, MProgress<T, ?>> MProgress(
                T view, Method<MProgress<T, ?>> md) {
            return new Component<>(new MProgress<>(view), md);
        }

        default <T extends BaseProgressIndicator<?>> Component<T, MProgress<T, ?>> MProgress(
                Class<T> clazz, AttributeSet attrs, Method<MProgress<T, ?>> md) {
            return MProgress(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
