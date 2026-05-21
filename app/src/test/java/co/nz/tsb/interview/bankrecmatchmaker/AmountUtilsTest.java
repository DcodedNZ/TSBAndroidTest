package co.nz.tsb.interview.bankrecmatchmaker;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class AmountUtilsTest {

    @Test
    public void amountsMatch_sameValue_returnsTrue() {
        assertTrue(AmountUtils.amountsMatch(495.00f, 495f));
    }

    @Test
    public void amountsMatch_differentValues_returnsFalse() {
        assertFalse(AmountUtils.amountsMatch(495.00f, 250f));
    }

    @Test
    public void amountsMatch_normalizesIdenticalCents() {
        assertTrue(AmountUtils.amountsMatch(0.30f, 0.30f));
        assertTrue(AmountUtils.amountsMatch(10.10f, 10.10f));
    }

    @Test
    public void amountsMatch_differentCents_returnsFalse() {
        assertFalse(AmountUtils.amountsMatch(249.00f, 249.01f));
    }

    @Test
    public void formatAmount_formatsToTwoDecimalPlaces() {
        assertEquals("249.00", AmountUtils.formatAmount(249f));
    }

    @Test
    public void formatAmount_roundsCorrectly() {
        assertEquals("618.50", AmountUtils.formatAmount(618.5f));
    }

}
