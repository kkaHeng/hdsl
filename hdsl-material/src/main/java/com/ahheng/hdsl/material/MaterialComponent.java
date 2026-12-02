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
