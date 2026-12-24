/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.util.AttributeSet;
import android.widget.RatingBar;

import androidx.appcompat.widget.AppCompatRatingBar;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.progress.RefRating;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 评分条引用
// AppCompatRatingBar 无独有属性，这里只提供类型入口
public class ARating<V extends RatingBar, T extends ARating<V, T>> extends RefRating<V, T> {

    public ARating(V ref) {
        super(ref);
    }

    public interface HARating extends CtxProvider {

        default Component<AppCompatRatingBar, ARating<AppCompatRatingBar, ?>> ARating(
                Method<ARating<AppCompatRatingBar, ?>> md) {
            return ARating(new AppCompatRatingBar(ctx()), md);
        }

        default <T extends RatingBar> Component<T, ARating<T, ?>> ARating(
                T view, Method<ARating<T, ?>> md) {
            return new Component<>(new ARating<>(view), md);
        }

        default <T extends RatingBar> Component<T, ARating<T, ?>> ARating(
                Class<T> clazz, Method<ARating<T, ?>> md) {
            return ARating(HUtils.create(clazz, ctx()), md);
        }

        default <T extends RatingBar> Component<T, ARating<T, ?>> ARating(
                Class<T> clazz, AttributeSet attrs, Method<ARating<T, ?>> md) {
            return ARating(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
