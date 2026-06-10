# libgdx-ui-lib

A lightweight UI component library for [libGDX](https://libgdx.com/) games, written in Kotlin. Provides immediate-mode style UI elements — buttons, text boxes, grids, windows, and nine-patch images — that draw directly via libGDX's `Batch`.

## Requirements

- JDK 17+
- libGDX 1.14.0

## Installation

The library is published to Maven Local. Build and install it with:

```bash
./gradlew publishToMavenLocal
```

Then add it to your game project:

```kotlin
// settings.gradle.kts
repositories {
    mavenLocal()
}

// build.gradle.kts
dependencies {
    implementation("com.bmnn:libgdx-ui-lib:1.0.0")
}
```

## Setup

Call `UiLib.init(...)` once before using any UI components, typically in your `ApplicationListener.create()`:

```kotlin
UiLib.init(
    Defaults(
        defaultFont = myFont,
        defaultNinePatch = myNinePatch
    )
)
```

`defaultFont` and `defaultNinePatch` are used as fallbacks by components that don't have an explicit font or background specified.

Ensure the `Batch` is open (`batch.begin()` called) before drawing any components.

## Components

### Font

Implement the `Font` interface to provide a bitmap font for text rendering. Each character maps to a `LetterRenderData` containing a `TextureRegion` and a pixel width.

```kotlin
val myFont: Font = object : Font {
    override val letters: Map<Char, LetterRenderData> = buildLetterMap()
}
```

### Image

`Image` is a sealed interface with two implementations:

- **`Sprite`** — wraps a `TextureRegion`, drawn scaled to the target bounds
- **`NineSprite`** — wraps a `NinePatch` with a `cornerSize`, drawn with nine-patch scaling

```kotlin
val sprite = Sprite(TextureRegion(texture))
val nineSprite = NineSprite(myNinePatch, cornerSize = 0.2f)
```

### NinePatch

A custom nine-patch implementation that splits a `TextureRegion` or `Texture` into a 3×3 grid of patches. Unlike libGDX's built-in `NinePatch`, corner sizes are specified in world units at draw time rather than pixels at construction time.

```kotlin
val ninePatch = NinePatch(texture, left = 4, right = 4, top = 4, bottom = 4)
ninePatch.draw(batch, x, y, width, height, cornerSize = 0.2f)
```

### TextBox

Renders a string inside a rectangular bounds. Text is auto-scaled down if it exceeds the box width, and centred by default. Supports multi-line text via `\n`, optional drop shadow, and rotation.

```kotlin
val label = TextBox(
    text = "Hello World",
    x = 1f, y = 1f,
    width = 4f, height = 1f,
    fontProperties = FontProperties(colour = Color.YELLOW)
)
label.draw(batch)
```

`ReferenceTextBox` is identical but takes a `StringReference` (a mutable wrapper around a `String`) so the displayed text can be updated each frame without recreating the component.

```kotlin
val ref = StringReference("0")
val counter = ReferenceTextBox(text = ref, x = 0f, y = 0f, width = 2f, height = 1f)
// later:
ref.item = score.toString()
counter.draw(batch)
```

### FontProperties

Controls how text is rendered:

| Property | Default | Description |
|---|---|---|
| `font` | `UiLib.defaults.defaultFont` | The font to use |
| `pixelScale` | `1/16f` | World units per pixel |
| `letterSpacingMultiplier` | `1f` | Extra spacing between characters |
| `colour` | `Color.WHITE` | Text colour |
| `shadow` | `Shadow()` | Drop shadow (set to `null` to disable) |

### Button

An interactive button with hover and click colour states. Accepts either a `Sprite`/`NineSprite` background image, optional label text, and an `onClick` callback. Call `update(mousePos)` each frame to process input.

```kotlin
val button = Button(
    texture = NineSprite(ninePatch, 0.2f),
    x = 2f, y = 2f,
    width = 3f, height = 1f,
    text = "Click me",
    onClick = { println("clicked!") }
)

// in render():
button.update(mousePosition)
button.draw(batch)
```

### Grid

A fixed rows×columns layout that positions child `Drawable` elements automatically. Useful for inventory screens, action bars, or any uniform-cell layout.

```kotlin
val myGrid = grid(x = 0f, y = 0f, width = 6f, height = 2f, columns = 3, rows = 1, padding = 0.1f) {
    button(row = 0, column = 0, texture = sprite, text = "A") { /* onClick */ }
    button9(row = 0, column = 1, text = "B") { /* uses defaultNinePatch */ }
    textBox("Label", row = 0, column = 2)
}

// in render():
myGrid.update(mousePosition)
myGrid.draw(batch)
```

### Window

A container that renders a background image and holds a list of `Drawable` children. Can be toggled on/off via `isActive`. Supports a DSL for adding nested `Grid` and `TextBox` children with positions relative to the window's origin.

```kotlin
val menu = window(background = Sprite(bgTexture), x = 1f, y = 1f, width = 8f, height = 5f) {
    textBox(relativeX = 0.5f, relativeY = 3.5f, width = 7f, height = 1f, text = "Menu")
    grid(relativeX = 0.5f, relativeY = 0.5f, width = 7f, height = 3f, rows = 3, columns = 1, padding = 0.1f) {
        button9(row = 0, column = 0, text = "Start") { startGame() }
        button9(row = 1, column = 0, text = "Options") { openOptions() }
        button9(row = 2, column = 0, text = "Quit") { exitGame() }
    }
}

// in render():
menu.update(mousePosition)
menu.draw(batch)
```

## Drawable interface

All components implement `Drawable`:

```kotlin
interface Drawable {
    fun draw(batch: Batch)
}
```


