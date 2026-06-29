package com.class6evs.data

import com.class6evs.domain.model.Difficulty
import com.class6evs.domain.model.GameStatus
import com.class6evs.engine.Class6EVSEngine
import com.class6evs.engine.Class6EVSGenerator
import com.class6evs.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class6EVSGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class6EVSEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class6EVSGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class6EVSEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class6EVSEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
