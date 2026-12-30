package com.tnut.neon2048

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Neon2048Theme {
                Neon2048Screen()
            }
        }
    }
}

private const val PREFS_NAME = "neon_2048_prefs"
private const val KEY_BEST_SCORE = "best_score"

@Composable
fun Neon2048Screen() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE) }
    val engine = remember { Game2048Engine() }

    var gameState by remember { mutableStateOf(engine.createNewGame()) }
    var bestScore by remember { mutableIntStateOf(prefs.getInt(KEY_BEST_SCORE, 0)) }

    LaunchedEffect(gameState.score) {
        if (gameState.score > bestScore) {
            bestScore = gameState.score
            prefs.edit().putInt(KEY_BEST_SCORE, bestScore).apply()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeonColors.Background)
            .safeDrawingPadding()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Header: Title + Score Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "NEON",
                    style = TextStyle(
                        color = NeonColors.CyanNeon,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 3.sp,
                        shadow = Shadow(
                            color = NeonColors.CyanNeon.copy(alpha = 0.7f),
                            blurRadius = 18f
                        )
                    )
                )
                Text(
                    text = "2048",
                    style = TextStyle(
                        color = NeonColors.PinkNeon,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.sp,
                        shadow = Shadow(
                            color = NeonColors.PinkNeon.copy(alpha = 0.7f),
                            blurRadius = 20f
                        )
                    )
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ScoreCard(
                    label = "SCORE",
                    value = gameState.score,
                    borderColor = NeonColors.CyanNeon
                )
                ScoreCard(
                    label = "BEST",
                    value = bestScore,
                    borderColor = NeonColors.PurpleNeon
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Control Bar: Undo & New Game
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { gameState = engine.undo(gameState) },
                enabled = gameState.canUndo,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(
                    width = 1.5.dp,
                    color = if (gameState.canUndo) NeonColors.CyanNeon else Color(0xFF2B304D)
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = NeonColors.CyanNeon,
                    disabledContentColor = Color(0xFF4B5278)
                )
            ) {
                Text(
                    text = "Hoàn tác",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = { gameState = engine.createNewGame() },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NeonColors.PinkNeon,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Chơi mới",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 4x4 Game Board
        GameBoard(
            board = gameState.board,
            onSwipe = { direction ->
                gameState = engine.move(gameState, direction)
            }
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Vuốt để di chuyển các ô • Gộp số giống nhau để đạt 2048",
            color = NeonColors.TextSecondary,
            fontSize = 13.sp,
            textAlign = TextAlign.Center
        )
    }

    // Win Dialog
    if (gameState.showWinDialog) {
        NeonDialog(
            title = "CHIẾN THẮNG!",
            titleColor = NeonColors.YellowNeon,
            message = "Tuyệt vời! Bạn đã tạo được ô 2048.\nĐiểm hiện tại: ${gameState.score}",
            confirmText = "Chơi tiếp",
            onConfirm = { gameState = engine.continueAfterWin(gameState) },
            dismissText = "Chơi mới",
            onDismiss = { gameState = engine.createNewGame() }
        )
    }

    // Game Over Dialog
    if (gameState.isGameOver) {
        NeonDialog(
            title = "GAME OVER",
            titleColor = NeonColors.PinkNeon,
            message = "Không còn nước đi hợp lệ!\nĐiểm đạt được: ${gameState.score}",
            confirmText = "Chơi lại",
            onConfirm = { gameState = engine.createNewGame() }
        )
    }
}

@Composable
private fun ScoreCard(
    label: String,
    value: Int,
    borderColor: Color
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(NeonColors.SurfaceDark)
            .border(1.5.dp, borderColor.copy(alpha = 0.8f), RoundedCornerShape(12.dp))
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            color = NeonColors.TextSecondary,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value.toString(),
            color = NeonColors.TextPrimary,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

@Composable
private fun GameBoard(
    board: List<List<Int>>,
    onSwipe: (Direction) -> Unit
) {
    val currentOnSwipe by rememberUpdatedState(onSwipe)
    var totalDragX = remember { 0f }
    var totalDragY = remember { 0f }
    var swipeHandled = remember { false }
    val swipeThreshold = 45f

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .shadow(
                elevation = 16.dp,
                shape = RoundedCornerShape(18.dp),
                ambientColor = NeonColors.CyanNeon,
                spotColor = NeonColors.CyanNeon
            )
            .clip(RoundedCornerShape(18.dp))
            .background(NeonColors.SurfaceDark)
            .border(2.dp, NeonColors.CyanNeon, RoundedCornerShape(18.dp))
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = {
                        totalDragX = 0f
                        totalDragY = 0f
                        swipeHandled = false
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        if (swipeHandled) return@detectDragGestures

                        totalDragX += dragAmount.x
                        totalDragY += dragAmount.y

                        if (abs(totalDragX) > swipeThreshold || abs(totalDragY) > swipeThreshold) {
                            val direction = if (abs(totalDragX) > abs(totalDragY)) {
                                if (totalDragX > 0) Direction.RIGHT else Direction.LEFT
                            } else {
                                if (totalDragY > 0) Direction.DOWN else Direction.UP
                            }
                            currentOnSwipe(direction)
                            swipeHandled = true
                        }
                    },
                    onDragEnd = {
                        totalDragX = 0f
                        totalDragY = 0f
                        swipeHandled = false
                    }
                )
            }
            .padding(10.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (r in 0 until 4) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    for (c in 0 until 4) {
                        TileCell(
                            value = board[r][c],
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TileCell(
    value: Int,
    modifier: Modifier = Modifier
) {
    val style = getTileStyle(value)
    var triggerPop by remember(value) { mutableStateOf(false) }

    LaunchedEffect(value) {
        if (value > 0) {
            triggerPop = true
        }
    }

    val scale by animateFloatAsState(
        targetValue = if (triggerPop && value > 0) 1f else 0.92f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "tileScale"
    )

    val fontSize = when {
        value < 100 -> 28.sp
        value < 1000 -> 24.sp
        value < 10000 -> 20.sp
        else -> 16.sp
    }

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = if (value > 0) scale else 1f
                scaleY = if (value > 0) scale else 1f
            }
            .clip(RoundedCornerShape(10.dp))
            .background(style.backgroundColor)
            .border(
                width = if (value > 0) 1.5.dp else 1.dp,
                color = style.borderColor,
                shape = RoundedCornerShape(10.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        if (value > 0) {
            Text(
                text = value.toString(),
                style = TextStyle(
                    color = style.textColor,
                    fontSize = fontSize,
                    fontWeight = FontWeight.ExtraBold,
                    shadow = Shadow(
                        color = style.borderColor.copy(alpha = 0.6f),
                        blurRadius = 10f
                    )
                ),
                maxLines = 1
            )
        }
    }
}

@Composable
private fun NeonDialog(
    title: String,
    titleColor: Color,
    message: String,
    confirmText: String,
    onConfirm: () -> Unit,
    dismissText: String? = null,
    onDismiss: (() -> Unit)? = null
) {
    AlertDialog(
        onDismissRequest = {},
        containerColor = NeonColors.SurfaceDark,
        shape = RoundedCornerShape(18.dp),
        title = {
            Text(
                text = title,
                color = titleColor,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold
            )
        },
        text = {
            Text(
                text = message,
                color = NeonColors.TextPrimary,
                fontSize = 15.sp
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = NeonColors.CyanNeon,
                    contentColor = Color(0xFF05070D)
                )
            ) {
                Text(text = confirmText, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = if (dismissText != null && onDismiss != null) {
            {
                OutlinedButton(
                    onClick = onDismiss,
                    border = androidx.compose.foundation.BorderStroke(1.dp, NeonColors.PinkNeon),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = NeonColors.PinkNeon)
                ) {
                    Text(text = dismissText, fontWeight = FontWeight.Bold)
                }
            }
        } else {
            null
        }
    )
}
