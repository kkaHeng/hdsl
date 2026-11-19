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
