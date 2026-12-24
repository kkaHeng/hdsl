/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component;

import com.ahheng.hdsl.component.text.RefButton;
import com.ahheng.hdsl.component.text.RefCheck;
import com.ahheng.hdsl.component.text.RefEdit;
import com.ahheng.hdsl.component.text.RefSwitch;
import com.ahheng.hdsl.component.text.RefText;

// 文本组件组合接口
public interface TextComponent extends
    RefText.HText,
    RefButton.HButton,
    RefEdit.HEdit,
    RefCheck.HCheck,
    RefSwitch.HSwitch {
}
