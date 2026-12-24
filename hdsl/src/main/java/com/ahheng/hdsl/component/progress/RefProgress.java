/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.progress;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.util.HUtils;

// 进度条引用
public class RefProgress<V extends ProgressBar, T extends RefProgress<V, T>>
        extends RefView<V, T> {

    public RefProgress(V view) {
        super(view);
    }

    // 设置最大值
    public T max(int max) {
        ref().setMax(max);
        return me();
    }

    // 设置进度
    public T progress(int progress) {
        ref().setProgress(progress);
        return me();
    }

    // 设置第二进度
    public T secondary(int secondaryProgress) {
        ref().setSecondaryProgress(secondaryProgress);
        return me();
    }

    // 设置不确定模式
    public T indeterminate(boolean indeterminate) {
        ref().setIndeterminate(indeterminate);
        return me();
    }

    // 设置不确定模式
    public T indeterminate() {
        return indeterminate(true);
    }

    // 设置不确定进度图
    public T indeterminateIcon(Drawable drawable) {
        ref().setIndeterminateDrawable(drawable);
        return me();
    }

    // 设置不确定进度图
    public T indeterminateIcon(int id) {
        return indeterminateIcon(drawable(id));
    }

    // 设置进度图
    public T progressIcon(Drawable drawable) {
        ref().setProgressDrawable(drawable);
        return me();
    }

    // 设置进度图
    public T progressIcon(int id) {
        return progressIcon(drawable(id));
    }

    // 设置进度着色
    public T progressTint(ColorStateList list) {
        ref().setProgressTintList(list);
        return me();
    }

    // 设置进度着色
    public T progressTint(int color) {
        return progressTint(ColorStateList.valueOf(color));
    }

    // 设置进度背景着色
    public T progressBgTint(ColorStateList list) {
        ref().setProgressBackgroundTintList(list);
        return me();
    }

    // 设置进度背景着色
    public T progressBgTint(int color) {
        return progressBgTint(ColorStateList.valueOf(color));
    }

    // 设置不确定进度着色
    public T indeterminateTint(ColorStateList list) {
        ref().setIndeterminateTintList(list);
        return me();
    }

    // 设置不确定进度着色
    public T indeterminateTint(int color) {
        return indeterminateTint(ColorStateList.valueOf(color));
    }

    public interface HProgress extends CtxProvider {

        // 直接创建进度条并配置
        default Component<ProgressBar, RefProgress<ProgressBar, ?>> Progress(Method<RefProgress<ProgressBar,?>> md) {
            return Progress(new ProgressBar(ctx()), md);
        }

        // 给定类型创建进度条并配置
        default <T extends ProgressBar> Component<T, RefProgress<T, ?>> Progress(Class<T> clazz, Method<RefProgress<T,?>> md) {
            return Progress(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建进度条并配置(+attrs)
        default <T extends ProgressBar> Component<T, RefProgress<T, ?>> Progress(Class<T> clazz, AttributeSet attrs, Method<RefProgress<T,?>> md) {
            return Progress(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建进度条并配置(+attrs,+defStyleAttr)
        default <T extends ProgressBar> Component<T, RefProgress<T, ?>> Progress(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefProgress<T,?>> md) {
            return Progress(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建进度条并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends ProgressBar> Component<T, RefProgress<T, ?>> Progress(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefProgress<T,?>> md) {
            return Progress(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定进度条并配置
        default <T extends ProgressBar> Component<T, RefProgress<T, ?>> Progress(T view, Method<RefProgress<T, ?>> md) {
            return new Component<>(new RefProgress<>(view), md);
        }

    }

}
