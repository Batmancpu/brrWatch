package io.github.batmancpu.watchcompanion

import org.junit.Assert.*
import org.junit.Test

class PhoneSettingsSearchTest {
    private val item = PhoneSettingsEntry("device", "Watch settings", "Read only", "Device", "alarm display")
    private val entries = listOf(
        item,
        PhoneSettingsEntry("activity", "Activity goals and readings", "Phone-only goals and available watch readings", "Activity", "steps distance energy calories health rings daily summary"),
        PhoneSettingsEntry("appearance", "Appearance", "Light, dark, system and reduced motion", "Personalization", "theme glass color animation reset")
    )

    @Test fun emptyAndWhitespaceShowEntries() {
        assertTrue(item.matches(""))
        assertTrue(item.matches("   "))
    }

    @Test fun caseInsensitiveAndMultiWord() {
        assertTrue(item.matches("WATCH alarm"))
        assertTrue(item.matches("read  display"))
        assertFalse(item.matches("watch upload"))
    }

    @Test fun contextualSettingsCanBeFoundByGroupAndCapability() {
        assertTrue(entries[1].matches("activity goals"))
        assertTrue(entries[1].matches("daily summary"))
        assertTrue(entries[1].matches("phone-only readings"))
        assertTrue(entries[2].matches("personalization reset"))
        assertFalse(entries[1].matches("notification listener"))
    }
}
