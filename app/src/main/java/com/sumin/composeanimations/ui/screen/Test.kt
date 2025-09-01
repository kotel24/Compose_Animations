package com.sumin.composeanimations.ui.screen

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateValueAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.sumin.composeanimations.ui.theme.Purple700

@Composable
fun Test() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
            .verticalScroll(
                state = rememberScrollState(),
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var isIncreased by remember { mutableStateOf(true) }
        val boxSize by animateDpAsState(targetValue = if (isIncreased) 200.dp else 100.dp)
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                isIncreased = !isIncreased
            }
        ) {
            Text(
                text = "Animate size",
            )
        }
        AnimatedContainer(
            text = "Size",
            size = boxSize
        )
        val animateShape by animateDpAsState(targetValue = if (isIncreased) 0.dp else 100.dp)
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                isIncreased = !isIncreased
            }
        ) {
            Text(
                text = "Animate shape",
            )
        }
        AnimatedContainer(
            text = "Shape",
            shape = RoundedCornerShape(animateShape)
        )
        val animateBorder by animateDpAsState(if (isIncreased) 0.dp else 10.dp)
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                isIncreased = !isIncreased
            }
        ) {
            Text(
                text = "Animate border",
            )
        }
        AnimatedContainer(
            text = "Border",
            border = animateBorder
        )
        val animateColor by animateColorAsState(targetValue = if (isIncreased) Color.Blue else Color.Magenta)
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {isIncreased = !isIncreased }
        ) {
            Text(
                text = "Animate color",
            )
        }
        AnimatedContainer(
            text = "Color",
            color = animateColor
        )
        val animateVisibility by animateFloatAsState(targetValue = if (isIncreased) 1f else 0f)
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {isIncreased = !isIncreased }
        ) {
            Text(
                text = "Animate visibility",
            )
        }
        AnimatedContainer(
            text = "Visibility",
            isVisible = animateVisibility
        )
    }
}

@Composable
private fun AnimatedContainer(
    text: String,
    size: Dp = 200.dp,
    shape: Shape = RoundedCornerShape(0.dp),
    border: Dp = 0.dp,
    color: Color = Color.Blue,
    isVisible: Float = 1f
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .alpha(isVisible)
            .background(
                color = color,
                shape = shape
            )
            .size(size)
            .border(width = border, color = Color.Black, shape = shape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White
        )
    }
}
