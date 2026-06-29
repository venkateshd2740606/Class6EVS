package com.class6evs.multiplayer

import com.class6evs.domain.model.Class6EVSGame
import com.class6evs.domain.model.Difficulty
import com.class6evs.domain.model.EvsStepMode
import com.class6evs.domain.model.MultiplayerMode
import com.class6evs.domain.model.MultiplayerSession
import com.class6evs.engine.Class6EVSEngine
import com.class6evs.engine.Class6EVSGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: Class6EVSGame? = null
    private var botGame: Class6EVSGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = Class6EVSGenerator.generate(seed, 1, difficulty)
        val game = Class6EVSEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): Class6EVSGame? = playerGame

    fun applyPlayerAction(game: Class6EVSGame, action: (Class6EVSGame) -> Class6EVSGame): Class6EVSGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): Class6EVSGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            EvsStepMode.STORY -> {
                if (Class6EVSEngine.canNextStoryLine(game)) {
                    Class6EVSEngine.nextStoryLine(game)
                } else {
                    Class6EVSEngine.nextStep(game)
                }
            }
            EvsStepMode.QUIZ -> {
                val answer = Class6EVSEngine.botQuizAnswer(game) ?: return game
                val answered = Class6EVSEngine.selectQuizAnswer(game, answer)
                if (answered.lastAnswerCorrect == true) Class6EVSEngine.nextStep(answered) else answered
            }
            EvsStepMode.STICKER -> Class6EVSEngine.collectSticker(game)
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = Class6EVSGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = Class6EVSEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
