package uilib

import uilib.text.Font
import uilib.elements.NinePatch

data class Defaults(
    val defaultFont: Font,
    val defaultNinePatch: NinePatch
)

object UiLib {
    private var _defaults: Defaults? = null

    val defaults: Defaults
        get() = _defaults ?: error("Ui Lib not initialised. Call UiLib.init(...) first")

    fun init(defaults: Defaults) {
        check(_defaults == null) { "Ui Lib has already been initialized" }
        _defaults = defaults
    }
}