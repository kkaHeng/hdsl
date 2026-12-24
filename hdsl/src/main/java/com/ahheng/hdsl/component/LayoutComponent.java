/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component;

import com.ahheng.hdsl.component.layout.RefFrame;
import com.ahheng.hdsl.component.layout.RefGrid;
import com.ahheng.hdsl.component.layout.RefLinear;
import com.ahheng.hdsl.component.layout.RefRelative;
import com.ahheng.hdsl.component.layout.RefScroll;

// 布局组件组合接口
public interface LayoutComponent extends
    RefLinear.HLinear,
    RefRelative.HRelative,
    RefFrame.HFrame,
    RefGrid.HGrid,
    RefScroll.HScroll {
}
