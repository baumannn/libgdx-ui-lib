package uilib.elements

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.audio.Sound
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.Batch
import com.badlogic.gdx.math.Vector2
import uilib.Drawable
import uilib.text.FontProperties
import uilib.text.TextBox
import uilib.utils.Utils.rectangleContainsPoint
import kotlin.math.max


class Button(
    val texture: Image,
    val clickSound: Sound? = null,
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float,
    val textMargin: Float = 1f,
    val text: String? = null,
    val fontProperties: FontProperties = FontProperties.default,
    val defaultColour: Color = Color.WHITE,
    val mouseoverColour: Color = Color.LIGHT_GRAY,
    val clickedColour: Color = Color.GRAY,
    val onClick: () -> Unit = {}
) : Drawable {

    constructor(
        texture: NinePatch,
        clickSound: Sound? = null,
        x: Float,
        y: Float,
        width: Float,
        height: Float,
        textMargin: Float = 0.1f,
        cornerSize: Float = 0.2f,
        text: String? = null,
        fontProperties: FontProperties = FontProperties.default,
        defaultColour: Color = Color.WHITE,
        mouseoverColour: Color = Color.LIGHT_GRAY,
        clickedColour: Color = Color.GRAY,
        onClick: () -> Unit = {}
    ) : this(
        NineSprite(texture, cornerSize),
        clickSound,
        x,
        y,
        width,
        height,
        textMargin,
        text,
        fontProperties,
        defaultColour,
        mouseoverColour,
        clickedColour,
        onClick
    )


    // var colour = defaultColour
    var activated = false
    var mousedOver = false

    var resetTimer = 0f

    val textBox = text?.let {
        TextBox(
            text = it,
            x = x + textMargin,
            y = y + textMargin,
            width = width - 2 * textMargin,
            height = height - 2 * textMargin,
            fontProperties = fontProperties,
        )
    }

    fun getColour(): Color {
        return if (activated) {
            clickedColour
        } else if (activated.not() && mousedOver) {
            mouseoverColour
        } else {
            defaultColour
        }
    }

    fun update(mousePos: Vector2, ignore: Boolean = false) {

        val deltaTime = Gdx.graphics.deltaTime
        if (resetTimer > 0f) {
            resetTimer = max(0f, resetTimer - deltaTime)
        }
        if (resetTimer == 0f) {
            activated = false
        }

        mousedOver = rectangleContainsPoint(x, y, width, height, mousePos.x, mousePos.y) && !ignore

        if (mousedOver && Gdx.input.justTouched()) {
            click()
        }
    }


    fun update(mousePos: Vector2): Boolean {

        val deltaTime = Gdx.graphics.deltaTime
        if (resetTimer > 0f) {
            resetTimer = max(0f, resetTimer - deltaTime)
        }
        if (resetTimer == 0f) {
            activated = false
        }

        mousedOver = rectangleContainsPoint(x, y, width, height, mousePos.x, mousePos.y)

        if (mousedOver && Gdx.input.justTouched()) {
            click()
            return true
        }

        if (mousedOver && Gdx.input.isTouched()) {
            return true
        }

        return false
    }

    override fun draw(batch: Batch) {
        batch.color = getColour()
        texture.draw(batch, x, y, width, height)
        textBox?.also { it.draw(batch) }
        batch.color = Color.WHITE
    }

    private fun click() {
        activated = true
        resetTimer = 0.2f
        clickSound?.play()
        onClick()
    }
}