package dev.patrickgold.florisboard.ime.nlp

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class FlypyCodebookTest {
    @Test
    fun commonSingleSyllablesResolveToChineseCharacters() {
        assertEquals("你", FlypyCodebook.lookup("ni").first())
        assertEquals("好", FlypyCodebook.lookup("hk").first())
        assertEquals("我", FlypyCodebook.lookup("wo").first())
    }

    @Test
    fun commonPhrasesResolveFromConcatenatedFlypyCodes() {
        assertEquals(listOf("你好"), FlypyCodebook.lookup("nihk"))
        assertEquals(listOf("中国"), FlypyCodebook.lookup("vsgo"))
        assertEquals(listOf("再见"), FlypyCodebook.lookup("zljm"))
    }

    @Test
    fun unknownCodesDoNotInventCandidates() {
        assertTrue(FlypyCodebook.lookup("zzzz").isEmpty())
    }
}
