/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.md;

import com.ahheng.hdsl.ref.RefView;

// 方法
public interface Method <T extends RefView<?, ?>> {

    // 启动！
    void call(T t);

}
