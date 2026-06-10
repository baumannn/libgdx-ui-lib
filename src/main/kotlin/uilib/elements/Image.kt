package uilib.elements

import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.g2d.Batch
import com.badlogic.gdx.graphics.g2d.TextureRegion

sealed interface Image {
    fun draw(batch: Batch, x: Float, y: Float, width: Float, height: Float)
}

class Sprite(
    val texture: TextureRegion,
    val colour: Color? = null
) : Image {
    override fun draw(
        batch: Batch, x: Float, y: Float, width: Float, height: Float,
    ) {
        colour?.also {batch.color = it}
        batch.draw(texture, x, y, width, height)
        colour?.also {batch.color = Color.WHITE}
    }
}

class NineSprite(
    val texture: NinePatch,
    val cornerSize: Float,
    val colour: Color? = null
) : Image {
    override fun draw(batch: Batch, x: Float, y: Float, width: Float, height: Float) {
        colour?.also {batch.color = it}
        texture.draw(batch, x, y, width, height, cornerSize)
        colour?.also {batch.color = Color.WHITE}
    }
}