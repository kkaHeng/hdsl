/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.text.PrecomputedTextCompat;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.text.RefText;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 文本框引用
// 只补充 AppCompatTextView 独有的能力，通用属性继承自 RefText
public class AText<V extends TextView, T extends AText<V, T>> extends RefText<V, T> {

    public AText(V ref) {
        super(ref);
    }

    private AppCompatTextView ac() {
        return ref() instanceof AppCompatTextView ? (AppCompatTextView) ref() : null;
    }

    // 自动调整字号，按配置区间
    public T autoSize(int min, int max, int stepSize, int unit) {
        AppCompatTextView v = ac();
        if (v != null) v.setAutoSizeTextTypeUniformWithConfiguration(min, max, stepSize, unit);
        return me();
    }

    // 自动调整字号，按预设档位
    public T autoSize(int[] sizes, int unit) {
        AppCompatTextView v = ac();
        if (v != null) v.setAutoSizeTextTypeUniformWithPresetSizes(sizes, unit);
        return me();
    }

    // 关闭自动调整字号
    public T autoSizeNone() {
        AppCompatTextView v = ac();
        if (v != null) v.setAutoSizeTextTypeWithDefaults(AppCompatTextView.AUTO_SIZE_TEXT_TYPE_NONE);
        return me();
    }

    // 设置复合图形着色
    public T compoundDrawableTint(ColorStateList list) {
        AppCompatTextView v = ac();
        if (v != null) v.setSupportCompoundDrawablesTintList(list);
        return me();
    }

    // 设置复合图形着色
    public T compoundDrawableTint(int color) {
        return compoundDrawableTint(ColorStateList.valueOf(color));
    }

    // 设置复合图形着色模式
    public T compoundDrawableTintMode(PorterDuff.Mode mode) {
        AppCompatTextView v = ac();
        if (v != null) v.setSupportCompoundDrawablesTintMode(mode);
        return me();
    }

    // 设置表情兼容开关
    public T emojiCompat(boolean enabled) {
        AppCompatTextView v = ac();
        if (v != null) v.setEmojiCompatEnabled(enabled);
        return me();
    }

    // 设置预计算文本，避免布局期重复测量
    // 排版参数取自控件自身，调用方不需要也不能自己构造，否则参数不匹配会直接抛异常
    public T precomputedText(CharSequence text) {
        AppCompatTextView v = ac();
        if (v != null) {
            PrecomputedTextCompat.Params params = v.getTextMetricsParamsCompat();
            v.setPrecomputedText(PrecomputedTextCompat.create(text, params));
        }
        return me();
    }

    // 设置预计算文本，排版参数由调用方提供
    // 参数必须与控件当前设置完全一致，否则抛出 IllegalArgumentException
    public T precomputedText(CharSequence text, PrecomputedTextCompat.Params params) {
        AppCompatTextView v = ac();
        if (v != null) {
            v.setTextMetricsParamsCompat(params);
            v.setPrecomputedText(PrecomputedTextCompat.create(text, params));
        }
        return me();
    }

    public interface HAText extends CtxProvider {

        // 直接创建并配置
        default Component<AppCompatTextView, AText<AppCompatTextView, ?>> AText(
                Method<AText<AppCompatTextView, ?>> md) {
            return AText(new AppCompatTextView(ctx()), md);
        }

        // 给定控件并配置
        default <T extends TextView> Component<T, AText<T, ?>> AText(T view, Method<AText<T, ?>> md) {
            return new Component<>(new AText<>(view), md);
        }

        // 给定类型创建并配置
        default <T extends TextView> Component<T, AText<T, ?>> AText(Class<T> clazz, Method<AText<T, ?>> md) {
            return AText(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建并配置(+attrs)
        default <T extends TextView> Component<T, AText<T, ?>> AText(Class<T> clazz, AttributeSet attrs, Method<AText<T, ?>> md) {
            return AText(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
