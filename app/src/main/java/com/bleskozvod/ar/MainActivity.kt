package com.bleskozvod.ar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.sceneview.ar.ARScene
import io.github.sceneview.ar.node.AnchorNode
import io.github.sceneview.node.SphereNode
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberMaterialLoader
import io.github.sceneview.rememberNodes

/**
 * MVP – Fáza 1
 * -------------
 * Cieľ: ťuknutím na plochu (strecha, zem, hrot bleskozvodu) umiestniť
 * priehľadnú guľu v REÁLNEJ mierke (polomer podľa triedy LPS) a vizuálne
 * overiť, či sa dotýka strechy / je zachytená bleskozvodom.
 *
 * DÔLEŽITÉ: SceneView API sa pomerne rýchlo mení. Presné názvy composables
 * (ARScene, AnchorNode, SphereNode, ...) over pred buildom oproti aktuálnej
 * dokumentácii: https://sceneview.github.io/ a https://github.com/SceneView/sceneview-android
 * Táto verzia vychádza z API okolo verzie 2.3.x / 4.0.x (jún 2026).
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                BleskozvodArScreen()
            }
        }
    }
}

@Composable
fun BleskozvodArScreen() {
    var selectedClass by remember { mutableStateOf(LpsClass.III) }
    // Uchováva sa len JEDNA guľa naraz v MVP (fáza 2 pridá viac bodov / posun)
    val childNodes = rememberNodes()

    Box(modifier = Modifier.fillMaxSize()) {
        val engine = rememberEngine()
        val materialLoader = rememberMaterialLoader(engine)

        ARScene(
            modifier = Modifier.fillMaxSize(),
            engine = engine,
            planeRenderer = true,
            childNodes = childNodes,
            onSessionConfiguration = { _, config ->
                // Depth pomáha pri presnejšom hit-teste a budúcej fáze 4 (mesh strechy)
                // config.depthMode = Config.DepthMode.AUTOMATIC  // over dostupnosť na zariadení
            },
            onGestureListener = io.github.sceneview.ar.node.OnGestureListener(
                onSingleTapConfirmed = { motionEvent, node ->
                    if (node == null) {
                        // Tu by mal nasledovať hitTest voči plane/depth a získanie Anchor.
                        // Presný volací vzor (frame.hitTest(...) -> session.createAnchor(...))
                        // over v aktuálnych ARCore + SceneView príkladoch, keďže sa mení
                        // podľa verzie. Nižšie je znázornený princíp:
                        //
                        // val hitResult = arSceneView.frame?.hitTest(motionEvent)?.firstOrNull()
                        // val anchor = hitResult?.createAnchor()
                        // if (anchor != null) {
                        //     childNodes.clear() // MVP: len jedna guľa naraz
                        //     val anchorNode = AnchorNode(engine, anchor)
                        //     val sphere = SphereNode(
                        //         engine = engine,
                        //         radius = selectedClass.radiusMeters,
                        //         materialInstance = materialLoader.createColorInstance(
                        //             color = Color(0x334A90E2), // poloprsehľadná modrá
                        //             metallic = 0f,
                        //             roughness = 1f,
                        //         )
                        //     )
                        //     anchorNode.addChildNode(sphere)
                        //     childNodes += anchorNode
                        // }
                    }
                }
            )
        )

        // Horný panel – výber triedy ochrany / polomeru
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .background(Color(0xAA000000))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Trieda ochrany: ${selectedClass.label}  (r = ${selectedClass.radiusMeters.toInt()} m)",
                color = Color.White,
                modifier = Modifier.weight(1f)
            )
            Button(onClick = { selectedClass = LpsClass.next(selectedClass) }) {
                Text("Zmeniť triedu")
            }
        }

        // Spodný panel – inštrukcie a reset
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(Color(0xAA000000))
                .padding(12.dp)
        ) {
            Text(
                text = "Ťukni na hrot bleskozvodu alebo hranu strechy — guľa sa umiestni v reálnej mierke.",
                color = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { childNodes.clear() },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Vymazať guľu")
            }
        }
    }
}
