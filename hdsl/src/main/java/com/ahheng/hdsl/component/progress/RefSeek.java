/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.progress;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// 拖动条引用
public class RefSeek<V extends SeekBar, T extends RefSeek<V, T>>
        extends RefProgress<V, T> {

    public RefSeek(V view) {
        super(view);
    }

    // 设置滑块
    public T thumb(Drawable drawable) {
        ref().setThumb(drawable);
        return me();
    }

    // 设置滑块
    public T thumb(int id) {
        return thumb(drawable(id));
    }

    // 设置滑块着色
    public T thumbTint(ColorStateList list) {
        ref().setThumbTintList(list);
        return me();
    }

    // 设置滑块着色
    public T thumbTint(int color) {
        return thumbTint(ColorStateList.valueOf(color));
    }

    // 设置进度监听
    public T onSeekBarChange(SeekBar.OnSeekBarChangeListener listener) {
        ref().setOnSeekBarChangeListener(listener);
        return me();
    }

    public interface HSeek extends CtxProvider {

        // 直接创建拖动条并配置
        default Component<SeekBar, RefSeek<SeekBar, ?>> Seek(Method<RefSeek<SeekBar,?>> md) {
            return Seek(new SeekBar(ctx()), md);
        }

        // 给定类型创建拖动条并配置
        default <T extends SeekBar> Component<T, RefSeek<T, ?>> Seek(Class<T> clazz, Method<RefSeek<T,?>> md) {
            return Seek(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建拖动条并配置(+attrs)
        default <T extends SeekBar> Component<T, RefSeek<T, ?>> Seek(Class<T> clazz, AttributeSet attrs, Method<RefSeek<T,?>> md) {
            return Seek(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建拖动条并配置(+attrs,+defStyleAttr)
        default <T extends SeekBar> Component<T, RefSeek<T, ?>> Seek(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefSeek<T,?>> md) {
            return Seek(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建拖动条并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends SeekBar> Component<T, RefSeek<T, ?>> Seek(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefSeek<T,?>> md) {
            return Seek(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定拖动条并配置
        default <T extends SeekBar> Component<T, RefSeek<T, ?>> Seek(T view, Method<RefSeek<T, ?>> md) {
            return new Component<>(new RefSeek<>(view), md);
        }

    }

}
