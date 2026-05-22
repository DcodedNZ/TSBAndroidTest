package co.nz.tsb.interview.bankrecmatchmaker;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import co.nz.tsb.interview.bankrecmatchmaker.databinding.ListItemMatchBinding;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.ViewHolder> {

    public static class ViewHolder extends RecyclerView.ViewHolder {

        private final ListItemMatchBinding binding;

        ViewHolder(@NonNull ListItemMatchBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(MatchItem matchItem, boolean selected) {
            binding.setMatchItem(matchItem);
            binding.setSelected(selected);
            binding.executePendingBindings();
        }

    }

    private final List<MatchItem> matchItems;
    // Selection state is managed in-memory within the adapter for simplicity.
    private final MatchSelectionTracker selectionTracker = new MatchSelectionTracker();
    private OnMatchSelectionChangedListener selectionChangedListener;

    public MatchAdapter(List<MatchItem> matchItems) {
        this.matchItems = matchItems;
    }

    public void setOnMatchSelectionChangedListener(OnMatchSelectionChangedListener listener) {
        this.selectionChangedListener = listener;
    }

    // Set the selected state for the item 
    public void setSelected(MatchItem item, boolean selected) {
        selectionTracker.setSelected(item, selected);

        int position = matchItems.indexOf(item);
        if (position >= 0) {
            notifyItemChanged(position);
        }
        notifySelectionChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ListItemMatchBinding binding = DataBindingUtil.inflate(
                inflater, R.layout.list_item_match, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MatchItem matchItem = matchItems.get(position);
        boolean isSelected = selectionTracker.isSelected(matchItem);
        holder.bind(matchItem, isSelected);

        holder.itemView.setOnClickListener(v -> {
            boolean currentlySelected = selectionTracker.isSelected(matchItem);
            setSelected(matchItem, !currentlySelected);
        });
    }

    @Override
    public int getItemCount() {
        return matchItems.size();
    }

    // Notify the selected change listner
    private void notifySelectionChanged() {
        if (selectionChangedListener != null) {
            selectionChangedListener.onSelectionChanged(selectionTracker.getSelectedTotal());
        }
    }

}
