package uilib.elements

import com.badlogic.gdx.graphics.g2d.Batch
import com.badlogic.gdx.math.Vector2
import uilib.Drawable
import uilib.text.FontProperties
import uilib.text.TextBox

class Window(
    val background: Image,
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float,
    val contents: MutableList<Drawable>,
    var isActive: Boolean = true
) : Drawable {


    fun update(mousePos: Vector2) {
        if (isActive) {
            contents.forEach {
                if (it is Button) {
                    it.update(mousePos)
                }
                if (it is Grid) {
                    it.update(mousePos)
                }
            }
        }
    }

    override fun draw(batch: Batch) {
        if (isActive) {
            background.draw(batch, x, y, width, height)
            contents.forEach { it.draw(batch) }
        }
    }


    fun grid(
        relativeX: Float,
        relativeY: Float,
        width: Float,
        height: Float,
        rows: Int,
        columns: Int,
        padding: Float,
        background: Image? = null,
        init: Grid.() -> Unit
    ) {
        contents.add(
            Grid(x + relativeX, y + relativeY, width, height, columns, rows, padding, background).apply(init)
        )
    }

    fun textBox(
        relativeX: Float,
        relativeY: Float,
        width: Float,
        height: Float,
        text: String,
        fontProperties: FontProperties = FontProperties.default,
        centred: Boolean = true,
    ) {
        contents.add(
            TextBox(
                text = text,
                x = x + relativeX,
                y = y + relativeY,
                width = width,
                height = height,
                fontProperties = fontProperties,
                centred = centred
            )
        )
    }

}

fun window(
    background: Image,
    x: Float,
    y: Float,
    width: Float,
    height: Float,
    isActive: Boolean = true,
    init: Window.() -> Unit
) = Window(
    background,
    x, y, width, height, mutableListOf(), isActive
).apply { init() }