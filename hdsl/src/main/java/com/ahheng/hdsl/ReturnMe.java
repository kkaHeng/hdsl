/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl;

import android.view.View;

// 返回自己
public interface ReturnMe <V extends View, T extends ReturnMe<V, T>> {

    @SuppressWarnings("unchecked")
    default T me() {
        return (T) this;
    }

}
