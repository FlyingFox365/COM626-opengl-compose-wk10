package com.example.openglcompose


import android.graphics.SurfaceTexture
import android.os.Bundle

import android.util.Log

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.AbstractApplier

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposeNode
import androidx.compose.runtime.Composition
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf

import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCompositionContext
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.viewinterop.AndroidView

import com.example.openglcompose.ui.theme.OpenGLComposeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            OpenGLComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                       // Add your OpenGL composable hierarchy here...
                        OpenGLWorld(modifier = Modifier) {
                            Triangle(
                                position = XYZ(0f, 0f, -3f),
                                colour = Color.Red
                            )
                            Triangle(
                                position = XYZ(-2f, 0f, -6f),
                                colour = Color.Yellow
                            )
                            Square(
                                position = XYZ(1f, 0f, -5f),
                                colour = Color.Green
                            )
                            Cube(
                                position = XYZ(-2f, 2f, -10f),
                                colour = Color.Blue
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun OpenGLWorld(modifier: Modifier, children: @Composable () -> Unit) {
    val root = remember { Node() }
    val applier = remember { GLApplier(root) }

    val parentContext = rememberCompositionContext()

    val composition = remember(parentContext) {
        Composition(
            applier,
            parentContext
        )
    }
    composition.setContent(children)
    DisposableEffect(composition) {
        onDispose {
            composition.dispose()
        }
    }

    return OpenGLComposable(modifier, applier.primitiveList.toList())
}

@Composable
fun Triangle(position: XYZ, colour: Color) {
    ComposeNode<PrimitiveNode, GLApplier>(::PrimitiveNode) {
        set(position) {
            this.primitive = TrianglePrimitive(
                position,
                floatArrayOf(colour.red, colour.green, colour.blue, 1f)
            )
        }
    }
}

@Composable
fun Square(position: XYZ, colour: Color) {
    ComposeNode<PrimitiveNode, GLApplier>(::PrimitiveNode) {
        set(position) {
            this.primitive = SquarePrimitive(
                position,
                floatArrayOf(colour.red, colour.green, colour.blue, 1f)
            )
        }
    }
}

@Composable
fun Cube(position: XYZ, colour: Color) {
    ComposeNode<PrimitiveNode, GLApplier>(::PrimitiveNode) {
        set(position) {
            this.primitive = CubePrimitive(
                position,
                floatArrayOf(colour.red, colour.green, colour.blue, 1f)
            )
        }
    }
}

@Composable
fun OpenGLComposable(
    modifier: Modifier,
    primitives: List<Primitive> = mutableListOf()
) {
    AndroidView(
        modifier = modifier,
        factory = { ctx ->
            OpenGLView(ctx)
        },
        update = {
            it.queueEvent {
                it.primitives.clear()
                it.primitives.addAll(primitives)
            }
        }
    )
}