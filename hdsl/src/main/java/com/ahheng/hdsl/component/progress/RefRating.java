/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.progress;

import android.util.AttributeSet;
import android.widget.RatingBar;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// 评分条引用
public class RefRating<V extends RatingBar, T extends RefRating<V, T>>
        extends RefProgress<V, T> {

    public RefRating(V view) {
        super(view);
    }

    // 设置星星数量
    public T stars(int numStars) {
        ref().setNumStars(numStars);
        return me();
    }

    // 设置评分
    public T rating(float rating) {
        ref().setRating(rating);
        return me();
    }

    // 设置步长
    public T stepSize(float stepSize) {
        ref().setStepSize(stepSize);
        return me();
    }

    // 设置只读
    public T indicator(boolean isIndicator) {
        ref().setIsIndicator(isIndicator);
        return me();
    }

    // 设置只读
    public T indicator() {
        return indicator(true);
    }

    // 设置评分监听
    public T onRatingChange(RatingBar.OnRatingBarChangeListener listener) {
        ref().setOnRatingBarChangeListener(listener);
        return me();
    }

    public interface HRating extends CtxProvider {

        // 直接创建评分条并配置
        default Component<RatingBar, RefRating<RatingBar, ?>> Rating(Method<RefRating<RatingBar,?>> md) {
            return Rating(new RatingBar(ctx()), md);
        }

        // 给定类型创建评分条并配置
        default <T extends RatingBar> Component<T, RefRating<T, ?>> Rating(Class<T> clazz, Method<RefRating<T,?>> md) {
            return Rating(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建评分条并配置(+attrs)
        default <T extends RatingBar> Component<T, RefRating<T, ?>> Rating(Class<T> clazz, AttributeSet attrs, Method<RefRating<T,?>> md) {
            return Rating(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建评分条并配置(+attrs,+defStyleAttr)
        default <T extends RatingBar> Component<T, RefRating<T, ?>> Rating(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefRating<T,?>> md) {
            return Rating(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建评分条并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends RatingBar> Component<T, RefRating<T, ?>> Rating(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefRating<T,?>> md) {
            return Rating(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定评分条并配置
        default <T extends RatingBar> Component<T, RefRating<T, ?>> Rating(T view, Method<RefRating<T, ?>> md) {
            return new Component<>(new RefRating<>(view), md);
        }

    }

}
