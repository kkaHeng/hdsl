/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

import android.util.AttributeSet;
import android.widget.SeekBar;

import androidx.appcompat.widget.AppCompatSeekBar;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.progress.RefSeek;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// AppCompat 拖动条引用
// AppCompatSeekBar 无独有属性，这里只提供类型入口
public class ASeek<V extends SeekBar, T extends ASeek<V, T>> extends RefSeek<V, T> {

    public ASeek(V ref) {
        super(ref);
    }

    public interface HASeek extends CtxProvider {

        default Component<AppCompatSeekBar, ASeek<AppCompatSeekBar, ?>> ASeek(
                Method<ASeek<AppCompatSeekBar, ?>> md) {
            return ASeek(new AppCompatSeekBar(ctx()), md);
        }

        default <T extends SeekBar> Component<T, ASeek<T, ?>> ASeek(T view, Method<ASeek<T, ?>> md) {
            return new Component<>(new ASeek<>(view), md);
        }

        default <T extends SeekBar> Component<T, ASeek<T, ?>> ASeek(Class<T> clazz, Method<ASeek<T, ?>> md) {
            return ASeek(HUtils.create(clazz, ctx()), md);
        }

        default <T extends SeekBar> Component<T, ASeek<T, ?>> ASeek(Class<T> clazz, AttributeSet attrs, Method<ASeek<T, ?>> md) {
            return ASeek(HUtils.create(clazz, ctx(), attrs), md);
        }

    }

}
