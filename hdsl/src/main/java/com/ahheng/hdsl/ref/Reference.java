/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.ref;

import android.view.View;

// 控件引用
public interface Reference <V extends View> {

    // 获取原始引用
    V ref();

}
