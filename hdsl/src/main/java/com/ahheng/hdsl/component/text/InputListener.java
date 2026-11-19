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