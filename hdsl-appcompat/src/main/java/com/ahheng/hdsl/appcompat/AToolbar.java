/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

import androidx.appcompat.widget.Toolbar;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 工具栏引用
public class AToolbar<V extends Toolbar, T extends AToolbar<V, T>> extends RefView<V, T> {

    public AToolbar(V ref) {
        super(ref);
    }

    // 设置标题
    public T title(CharSequence title) {
        ref().setTitle(title);
        return me();
    }

    // 设置副标题
    public T subtitle(CharSequence subtitle) {
        ref().setSubtitle(subtitle);
        return me();
    }

    // 设置标题颜色
    public T titleColor(int color) {
        ref().setTitleTextColor(color);
        return me();
    }

    // 设置标题颜色
    public T titleColor(ColorStateList colors) {
        ref().setTitleTextColor(colors);
        return me();
    }

    // 设置副标题颜色
    public T subtitleColor(int color) {
        ref().setSubtitleTextColor(color);
        return me();
    }

    // 设置副标题颜色
    public T subtitleColor(ColorStateList colors) {
        ref().setSubtitleTextColor(colors);
        return me();
    }

    // 设置标题文字外观
    public T titleTextAppearance(int resId) {
        ref().setTitleTextAppearance(ctx(), resId);
        return me();
    }

    // 设置副标题文字外观
    public T subtitleTextAppearance(int resId) {
        ref().setSubtitleTextAppearance(ctx(), resId);
        return me();
    }

    // 设置导航图标
    public T navigationIcon(Drawable drawable) {
        ref().setNavigationIcon(drawable);
        return me();
    }

    // 设置导航图标
    public T navigationIcon(int resId) {
        return navigationIcon(drawable(resId));
    }

    // 设置导航图标描述
    public T navigationContentDescription(CharSequence description) {
        ref().setNavigationContentDescription(description);
        return me();
    }

    // 设置导航按钮点击
    public T navigationOnClick(View.OnClickListener listener) {
        ref().setNavigationOnClickListener(listener);
        return me();
    }

    // 设置 Logo
    public T logo(Drawable drawable) {
        ref().setLogo(drawable);
        return me();
    }

    // 设置 Logo
    public T logo(int resId) {
        return logo(drawable(resId));
    }

    // 设置 Logo 描述
    public T logoDescription(CharSequence description) {
        ref().setLogoDescription(description);
        return me();
    }

    // 设置弹出主题
    public T popupTheme(int resId) {
        ref().setPopupTheme(resId);
        return me();
    }

    // 设置标题四边偏移
    public T titleMargin(int start, int top, int end, int bottom) {
        ref().setTitleMargin(start, top, end, bottom);
        return me();
    }

    // 设置标题四边偏移。DP
    public T titleMarginDp(float start, float top, float end, float bottom) {
        return titleMargin(dp2px(start), dp2px(top), dp2px(end), dp2px(bottom));
    }

    // 设置标题起始偏移
    public T titleMarginStart(int margin) {
        ref().setTitleMarginStart(margin);
        return me();
    }

    // 设置标题起始偏移。DP
    public T titleMarginStartDp(float margin) {
        return titleMarginStart(dp2px(margin));
    }

    // 设置标题结束偏移
    public T titleMarginEnd(int margin) {
        ref().setTitleMarginEnd(margin);
        return me();
    }

    // 设置标题结束偏移。DP
    public T titleMarginEndDp(float margin) {
        return titleMarginEnd(dp2px(margin));
    }

    // 设置标题顶部偏移
    public T titleMarginTop(int margin) {
        ref().setTitleMarginTop(margin);
        return me();
    }

    // 设置标题顶部偏移。DP
    public T titleMarginTopDp(float margin) {
        return titleMarginTop(dp2px(margin));
    }

    // 设置标题底部偏移
    public T titleMarginBottom(int margin) {
        ref().setTitleMarginBottom(margin);
        return me();
    }

    // 设置标题底部偏移。DP
    public T titleMarginBottomDp(float margin) {
        return titleMarginBottom(dp2px(margin));
    }

    public interface HAToolbar extends CtxProvider {

        default Component<Toolbar, AToolbar<Toolbar, ?>> AToolbar(Method<AToolbar<Toolbar, ?>> md) {
            return AToolbar(new Toolbar(ctx()), md);
        }

        default <T extends Toolbar> Component<T, AToolbar<T, ?>> AToolbar(T view, Method<AToolbar<T, ?>> md) {
            return new Component<>(new AToolbar<>(view), md);
        }

        default <T extends Toolbar> Component<T, AToolbar<T, ?>> AToolbar(Class<T> clazz, Method<AToolbar<T, ?>> md) {
            return AToolbar(HUtils.create(clazz, ctx()), md);
        }

        default <T extends Toolbar> Component<T, AToolbar<T, ?>> AToolbar(Class<T> clazz, AttributeSet attrs, Method<AToolbar<T, ?>> md) {
            return AToolbar(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
