/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.material;

// Material 组件组合接口
public interface MaterialComponent extends
        MText.HMText,
        MButton.HMButton,
        MTextField.HMTextField,
        MTextInputEdit.HMTextInputEdit,
        MCard.HMCard,
        MChip.HMChip,
        MChipGroup.HMChipGroup,
        MProgress.HMProgress,
        MFab.HMFab,
        MExtendedFab.HMExtendedFab,
        MToolbar.HMToolbar,
        MCollapsingToolbar.HMCollapsingToolbar,
        MAppBar.HMAppBar,
        MShapeImage.HMShapeImage,
        MSwitch.HMSwitch,
        MCheck.HMCheck,
        MRadio.HMRadio,
        MSlider.HMSlider {
}
