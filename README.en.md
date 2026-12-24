# HDSL

Born from a crevice, paving the road with history.

[![](https://jitpack.io/v/kkaHeng/hdsl.svg)](https://jitpack.io/#kkaHeng/hdsl)

[汉语](README.md) | English

---

Write Android UIs in **Java code**, no XML.

Requires **Java 8**.

---

## Installation

### 1. Add the repository

Open `settings.gradle` in the project root and add one line to `repositories`:

```gradle
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }   // add this line
    }
}
```

### 2. Add the dependency

**Option one**: pick the modules you need in the module's `build.gradle`:

```gradle
dependencies {
    // Core widgets
    implementation 'com.github.kkaHeng.hdsl:hdsl:26.12.2'

    // Add for AppCompat widgets
    implementation 'com.github.kkaHeng.hdsl:hdsl-appcompat:26.12.2'

    // Add for Material widgets (pulls in the two above)
    implementation 'com.github.kkaHeng.hdsl:hdsl-material:26.12.2'
}
```

> `com.github.kkaHeng.hdsl` is how JitPack derives coordinates for multi-module repos: `com.github.User.Repo:Module`. Dependencies are one-way, so `hdsl-material` alone brings in the other two.

**Option two**: pull everything at once with the shorter coordinate:

```gradle
dependencies {
    implementation 'com.github.kkaHeng:hdsl:26.12.2'
}
```

This is the aggregate artifact JitPack generates. It holds no code, it only depends on all three modules. Less to type, but you cannot pick modules and both AppCompat and Material get pulled in.

**Option three**: use a version catalog (`gradle/libs.versions.toml`). Pick one, not both.

```toml
[versions]
hdsl = "26.12.2"

[libraries]
hdsl = { group = "com.github.kkaHeng.hdsl", name = "hdsl", version.ref = "hdsl" }
hdsl-appcompat = { group = "com.github.kkaHeng.hdsl", name = "hdsl-appcompat", version.ref = "hdsl" }
hdsl-material = { group = "com.github.kkaHeng.hdsl", name = "hdsl-material", version.ref = "hdsl" }
```

> Swap the group to `com.github.kkaHeng` if you want the aggregate artifact.

```gradle
dependencies {
    implementation libs.hdsl
}
```

The current version is on the badge above, or [here](https://jitpack.io/#kkaHeng/hdsl).

---

## Your first screen

Create an Activity that implements `HDSL` and write it in `onCreate`:

```java
public class MainActivity extends AppCompatActivity implements HDSL {

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);

        setContentView(Scroll(root -> {
            root.size(-1, -1).fill();

            root.add(Text(tv -> {
                tv.text("Hello, world")
                  .textSizeDp(24);
            }));
        }).get());
    }
}
```

`Text(...)` returns a `Component`, `root.add(...)` hands it to the container, and `.get()` unwraps the configured `ScrollView` for `setContentView`.

---

## The core: Component

A `Component` holds exactly two things: **which widget** and **how to configure it**. Configuration does not run immediately — it runs after the container has mounted the widget.

That rule solves a concrete problem: properties that live inside the container's `LayoutParams` (`weight`, `RelativeLayout` rules) are guaranteed to see the right `LayoutParams` subclass by the time they are applied.

Three sources, one `Component`:

```java
add(Text(tv -> ...));                      // no arg: framework creates it
add(Text(Button.class, b -> ...));         // Class: reflection
add(Text(new TextView(this), tv -> ...));  // instance: configure only
```

When creating, the framework tries `(Context, AttributeSet, int, int)`, `(Context, AttributeSet, int)`, `(Context, AttributeSet)`, then `(Context)` — most complete constructor first.

---

## Adding: five `add` methods

`Component` swallows the "source" dimension, so each native `addView` needs exactly one method:

| Method | Native call |
|---|---|
| `add(c)` | `addView(View)` |
| `add(c, index)` | `addView(View, int)` |
| `add(c, width, height)` | `addView(View, int, int)` |
| `add(c, params)` | `addView(View, LayoutParams)` |
| `add(c, index, params)` | `addView(View, int, LayoutParams)` |

```java
root.add(Text(tv -> tv.text("appended")));
root.add(Text(tv -> tv.text("insert at 0")), 0);
root.add(Text(tv -> tv.text("fixed size")), 240, 120);
root.add(Text(tv -> tv.text("weighted")),
         new LinearLayout.LayoutParams(0, -2, 1f));
```

Already holding a native widget and don't want to wrap it? Use the back door:

```java
root.view(view);                // addView(View)
root.view(view, tv -> ...);     // add, then configure
root.view(TextView.class);      // reflection
root.layout(linearLayout);      // add a layout
```

---

## Component categories

Each category is one composite interface, and the `HDSL` entry point wires all of them:

| Category | Interface | Components | Factories |
|---|---|---|---|
| Text | `TextComponent` | TextView / Button / EditText / CheckBox / RadioButton / Switch | `Text` `Button` `Edit` `Check` `Radio` `Switch` |
| Layout | `LayoutComponent` | Linear / Relative / Frame / Grid / Scroll | `Linear` `Relative` `Frame` `Grid` `Scroll` |
| Image | `ImageComponent` | ImageView | `Image` |
| Progress | `ProgressComponent` | ProgressBar / SeekBar / RatingBar | `Progress` `Seek` `Rating` |

Categories follow inheritance: `Switch → CompoundButton → Button → TextView`, so a switch is a text component; `SeekBar` and `RatingBar` extend `ProgressBar`, so they sit with progress.

---

## Properties

Inside a configurator you hold the reference itself. Properties chain, and every call returns the same object:

```java
root.add(Text(tv -> {
    tv.text("Submit")
      .textSizeDp(16)
      .paddingDp(12, 8, 12, 8)
      .marginTopDp(16)
      .textColor(0xFFFFFFFF)
      .backgroundColor(0xFF3D5A80);
}));
```

Every size comes in pixels and dp:

```java
padding(12)   paddingDp(12)
size(48)      sizeDp(48)
margin(8)     marginDp(8)
```

`textSize` is in sp; `textSizeDp` and `textSizePx` are also available.

Listeners go inline:

```java
Button(b -> b.text("Tap me")
        .onClick(v -> Toast.makeText(this, "Tapped", Toast.LENGTH_SHORT).show()));
```

---

## Reaching the native widget

`ref()` escapes at any time:

```java
Text(tv -> {
    tv.text("Rounded background").paddingDp(12);

    GradientDrawable bg = new GradientDrawable();
    bg.setColor(0xFFE8F0FE);
    bg.setCornerRadius(tv.dp2px(12)); // dp to px

    tv.ref().setBackground(bg);       // native TextView
});
```

---

## Layout params

`weight` is not a widget property; it belongs to the container's layout params. Two ways:

```java
// via params
row.add(Text(tv -> tv.text("1f")),
        new LinearLayout.LayoutParams(0, -2, 1f));

// after mounting, naming the child
row.add(child);
row.weight(child.ref(), 2f);

// weight sum
row.weightSum(3f);
```

The width must be 0 — `weight` distributes the remaining space. When `weightSum` exceeds the sum of weights, the surplus is left empty.

---

## Custom components

Adding a widget takes three steps and touches no existing code:

```java
// 1. the reference class holds its own properties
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
// 2. the factory interface: three overloads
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
// 3. plug it into a category interface
public interface TextComponent extends
        RefText.HText, RefButton.HButton, HChip {
}
```

The same applies to the `AttributeSet` / `defStyleAttr` / `defStyleRes` overloads, used when constructing from XML attributes.

---

## Full example

A scrollable page covering all four categories:

```java
public class MainActivity extends AppCompatActivity implements HDSL {

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);

        setContentView(Scroll(root -> {
            root.size(-1, -1).fill();

            root.add(Linear(page -> {
                page.vertical().paddingDp(24);

                page.add(Text(tv -> tv.text("My page")
                        .textSizeDp(28)
                        .textColor(0xFF1A1C1E)));

                page.add(Edit(e -> e.hint("Type something")
                        .marginTopDp(12)));

                page.add(Linear(row -> {
                    row.horizontal().marginTopDp(12);
                    row.add(Text(tv -> tv.text("left")),
                            new LinearLayout.LayoutParams(0, -2, 1f));
                    row.add(Text(tv -> tv.text("right")),
                            new LinearLayout.LayoutParams(0, -2, 2f));
                }));

                page.add(Progress(p -> p.max(100)
                        .progress(40).marginTopDp(12)));

                page.add(Button(b -> b.text("Submit")
                        .allCaps(false)
                        .marginTopDp(16)
                        .onClick(v -> Toast.makeText(this,
                                "Tapped", Toast.LENGTH_SHORT).show())));
            }));
        }).get());
    }
}
```

---

> If it weren't for those typical static-scanning IDEs, generics could have been written far more elegantly.

---

## License

MIT + NO CLAUDE License (MITNC-1.0)

MIT-style permissive terms for everyone except Anthropic and its affiliates. See [LICENSE](LICENSE) for the full text.

## Contact

- Author: Aheng
- Email: kkaheng163@163.com
- GitHub: https://github.com/kkaHeng

---

God said there is no road ahead; life finds its own way.
