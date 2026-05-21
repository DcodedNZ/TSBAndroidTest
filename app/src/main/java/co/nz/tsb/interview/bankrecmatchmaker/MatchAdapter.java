package co.nz.tsb.interview.bankrecmatchmaker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.ViewHolder> {

    public static class ViewHolder extends RecyclerView.ViewHolder {

        private TextView mainText;
        private TextView total;
        private TextView subtextLeft;
        private TextView subtextRight;

        public ViewHolder(View itemView) {
            super(itemView);
            mainText = itemView.findViewById(R.id.text_main);
            total = itemView.findViewById(R.id.text_total);
            subtextLeft = itemView.findViewById(R.id.text_sub_left);
            subtextRight = itemView.findViewById(R.id.text_sub_right);
        }

        public void bind(MatchItem matchItem) {
            mainText.setText(matchItem.getPaidTo());
            total.setText(AmountUtils.formatAmount(matchItem.getTotal()));
            subtextLeft.setText(matchItem.getTransactionDate());
            subtextRight.setText(matchItem.getDocType());
        }

    }

    private final List<MatchItem> matchItems;
    private final MatchSelectionTracker selectionTracker = new MatchSelectionTracker();
    private OnMatchSelectionChangedListener selectionChangedListener;

    public MatchAdapter(List<MatchItem> matchItems) {
        this.matchItems = matchItems;
    }

    public void setOnMatchSelectionChangedListener(OnMatchSelectionChangedListener listener) {
        this.selectionChangedListener = listener;
    }

    public void setSelected(MatchItem item, boolean selected) {
        selectionTracker.setSelected(item, selected);

        int position = matchItems.indexOf(item);
        if (position >= 0) {
            notifyItemChanged(position);
        }
        notifySelectionChanged();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        CheckedListItem listItem = (CheckedListItem) layoutInflater.inflate(R.layout.list_item_match, parent, false);
        return new ViewHolder(listItem);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        MatchItem matchItem = matchItems.get(position);
        holder.bind(matchItem);

        CheckedListItem listItem = (CheckedListItem) holder.itemView;
        listItem.setChecked(selectionTracker.isSelected(matchItem));
        holder.itemView.setOnClickListener(v -> {
            boolean currentlySelected = selectionTracker.isSelected(matchItem);
            setSelected(matchItem, !currentlySelected);
        });
    }

    @Override
    public int getItemCount() {
        return matchItems.size();
    }

    private void notifySelectionChanged() {
        if (selectionChangedListener != null) {
            selectionChangedListener.onSelectionChanged(selectionTracker.getSelectedTotal());
        }
    }

}
