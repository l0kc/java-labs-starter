package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IssueIdTest {
    IssueId uniID = new IssueId("PROJ", 42);
    @Test
    void idsWithSameFieldsAreEqualAndHaveSameHashCode() {
        IssueId first = new IssueId("PROJ", 42);
        IssueId second = new IssueId("PROJ", 42);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentProjectCodeMakesIdsDifferent() {
        assertNotEquals(new IssueId("OTHER", 42), uniID);
    }

    @Test
    void differentNumberMakesIdsDifferent() {
        assertNotEquals(new IssueId("PROJ", 43), uniID);
    }

    @Test
    void equalsReturnsFalseForNull() {
        assertNotEquals(null, uniID);
    }

    @Test
    void equalsReturnsFalseForObjectOfOtherType() {
        assertNotEquals(uniID, uniID.toString());
        assertNotEquals(uniID, uniID.getNumber());
    }

    @Test
    void equalsIsReflexiveSymmetricAndTransitive() {
        IssueId a = new IssueId("PROJ", 1);
        IssueId b = new IssueId("PROJ", 1);
        IssueId c = new IssueId("PROJ", 1);

        assertEquals(a, a); // a=a
        assertTrue(a.equals(b) && b.equals(a)); //a=b и b=a
        assertTrue(a.equals(b) && b.equals(c) && a.equals(c)); // a=b=c => a=c
    }

    @Test
    void hashCodeIsStableBetweenCalls() {
        assertEquals(uniID.hashCode(), uniID.hashCode());
    }

    @Test
    void invalidArgumentsAreRejected() {
        assertThrows(NullPointerException.class, () -> new IssueId(null, 1));
        assertThrows(IllegalArgumentException.class, () -> new IssueId(" ", 1));
        assertThrows(IllegalArgumentException.class, () -> new IssueId("PROJ", 0));
        assertThrows(IllegalArgumentException.class, () -> new IssueId("PROJ", -5));
    }

    @Test
    void toStringShowsCodeAndNumber() {
        assertEquals("PROJ:42",uniID.toString());
    }
}
