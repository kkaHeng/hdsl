package com.ahheng.hdsl.component.text;

import android.widget.Button;

import com.ahheng.hdsl.CtxProvider;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.md.Method;
import com.ahheng.hdsl.util.HUtils;

// 按钮引用
public class RefButton <V extends Button, T extends RefButton<V, T>> extends RefText<V, T> {

    public RefButton(V ref) {
        super(ref);
    }

    // 设置文本是否全大写
    public T allCaps(boolean allCaps) {
        ref().setAllCaps(allCaps);
        return me();
    }

    // 设置文本全大写
    public T allCaps() {
        return allCaps(true);
    }

    public interface HButton extends CtxProvider {

        // 直接创建按钮并配置
        default Component<Button, RefButton<Button, ?>> Button(Method<RefButton<Button,?>> md) {
            return Button(new Button(ctx()), md);
        }

        // 给定类型创建文本框并配置
        default <T extends Button> Component<T, RefButton<T, ?>> Button(Class<T> clazz, Method<RefButton<T,?>> md) {
            return Button(HUtils.create(ctx(), clazz), md);
        }

        // 给定文本框并配置
        default <T extends Button> Component<T, RefButton<T, ?>> Button(T view, Method<RefButton<T,?>> md) {
            return new Component<>(new RefButton<>(view), md);
        }

    }

}
