package uilib.utils

object Utils {
    fun rectangleContainsPoint(rX: Float, rY: Float, rW: Float, rH: Float, posX: Float, posY: Float): Boolean {
        return rX <= posX && rX + rW >= posX && rY <= posY && rY + rH >= posY
    }
}