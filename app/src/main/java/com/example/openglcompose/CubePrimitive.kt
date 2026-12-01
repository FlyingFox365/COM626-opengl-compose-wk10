package com.example.openglcompose

import freemap.openglwrapper.OpenGLUtils
import java.nio.FloatBuffer
import java.nio.ShortBuffer

class CubePrimitive(vtx: XYZ, colour: FloatArray): Primitive(vtx, colour){

    override val buffer: FloatBuffer
    override val indexBuffer: ShortBuffer
    init {
        val (x, y, z) = vtx
        buffer = OpenGLUtils.makeFloatBuffer(floatArrayOf(
            x, y+0.5f, z,

            x+0.5f, y+0.5f, z,

            x+0.5f, y+0.5f, z+0.5f,

            x, y+0.5f, z+0.5f,

            x, y, z,

            x+0.5f, y, z,

            x+0.5f, y, z+0.5f,

            x, y, z+0.5f,

        ))

        indexBuffer = OpenGLUtils.makeShortBuffer(shortArrayOf(
            0,1,2, 0,2,3,
            0,4,1, 1,4,5,
            2,1,5, 5,6,2,
            3,6,7, 3,2,6,
            0,7,4, 0,3,7,
            4,7,5, 7,6,5
        ))
    }
}