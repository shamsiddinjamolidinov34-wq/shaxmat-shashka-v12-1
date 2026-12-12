package uz.shaxmat.accessible

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool

/**
 * Low-latency SoundPool player backed by WAV assets in res/raw/
 * - wood_move.wav / wood_capture.wav / timer_tick.wav / pieces_pour.wav
 * - zeitnot_5..1.wav: 5, 4, 3, 2, 1 daqiqa qolgandagi setnot musiqalari
 * - timeout_music.wav: Vaqt tugagandagi musiqa
 * - voice_shoh.wav / voice_lakirovka.wav / voice_mot.wav / voice_pat.wav
 */
object SoundEffects {
    private var pool: SoundPool? = null
    private var idMove = 0
    private var idCapture = 0
    private var idTick = 0
    private var idPour = 0
    private var idZeitnot5 = 0
    private var idZeitnot4 = 0
    private var idZeitnot3 = 0
    private var idZeitnot2 = 0
    private var idZeitnot1 = 0
    private var idTimeout = 0
    private var idShoh = 0
    private var idLakirovka = 0
    private var idMot = 0
    private var idPat = 0
    private val loadedIds = mutableSetOf<Int>()

    fun init(context: Context) {
        if (pool != null) return
        val attrs = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        val sp = SoundPool.Builder()
            .setMaxStreams(6)
            .setAudioAttributes(attrs)
            .build()

        sp.setOnLoadCompleteListener { _, sampleId, status ->
            if (status == 0) loadedIds.add(sampleId)
        }

        idMove = sp.load(context, R.raw.wood_move, 1)
        idCapture = sp.load(context, R.raw.wood_capture, 1)
        idTick = sp.load(context, R.raw.timer_tick, 1)
        idPour = sp.load(context, R.raw.pieces_pour, 1)
        idZeitnot5 = sp.load(context, R.raw.zeitnot_5, 1)
        idZeitnot4 = sp.load(context, R.raw.zeitnot_4, 1)
        idZeitnot3 = sp.load(context, R.raw.zeitnot_3, 1)
        idZeitnot2 = sp.load(context, R.raw.zeitnot_2, 1)
        idZeitnot1 = sp.load(context, R.raw.zeitnot_1, 1)
        idTimeout = sp.load(context, R.raw.timeout_music, 1)
        idShoh = sp.load(context, R.raw.voice_shoh, 1)
        idLakirovka = sp.load(context, R.raw.voice_lakirovka, 1)
        idMot = sp.load(context, R.raw.voice_mot, 1)
        idPat = sp.load(context, R.raw.voice_pat, 1)
        pool = sp
    }

    fun playWoodMove() {
        if (loadedIds.contains(idMove)) pool?.play(idMove, 0.95f, 0.95f, 1, 0, 1.0f)
    }

    fun playWoodCapture() {
        if (loadedIds.contains(idCapture)) pool?.play(idCapture, 0.95f, 0.95f, 1, 0, 1.0f)
    }

    fun playClockTick() {
        if (loadedIds.contains(idTick)) pool?.play(idTick, 0.15f, 0.15f, 1, 0, 1.0f)
    }

    fun playPiecesPour() {
        if (loadedIds.contains(idPour)) pool?.play(idPour, 0.85f, 0.85f, 1, 0, 1.0f)
    }

    fun playZeitnot(minutesLeft: Int) {
        val id = when (minutesLeft) {
            5 -> idZeitnot5
            4 -> idZeitnot4
            3 -> idZeitnot3
            2 -> idZeitnot2
            1 -> idZeitnot1
            else -> 0
        }
        if (id != 0 && loadedIds.contains(id)) {
            pool?.play(id, 0.90f, 0.90f, 2, 0, 1.0f)
        }
    }

    fun playTimeout() {
        if (loadedIds.contains(idTimeout)) pool?.play(idTimeout, 0.95f, 0.95f, 2, 0, 1.0f)
    }

    fun playShoh() {
        if (loadedIds.contains(idShoh)) pool?.play(idShoh, 1.0f, 1.0f, 3, 0, 1.0f)
    }

    fun playLakirovka() {
        if (loadedIds.contains(idLakirovka)) pool?.play(idLakirovka, 1.0f, 1.0f, 3, 0, 1.0f)
    }

    fun playMot() {
        if (loadedIds.contains(idMot)) pool?.play(idMot, 1.0f, 1.0f, 3, 0, 1.0f)
    }

    fun playPat() {
        if (loadedIds.contains(idPat)) pool?.play(idPat, 1.0f, 1.0f, 3, 0, 1.0f)
    }

    fun release() {
        pool?.release()
        pool = null
        loadedIds.clear()
    }
}
