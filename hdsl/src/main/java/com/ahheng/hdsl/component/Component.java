/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component;

import android.view.View;

import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.ref.Reference;

// 组件接口
public class Component <V extends View, R extends RefView<V, ?>> implements Reference<V> {

    private final R ref; // 原始引用
    private final Method<R> md; // 配置方法

    public Component(R ref, Method<R> md) {
        this.ref = ref;
        this.md = md;
    }

    @Override
    public V ref() {
    	return ref.ref();
    }

    // 外部主动执行
    public V get() {
    	md.call(ref);
        return ref.ref();
    }

    // 获取属性配置工具
    public R with() {
    	return ref;
    }

}
