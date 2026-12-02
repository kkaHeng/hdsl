package com.ahheng.hdsl.app;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ahheng.hdsl.HDSL;
import com.ahheng.hdsl.component.Component;
import com.ahheng.hdsl.component.layout.RefLinear;
import com.ahheng.hdsl.component.text.InputListener;
import com.ahheng.hdsl.component.text.RefText;
import com.ahheng.hdsl.md.Method;

// HDSL Demo
// 根是 Scroll，页面是一棵 add 出来的树，每一节展示一类组件或一种用法。
public class MainActivity extends AppCompatActivity implements HDSL {

    // 配色
    private static final int BG = 0xFFF4F5F7;
    private static final int CARD = 0xFFFFFFFF;
    private static final int INK = 0xFF1F2329;
    private static final int SUB = 0xFF646A73;
    private static final int PRIMARY = 0xFF3370FF;
    private static final int ACCENT = 0xFF14C9C9;
    private static final int WARN = 0xFFFFB020;
    private static final int LINE = 0xFFE5E6EB;

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);

        var content = Scroll(root -> {
            root.size(-1, -1);
            root.fill();
            root.smoothScroll(true);
            root.backgroundColor(BG);

            root.add(Linear(page -> {
                page.vertical();
                page.paddingDp(16);
                page.paddingTopDp(32);

                // ============ 标题 ============
                page.add(Text(title -> {
                    title.text("HDSL");
                    title.textSizeDp(34);
                    title.textColor(PRIMARY);
                    title.typeface(Typeface.DEFAULT_BOLD);
                }));
                page.add(Text(sub -> {
                    sub.text("用 Java 写 Android 界面");
                    sub.textSizeDp(15);
                    sub.textColor(SUB);
                    sub.marginTopDp(2);
                }));

                // 标签行
                page.add(Linear(badges -> {
                    badges.horizontal();
                    badges.marginTopDp(12);
                    badges.add(Text(pill -> {
                        pill.text("零 XML");
                        pill.textSizeDp(12);
                        pill.textColor(PRIMARY);
                        pill.paddingHorizontalDp(10);
                        pill.paddingVerticalDp(4);
                        pill.background(round(0xFFE8F0FF, 20));
                        pill.marginRightDp(8);
                    }));
                    badges.add(Text(pill -> {
                        pill.text("链式 API");
                        pill.textSizeDp(12);
                        pill.textColor(ACCENT);
                        pill.paddingHorizontalDp(10);
                        pill.paddingVerticalDp(4);
                        pill.background(round(0xFFE4FAFA, 20));
                    }));
                }));

                // ============ 一、三种来源 ============
                page.add(card("一、三种来源", body -> {
                    body.add(note("Component 把「控件」和「配置」一起递给容器。"));

                    body.add(row(r -> {
                        r.add(label("无参"));
                        r.add(Text(tv -> {
                            tv.text("框架 new");
                            tv.textSizeDp(14);
                            tv.textColor(INK);
                        }));
                    }));

                    body.add(row(r -> {
                        r.add(label("Class"));
                        r.add(Button(Button.class, b -> {
                            b.text("反射创建");
                            b.allCaps(false);
                            b.textSizeDp(14);
                        }));
                    }));

                    body.add(row(r -> {
                        r.add(label("实例"));
                        r.add(Text(new TextView(this), tv -> {
                            tv.text("只做配置");
                            tv.textSizeDp(14);
                            tv.textColor(INK);
                        }));
                    }));
                }));

                // ============ 二、五种添加方式 ============
                page.add(card("二、五种添加方式", body -> {
                    body.add(note("每种原生 addView 对应一个 add 重载。"));

                    // add(Component)
                    body.add(row(r -> {
                        r.add(label("add(c)"));
                        r.add(tile("追加", PRIMARY));
                    }));

                    // add(Component, index)
                    body.add(row(r -> {
                        r.add(label("add(c, index)"));
                        r.add(tile("后加", SUB));
                        r.add(tile("插到 0", WARN), 0);
                    }));

                    // add(Component, width, height)
                    body.add(row(r -> {
                        r.add(label("add(c, w, h)"));
                        r.add(tile("120x48", ACCENT), 240, 96);
                    }));

                    // add(Component, params)
                    body.add(row(r -> {
                        r.add(label("add(c, params)"));
                        r.add(tile("weight 1", PRIMARY), new LinearLayout.LayoutParams(0, -2, 1f));
                        r.add(tile("weight 2", ACCENT), new LinearLayout.LayoutParams(0, -2, 2f));
                    }));

                    // add(Component, index, params)
                    body.add(row(r -> {
                        r.add(label("add(c, i, params)"));
                        r.add(tile("替换位", SUB));
                        r.add(tile("插到 0", WARN), 0, new LinearLayout.LayoutParams(-2, -2));
                    }));
                }));

                // ============ 三、后门 ============
                page.add(card("三、不吃 Component 的后门", body -> {
                    body.add(note("手里已经有原生控件时，直接 view / layout。"));

                    // view(View)
                    body.view(new TextView(this));

                    // view(View, Method)
                    TextView raw = new TextView(this);
                    raw.setText("view(View, Method)");
                    raw.setTextSize(14);
                    raw.setTextColor(SUB);
                    body.view(raw, tv -> {
                        tv.marginTopDp(4);
                    });

                    // view(Class)
                    body.view(TextView.class);

                    // view(Class, Method)
                    body.view(TextView.class, tv -> {
                        tv.ref().setText("view(Class, Method)");
                        tv.ref().setTextSize(14);
                        tv.ref().setTextColor(SUB);
                    });

                    // layout(ViewGroup)
                    LinearLayout rawRow = new LinearLayout(this);
                    rawRow.setOrientation(LinearLayout.HORIZONTAL);
                    rawRow.addView(new TextView(this));
                    body.layout(rawRow);

                    // layout(ViewGroup, Method)
                    LinearLayout rawRow2 = new LinearLayout(this);
                    rawRow2.addView(new TextView(this));
                    body.layout(rawRow2, l -> {
                        l.sizeDp(-1, 4);
                        l.backgroundColor(LINE);
                        l.marginTopDp(4);
                    });

                    // layout(Class)
                    body.layout(FrameLayout.class);

                    // layout(Class, Method)
                    body.layout(FrameLayout.class, f -> {
                        f.sizeDp(-1, 8);
                        f.marginTopDp(4);
                        f.backgroundColor(LINE);
                    });
                }));

                // ============ 四、通用属性 ============
                page.add(card("四、通用属性", body -> {
                    body.add(note("尺寸、边距、内边距、背景、前景、可见性、交互、变换、阴影、透明度、标识。"));

                    // 尺寸与边距
                    body.add(row(r -> {
                        r.add(label("尺寸"));
                        r.add(Text(tv -> {
                            tv.text("size");
                            tv.sizeDp(64, 32);
                            tv.textSizeDp(12);
                            tv.gravity(Gravity.CENTER);
                            tv.backgroundColor(0xFFE8F0FF);
                        }));
                        r.add(Text(tv -> {
                            tv.text("w/h");
                            tv.widthDp(56);
                            tv.heightDp(32);
                            tv.textSizeDp(12);
                            tv.gravity(Gravity.CENTER);
                            tv.backgroundColor(0xFFE4FAFA);
                            tv.marginLeftDp(8);
                        }));
                        r.add(Text(tv -> {
                            tv.text("min");
                            tv.minWidthDp(64);
                            tv.minHeight(64);
                            tv.textSizeDp(12);
                            tv.gravity(Gravity.CENTER);
                            tv.backgroundColor(0xFFFFF3E0);
                            tv.marginLeftDp(8);
                        }));
                    }));

                    // 内外边距
                    body.add(row(r -> {
                        r.add(label("边距"));
                        r.add(Text(tv -> {
                            tv.text("margin");
                            tv.textSizeDp(12);
                            tv.backgroundColor(0xFFE8F0FF);
                            tv.marginHorizontalDp(8);
                            tv.marginVerticalDp(4);
                            tv.paddingHorizontalDp(10);
                            tv.paddingVerticalDp(6);
                        }));
                        r.add(Text(tv -> {
                            tv.text("padding");
                            tv.textSizeDp(12);
                            tv.backgroundColor(0xFFE4FAFA);
                            tv.paddingLeftDp(12);
                            tv.paddingTopDp(6);
                            tv.paddingRightDp(12);
                            tv.paddingBottomDp(6);
                            tv.marginStartDp(8);
                            tv.marginEndDp(8);
                        }));
                    }));

                    // 背景与前景
                    body.add(row(r -> {
                        r.add(label("背景"));
                        r.add(Text(tv -> {
                            tv.text("圆角");
                            tv.textSizeDp(12);
                            tv.textColor(0xFFFFFFFF);
                            tv.gravity(Gravity.CENTER);
                            tv.paddingDp(10);
                            tv.background(round(PRIMARY, 8));
                        }));
                        r.add(Text(tv -> {
                            tv.text("纯色");
                            tv.textSizeDp(12);
                            tv.gravity(Gravity.CENTER);
                            tv.paddingDp(10);
                            tv.backgroundColor(0xFFE8F0FF);
                            tv.marginLeftDp(8);
                        }));
                        r.add(Text(tv -> {
                            tv.text("水波纹");
                            tv.textSizeDp(12);
                            tv.gravity(Gravity.CENTER);
                            tv.paddingDp(10);
                            tv.touchBackground();
                            tv.marginLeftDp(8);
                        }));
                    }));

                    body.add(row(r -> {
                        r.add(label("前景"));
                        r.add(Text(tv -> {
                            tv.text("foreground");
                            tv.textSizeDp(12);
                            tv.gravity(Gravity.CENTER);
                            tv.paddingDp(10);
                            tv.backgroundColor(0xFFFFFFFF);
                            tv.foreground(round(0x2214C9C9, 8));
                        }));
                        r.add(Text(tv -> {
                            tv.text("去/回");
                            tv.textSizeDp(12);
                            tv.gravity(Gravity.CENTER);
                            tv.paddingDp(10);
                            tv.backgroundColor(0xFFFFFFFF);
                            tv.touchCircleForeground();
                            tv.marginLeftDp(8);
                        }));
                    }));

                    // 可见性与交互
                    body.add(row(r -> {
                        r.add(label("可见"));
                        r.add(Text(tv -> {
                            tv.text("visible");
                            tv.textSizeDp(12);
                            tv.textColor(0xFFFFFFFF);
                            tv.paddingDp(10);
                            tv.backgroundColor(ACCENT);
                            tv.visible();
                        }));
                        r.add(Text(tv -> {
                            tv.text("gone");
                            tv.textSizeDp(12);
                            tv.paddingDp(10);
                            tv.backgroundColor(0xFFE8F0FF);
                            tv.gone();
                        }));
                    }));

                    body.add(row(r -> {
                        r.add(label("交互"));
                        r.add(Text(tv -> {
                            tv.text("点我");
                            tv.textSizeDp(12);
                            tv.textColor(0xFFFFFFFF);
                            tv.paddingDp(10);
                            tv.background(round(PRIMARY, 8));
                            tv.enabled(true);
                            tv.onClick(v -> Toast.makeText(this, "onClick", Toast.LENGTH_SHORT).show());
                            tv.onLongClick(v -> {
                                Toast.makeText(this, "onLongClick", Toast.LENGTH_SHORT).show();
                                return true;
                            });
                            tv.onTouch((v, e) -> false);
                            tv.onFocusChange((v, has) -> {});
                        }));
                    }));

                    // 变换、阴影、透明度
                    body.add(row(r -> {
                        r.add(label("变换"));
                        r.add(Text(tv -> {
                            tv.text("平移");
                            tv.textSizeDp(12);
                            tv.paddingDp(10);
                            tv.backgroundColor(0xFFE8F0FF);
                            tv.dx(4f);
                            tv.dy(2f);
                            tv.elevationDp(2);
                        }));
                        r.add(Text(tv -> {
                            tv.text("透明");
                            tv.textSizeDp(12);
                            tv.paddingDp(10);
                            tv.backgroundColor(0xFFE4FAFA);
                            tv.alpha(0.5f);
                            tv.elevation(4f);
                            tv.marginLeftDp(8);
                        }));
                    }));

                    // 标识
                    body.add(row(r -> {
                        r.add(label("标识"));
                        r.add(Text(tv -> {
                            tv.text("tag + id");
                            tv.textSizeDp(12);
                            tv.paddingDp(10);
                            tv.backgroundColor(0xFFFFF3E0);
                            tv.nextId();
                            tv.tag("hdsl-demo");
                        }));
                    }));
                }));

                // ============ 五、文本 ============
                page.add(card("五、文本属性", body -> {
                    body.add(note("字号三套单位、颜色、字形、行数、宽度上限。"));

                    body.add(Text(tv -> {
                        tv.text("标题用 typeface + textSizeDp");
                        tv.textSizeDp(18);
                        tv.typeface(Typeface.DEFAULT_BOLD);
                        tv.textColor(INK);
                    }));

                    body.add(Text(tv -> {
                        tv.text("正文用 textSize（SP），颜色用 ColorStateList 也能设。");
                        tv.textSize(14);
                        tv.textColor(ColorStateList.valueOf(SUB));
                        tv.marginTopDp(4);
                    }));

                    body.add(Text(tv -> {
                        tv.text("单行 + 省略：这段文字足够长，长到一行放不下，就会被省略号截断。");
                        tv.textSizePx(textSizePx());
                        tv.singleLine();
                        tv.ellipsize(TextUtils.TruncateAt.END);
                        tv.marginTopDp(4);
                    }));

                    body.add(Text(tv -> {
                        tv.text("两行上限：这段文字同样足够长，但是两行之后才会被截断，所以看起来会占满两行。");
                        tv.textSizeDp(14);
                        tv.maxLines(2);
                        tv.ellipsize(TextUtils.TruncateAt.END);
                        tv.textColor(SUB);
                        tv.marginTopDp(4);
                    }));

                    body.add(Text(tv -> {
                        tv.text("居中对齐 + 提示色 + 可选中");
                        tv.textSizeDp(14);
                        tv.gravity(Gravity.CENTER);
                        tv.textColor(INK);
                        tv.selectable();
                        tv.marginTopDp(4);
                    }));

                    body.add(Text(tv -> {
                        tv.text("最小行数 2，最大宽度 120dp，字符宽度 12em");
                        tv.textSizeDp(13);
                        tv.lines(2);
                        tv.maxWidthDp(120);
                        tv.ems(12);
                        tv.minLines(2);
                        tv.textColor(SUB);
                        tv.marginTopDp(4);
                    }));
                }));

                // ============ 六、按钮 ============
                page.add(card("六、按钮", body -> {
                    body.add(row(r -> {
                        r.add(Button(b -> {
                            b.text("大写");
                            b.allCaps(true);
                            b.textSizeDp(14);
                            b.textColor(0xFFFFFFFF);
                            b.paddingHorizontalDp(16);
                            b.paddingVerticalDp(8);
                            b.background(round(PRIMARY, 8));
                        }));
                        r.add(Button(b -> {
                            b.text("小写");
                            b.allCaps(false);
                            b.textSizeDp(14);
                            b.textColor(PRIMARY);
                            b.paddingHorizontalDp(16);
                            b.paddingVerticalDp(8);
                            b.background(round(0xFFE8F0FF, 8));
                            b.marginLeftDp(8);
                        }));
                    }));
                }));

                // ============ 七、输入框 ============
                page.add(card("七、输入框", body -> {
                    body.add(row(r -> {
                        r.add(label("输入"));
                        r.add(Text(hintView -> {
                            hintView.text("未输入时这里是提示");
                            hintView.textSizeDp(13);
                            hintView.textColor(SUB);
                            hintView.marginLeftDp(8);
                        }));
                    }));

                    Component<TextView, RefText<TextView, ?>> echo = Text(tv -> {
                        tv.text("实时回显：");
                        tv.textSizeDp(13);
                        tv.textColor(SUB);
                        tv.marginTopDp(6);
                    });

                    body.add(Edit(e -> {
                        e.hint("输入点什么");
                        e.inputType(InputType.TYPE_CLASS_TEXT);
                        e.imeOptions(EditorInfo.IME_ACTION_DONE);
                        e.maxLength(20);
                        e.selectAll(true);
                        e.digits("0123456789abcdefghijklmnopqrstuvwxyz");
                        e.textSizeDp(14);
                        e.paddingDp(10);
                        e.background(round(0xFFF7F8FA, 8));
                        e.marginTopDp(6);
                        e.onTextChange(new InputListener() {
                            @Override
                            public void afterTextChanged(Editable s) {
                                echo.ref().setText("实时回显：" + s);
                            }
                        });
                    }));

                    body.add(echo);
                }));

                // ============ 八、选择 ============
                page.add(card("八、选择与开关", body -> {
                    body.add(row(r -> {
                        r.add(Check(c -> {
                            c.text("勾选框");
                            c.checked(true);
                            c.textSizeDp(14);
                            c.buttonTint(PRIMARY);
                            c.onCheckedChange((b, checked) -> Toast.makeText(
                                    this,
                                    checked ? "已勾选" : "已取消",
                                    Toast.LENGTH_SHORT).show());
                        }));
                        r.add(Check(c -> {
                            c.text("可切换");
                            c.textSizeDp(14);
                            c.marginLeftDp(12);
                            c.toggle();
                        }));
                    }));

                    body.add(row(r -> {
                        r.add(Radio(rb -> {
                            rb.text("选项一");
                            rb.checked(true);
                            rb.textSizeDp(14);
                        }));
                        r.add(Radio(rb -> {
                            rb.text("选项二");
                            rb.textSizeDp(14);
                            rb.marginLeftDp(12);
                        }));
                    }));

                    body.add(Switch(sw -> {
                        sw.text("夜间模式");
                        sw.textSizeDp(14);
                        sw.showText(true);
                        sw.checked(false);
                        sw.thumbTint(PRIMARY);
                        sw.trackTint(ColorStateList.valueOf(0xFFDDE3EA));
                        sw.switchMinWidthDp(48);
                        sw.switchPaddingDp(4);
                        sw.switchMinWidth(144);
                        sw.switchPadding(8);
                        sw.marginTopDp(4);
                    }));
                }));

                // ============ 九、布局：线性 ============
                page.add(card("九、线性布局", body -> {
                    body.add(note("orientation、gravity、weightSum、weight 全在这里。"));

                    body.add(Linear(r -> {
                        r.horizontal();
                        r.gravity(Gravity.CENTER_VERTICAL);
                        r.weightSum(3f);
                        r.marginTopDp(8);
                        r.add(tile("1f", PRIMARY), new LinearLayout.LayoutParams(0, -2, 1f));
                        r.add(tile("2f", ACCENT), new LinearLayout.LayoutParams(0, -2, 2f));
                    }));

                    body.add(Linear(r -> {
                        r.horizontal();
                        r.marginTopDp(8);

                        Component<TextView, RefText<TextView, ?>> left = tile("挂载后", WARN);
                        Component<TextView, RefText<TextView, ?>> right = tile("设权重", SUB);

                        r.add(left);
                        r.add(right);
                        r.weight(left.ref(), 1f);
                        r.weight(right.ref(), 3f);
                    }));
                }));

                // ============ 十、布局：相对 ============
                page.add(card("十、相对布局", body -> {
                    body.add(note("start() 开连接，选中子控件写规则，end() 回来。"));

                    body.add(Relative(rel -> {
                        rel.sizeDp(-1, 132);
                        rel.marginTopDp(8);
                        rel.background(round(0xFFF7F8FA, 8));

                        Component<TextView, RefText<TextView, ?>> a = tile("A", PRIMARY);
                        Component<TextView, RefText<TextView, ?>> b = tile("B", ACCENT);
                        Component<TextView, RefText<TextView, ?>> c = tile("C", WARN);

                        rel.add(a);
                        rel.add(b);
                        rel.add(c);

                        rel.start()
                                .alignParentTop(a.ref(), true)
                                .alignParentLeft(a.ref(), true)
                                .alignParentTop(b.ref(), true)
                                .alignParentRight(b.ref(), true)
                                .below(c.ref(), a.ref())
                                .toRightOf(c.ref(), a.ref())
                                .end();
                    }));

                    body.add(Relative(rel -> {
                        rel.sizeDp(-1, 96);
                        rel.marginTopDp(8);
                        rel.background(round(0xFFF7F8FA, 8));

                        Component<TextView, RefText<TextView, ?>> a = tile("居顶", PRIMARY);
                        Component<TextView, RefText<TextView, ?>> b = tile("居中", ACCENT);

                        rel.add(a);
                        rel.add(b);

                        rel.start()
                                .centerHorizontal(a.ref(), true)
                                .alignParentTop(a.ref(), true)
                                .centerInParent(b.ref(), true)
                                .alignWithParent(b.ref(), true)
                                .end();
                    }));
                }));

                // ============ 十一、布局：帧与网格 ============
                page.add(card("十一、帧布局与网格", body -> {
                    body.add(Text(t -> {
                        t.text("Frame：子控件用 gravity 定位");
                        t.textSizeDp(13);
                        t.textColor(SUB);
                    }));

                    body.add(Frame(f -> {
                        f.sizeDp(-1, 88);
                        f.marginTopDp(8);
                        f.background(round(0xFFE8F0FF, 8));

                        Component<TextView, RefText<TextView, ?>> center = tile("居中", PRIMARY);
                        Component<TextView, RefText<TextView, ?>> left = tile("左上", ACCENT);

                        f.add(center);
                        f.add(left);

                        f.gravity(center.ref(), Gravity.CENTER);
                        f.gravity(left.ref(), Gravity.TOP | Gravity.LEFT);
                        f.gravity(left.ref(), Gravity.TOP | Gravity.START);
                    }));

                    body.add(Text(t -> {
                        t.text("Grid：行列 + 对齐模式 + 默认边距");
                        t.textSizeDp(13);
                        t.textColor(SUB);
                        t.marginTopDp(12);
                    }));

                    body.add(Grid(g -> {
                        g.columnCount(3);
                        g.rowCount(1);
                        g.orientation(GridLayout.HORIZONTAL);
                        g.alignment(GridLayout.ALIGN_BOUNDS);
                        g.defaultMargins(false);
                        g.marginTopDp(8);

                        g.add(tile("0,0", PRIMARY), new GridLayout.LayoutParams(GridLayout.spec(0), GridLayout.spec(0)));
                        g.add(tile("0,1", ACCENT), new GridLayout.LayoutParams(GridLayout.spec(0), GridLayout.spec(1)));
                        g.add(tile("0,2", WARN), new GridLayout.LayoutParams(GridLayout.spec(0), GridLayout.spec(2)));
                    }));
                }));

                // ============ 十二、布局：滚动 ============
                page.add(card("十二、滚动布局", body -> {
                    body.add(note("固定高度，内部再套一层滚动。"));

                    body.add(Scroll(sv -> {
                        sv.sizeDp(-1, 96);
                        sv.fill(true);
                        sv.smoothScroll(true);
                        sv.marginTopDp(8);
                        sv.background(round(0xFFF7F8FA, 8));

                        sv.add(Linear(col -> {
                            col.vertical();
                            col.paddingDp(10);

                            for (int i = 1; i <= 6; i++) {
                                final String line = "第 " + i + " 行：滚动区域里的内容";
                                col.add(Text(tv -> {
                                    tv.text(line);
                                    tv.textSizeDp(13);
                                    tv.textColor(SUB);
                                    tv.paddingVerticalDp(6);
                                }));
                            }
                        }));
                    }));
                }));

                // ============ 十三、图片 ============
                page.add(card("十三、图片", body -> {
                    body.add(note("src 的 Drawable 与资源两种写法，tint、alpha、缩放都有。"));

                    body.add(row(r -> {
                        r.add(Image(img -> {
                            img.sizeDp(64, 64);
                            img.src(android.R.drawable.ic_menu_camera);
                            img.scaleType(ImageView.ScaleType.CENTER_CROP);
                            img.background(round(0xFFF7F8FA, 8));
                        }));
                        r.add(Image(img -> {
                            img.sizeDp(64, 64);
                            img.src(round(ACCENT, 0));
                            img.tint(PRIMARY);
                            img.imageAlpha(180);
                            img.marginLeftDp(8);
                            img.adjustViewBounds(true);
                            img.cropToPadding(false);
                            img.maxWidthDp(96);
                            img.maxHeightDp(96);
                        }));
                    }));
                }));

                // ============ 十四、进度 ============
                page.add(card("十四、进度相关", body -> {
                    // ProgressBar
                    body.add(Text(t -> {
                        t.text("ProgressBar");
                        t.textSizeDp(13);
                        t.textColor(SUB);
                    }));

                    body.add(Progress(p -> {
                        p.max(100);
                        p.progress(40);
                        p.secondary(70);
                        p.progressTint(PRIMARY);
                        p.progressBgTint(0xFFE8F0FF);
                        p.indeterminateTint(ACCENT);
                        p.indeterminate(false);
                        p.marginTopDp(6);
                    }));

                    // SeekBar
                    Component<TextView, RefText<TextView, ?>> seekEcho = Text(tv -> {
                        tv.text("拖动值：60");
                        tv.textSizeDp(13);
                        tv.textColor(SUB);
                        tv.marginTopDp(6);
                    });

                    body.add(Seek(sb -> {
                        sb.max(100);
                        sb.progress(60);
                        sb.thumbTint(PRIMARY);
                        sb.marginTopDp(2);
                        sb.onSeekBarChange(new SeekBar.OnSeekBarChangeListener() {
                            @Override
                            public void onProgressChanged(SeekBar bar, int value, boolean fromUser) {
                                seekEcho.ref().setText("拖动值：" + value);
                            }

                            @Override
                            public void onStartTrackingTouch(SeekBar bar) {}

                            @Override
                            public void onStopTrackingTouch(SeekBar bar) {}
                        });
                    }));

                    body.add(seekEcho);

                    // RatingBar
                    Component<TextView, RefText<TextView, ?>> ratingEcho = Text(tv -> {
                        tv.text("评分：3.5");
                        tv.textSizeDp(13);
                        tv.textColor(SUB);
                        tv.marginTopDp(6);
                    });

                    body.add(Rating(rb -> {
                        rb.stars(5);
                        rb.rating(3.5f);
                        rb.stepSize(0.5f);
                        rb.indicator(false);
                        rb.marginTopDp(2);
                        rb.onRatingChange((bar, rating, fromUser) -> {
                            ratingEcho.ref().setText("评分：" + rating);
                        });
                    }));

                    body.add(ratingEcho);
                }));


                // ============ 十五、剩余 API ============
                page.add(card("十五、剩余 API 一览", body -> {
                    body.add(note("上面没单独演示的方法集中挂一遍。规则会互相覆盖，这里只验证调用。"));

                    // 像素尺寸、边距、内边距、着色
                    body.add(row(r -> {
                        r.add(Text(tv -> {
                            tv.text("px 尺寸");
                            tv.size(96, 64);
                            tv.width(96);
                            tv.height(64);
                            tv.minWidth(48);
                            tv.minHeightDp(24);
                            tv.id(1001);
                            tv.margin(4);
                            tv.marginDp(2);
                            tv.marginLeft(4);
                            tv.marginTop(Math.round(tv.dpToPx(2f)));
                            tv.marginRight(4);
                            tv.marginBottom(4);
                            tv.marginStart(2);
                            tv.marginEnd(2);
                            tv.marginHorizontal(4);
                            tv.marginVertical(2);
                            tv.padding(tv.dp2px(8f));
                            tv.paddingTop(6);
                            tv.paddingBottom(4);
                            tv.paddingLeft(6);
                            tv.paddingRight(6);
                            tv.paddingStart(4);
                            tv.paddingEnd(4);
                            tv.paddingStartDp(2);
                            tv.paddingEndDp(2);
                            tv.paddingHorizontal(6);
                            tv.paddingVertical(4);
                            tv.tag(tv.ctx().getPackageName());
                            tv.backgroundColor(0xFFE8F0FF);
                            tv.backgroundTint(0x22000000);
                            tv.textSizeDp(12);
                            tv.gravity(Gravity.CENTER);
                        }));
                    }));

                    // 资源背景与前景
                    body.add(row(r -> {
                        r.add(label("res 背景"));
                        r.add(Text(tv -> {
                            tv.text("background(int)");
                            tv.textSizeDp(12);
                            tv.paddingDp(10);
                            tv.background(android.R.drawable.btn_default);
                            tv.foreground(android.R.drawable.ic_menu_add);
                            tv.foregroundColor(0x33000000);
                            tv.foregroundTint(0xFF3370FF);
                            tv.foregroundTint(ColorStateList.valueOf(0xFF3370FF));
                            tv.touchForeground();
                            tv.touchCircleBackground();
                        }));
                    }));

                    // 可见性、交互开关、三维变换
                    body.add(row(r -> {
                        r.add(label("开关型"));
                        r.add(Text(tv -> {
                            tv.text("visibility");
                            tv.textSizeDp(12);
                            tv.paddingDp(10);
                            tv.backgroundColor(0xFFE4FAFA);
                            tv.visibility(View.VISIBLE);
                            tv.visibility(true);
                            tv.onClick(true);
                            tv.onLongClick(false);
                            tv.x(2f);
                            tv.y(1f);
                            tv.z(0f);
                            tv.dz(2f);
                        }));
                    }));

                    // 文本补充
                    body.add(Edit(e -> {
                        e.hint("hintColor / typeface(int)");
                        e.hintColor(0xFF8A9099);
                        e.hintColor(ColorStateList.valueOf(SUB));
                        e.typeface(Typeface.MONOSPACE);
                        e.typeface(Typeface.BOLD);
                        e.minEms(6);
                        e.maxEms(20);
                        e.maxWidth(880);
                        e.maxHeight(240);
                        e.textSizeDp(13);
                        e.paddingDp(10);
                        e.marginTopDp(8);
                        e.background(round(0xFFF7F8FA, 8));
                    }));

                    // 图标与着色
                    body.add(row(r -> {
                        r.add(label("图标"));
                        r.add(Check(c -> {
                            c.text("buttonIcon");
                            c.textSizeDp(13);
                            c.buttonIcon(android.R.drawable.ic_menu_add);
                            c.buttonIcon(round(PRIMARY, 0));
                            c.buttonTint(ColorStateList.valueOf(PRIMARY));
                        }));
                        r.add(Image(img -> {
                            img.sizeDp(40, 40);
                            img.marginLeftDp(12);
                            img.src(android.R.drawable.ic_menu_camera);
                            img.tint(ColorStateList.valueOf(PRIMARY));
                        }));
                    }));

                    body.add(Progress(p -> {
                        p.indeterminateIcon(android.R.drawable.ic_menu_rotate);
                        p.progressIcon(android.R.drawable.ic_menu_sort_by_size);
                        p.progressTint(ColorStateList.valueOf(PRIMARY));
                        p.indeterminateTint(ColorStateList.valueOf(ACCENT));
                        p.params(new LinearLayout.LayoutParams(-1, dp(6)));
                        p.marginTopDp(8);
                    }));

                    body.add(Seek(sb -> {
                        sb.thumb(android.R.drawable.ic_menu_compass);
                        sb.thumbTint(ColorStateList.valueOf(PRIMARY));
                        sb.marginTopDp(4);
                    }));

                    // 相对布局剩余规则
                    body.add(Relative(rel -> {
                        rel.sizeDp(-1, 120);
                        rel.marginTopDp(8);
                        rel.background(round(0xFFF7F8FA, 8));

                        Component<TextView, RefText<TextView, ?>> a = tile("A", PRIMARY);
                        Component<TextView, RefText<TextView, ?>> b = tile("B", ACCENT);
                        Component<TextView, RefText<TextView, ?>> c = tile("C", WARN);

                        rel.add(a);
                        rel.add(b);
                        rel.add(c);

                        rel.start()
                                .alignParentBottom(a.ref(), true)
                                .alignParentStart(b.ref(), true)
                                .alignParentEnd(c.ref(), true)
                                .toStartOf(c.ref(), b.ref())
                                .toEndOf(c.ref(), b.ref())
                                .alignTop(a.ref(), b.ref())
                                .alignBottom(a.ref(), b.ref())
                                .alignLeft(a.ref(), b.ref())
                                .alignRight(a.ref(), c.ref())
                                .alignStart(a.ref(), b.ref())
                                .alignEnd(a.ref(), c.ref())
                                .alignBaseline(a.ref(), b.ref())
                                .above(a.ref(), b.ref())
                                .toLeftOf(a.ref(), b.ref())
                                .centerVertical(c.ref(), true)
                                .end();
                    }));

                    // 网格与滚动补充
                    body.add(Grid(g -> {
                        g.vertical();
                        g.horizontal();
                        g.defaultMargins();
                        g.columnCount(2);
                        g.marginTopDp(8);
                        g.add(tile("G1", PRIMARY), new GridLayout.LayoutParams(GridLayout.spec(0), GridLayout.spec(0)));
                        g.add(tile("G2", ACCENT), new GridLayout.LayoutParams(GridLayout.spec(0), GridLayout.spec(1)));
                    }));

                    body.add(Scroll(sv -> {
                        sv.sizeDp(-1, 64);
                        sv.fill();
                        sv.smoothScroll();
                        sv.marginTopDp(8);
                        sv.background(round(0xFFF7F8FA, 8));
                        sv.add(tile("滚动内容", SUB));
                    }));
                }));

                // ============ 页脚 ============
                page.add(Text(foot -> {
                    foot.text("MIT License · 阿恒");
                    foot.textSizeDp(12);
                    foot.textColor(SUB);
                    foot.gravity(Gravity.CENTER);
                    foot.marginTopDp(28);
                    foot.marginBottomDp(24);
                }));
            }));
        }).get();
        // 系统栏内边距由 insets 回调填充，避免内容顶进状态栏
        ViewCompat.setOnApplyWindowInsetsListener(content, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });
        setContentView(content);
    }

    // ============ 构件 ============

    // 卡片
    private Component<LinearLayout, RefLinear<LinearLayout, ?>> card(String title,
            Method<RefLinear<LinearLayout, ?>> body) {
        return Linear(c -> {
            c.vertical();
            c.marginTopDp(12);
            c.paddingDp(16);
            c.background(round(CARD, 14));
            c.elevationDp(1);

            c.add(Text(t -> {
                t.text(title);
                t.textSizeDp(16);
                t.typeface(Typeface.DEFAULT_BOLD);
                t.textColor(INK);
                t.marginBottomDp(6);
            }));

            body.call(c);
        });
    }

    // 行
    private Component<LinearLayout, RefLinear<LinearLayout, ?>> row(
            Method<RefLinear<LinearLayout, ?>> body) {
        return Linear(r -> {
            r.horizontal();
            r.gravity(Gravity.CENTER_VERTICAL);
            r.marginTopDp(8);
            body.call(r);
        });
    }

    // 说明文字
    private Component<TextView, RefText<TextView, ?>> note(String text) {
        return Text(tv -> {
            tv.text(text);
            tv.textSizeDp(12);
            tv.textColor(SUB);
            tv.marginTopDp(2);
        });
    }

    // API 名
    private Component<TextView, RefText<TextView, ?>> label(String text) {
        return Text(tv -> {
            tv.text(text);
            tv.textSizeDp(11);
            tv.typeface(Typeface.MONOSPACE);
            tv.textColor(SUB);
            tv.widthDp(96);
        });
    }

    // 色块
    private Component<TextView, RefText<TextView, ?>> tile(String text, int color) {
        return Text(tv -> {
            tv.text(text);
            tv.textSizeDp(12);
            tv.textColor(0xFFFFFFFF);
            tv.gravity(Gravity.CENTER);
            tv.paddingDp(10);
            tv.background(round(color, 8));
        });
    }

    // 圆角背景
    private Drawable round(int color, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(radiusDp * getResources().getDisplayMetrics().density + 0.5f);
        return g;
    }

    // dp 转像素
    private int dp(float dp) {
        return (int) (dp * getResources().getDisplayMetrics().density + 0.5f);
    }

    // 像素字号换算
    private float textSizePx() {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 14,
                getResources().getDisplayMetrics());
    }

}
