package co.nz.tsb.interview.bankrecmatchmaker

import androidx.databinding.BindingAdapter

@BindingAdapter("checked")
fun setChecked(view: CheckedListItem, checked: Boolean) {
    view.isChecked = checked
}
