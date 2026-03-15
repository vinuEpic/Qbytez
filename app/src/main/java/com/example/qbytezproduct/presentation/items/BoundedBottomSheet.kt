import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

@Composable
fun BoxScope.BoundedBottomSheet(
    visible: Boolean,
    onDismiss: () -> Unit,
    initialHeightFraction: Float = 0.55f,
    maxHeightFraction: Float = 0.95f,
    dismissThresholdFraction: Float = 0.25f,
    content: @Composable () -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {

        val parentHeightPx = with(LocalDensity.current) { maxHeight.toPx() }

        var heightFraction by remember { mutableFloatStateOf(initialHeightFraction) }

        LaunchedEffect(visible) {
            if (visible) heightFraction = initialHeightFraction
        }

        val animatedHeightFraction by animateFloatAsState(
            targetValue = heightFraction,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMedium
            ),
            label = "sheetHeight"
        )

//        val dimAlpha by animateFloatAsState(
//            targetValue = if (visible) {
//                ((heightFraction - dismissThresholdFraction) /
//                        (initialHeightFraction - dismissThresholdFraction))
//                    .coerceIn(0f, 1f)
//            } else 0f,
//            animationSpec = tween(100),
//            label = "dimAlpha"
//        )

        if (visible /*|| dimAlpha > 0f*/) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
//                    .background(Color.Black.copy(alpha = dimAlpha * 0.45f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onDismiss
                    )
            )
        }

        if (visible) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(fraction = animatedHeightFraction)
                    .align(Alignment.BottomCenter)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(Color.White)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {}
                    )
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                        .align(Alignment.TopCenter)
                        .draggable(
                            orientation = Orientation.Vertical,
                            state = rememberDraggableState { delta ->
                                val fractionDelta = delta / parentHeightPx
                                val newFraction = (heightFraction - fractionDelta)
                                    .coerceIn(0f, maxHeightFraction)
                                heightFraction = newFraction
                            },
                            onDragStopped = { velocity ->
                                when {

                                    velocity > 1000f -> {
                                        heightFraction = initialHeightFraction
                                        onDismiss()
                                    }

                                    heightFraction < dismissThresholdFraction -> {
                                        heightFraction = initialHeightFraction
                                        onDismiss()
                                    }

                                    velocity < -1000f -> {
                                        heightFraction = maxHeightFraction
                                    }

                                    heightFraction > (initialHeightFraction + maxHeightFraction) / 2f -> {
                                        heightFraction = maxHeightFraction
                                    }

                                    else -> {
                                        heightFraction = initialHeightFraction
                                    }
                                }
                            }
                        ),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 10.dp)
                            .width(40.dp)
                            .height(4.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(Color.LightGray)
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 40.dp)
                ) {
                    content()
                }
            }
        }
    }
}