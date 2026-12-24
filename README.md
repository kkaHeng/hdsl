# HDSL

从狭缝中诞生，以历史筑道途。

[![](https://jitpack.io/v/kkaHeng/hdsl.svg)](https://jitpack.io/#kkaHeng/hdsl)

汉语 | [English](README.en.md)

---

用 **Java 代码**写 Android 界面，不用 XML。

使用前提：**Java 8**。

---

## 安装

### 1. 添加仓库

打开项目根目录的 `settings.gradle`，在 `repositories` 里加一行：

```gradle
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }   // 加这一行
    }
}
```

### 2. 添加依赖

**方式一**：分模块引入，按需添加，加在模块的 `build.gradle`：

```gradle
dependencies {
    // 基础控件
    implementation 'com.github.kkaHeng.hdsl:hdsl:26.12.2'

    // 需要 AppCompat 控件时加
    implementation 'com.github.kkaHeng.hdsl:hdsl-appcompat:26.12.2'

    // 需要 Material 控件时加（已包含前两个，可单独引入）
    implementation 'com.github.kkaHeng.hdsl:hdsl-material:26.12.2'
}
```

> 坐标里的 `com.github.kkaHeng.hdsl` 是 JitPack 对多模块仓库的固定派生规则：`com.github.用户名.仓库名:模块名`。模块之间是单向依赖，只引入 `hdsl-material` 会自动带上另外两个。

**方式二**：一次引入全部，坐标更短：

```gradle
dependencies {
    implementation 'com.github.kkaHeng:hdsl:26.12.2'
}
```

这是 JitPack 自动生成的聚合包，本身不含代码，只把三个模块作为依赖带进来。省事，但无法单独挑选模块，也会同时引入 AppCompat 与 Material 的依赖。

**方式三**：用版本目录（`gradle/libs.versions.toml`），与方式一二选一。

先登记：

```toml
[versions]
hdsl = "26.12.2"

[libraries]
hdsl = { group = "com.github.kkaHeng.hdsl", name = "hdsl", version.ref = "hdsl" }
hdsl-appcompat = { group = "com.github.kkaHeng.hdsl", name = "hdsl-appcompat", version.ref = "hdsl" }
hdsl-material = { group = "com.github.kkaHeng.hdsl", name = "hdsl-material", version.ref = "hdsl" }
```

> 想用聚合包就把 group 改成 `com.github.kkaHeng`。

再在模块的 `build.gradle` 里引用：

```gradle
dependencies {
    implementation libs.hdsl
}
```

版本号看顶部徽章，或[这里](https://jitpack.io/#kkaHeng/hdsl)。

---

## 第一个界面

新建 Activity，实现 `HDSL`，在 `onCreate` 里写：

```java
public class MainActivity extends AppCompatActivity implements HDSL {

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);

        setContentView(Scroll(root -> {
            root.size(-1, -1).fill();

            root.add(Text(tv -> {
                tv.text("你好，世界")
                  .textSizeDp(24);
            }));
        }).get());
    }
}
```

`Text(...)` 返回一个 `Component`，`root.add(...)` 把它收进容器，`.get()` 取出配置好的 `ScrollView` 交给 `setContentView`。

---

## 核心：Component

`Component` 只装两样东西：**哪个控件**、**怎么配置**。配置不立刻执行——等容器把它挂上去之后才跑。

这条规则解决一个具体问题：`weight`、`RelativeLayout` 的规则这类只存在于容器 `LayoutParams` 里的属性，配置时一定已经能拿到正确的 `LayoutParams` 子类。

三种来源，产出同一个 `Component`：

```java
add(Text(tv -> ...));                      // 无参：框架 new
add(Text(Button.class, b -> ...));         // Class：反射创建
add(Text(new TextView(this), tv -> ...));  // 实例：只做配置
```

框架创建时依次尝试 `(Context, AttributeSet, int, int)`、`(Context, AttributeSet, int)`、`(Context, AttributeSet)`、`(Context)`，参数越完整越先试。

---

## 添加：五个 add

`Component` 收掉了「来源」这一维，于是每种原生 `addView` 只需要一个方法：

| 方法 | 对应原生 |
|---|---|
| `add(c)` | `addView(View)` |
| `add(c, index)` | `addView(View, int)` |
| `add(c, width, height)` | `addView(View, int, int)` |
| `add(c, params)` | `addView(View, LayoutParams)` |
| `add(c, index, params)` | `addView(View, int, LayoutParams)` |

```java
root.add(Text(tv -> tv.text("追加")));
root.add(Text(tv -> tv.text("插到最前")), 0);
root.add(Text(tv -> tv.text("固定尺寸")), 240, 120);
root.add(Text(tv -> tv.text("带权重")),
         new LinearLayout.LayoutParams(0, -2, 1f));
```

手里已经有原生控件、不想包 `Component`，走后门：

```java
root.view(view);                // addView(View)
root.view(view, tv -> ...);     // 加完再配置
root.view(TextView.class);      // 反射创建
root.layout(linearLayout);      // 加一个布局
```

---

## 组件分类

每个分类一个组合接口，主入口 `HDSL` 全部接上：

| 分类 | 接口 | 组件 | 工厂方法 |
|---|---|---|---|
| 文本 | `TextComponent` | 文本框 / 按钮 / 输入框 / 勾选框 / 单选框 / 开关 | `Text` `Button` `Edit` `Check` `Radio` `Switch` |
| 布局 | `LayoutComponent` | 线性 / 相对 / 帧 / 网格 / 滚动 | `Linear` `Relative` `Frame` `Grid` `Scroll` |
| 图片 | `ImageComponent` | 图片 | `Image` |
| 进度 | `ProgressComponent` | 进度条 / 拖动条 / 评分条 | `Progress` `Seek` `Rating` |

分类按继承链走：`Switch → CompoundButton → Button → TextView`，所以开关属于文本类；`SeekBar`、`RatingBar` 继承自 `ProgressBar`，跟进度条一类。

---

## 属性

配置器里拿到的就是引用对象，属性链式写，返回值永远是它自己：

```java
root.add(Text(tv -> {
    tv.text("提交")
      .textSizeDp(16)
      .paddingDp(12, 8, 12, 8)
      .marginTopDp(16)
      .textColor(0xFFFFFFFF)
      .backgroundColor(0xFF3D5A80);
}));
```

尺寸都有像素与 DP 两套：

```java
padding(12)   paddingDp(12)
size(48)      sizeDp(48)
margin(8)     marginDp(8)
```

`textSize` 默认按 SP 计算，另有 `textSizeDp`、`textSizePx`。

事件直接写在链上：

```java
Button(b -> b.text("点我")
        .onClick(v -> Toast.makeText(this, "点到了", Toast.LENGTH_SHORT).show()));
```

---

## 拿到原生控件

`ref()` 随时逃逸：

```java
Text(tv -> {
    tv.text("圆角背景").paddingDp(12);

    GradientDrawable bg = new GradientDrawable();
    bg.setColor(0xFFE8F0FE);
    bg.setCornerRadius(tv.dp2px(12)); // dp 转像素

    tv.ref().setBackground(bg);       // 原生 TextView
});
```

---

## 布局参数

`weight` 不是控件属性，是容器的布局参数。两种写法：

```java
// 参数版：权重写在 LayoutParams 里
row.add(Text(tv -> tv.text("1f")),
        new LinearLayout.LayoutParams(0, -2, 1f));

// 挂载后点名设置
row.add(child);
row.weight(child.ref(), 2f);

// 权重总和
row.weightSum(3f);
```

宽度必须是 0，`weight` 分的是剩余空间；`weightSum` 大于权重之和时，多出来的部分留白。

---

## 自定义组件

加一个控件三步，不用改任何已有代码：

```java
// 1. 引用类：写它自己的属性
public class RefChip<V extends Chip, T extends RefChip<V, T>>
        extends RefView<V, T> {

    public RefChip(V ref) { super(ref); }

    public T chipText(CharSequence text) {
        ref().setText(text);
        return me();
    }
}
```

```java
// 2. 工厂接口：三个重载
public interface HChip extends CtxProvider {

    default Component<Chip, RefChip<Chip, ?>> Chip(
            Method<RefChip<Chip, ?>> md) {
        return Chip(new Chip(ctx()), md);
    }

    default <T extends Chip> Component<T, RefChip<T, ?>> Chip(
            Class<T> clazz, Method<RefChip<T, ?>> md) {
        return Chip(HUtils.create(clazz, ctx()), md);
    }

    default <T extends Chip> Component<T, RefChip<T, ?>> Chip(
            T view, Method<RefChip<T, ?>> md) {
        return new Component<>(new RefChip<>(view), md);
    }
}
```

```java
// 3. 挂到分类接口上
public interface TextComponent extends
        RefText.HText, RefButton.HButton, HChip {
}
```

带 `AttributeSet` / `defStyleAttr` / `defStyleRes` 的重载同理，需要按 XML 属性构造时用。

---

## 完整示例

一个可滚动的页面，覆盖全部四类组件：

```java
public class MainActivity extends AppCompatActivity implements HDSL {

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);

        setContentView(Scroll(root -> {
            root.size(-1, -1).fill();

            root.add(Linear(page -> {
                page.vertical().paddingDp(24);

                page.add(Text(tv -> tv.text("我的页面")
                        .textSizeDp(28)
                        .textColor(0xFF1A1C1E)));

                page.add(Edit(e -> e.hint("请输入内容")
                        .marginTopDp(12)));

                page.add(Linear(row -> {
                    row.horizontal().marginTopDp(12);
                    row.add(Text(tv -> tv.text("左")),
                            new LinearLayout.LayoutParams(0, -2, 1f));
                    row.add(Text(tv -> tv.text("右")),
                            new LinearLayout.LayoutParams(0, -2, 2f));
                }));

                page.add(Progress(p -> p.max(100)
                        .progress(40).marginTopDp(12)));

                page.add(Button(b -> b.text("提交")
                        .allCaps(false)
                        .marginTopDp(16)
                        .onClick(v -> Toast.makeText(this,
                                "点到了", Toast.LENGTH_SHORT).show())));
            }));
        }).get());
    }
}
```

---

> 要不是那些典型的静态扫描 IDE，泛型这套东西本可以写得更优雅。

---

## 许可证

MIT + NO CLAUDE License (MITNC-1.0)

除 Anthropic 及其关联方外，可按 MIT 式宽松条款使用、修改和分发。完整条款见 [LICENSE](LICENSE)。

## 联系方式

- 作者：阿恒
- 邮箱：kkaheng163@163.com
- GitHub：https://github.com/kkaHeng

---

神说前方无路，生命自有出路。
