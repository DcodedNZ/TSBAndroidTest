package co.nz.tsb.interview.bankrecmatchmaker;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class MatchFinderTest {

    @Test
    public void findUniqueExactMatch_singleMatch_returnsMatchingItem() {
        MatchItem cubeLand = new MatchItem("Cube Land", "22 Sep", 495.00f, "Sales Invoice");
        MatchItem other = new MatchItem("Bayside Club", "23 Sep", 234.00f, "Sales Invoice");
        List<MatchItem> items = Arrays.asList(cubeLand, other);

        MatchItem result = MatchFinder.findUniqueExactMatch(items, 495f);

        assertNotNull(result);
        assertEquals(495f, result.getTotal(), 0.001f);
        assertEquals(cubeLand.getId(), result.getId());
    }

    @Test
    public void findUniqueExactMatch_noMatch_returnsNull() {
        List<MatchItem> items = Collections.singletonList(
                new MatchItem("Bayside Club", "23 Sep", 234.00f, "Sales Invoice"));

        assertNull(MatchFinder.findUniqueExactMatch(items, 495f));
    }

    @Test
    public void findUniqueExactMatch_multipleMatches_returnsNull() {
        MatchItem first = new MatchItem("SMART Agency", "12 Sep", 250f, "Sales Invoice");
        MatchItem second = new MatchItem("Other", "12 Sep", 250f, "Sales Invoice");
        List<MatchItem> items = Arrays.asList(first, second);

        assertNull(MatchFinder.findUniqueExactMatch(items, 250f));
    }

    @Test
    public void findUniqueExactMatch_emptyList_returnsNull() {
        assertNull(MatchFinder.findUniqueExactMatch(Collections.emptyList(), 100f));
    }

    @Test
    public void findUniqueExactMatch_centPrecisionMatch_returnsItemWithMatchingTotal() {
        MatchItem item = new MatchItem("Ridgeway University", "12 Sep", 618.50f, "Sales Invoice");

        MatchItem result = MatchFinder.findUniqueExactMatch(Collections.singletonList(item), 618.5f);

        assertNotNull(result);
        assertEquals(618.50f, result.getTotal(), 0.001f);
        assertEquals(item.getId(), result.getId());
    }

}
