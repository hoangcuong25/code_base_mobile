package com.example.pc_manage;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;

public class ComputerAdapter extends RecyclerView.Adapter<ComputerAdapter.ComputerViewHolder> {

    private Context context;
    private Cursor cursor;

    public ComputerAdapter(Context context, Cursor cursor) {
        this.context = context;
        this.cursor = cursor;
    }

    public static class ComputerViewHolder extends RecyclerView.ViewHolder {
        public TextView nameText;
        public TextView vgaText;
        public TextView ramText;
        public TextView ssdText;

        public ComputerViewHolder(@NonNull View itemView) {
            super(itemView);
            nameText = itemView.findViewById(R.id.item_computer_name);
            vgaText = itemView.findViewById(R.id.item_computer_vga);
            ramText = itemView.findViewById(R.id.item_computer_ram);
            ssdText = itemView.findViewById(R.id.item_computer_ssd);
        }
    }

    @NonNull
    @Override
    public ComputerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.computer_list_item, parent, false);
        return new ComputerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ComputerViewHolder holder, int position) {
        if (!cursor.moveToPosition(position)) {
            return;
        }

        String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NAME));
        String vga = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_VGA));
        int ram = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_RAM));
        int ssd = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_SSD));
        long id = cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID));

        holder.nameText.setText(name);
        holder.vgaText.setText(vga);
        holder.ramText.setText(String.valueOf(ram));
        holder.ssdText.setText(String.valueOf(ssd));

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ComputerDetailActivity.class);
                intent.putExtra("COMPUTER_ID", id);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cursor.getCount();
    }

    public void swapCursor(Cursor newCursor) {
        if (cursor != null) {
            cursor.close();
        }
        cursor = newCursor;

        if (newCursor != null) {
            notifyDataSetChanged();
        }
    }
}
