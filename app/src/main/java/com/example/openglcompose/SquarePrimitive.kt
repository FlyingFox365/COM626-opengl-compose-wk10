package com.example.openglcompose

import android.util.Log
import freemap.openglwrapper.OpenGLUtils
import java.nio.FloatBuffer
import java.nio.ShortBuffer

class SquarePrimitive(vtx: XYZ, colour: FloatArray) : Primitive(vtx ,colour){

    override val buffer: FloatBuffer
    override val indexBuffer: ShortBuffer
    init {
        val (x, y, z) = vtx
        Log.d("CUSTOM_COMPOSE","***New square with coords $x $y $z")
        buffer = OpenGLUtils.makeFloatBuffer(floatArrayOf(
            x, y, z,
            x+0.5f, y, z,
            x+0.5f, y+0.5f, z,
            x, y+0.5f, z
        ))

        indexBuffer = OpenGLUtils.makeShortBuffer(shortArrayOf(
            0,1,2, 0,2,3
        ))
    }

    override fun toString() = "Square at ${vtx.x} ${vtx.y} ${vtx.z}, colour ${colour.contentToString()}"
}