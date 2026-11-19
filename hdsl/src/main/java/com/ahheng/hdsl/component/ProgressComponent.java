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
