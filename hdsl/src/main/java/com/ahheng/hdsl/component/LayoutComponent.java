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
