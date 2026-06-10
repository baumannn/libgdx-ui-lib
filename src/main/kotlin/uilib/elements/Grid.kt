package uilib.elements

import com.badlogic.gdx.audio.Sound
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.Batch
import com.badlogic.gdx.math.Vector2
import uilib.Drawable
import uilib.UiLib
import uilib.text.FontProperties
import uilib.text.ReferenceTextBox
import uilib.text.StringReference
import uilib.text.TextBox

class Grid(
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float,
    val columns: Int,
    val rows: Int,
    val padding: Float,
    val background: Image? = null
) : Drawable {

    val rowHeight = height / rows
    val columnWidth = width / columns
    val items = Array(rows) { Array<Drawable?>(columns) { null } }


    fun update(mousePos: Vector2): Boolean {
        var clicked = false
        items.forEach { row ->
            row.forEach {
                if (it is Button) {
                    if (it.update(mousePos)) {
                        clicked = true
                    }
                }
            }
        }
        return clicked
    }

    override fun draw(batch: Batch) {
        background?.draw(batch, x, y, width, height)
        items.forEach { row -> row.forEach { it?.draw(batch) } }
    }

    // for builder

    fun item(row: Int, column: Int, drawable: Drawable) {
        require(row in 0..<rows)
        require(column in 0..<columns)
        items[row][column] = drawable
    }

    fun textBox(
        text: String,
        row: Int,
        column: Int,
        width: Int = 1,
        fontProperties: FontProperties = FontProperties.default,
    ) {
        require(row in 0..<rows)
        require(column in 0..<columns)

        items[row][column] = TextBox(
            x = x + column * columnWidth + padding / 2f,
            y = y + (rows - row - 1) * rowHeight + padding / 2f,
            width = (columnWidth * width) - padding,
            height = rowHeight - padding,
            text = text,
            fontProperties = fontProperties
        )
    }

    fun refTextBox(
        text: StringReference,
        row: Int,
        column: Int,
        width: Int = 1,
        fontProperties: FontProperties = FontProperties.default,
    ) {
        require(row in 0..<rows)
        require(column in 0..<columns)

        items[row][column] = ReferenceTextBox(
            x = x + column * columnWidth + padding / 2f,
            y = y + (rows - row - 1) * rowHeight + padding / 2f,
            width = (columnWidth * width) - padding,
            height = rowHeight - padding,
            text = text,
            fontProperties = fontProperties
        )
    }

    fun button(
        row: Int,
        column: Int,
        texture: Image,
        clickSound: Sound? = null,
        textMargin: Float = 1f,
        text: String? = null,
        fontProperties: FontProperties = FontProperties.default,
        defaultColour: Color = Color.WHITE,
        mouseoverColour: Color = Color.LIGHT_GRAY,
        clickedColour: Color = Color.GRAY,
        onClick: () -> Unit = {}
    ) {
        require(row in 0..<rows)
        require(column in 0..<columns)
        require(items[row][column] == null)
        items[row][column] = Button(
            texture = texture,
            clickSound = clickSound,
            x = x + column * columnWidth + padding / 2f,
            y = y + (rows - row - 1) * rowHeight + padding / 2f,
            width = columnWidth - padding,
            height = rowHeight - padding,
            textMargin = textMargin,
            text = text,
            fontProperties = fontProperties,
            defaultColour = defaultColour,
            mouseoverColour = mouseoverColour,
            clickedColour = clickedColour,
            onClick = onClick
        )
    }

    fun button9(
        row: Int,
        column: Int,
        clickSound: Sound? = null,
        texture: NinePatch = UiLib.defaults.defaultNinePatch,
        textMargin: Float = 1f,
        text: String? = null,
        fontProperties: FontProperties = FontProperties.default,
        defaultColour: Color = Color.WHITE,
        mouseoverColour: Color = Color.LIGHT_GRAY,
        clickedColour: Color = Color.GRAY,
        onClick: () -> Unit = {}
    ) {
        require(row in 0..<rows)
        require(column in 0..<columns)
        require(items[row][column] == null)
        items[row][column] = Button(
            texture = texture,
            clickSound = clickSound,
            x = x + column * columnWidth + padding / 2f,
            y = y + (rows - row - 1) * rowHeight + padding / 2f,
            width = columnWidth - padding,
            height = rowHeight - padding,
            textMargin = textMargin,
            text = text,
            fontProperties = fontProperties,
            defaultColour = defaultColour,
            mouseoverColour = mouseoverColour,
            clickedColour = clickedColour,
            onClick = onClick
        )
    }
}

fun grid(
    x: Float,
    y: Float,
    width: Float,
    height: Float,
    columns: Int,
    rows: Int,
    padding: Float,
    background: Image? = null,
    init: Grid.() -> Unit
): Grid {
    return Grid(x, y, width, height, columns, rows, padding, background).apply(init)
}