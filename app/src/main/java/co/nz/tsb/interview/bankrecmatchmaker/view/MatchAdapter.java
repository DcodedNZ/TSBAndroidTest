package co.nz.tsb.interview.bankrecmatchmaker.view;

import java.util.Locale;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import co.nz.tsb.interview.bankrecmatchmaker.model.MatchItem;
import co.nz.tsb.interview.bankrecmatchmaker.R;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.ViewHolder> {

    public interface OnMatchItemSelectedListener {
        void onItemSelected(double amount, boolean isSelected);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        private final TextView mainText;
        private final TextView total;
        private final TextView subtextLeft;
        private final TextView subtextRight;
        private final CheckBox checkBox;

        public ViewHolder(View itemView) {
            super(itemView);
            mainText = itemView.findViewById(R.id.text_main);
            total = itemView.findViewById(R.id.text_total);
            subtextLeft = itemView.findViewById(R.id.text_sub_left);
            subtextRight = itemView.findViewById(R.id.text_sub_right);
            checkBox = itemView.findViewById(R.id.checkbox);
        }

        public void bind(MatchItem matchItem) {
            mainText.setText(matchItem.getPaidTo());
            total.setText(String.format(Locale.getDefault(), "%.2f", matchItem.getTotal()));
            subtextLeft.setText(matchItem.getTransactionDate());
            subtextRight.setText(matchItem.getDocType());
            checkBox.setChecked(matchItem.isSelected());
        }

    }

    private final List<MatchItem> matchItems;
    private final OnMatchItemSelectedListener listener;

    public MatchAdapter(List<MatchItem> matchItems, OnMatchItemSelectedListener listener) {
        this.matchItems = matchItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View listItem = layoutInflater.inflate(R.layout.list_item_match, parent, false);
        return new ViewHolder(listItem);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MatchItem matchItem = matchItems.get(position);
        holder.bind(matchItem);
        holder.itemView.setOnClickListener(v -> {
            boolean newState = !matchItem.isSelected();
            matchItem.setSelected(newState);
            holder.checkBox.setChecked(newState);
            if (listener != null) {
                listener.onItemSelected(matchItem.getTotal(), newState);
            }
        });
    }

    @Override
    public int getItemCount() {
        return matchItems.size();
    }

}
