package com.example.pc_manage;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;

public class ComputerDetailActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private long computerId;
    private Computer currentComputer;

    private TextView nameTv, vgaTv, ramTv, ssdTv;
    private Button deleteButton, editButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_computer_detail);

        dbHelper = new DatabaseHelper(this);

        Intent intent = getIntent();
        computerId = intent.getLongExtra("COMPUTER_ID", -1);
        if (computerId == -1) {
            Toast.makeText(this, "Error:  ID not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        nameTv = findViewById(R.id.detail_computer_name);
        vgaTv = findViewById(R.id.detail_computer_vga);
        ramTv = findViewById(R.id.detail_computer_ram);
        ssdTv = findViewById(R.id.detail_computer_ssd);
        deleteButton = findViewById(R.id.delete_computer_button);
        editButton = findViewById(R.id.edit_computer_button);

        loadComputerDetails();

        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ComputerDetailActivity.this, AddEditComputerActivity.class);
                intent.putExtra("MODE", "EDIT");
                intent.putExtra("COMPUTER_ID", computerId);
                startActivity(intent);
            }
        });

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDeleteConfirmationDialog();
            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadComputerDetails();
    }

    private void loadComputerDetails() {
        currentComputer = dbHelper.getComputerById(computerId);
        if (currentComputer == null) {
            Toast.makeText(this, "Error loading hike. It might have been deleted.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        nameTv.setText(currentComputer.getName());
        vgaTv.setText(currentComputer.getVga());
        ramTv.setText(String.valueOf(currentComputer.getRam()));
        ssdTv.setText(String.valueOf(currentComputer.getSsd()));
    }
    private void showDeleteConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirm Deletion");
        builder.setMessage("Are you sure you want to delete this ? This will also delete all its observations.");
        builder.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                boolean isDeleted = dbHelper.deleteComputer(computerId);
                if (isDeleted) {
                    Toast.makeText(ComputerDetailActivity.this, "Hike deleted.", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(ComputerDetailActivity.this, "Error deleting hike.", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.create().show();
    }
}