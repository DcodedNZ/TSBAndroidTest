package co.nz.tsb.interview.bankrecmatchmaker.model;

public class MatchItem {

    private final String paidTo;
    private final String transactionDate;
    private final double total;
    private final String docType;
    private boolean isSelected;


    public MatchItem(String paidTo, String transactionDate, double total, String docType) {
        this.paidTo = paidTo;
        this.transactionDate = transactionDate;
        this.total = total;
        this.docType = docType;
        this.isSelected = false;
    }

    public String getPaidTo() {
        return paidTo;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public double getTotal() {
        return total;
    }

    public String getDocType() {
        return docType;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
