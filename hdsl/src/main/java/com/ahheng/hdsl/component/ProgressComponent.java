/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component;

import com.ahheng.hdsl.component.progress.RefProgress;
import com.ahheng.hdsl.component.progress.RefRating;
import com.ahheng.hdsl.component.progress.RefSeek;

// 进度组件组合接口
public interface ProgressComponent extends
    RefProgress.HProgress,
    RefSeek.HSeek,
    RefRating.HRating {
}
