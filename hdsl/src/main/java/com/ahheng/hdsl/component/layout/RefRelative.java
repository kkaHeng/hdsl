/*
 * Copyright (c) 2026 阿恒
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0).
 * See the LICENSE file for full terms.
 */

package com.ahheng.hdsl.component.layout;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.ref.RefLayout;
import com.ahheng.hdsl.ref.RefView;
import com.ahheng.hdsl.util.HUtils;

import java.util.Objects;

// 相对布局引用
public class RefRelative<V extends RelativeLayout, T extends RefRelative<V, T>>
        extends RefLayout<V, T> {

    public RefRelative(V view) {
        super(view);
    }

    // 设置对齐方式
    public T gravity(int gravity) {
        ref().setGravity(gravity);
        return me();
    }

    // 开始布局连接
    public LayoutConnector<V, T> start() {
        return new LayoutConnector<>(me());
    }

    public interface HRelative extends CtxProvider {

        // 直接创建相对布局并配置
        default Component<RelativeLayout, RefRelative<RelativeLayout, ?>> Relative(Method<RefRelative<RelativeLayout,?>> md) {
            return Relative(new RelativeLayout(ctx()), md);
        }

        // 给定类型创建相对布局并配置
        default <T extends RelativeLayout> Component<T, RefRelative<T, ?>> Relative(Class<T> clazz, Method<RefRelative<T,?>> md) {
            return Relative(HUtils.create(clazz, ctx()), md);
        }

        // 给定类型创建相对布局并配置(+attrs)
        default <T extends RelativeLayout> Component<T, RefRelative<T, ?>> Relative(Class<T> clazz, AttributeSet attrs, Method<RefRelative<T,?>> md) {
            return Relative(HUtils.create(clazz, ctx(), attrs), md);
        }

        // 给定类型创建相对布局并配置(+attrs,+defStyleAttr)
        default <T extends RelativeLayout> Component<T, RefRelative<T, ?>> Relative(Class<T> clazz, AttributeSet attrs, int defStyleAttr, Method<RefRelative<T,?>> md) {
            return Relative(HUtils.create(clazz, ctx(), attrs, defStyleAttr), md);
        }

        // 给定类型创建相对布局并配置(+attrs,+defStyleAttr,+defStyleRes)
        default <T extends RelativeLayout> Component<T, RefRelative<T, ?>> Relative(Class<T> clazz, AttributeSet attrs, int defStyleAttr, int defStyleRes, Method<RefRelative<T,?>> md) {
            return Relative(HUtils.create(clazz, ctx(), attrs, defStyleAttr, defStyleRes), md);
        }

        // 给定相对布局并配置
        default <T extends RelativeLayout> Component<T, RefRelative<T, ?>> Relative(T view, Method<RefRelative<T, ?>> md) {
            return new Component<>(new RefRelative<>(view), md);
        }

    }

    // 布局连接器
    public static class LayoutConnector <V extends RelativeLayout, R extends RefRelative<V, ?>> {

        private int id = 1; // 局部 ID
        private final R ref; // 布局引用

        public LayoutConnector(R ref) {
            this.ref = Objects.requireNonNull(ref, "不能利用空气配置布局连接");
            V layout = ref.ref();
            for (int i = 0; i < layout.getChildCount(); i++) {
                assignID(layout.getChildAt(i));
            }
        }

        // 对齐父布局顶部
        public LayoutConnector<V, R> alignParentTop(RefView<?,?> view, boolean enabled) {
            return alignParentTop(view(view, "对齐父布局顶部"), enabled);
        }

        // 对齐父布局顶部
        public LayoutConnector<V, R> alignParentTop(View view, boolean enabled) {
            return rule(view, "对齐父布局顶部", RelativeLayout.ALIGN_PARENT_TOP, enabled);
        }

        // 对齐父布局底部
        public LayoutConnector<V, R> alignParentBottom(RefView<?,?> view, boolean enabled) {
            return alignParentBottom(view(view, "对齐父布局底部"), enabled);
        }

        // 对齐父布局底部
        public LayoutConnector<V, R> alignParentBottom(View view, boolean enabled) {
            return rule(view, "对齐父布局底部", RelativeLayout.ALIGN_PARENT_BOTTOM, enabled);
        }

        // 对齐父布局左侧
        public LayoutConnector<V, R> alignParentLeft(RefView<?,?> view, boolean enabled) {
            return alignParentLeft(view(view, "对齐父布局左侧"), enabled);
        }

        // 对齐父布局左侧
        public LayoutConnector<V, R> alignParentLeft(View view, boolean enabled) {
            return rule(view, "对齐父布局左侧", RelativeLayout.ALIGN_PARENT_LEFT, enabled);
        }

        // 对齐父布局右侧
        public LayoutConnector<V, R> alignParentRight(RefView<?,?> view, boolean enabled) {
            return alignParentRight(view(view, "对齐父布局右侧"), enabled);
        }

        // 对齐父布局右侧
        public LayoutConnector<V, R> alignParentRight(View view, boolean enabled) {
            return rule(view, "对齐父布局右侧", RelativeLayout.ALIGN_PARENT_RIGHT, enabled);
        }

        // 对齐父布局起始
        public LayoutConnector<V, R> alignParentStart(RefView<?,?> view, boolean enabled) {
            return alignParentStart(view(view, "对齐父布局起始"), enabled);
        }

        // 对齐父布局起始
        public LayoutConnector<V, R> alignParentStart(View view, boolean enabled) {
            return rule(view, "对齐父布局起始", RelativeLayout.ALIGN_PARENT_START, enabled);
        }

        // 对齐父布局结束
        public LayoutConnector<V, R> alignParentEnd(RefView<?,?> view, boolean enabled) {
            return alignParentEnd(view(view, "对齐父布局结束"), enabled);
        }

        // 对齐父布局结束
        public LayoutConnector<V, R> alignParentEnd(View view, boolean enabled) {
            return rule(view, "对齐父布局结束", RelativeLayout.ALIGN_PARENT_END, enabled);
        }

        // 居中于父布局
        public LayoutConnector<V, R> centerInParent(RefView<?,?> view, boolean enabled) {
            return centerInParent(view(view, "居中于父布局"), enabled);
        }

        // 居中于父布局
        public LayoutConnector<V, R> centerInParent(View view, boolean enabled) {
            return rule(view, "居中于父布局", RelativeLayout.CENTER_IN_PARENT, enabled);
        }

        // 水平居中
        public LayoutConnector<V, R> centerHorizontal(RefView<?,?> view, boolean enabled) {
            return centerHorizontal(view(view, "水平居中"), enabled);
        }

        // 水平居中
        public LayoutConnector<V, R> centerHorizontal(View view, boolean enabled) {
            return rule(view, "水平居中", RelativeLayout.CENTER_HORIZONTAL, enabled);
        }

        // 垂直居中
        public LayoutConnector<V, R> centerVertical(RefView<?,?> view, boolean enabled) {
            return centerVertical(view(view, "垂直居中"), enabled);
        }

        // 垂直居中
        public LayoutConnector<V, R> centerVertical(View view, boolean enabled) {
            return rule(view, "垂直居中", RelativeLayout.CENTER_VERTICAL, enabled);
        }

        // 位于目标之上。目标留空取消属性
        public LayoutConnector<V, R> above(RefView<?,?> view, RefView<?,?> target) {
            return above(view(view, "位于目标之上"), target != null ? target.ref() : null);
        }

        // 位于目标之上。目标留空取消属性
        public LayoutConnector<V, R> above(View view, View target) {
            return rule(view, "位于目标之上", RelativeLayout.ABOVE, target);
        }

        // 位于目标之下。目标留空取消属性
        public LayoutConnector<V, R> below(RefView<?,?> view, RefView<?,?> target) {
            return below(view(view, "位于目标之下"), target != null ? target.ref() : null);
        }

        // 位于目标之下。目标留空取消属性
        public LayoutConnector<V, R> below(View view, View target) {
            return rule(view, "位于目标之下", RelativeLayout.BELOW, target);
        }

        // 位于目标左侧。目标留空取消属性
        public LayoutConnector<V, R> toLeftOf(RefView<?,?> view, RefView<?,?> target) {
            return toLeftOf(view(view, "位于目标左侧"), target != null ? target.ref() : null);
        }

        // 位于目标左侧。目标留空取消属性
        public LayoutConnector<V, R> toLeftOf(View view, View target) {
            return rule(view, "位于目标左侧", RelativeLayout.LEFT_OF, target);
        }

        // 位于目标右侧。目标留空取消属性
        public LayoutConnector<V, R> toRightOf(RefView<?,?> view, RefView<?,?> target) {
            return toRightOf(view(view, "位于目标右侧"), target != null ? target.ref() : null);
        }

        // 位于目标右侧。目标留空取消属性
        public LayoutConnector<V, R> toRightOf(View view, View target) {
            return rule(view, "位于目标右侧", RelativeLayout.RIGHT_OF, target);
        }

        // 位于目标起始侧。目标留空取消属性
        public LayoutConnector<V, R> toStartOf(RefView<?,?> view, RefView<?,?> target) {
            return toStartOf(view(view, "位于目标起始侧"), target != null ? target.ref() : null);
        }

        // 位于目标起始侧。目标留空取消属性
        public LayoutConnector<V, R> toStartOf(View view, View target) {
            return rule(view, "位于目标起始侧", RelativeLayout.START_OF, target);
        }

        // 位于目标结束侧。目标留空取消属性
        public LayoutConnector<V, R> toEndOf(RefView<?,?> view, RefView<?,?> target) {
            return toEndOf(view(view, "位于目标结束侧"), target != null ? target.ref() : null);
        }

        // 位于目标结束侧。目标留空取消属性
        public LayoutConnector<V, R> toEndOf(View view, View target) {
            return rule(view, "位于目标结束侧", RelativeLayout.END_OF, target);
        }

        // 与目标顶部对齐。目标留空取消属性
        public LayoutConnector<V, R> alignTop(RefView<?,?> view, RefView<?,?> target) {
            return alignTop(view(view, "与目标顶部对齐"), target != null ? target.ref() : null);
        }

        // 与目标顶部对齐。目标留空取消属性
        public LayoutConnector<V, R> alignTop(View view, View target) {
            return rule(view, "与目标顶部对齐", RelativeLayout.ALIGN_TOP, target);
        }

        // 与目标底部对齐。目标留空取消属性
        public LayoutConnector<V, R> alignBottom(RefView<?,?> view, RefView<?,?> target) {
            return alignBottom(view(view, "与目标底部对齐"), target != null ? target.ref() : null);
        }

        // 与目标底部对齐。目标留空取消属性
        public LayoutConnector<V, R> alignBottom(View view, View target) {
            return rule(view, "与目标底部对齐", RelativeLayout.ALIGN_BOTTOM, target);
        }

        // 与目标左侧对齐。目标留空取消属性
        public LayoutConnector<V, R> alignLeft(RefView<?,?> view, RefView<?,?> target) {
            return alignLeft(view(view, "与目标左侧对齐"), target != null ? target.ref() : null);
        }

        // 与目标左侧对齐。目标留空取消属性
        public LayoutConnector<V, R> alignLeft(View view, View target) {
            return rule(view, "与目标左侧对齐", RelativeLayout.ALIGN_LEFT, target);
        }

        // 与目标右侧对齐。目标留空取消属性
        public LayoutConnector<V, R> alignRight(RefView<?,?> view, RefView<?,?> target) {
            return alignRight(view(view, "与目标右侧对齐"), target != null ? target.ref() : null);
        }

        // 与目标右侧对齐。目标留空取消属性
        public LayoutConnector<V, R> alignRight(View view, View target) {
            return rule(view, "与目标右侧对齐", RelativeLayout.ALIGN_RIGHT, target);
        }

        // 与目标起始对齐。目标留空取消属性
        public LayoutConnector<V, R> alignStart(RefView<?,?> view, RefView<?,?> target) {
            return alignStart(view(view, "与目标起始对齐"), target != null ? target.ref() : null);
        }

        // 与目标起始对齐。目标留空取消属性
        public LayoutConnector<V, R> alignStart(View view, View target) {
            return rule(view, "与目标起始对齐", RelativeLayout.ALIGN_START, target);
        }

        // 与目标结束对齐。目标留空取消属性
        public LayoutConnector<V, R> alignEnd(RefView<?,?> view, RefView<?,?> target) {
            return alignEnd(view(view, "与目标结束对齐"), target != null ? target.ref() : null);
        }

        // 与目标结束对齐。目标留空取消属性
        public LayoutConnector<V, R> alignEnd(View view, View target) {
            return rule(view, "与目标结束对齐", RelativeLayout.ALIGN_END, target);
        }

        // 与目标基线对齐。目标留空取消属性
        public LayoutConnector<V, R> alignBaseline(RefView<?,?> view, RefView<?,?> target) {
            return alignBaseline(view(view, "与目标基线对齐"), target != null ? target.ref() : null);
        }

        // 与目标基线对齐。目标留空取消属性
        public LayoutConnector<V, R> alignBaseline(View view, View target) {
            return rule(view, "与目标基线对齐", RelativeLayout.ALIGN_BASELINE, target);
        }

        // 允许在目标缺失时按父布局处理
        public LayoutConnector<V, R> alignWithParent(RefView<?,?> view, boolean enabled) {
            return alignWithParent(view(view, "在目标缺失时按父布局处理"), enabled);
        }

        // 允许在目标缺失时按父布局处理
        public LayoutConnector<V, R> alignWithParent(View view, boolean enabled) {
            Objects.requireNonNull(view, "无法为空气设置在目标缺失时按父布局处理属性");
            RelativeLayout.LayoutParams pms = pms(view);
            pms.alignWithParent = enabled;
            view.setLayoutParams(pms);
            return this;
        }

        // 结束配置
        public R end() {
            return ref;
        }

        // 分配 ID
        public void assignID(View view) {
            if (view.getId() == 0) {
                int id = nextId();
                while (hasID(id)) {
                    id = nextId();
                }
                view.setId(id);
            }
        }

        // 分配 ID
        public int nextId() {
            return id++;
        }

        // 获取布局参数
        public RelativeLayout.LayoutParams pms(View view) {
            ViewGroup.LayoutParams pms = view.getLayoutParams();
            if (pms == null) {
                RelativeLayout.LayoutParams p = new RelativeLayout.LayoutParams(-2, -2);
                view.setLayoutParams(p);
                return p;
            }
            if (!(pms instanceof RelativeLayout.LayoutParams)) {
                throw new IllegalStateException("这个控件的布局参数不是 RelativeLayout 的");
            }
            return (RelativeLayout.LayoutParams) pms;
        }

        // 设置开关型规则
        private LayoutConnector<V, R> rule(View view, String name, int verb, boolean enabled) {
            Objects.requireNonNull(view, "无法为空气设置 " + name + " 属性");
            RelativeLayout.LayoutParams pms = pms(view);
            if (enabled) {
                pms.addRule(verb);
            } else {
                pms.removeRule(verb);
            }
            view.setLayoutParams(pms);
            return this;
        }

        // 设置目标型规则。目标留空取消属性
        private LayoutConnector<V, R> rule(View view, String name, int verb, View target) {
            Objects.requireNonNull(view, "无法为空气设置 " + name + " 属性");
            RelativeLayout.LayoutParams pms = pms(view);
            if (target == null) {
                pms.removeRule(verb);
            } else {
                assignID(target);
                pms.addRule(verb, target.getId());
            }
            view.setLayoutParams(pms);
            return this;
        }

        // 取引用，顺便判空
        private static View view(RefView<?,?> view, String name) {
            Objects.requireNonNull(view, "无法为空气设置 " + name + " 属性");
            return view.ref();
        }

        // 是否已使用 ID
        private boolean hasID(int id) {
            V layout = ref.ref();
            for (int i = 0; i < layout.getChildCount(); i++) {
                if (layout.getChildAt(i).getId() == id) {
                    return true;
                }
            }
            return false;
        }

    }

}
