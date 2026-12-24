/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.text;

import android.text.Editable;
import android.text.TextWatcher;

// 输入监听器默认实现
public interface InputListener extends TextWatcher {

    @Override
    default void beforeTextChanged(CharSequence s, int start, int count, int after) {}

    @Override
    default void onTextChanged(CharSequence s, int start, int before, int count) {}

    @Override
    default void afterTextChanged(Editable s) {}

}
