package com.example.openglcompose

import android.util.Log
import freemap.openglwrapper.GPUInterface
import java.nio.FloatBuffer
import java.nio.ShortBuffer

data class XYZ (var x: Float, var y: Float, var z: Float) {
    override fun toString() = "(x: $x, y: $y, z: $z)"
}

abstract class Primitive(val vtx: XYZ, val colour: FloatArray){

    abstract val buffer: FloatBuffer
    abstract val indexBuffer: ShortBuffer


    fun render(gpu: GPUInterface, refAVertex: Int, refUColour: Int) {
        gpu.setUniform4FloatArray(refUColour, colour)
        gpu.drawIndexedBufferedData(buffer, indexBuffer, 0, refAVertex)
    }

    fun translateBuffer(dx: Float, dy: Float, dz: Float) {
        Log.d("CUSTOM_COMPOSE", "translateBuffer(): vtx was ${vtx}")
        vtx.x += dx
        vtx.y += dy
        vtx.z += dz
        Log.d("CUSTOM_COMPOSE", "translateBuffer(): vtx now ${vtx}")
        buffer.position(0)
        for(i in 0 until buffer.limit() step 3) {
            buffer.put(i, buffer.get(i) + dx)
            buffer.put(i+1, buffer.get(i+1) + dy)
            buffer.put(i+2, buffer.get(i+2) + dz)
        }
    }
}