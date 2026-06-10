package uilib.text

import com.badlogic.gdx.graphics.g2d.Batch
import com.badlogic.gdx.graphics.g2d.TextureRegion
import uilib.Drawable

class ReferenceTextBox(
    var text: StringReference,
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float,
    val fontProperties: FontProperties = FontProperties.default,
    val centred: Boolean = true,
    val originX: Float = x,
    val originY: Float = y,
    val rotation: Float = 0f,
) : Drawable {

    override fun draw(batch: Batch) {

        val unscaledTextWidth = text.item.split("\n").maxOf { line ->
            line.sumOf {
                fontProperties.font.letters[it]?.widthInPixels ?: 4
            } + (line.count() - 1) * fontProperties.letterSpacingMultiplier
        }

        val textWidth = unscaledTextWidth * fontProperties.pixelScale

        val scaleAdjustment = if (textWidth > width) width / textWidth else 1f

        val centreOffset = if (centred && textWidth < width) (width - textWidth) / 2f else 0f

        val rowCount = text.item.split("\n").count()

        val textHeight = rowCount * 16 * fontProperties.pixelScale
        val heightOffset = (height - textHeight) / 2

        drawText(
            batch,
            text.item, x + centreOffset, y + heightOffset,
            fontProperties.copy(
                pixelScale = fontProperties.pixelScale * scaleAdjustment,
            ),
            originX, originY, rotation
        )

    }

    private fun drawText(
        batch: Batch,
        text: String,
        x: Float,
        y: Float,
        properties: FontProperties,
        originX: Float = x,
        originY: Float = x,
        rotation: Float = 0f,
    ) {

        properties.shadow?.let { shadow ->
            batch.color = shadow.colour
            drawString(
                batch,
                text,
                x + properties.pixelScale * shadow.offsetMultiplier,
                y - properties.pixelScale * shadow.offsetMultiplier,
                properties,
                originX,
                originY,
                rotation
            )
        }

        batch.color = properties.colour
        drawString(
            batch,
            text,
            x,
            y,
            properties,
            originX,
            originY,
            rotation
        )

        batch.setColor(1f, 1f, 1f, 1f)
    }


    private fun drawString(
        batch: Batch,
        string: String,
        x: Float,
        y: Float,
        properties: FontProperties,
        originX: Float = 0f,
        originY: Float = 0f,
        rotation: Float = 0f
    ) {
        val lineHeightInPixels = 16f
        val lineHeightInWorldUnits = properties.pixelScale * lineHeightInPixels

        var currentX = x
        var currentY = y + string.count { it == '\n' } * lineHeightInWorldUnits
        string.forEach { char ->
            if (char == '\n') {
                currentX = x
                currentY -= lineHeightInWorldUnits
            } else {
                (fontProperties.font.letters[char] ?: fontProperties.font.letters[' '])?.let { letterInfo ->
                    val texture = letterInfo.textureRegion
                    drawLetter(
                        batch,
                        texture,
                        currentX,
                        currentY - lineHeightInWorldUnits / 2f, // to adjust the baseline of the letter to be at y = 0
                        originX - currentX,
                        originY - (currentY - lineHeightInWorldUnits / 2f),
                        rotation,
                        letterInfo.widthInPixels,
                        properties.pixelScale
                    )
                    currentX += properties.pixelScale * (letterInfo.widthInPixels + properties.letterSpacingMultiplier)
                }
            }
        }
    }

    private fun drawLetter(
        batch: Batch,
        texture: TextureRegion,
        x: Float,
        y: Float,
        originX: Float,
        originY: Float,
        rotation: Float,
        letterWidthInPixels: Int,
        pixelScale: Float
    ) {
        batch.draw(
            texture,
            x,
            y,
            originX,
            originY,
            letterWidthInPixels * pixelScale,
            24f * pixelScale,
            1f,
            1f,
            rotation
        )
    }
}

data class StringReference(
    var item: String
)