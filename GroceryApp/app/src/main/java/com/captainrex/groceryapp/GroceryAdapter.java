package com.captainrex.groceryapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class GroceryAdapter extends BaseAdapter {
    private Context context;
    private List<GroceryItem> groceryList;

    public GroceryAdapter(Context context, List<GroceryItem> groceryList) {
        this.context = context;
        this.groceryList = groceryList;
    }

    @Override
    public int getCount() {
        return groceryList.size();
    }

    @Override
    public Object getItem(int position) {
        return groceryList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("SetTextI18n")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_view, parent, false);
            holder = new ViewHolder();
            holder.itemText = convertView.findViewById(R.id.itemText);
            holder.itemPrice = convertView.findViewById(R.id.itemPrice);
            holder.quantity = convertView.findViewById(R.id.quantity);
            holder.itemImage = convertView.findViewById(R.id.itemImage);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        GroceryItem item = groceryList.get(position);
        holder.itemText.setText(item.getName());
        holder.itemPrice.setText("₹" + item.getPricePerKg() + "/kg");
        holder.itemImage.setImageResource(item.getImageResId());

        // Remove previous TextWatcher to avoid issues when recycling views
        if (holder.textWatcher != null) {
            holder.quantity.removeTextChangedListener(holder.textWatcher);
        }

        holder.quantity.setText(item.getQuantity() > 0 ? String.valueOf(item.getQuantity()) : "");

        holder.textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    double quantity = Double.parseDouble(s.toString());
                    item.setQuantity(quantity);
                } catch (NumberFormatException e) {
                    item.setQuantity(0);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        holder.quantity.addTextChangedListener(holder.textWatcher);

        return convertView;
    }

    private static class ViewHolder {
        TextView itemText;
        TextView itemPrice;
        EditText quantity;
        ImageView itemImage;
        TextWatcher textWatcher;
    }
}