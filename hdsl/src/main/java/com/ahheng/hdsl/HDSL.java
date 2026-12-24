/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl;

import com.ahheng.hdsl.component.ImageComponent;
import com.ahheng.hdsl.component.LayoutComponent;
import com.ahheng.hdsl.component.ProgressComponent;
import com.ahheng.hdsl.component.TextComponent;

// 主入口
public interface HDSL extends CtxProvider,
    TextComponent,
    LayoutComponent,
    ImageComponent,
    ProgressComponent {
}
