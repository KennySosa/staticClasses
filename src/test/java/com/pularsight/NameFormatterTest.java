package com.pularsight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

//yippie
class NameFormatterTest {

    // format(String firstName, String lastName)
    @Test
    void testFormat_firstAndLastOnly() {

        assertEquals("Johnson, Mel", NameFormatter.format("Mel", "Johnson"));
    }

    @Test
    void testFormat_firstAndLast_extraWhitespace() {

        assertEquals("Smith, John", NameFormatter.format("  John  ", "  Smith  "));
    }

    @Test
    void testFormat_firstAndLast_nullFirstName_throwsException() {

        assertThrows(IllegalArgumentException.class,
                () -> NameFormatter.format(null, "Johnson"));
    }

    @Test
    void testFormat_firstAndLast_blankLastName_throwsException() {

        assertThrows(IllegalArgumentException.class,
                () -> NameFormatter.format("Mel", "   "));
    }

    // format(String prefix, String firstName, String middleName,
    //        String lastName, String suffix)
    @Test
    void testFormat_allComponents() {

        assertEquals("Johnson, Dr. Mel B, PhD",
                NameFormatter.format("Dr.", "Mel", "B", "Johnson", "PhD"));
    }

    @Test
    void testFormat_noPrefix_withSuffix() {

        assertEquals("Johnson, Mel B, PhD",
                NameFormatter.format(null, "Mel", "B", "Johnson", "PhD"));
    }

    @Test
    void testFormat_withPrefix_noMiddle_noSuffix() {

        assertEquals("Johnson, Dr. Mel",
                NameFormatter.format("Dr.", "Mel", null, "Johnson", null));
    }

    @Test
    void testFormat_noOptionalParts() {

        assertEquals("Johnson, Mel",
                NameFormatter.format(null, "Mel", null, "Johnson", null));
    }

    @Test
    void testFormat_withSuffix_noMiddle() {

        assertEquals("Brown, Mrs. Sarah, Jr.",
                NameFormatter.format("Mrs.", "Sarah", null, "Brown", "Jr."));
    }

    @Test
    void testFormat_allComponents_withRomanNumeral() {

        assertEquals("King, Mr. Martin Luther, III",
                NameFormatter.format("Mr.", "Martin", "Luther", "King", "III"));
    }

    @Test
    void testFormat_allComponents_blankPrefix_treatedAsAbsent() {

        assertEquals("Johnson, Mel B, PhD",
                NameFormatter.format("  ", "Mel", "B", "Johnson", "PhD"));
    }

    @Test
    void testFormat_allComponents_nullFirstName_throwsException() {

        assertThrows(IllegalArgumentException.class,
                () -> NameFormatter.format("Dr.", null, "B", "Johnson", "PhD"));
    }

    @Test
    void testFormat_allComponents_nullLastName_throwsException() {

        assertThrows(IllegalArgumentException.class,
                () -> NameFormatter.format("Dr.", "Mel", "B", null, "PhD"));
    }

    // format(String fullName)
    @Test
    void testFormat_fullName_allParts() {

        // "Dr. Mel B Johnson, PhD"  →  "Johnson, Dr. Mel B, PhD"
        assertEquals("Johnson, Dr. Mel B, PhD",
                NameFormatter.format("Dr. Mel B Johnson, PhD"));
    }

    @Test
    void testFormat_fullName_noPrefix() {

        // "Mel B Johnson, PhD"  →  "Johnson, Mel B, PhD"
        assertEquals("Johnson, Mel B, PhD",
                NameFormatter.format("Mel B Johnson, PhD"));
    }

    @Test
    void testFormat_fullName_firstAndLastOnly() {

        // "Mel Johnson"  →  "Johnson, Mel"
        assertEquals("Johnson, Mel",
                NameFormatter.format("Mel Johnson"));
    }

    @Test
    void testFormat_fullName_prefixAndNamesNoSuffix() {

        // "Dr. Mel Johnson"  →  "Johnson, Dr. Mel"
        assertEquals("Johnson, Dr. Mel",
                NameFormatter.format("Dr. Mel Johnson"));
    }

    @Test
    void testFormat_fullName_mrPrefix_withSuffix() {

        // "Mr. Martin Luther King, III"  →  "King, Mr. Martin Luther, III"
        assertEquals("King, Mr. Martin Luther, III",
                NameFormatter.format("Mr. Martin Luther King, III"));
    }

    @Test
    void testFormat_fullName_missPrefix() {

        // "Miss. Jane Doe"  →  "Doe, Miss. Jane"
        assertEquals("Doe, Miss. Jane",
                NameFormatter.format("Miss. Jane Doe"));
    }

    @Test
    void testFormat_fullName_nullInput_throwsException() {

        assertThrows(IllegalArgumentException.class,
                () -> NameFormatter.format((String) null));
    }

    @Test
    void testFormat_fullName_blankInput_throwsException() {

        assertThrows(IllegalArgumentException.class,
                () -> NameFormatter.format("   "));
    }

    @Test
    void testFormat_fullName_singleToken_throwsException() {

        // Can't determine first + last from just one word
        assertThrows(IllegalArgumentException.class,
                () -> NameFormatter.format("Johnson"));
    }


    // Verify that nameformatter cant be instantiated
    @Test
    void testCannotInstantiate() {
        // Reflection attempt should reveal private constructor
        try {
            var constructor = NameFormatter.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            assertThrows(Exception.class, constructor::newInstance);
        } catch (NoSuchMethodException e) {
            fail("Expected a private no-arg constructor in NameFormatter.");
        }
    }
}