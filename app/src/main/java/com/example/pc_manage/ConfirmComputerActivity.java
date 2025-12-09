package com.example.pc_manage;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class ConfirmComputerActivity extends AppCompatActivity {

    private String name, vga;
    private int ram, ssd;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm_copmuter);

        dbHelper = new DatabaseHelper(this);

        TextView nameTv = findViewById(R.id.confirm_name);
        TextView vgaTv = findViewById(R.id.confirm_vga);
        TextView ramTv = findViewById(R.id.confirm_ram);
        TextView ssdTv = findViewById(R.id.confirm_ssd);


        Button editButton = findViewById(R.id.edit_button);
        Button confirmButton = findViewById(R.id.confirm_button);

        Intent intent = getIntent();

        name = intent.getStringExtra("COMPUTER_NAME");
        vga = intent.getStringExtra("COMPUTER_VGA");
        ram = intent.getIntExtra("COMPUTER_RAM", 0);
        ssd = intent.getIntExtra("COMPUTER_SSD", 0);

        nameTv.setText("Name: " + name);
        vgaTv.setText("vag: " + vga);
        ramTv.setText("ram: " + ram);
        ssdTv.setText("ssd: " + ssd);

        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Computer newComputer = new Computer(name, vga, ram, ssd);

                boolean isInserted = dbHelper.addComputer(newComputer);

                if (isInserted) {
                    Toast.makeText(ConfirmComputerActivity.this, "Hike saved successfully!", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(ConfirmComputerActivity.this, "Error! Unable to save hike.", Toast.LENGTH_LONG).show();
                }

                Intent mainActivityIntent = new Intent(ConfirmComputerActivity.this, MainActivity.class);
                mainActivityIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(mainActivityIntent);
                finish();
            }
        });
    }
}