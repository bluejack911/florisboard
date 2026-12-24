/*
 * Copyright (C) 2026 FlorisBoard contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package dev.patrickgold.florisboard.ime.nlp.han

import dev.patrickgold.florisboard.ime.core.Subtype
import dev.patrickgold.florisboard.ime.nlp.SpellingResult
import dev.patrickgold.florisboard.ime.nlp.SuggestionCandidate
import dev.patrickgold.florisboard.ime.nlp.SuggestionProvider
import dev.patrickgold.florisboard.ime.nlp.WordSuggestionCandidate
import org.k3lp.runtime.K3Content

/**
 * Dictionary-light Xiaohe (Flypy) provider.
 *
 * It intentionally uses a small, bundled codebook instead of claiming to be a
 * full Chinese language model. Input codes are standard two-key Flypy syllables.
 */
class FlypyLanguageProvider : SuggestionProvider {
    override val providerId = "org.florisboard.nlp.providers.han.flypy"

    override val forcesSuggestionOn: Boolean
        get() = true

    override suspend fun create() = Unit
    override suspend fun preload(subtype: Subtype) = Unit
    override suspend fun destroy() = Unit

    override suspend fun suggest(
        subtype: Subtype,
        content: K3Content,
        maxCandidateCount: Int,
        allowPossiblyOffensive: Boolean,
        isPrivateSession: Boolean,
    ): List<SuggestionCandidate> {
        val code = content.composingText.toString().lowercase()
        if (code.isEmpty() || code.any { it !in 'a'..'z' }) return emptyList()
        return FlypyCodebook.lookup(code)
            .take(maxCandidateCount.coerceAtLeast(0))
            .mapIndexed { index, word ->
                WordSuggestionCandidate(
                    text = word,
                    secondaryText = code,
                    confidence = 1.0 - index * 0.01,
                    isEligibleForAutoCommit = false,
                    isEligibleForUserRemoval = false,
                    sourceProvider = this,
                )
            }
    }

    override suspend fun notifySuggestionAccepted(subtype: Subtype, candidate: SuggestionCandidate) = Unit
    override suspend fun notifySuggestionReverted(subtype: Subtype, candidate: SuggestionCandidate) = Unit
    override suspend fun removeSuggestion(subtype: Subtype, candidate: SuggestionCandidate) = false
    override suspend fun getListOfWords(subtype: Subtype) = emptyList<String>()
    override suspend fun getFrequencyForWord(subtype: Subtype, word: String) = 0.0

    override suspend fun spell(
        subtype: Subtype,
        word: String,
        precedingWords: List<String>,
        followingWords: List<String>,
        maxSuggestionCount: Int,
        allowPossiblyOffensive: Boolean,
        isPrivateSession: Boolean,
    ): SpellingResult = SpellingResult.unspecified()
}
