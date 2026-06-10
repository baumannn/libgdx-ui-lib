package uilib.elements

import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.Batch
import com.badlogic.gdx.graphics.g2d.NinePatch
import com.badlogic.gdx.graphics.g2d.TextureRegion

class NinePatch(
    region: TextureRegion,
    left: Int,
    right: Int,
    top: Int,
    bottom: Int
) {
    val middleWidthPx = region.regionWidth - left - right
    val middleHeightPx = region.regionWidth - top - bottom

    val patches = Array<TextureRegion?>(9) { null }

    constructor(texture: Texture, left: Int, right: Int, top: Int, bottom: Int) :
        this(TextureRegion(texture), left, right, top, bottom)

    init {
        if (top > 0) {
            if (left > 0) patches[NinePatch.TOP_LEFT] = TextureRegion(region, 0, 0, left, top)
            if (middleWidthPx > 0) patches[NinePatch.TOP_CENTER] = TextureRegion(region, left, 0, middleWidthPx, top)
            if (right > 0) patches[NinePatch.TOP_RIGHT] = TextureRegion(region, left + middleWidthPx, 0, right, top)
        }
        if (middleHeightPx > 0) {
            if (left > 0) patches[NinePatch.MIDDLE_LEFT] = TextureRegion(region, 0, top, left, middleHeightPx)
            if (middleWidthPx > 0) patches[NinePatch.MIDDLE_CENTER] =
                TextureRegion(region, left, top, middleWidthPx, middleHeightPx)
            if (right > 0) patches[NinePatch.MIDDLE_RIGHT] =
                TextureRegion(region, left + middleWidthPx, top, right, middleHeightPx)
        }
        if (bottom > 0) {
            if (left > 0) patches[NinePatch.BOTTOM_LEFT] = TextureRegion(region, 0, top + middleHeightPx, left, bottom)
            if (middleWidthPx > 0) patches[NinePatch.BOTTOM_CENTER] =
                TextureRegion(region, left, top + middleHeightPx, middleWidthPx, bottom)
            if (right > 0) patches[NinePatch.BOTTOM_RIGHT] =
                TextureRegion(region, left + middleWidthPx, top + middleHeightPx, right, bottom)
        }

        // If split only vertical, move splits from right to center.
        if (left == 0 && middleWidthPx == 0) {
            patches[NinePatch.TOP_CENTER] = patches[NinePatch.TOP_RIGHT]
            patches[NinePatch.MIDDLE_CENTER] = patches[NinePatch.MIDDLE_RIGHT]
            patches[NinePatch.BOTTOM_CENTER] = patches[NinePatch.BOTTOM_RIGHT]
            patches[NinePatch.TOP_RIGHT] = null
            patches[NinePatch.MIDDLE_RIGHT] = null
            patches[NinePatch.BOTTOM_RIGHT] = null
        }

        // If split only horizontal, move splits from bottom to center.
        if (top == 0 && middleHeightPx == 0) {
            patches[NinePatch.MIDDLE_LEFT] = patches[NinePatch.BOTTOM_LEFT]
            patches[NinePatch.MIDDLE_CENTER] = patches[NinePatch.BOTTOM_CENTER]
            patches[NinePatch.MIDDLE_RIGHT] = patches[NinePatch.BOTTOM_RIGHT]
            patches[NinePatch.BOTTOM_LEFT] = null
            patches[NinePatch.BOTTOM_CENTER] = null
            patches[NinePatch.BOTTOM_RIGHT] = null
        }
    }

    fun draw(batch: Batch, x: Float, y: Float, width: Float, height: Float, cornerSize: Float) {

        require(width > 2 * cornerSize)
        require(height > 2 * cornerSize)

        val topRowY = y + height - cornerSize
        val middleRowY = y + cornerSize
        val bottomRowY = y

        val leftColumnX = x
        val centreColumnX = x + cornerSize
        val rightColumnX = x + width - cornerSize

        val centreColumnWidth = width - 2 * cornerSize
        val middleRowHeight = height - 2 * cornerSize

        patches[TOP_LEFT]?.also { batch.draw(it, leftColumnX, topRowY, cornerSize, cornerSize) }
        patches[TOP_CENTRE]?.also { batch.draw(it, centreColumnX, topRowY, centreColumnWidth, cornerSize) }
        patches[TOP_RIGHT]?.also { batch.draw(it, rightColumnX, topRowY, cornerSize, cornerSize) }

        patches[MIDDLE_LEFT]?.also { batch.draw(it, leftColumnX, middleRowY, cornerSize, middleRowHeight) }
        patches[MIDDLE_CENTRE]?.also { batch.draw(it, centreColumnX, middleRowY, centreColumnWidth, middleRowHeight) }
        patches[MIDDLE_RIGHT]?.also { batch.draw(it, rightColumnX, middleRowY, cornerSize, middleRowHeight) }

        patches[BOTTOM_LEFT]?.also { batch.draw(it, leftColumnX, bottomRowY, cornerSize, cornerSize) }
        patches[BOTTOM_CENTRE]?.also { batch.draw(it, centreColumnX, bottomRowY, centreColumnWidth, cornerSize) }
        patches[BOTTOM_RIGHT]?.also { batch.draw(it, rightColumnX, bottomRowY, cornerSize, cornerSize) }
    }

    companion object {
        const val TOP_LEFT: Int = 0
        const val TOP_CENTRE: Int = 1
        const val TOP_RIGHT: Int = 2
        const val MIDDLE_LEFT: Int = 3
        const val MIDDLE_CENTRE: Int = 4
        const val MIDDLE_RIGHT: Int = 5
        const val BOTTOM_LEFT: Int = 6
        const val BOTTOM_CENTRE: Int = 7
        const val BOTTOM_RIGHT: Int = 8
    }
}