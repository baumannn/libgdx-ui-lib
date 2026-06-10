package uilib.text

import com.badlogic.gdx.graphics.Color
import uilib.UiLib

data class FontProperties(
    val font: Font = UiLib.defaults.defaultFont,
    val scale: Float = 1f,
    val pixelScale: Float = 1/16f,
    val letterSpacingMultiplier: Float = 1f,
    val colour: Color = Color.WHITE,
    val shadow: Shadow? = Shadow()
) {

    data class Shadow(
        val offsetMultiplier: Float = 0.5f,
        val colour: Color = Color.BLACK,
    )

    companion object {
        val default = FontProperties()
    }
}
