package com.ahheng.hdsl.ref;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.ahheng.hdsl.ref.RefLayout;

import java.util.Objects;

// 线性布局引用
public class RefLinear <V extends LinearLayout, T extends RefLinear<V, T>>
        extends RefLayout<V, T> {

    public RefLinear(V view) {
        super(view);
    }

    // 布局属性

    // 设置方向
    public T orientation(int orientation) {
        ref().setOrientation(orientation);
        return me();
    }

    // 垂直
    public T vertical() {
        ref().setOrientation(LinearLayout.VERTICAL);
        return me();
    }

    // 水平
    public T horizontal() {
        ref().setOrientation(LinearLayout.HORIZONTAL);
        return me();
    }

    // 设置对齐方式
    public T gravity(int g) {
        ref().setGravity(g);
        return me();
    }

    // 设置权重总和
    public T weightSum(float weightSum) {
        ref().setWeightSum(weightSum);
        return me();
    }

    // 子控件属性

    // 设置子控件权重。引用版
    public T weight(RefView<?, ?> child, float weight) {
        Objects.requireNonNull(child, "无法给空气称重");
        return weight(child.ref(), weight);
    }

    // 设置子控件权重。控件版
    public T weight(View child, float weight) {
        Objects.requireNonNull(child, "无法给空气称重");
        ViewGroup.LayoutParams pms = child.getLayoutParams();
        if (!(pms instanceof LinearLayout.LayoutParams)) {
            throw new IllegalStateException("无法称重，这个子控件不归 LinearLayout 管");
        }
        ((LinearLayout.LayoutParams) pms).weight = weight;
        child.setLayoutParams(pms);
        return me();
    }

}