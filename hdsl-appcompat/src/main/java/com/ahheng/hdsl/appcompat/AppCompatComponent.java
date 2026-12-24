/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.appcompat;

// AppCompat 组件组合接口
public interface AppCompatComponent extends
        AText.HAText,
        AButton.HAButton,
        AEdit.HAEdit,
        AImage.HAImage,
        AImageButton.HAImageButton,
        ACheck.HACheck,
        ACheckedText.HACheckedText,
        ASwitch.HASwitch,
        ASeek.HASeek,
        ARating.HARating,
        ASpinner.HASpinner,
        AAutoComplete.HAAutoComplete,
        AToolbar.HAToolbar {
}
