package com.class6evs.engine

import com.class6evs.domain.model.Difficulty
import com.class6evs.domain.model.GameStatus
import com.class6evs.domain.model.EvsStepMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class Class6EVSEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(Class6EVSEngine.validateLevel(level))
    }

    @Test
    fun nextStoryLine_advancesThroughStory() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class6EVSEngine.createInitialGame(level)
        assertEquals(0, game.currentStoryLineIndex)
        game = Class6EVSEngine.nextStoryLine(game)
        assertEquals(1, game.currentStoryLineIndex)
    }

    @Test
    fun nextStep_advancesFromStoryToQuiz() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class6EVSEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) {
            game = Class6EVSEngine.nextStoryLine(game)
        }
        game = Class6EVSEngine.nextStep(game)
        assertEquals(EvsStepMode.QUIZ, game.currentStep)
    }

    @Test
    fun selectQuizAnswer_correctAdvancesToSticker() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class6EVSEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = Class6EVSEngine.nextStoryLine(game) }
        game = Class6EVSEngine.nextStep(game)
        game = Class6EVSEngine.selectQuizAnswer(game, level.lesson.quizCorrectIndex)
        assertTrue(game.lastAnswerCorrect == true)
        game = Class6EVSEngine.nextStep(game)
        assertEquals(EvsStepMode.STICKER, game.currentStep)
    }

    @Test
    fun collectSticker_completesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class6EVSEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = Class6EVSEngine.nextStoryLine(game) }
        game = Class6EVSEngine.nextStep(game)
        game = Class6EVSEngine.selectQuizAnswer(game, level.lesson.quizCorrectIndex)
        game = Class6EVSEngine.nextStep(game)
        game = Class6EVSEngine.collectSticker(game)
        assertTrue(game.isCompleted)
        assertTrue(game.stickersEarned.contains(level.lesson.stickerReward))
    }

    @Test
    fun evsLessonBank_hasAtLeast15Lessons() {
        assertTrue(EvsLessonBank.all.size >= 15)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = Class6EVSGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(Class6EVSEngine.validateLevel(level))
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class6EVSEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = Class6EVSEngine.nextStoryLine(game) }
        game = Class6EVSEngine.nextStep(game)
        assertTrue(Class6EVSEngine.canApplyHint(game))
        val hinted = Class6EVSEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.lesson.quizCorrectIndex))
    }
}
