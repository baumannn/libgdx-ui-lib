package uilib.text

import com.badlogic.gdx.graphics.g2d.TextureRegion

interface Font {
    val letters: Map<Char, LetterRenderData>
}

data class LetterRenderData(
    val textureRegion: TextureRegion,
    val widthInPixels: Int,
)