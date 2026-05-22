package co.nz.tsb.interview.bankrecmatchmaker;

import java.util.Objects;

public class MatchItem {

    private static long nextId = 0;

    // Item identity is based on a stable ID to avoid issues with list position changes.
    private final long id;
    private final String paidTo;
    private final String transactionDate;
    // Float used for simplicity; compare/format via AmountUtils to mitigate precision issues.
    private final float total;
    private final String docType;

    public MatchItem(String paidTo, String transactionDate, float total, String docType) {
        this.id = nextId++;
        this.paidTo = paidTo;
        this.transactionDate = transactionDate;
        this.total = total;
        this.docType = docType;
    }

    public long getId() {
        return id;
    }

    public String getPaidTo() {
        return paidTo;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public float getTotal() {
        return total;
    }

    public String getDocType() {
        return docType;
    }

    /** Equality by stable id so selection survives list reorder/filter. */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MatchItem matchItem = (MatchItem) o;
        return id == matchItem.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
