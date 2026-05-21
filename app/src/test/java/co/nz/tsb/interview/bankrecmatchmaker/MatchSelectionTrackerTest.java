package co.nz.tsb.interview.bankrecmatchmaker;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MatchSelectionTrackerTest {

    private MatchSelectionTracker tracker;
    private MatchItem itemA;
    private MatchItem itemB;

    @Before
    public void setUp() {
        tracker = new MatchSelectionTracker();
        itemA = new MatchItem("Cube Land", "22 Sep", 495.00f, "Sales Invoice");
        itemB = new MatchItem("Bayside Club", "23 Sep", 234.00f, "Sales Invoice");
    }

    @Test
    public void getSelectedTotal_noSelection_returnsZero() {
        assertEquals(0f, tracker.getSelectedTotal(), 0.001f);
    }

    @Test
    public void setSelected_selectItem_updatesSelectedTotal() {
        tracker.setSelected(itemA, true);

        assertEquals(495f, tracker.getSelectedTotal(), 0.001f);
        assertTrue(tracker.isSelected(itemA));
    }

    @Test
    public void setSelected_deselectItem_updatesSelectedTotal() {
        tracker.setSelected(itemA, true);
        tracker.setSelected(itemA, false);

        assertEquals(0f, tracker.getSelectedTotal(), 0.001f);
        assertFalse(tracker.isSelected(itemA));
    }

    @Test
    public void setSelected_multipleItems_sumsTotals() {
        tracker.setSelected(itemA, true);
        tracker.setSelected(itemB, true);

        assertEquals(729f, tracker.getSelectedTotal(), 0.001f);
    }

    @Test
    public void setSelected_preventsDoubleCounting() {
        tracker.setSelected(itemA, true);
        tracker.setSelected(itemA, true);

        assertEquals(495f, tracker.getSelectedTotal(), 0.001f);
        assertTrue(tracker.isSelected(itemA));
    }

    @Test
    public void setSelected_repeatedDeselect_doesNotGoNegative() {
        tracker.setSelected(itemA, true);
        tracker.setSelected(itemA, false);
        tracker.setSelected(itemA, false);

        assertEquals(0f, tracker.getSelectedTotal(), 0.001f);
        assertFalse(tracker.isSelected(itemA));
    }

    @Test
    public void getRemainingTotal_subtractsSelectedFromTarget() {
        tracker.setSelected(itemA, true);

        assertEquals(0f, tracker.getRemainingTotal(495f), 0.001f);
    }

    @Test
    public void getRemainingTotal_partialSelection_returnsDifference() {
        tracker.setSelected(itemB, true);

        assertEquals(261f, tracker.getRemainingTotal(495f), 0.001f);
    }

}
