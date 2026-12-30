package com.tnut.neon2048

import kotlin.random.Random

enum class Direction {
    UP, DOWN, LEFT, RIGHT
}

data class GameState(
    val board: List<List<Int>>,
    val score: Int = 0,
    val canUndo: Boolean = false,
    val isGameOver: Boolean = false,
    val showWinDialog: Boolean = false,
    val hasWonBefore: Boolean = false
)

class Game2048Engine {

    private var previousBoard: List<List<Int>>? = null
    private var previousScore: Int = 0

    fun createNewGame(): GameState {
        previousBoard = null
        previousScore = 0
        val emptyBoard = MutableList(4) { MutableList(4) { 0 } }
        spawnRandomTile(emptyBoard)
        spawnRandomTile(emptyBoard)
        return GameState(
            board = emptyBoard.map { it.toList() },
            score = 0,
            canUndo = false,
            isGameOver = false,
            showWinDialog = false,
            hasWonBefore = false
        )
    }

    fun move(currentState: GameState, direction: Direction): GameState {
        if (currentState.isGameOver || currentState.showWinDialog) {
            return currentState
        }

        val workingBoard = currentState.board.map { it.toMutableList() }.toMutableList()
        var gainedScore = 0
        var moved = false

        when (direction) {
            Direction.LEFT -> {
                for (r in 0 until 4) {
                    val (newRow, rowScore, rowChanged) = slideAndMergeLine(workingBoard[r])
                    if (rowChanged) moved = true
                    gainedScore += rowScore
                    workingBoard[r] = newRow.toMutableList()
                }
            }
            Direction.RIGHT -> {
                for (r in 0 until 4) {
                    val reversed = workingBoard[r].reversed()
                    val (newRow, rowScore, rowChanged) = slideAndMergeLine(reversed)
                    if (rowChanged) moved = true
                    gainedScore += rowScore
                    workingBoard[r] = newRow.reversed().toMutableList()
                }
            }
            Direction.UP -> {
                for (c in 0 until 4) {
                    val col = List(4) { r -> workingBoard[r][c] }
                    val (newCol, colScore, colChanged) = slideAndMergeLine(col)
                    if (colChanged) moved = true
                    gainedScore += colScore
                    for (r in 0 until 4) {
                        workingBoard[r][c] = newCol[r]
                    }
                }
            }
            Direction.DOWN -> {
                for (c in 0 until 4) {
                    val col = List(4) { r -> workingBoard[3 - r][c] }
                    val (newCol, colScore, colChanged) = slideAndMergeLine(col)
                    if (colChanged) moved = true
                    gainedScore += colScore
                    val restored = newCol.reversed()
                    for (r in 0 until 4) {
                        workingBoard[r][c] = restored[r]
                    }
                }
            }
        }

        if (!moved) {
            return currentState
        }

        // Lưu lịch sử Undo trước khi sinh ô mới
        previousBoard = currentState.board.map { it.toList() }
        previousScore = currentState.score

        // Sinh 1 ô mới
        spawnRandomTile(workingBoard)

        val newBoard = workingBoard.map { it.toList() }
        val newScore = currentState.score + gainedScore

        val reached2048 = newBoard.any { row -> row.any { it >= 2048 } }
        val shouldShowWin = reached2048 && !currentState.hasWonBefore
        val hasWon = currentState.hasWonBefore || reached2048
        val gameOver = !canMove(newBoard)

        return GameState(
            board = newBoard,
            score = newScore,
            canUndo = true,
            isGameOver = gameOver,
            showWinDialog = shouldShowWin,
            hasWonBefore = hasWon
        )
    }

    fun undo(currentState: GameState): GameState {
        val prevBoard = previousBoard ?: return currentState
        val restoredState = currentState.copy(
            board = prevBoard.map { it.toList() },
            score = previousScore,
            canUndo = false,
            isGameOver = false,
            showWinDialog = false
        )
        previousBoard = null
        previousScore = 0
        return restoredState
    }

    fun continueAfterWin(currentState: GameState): GameState {
        return currentState.copy(
            showWinDialog = false,
            hasWonBefore = true
        )
    }

    private fun slideAndMergeLine(line: List<Int>): Triple<List<Int>, Int, Boolean> {
        val nonZero = line.filter { it != 0 }
        val result = mutableListOf<Int>()
        var scoreGained = 0
        var i = 0

        while (i < nonZero.size) {
            if (i + 1 < nonZero.size && nonZero[i] == nonZero[i + 1]) {
                val mergedValue = nonZero[i] * 2
                result.add(mergedValue)
                scoreGained += mergedValue
                i += 2 // Mỗi ô chỉ gộp tối đa 1 lần trong 1 lượt vuốt
            } else {
                result.add(nonZero[i])
                i += 1
            }
        }

        while (result.size < 4) {
            result.add(0)
        }

        val changed = result != line
        return Triple(result, scoreGained, changed)
    }

    private fun spawnRandomTile(board: MutableList<MutableList<Int>>) {
        val emptyCells = mutableListOf<Pair<Int, Int>>()
        for (r in 0 until 4) {
            for (c in 0 until 4) {
                if (board[r][c] == 0) {
                    emptyCells.add(r to c)
                }
            }
        }
        if (emptyCells.isEmpty()) return

        val (r, c) = emptyCells[Random.nextInt(emptyCells.size)]
        board[r][c] = if (Random.nextFloat() < 0.9f) 2 else 4
    }

    private fun canMove(board: List<List<Int>>): Boolean {
        for (r in 0 until 4) {
            for (c in 0 until 4) {
                val current = board[r][c]
                if (current == 0) return true
                if (r + 1 < 4 && board[r + 1][c] == current) return true
                if (c + 1 < 4 && board[r][c + 1] == current) return true
            }
        }
        return false
    }
}
