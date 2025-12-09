package com.example.pc_manage;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.Spinner;
import android.widget.Toast;
import com.google.android.material.textfield.
TextInputEditText;
import java.util.Calendar;
import  com.example.pc_manage.R;

public class AddEditComputerActivity extends AppCompatActivity {

    private TextInputEditText computerName, computerVga;
    private Spinner ramSpinner, ssdSpinner;
    private Button saveButton;

    private String mode = "ADD";
    private long computerIdToEdit = -1;
    private DatabaseHelper dbHelper;
    private Computer computerToEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_computer);

        dbHelper = new DatabaseHelper(this);

        computerName = findViewById(R.id.computer_name);
        computerVga = findViewById(R.id.computer_vga);
        ramSpinner = findViewById(R.id.computer_ram_spinner);
        ssdSpinner = findViewById(R.id.computer_ssd_spinner);
        saveButton = findViewById(R.id.save_button);

        setupRamSpinner();
        setupSsdSpinner();

        Intent intent = getIntent();
        if (intent != null && intent.getStringExtra("MODE") != null && intent.getStringExtra("MODE").equals("EDIT")) {
            mode = "EDIT";
            computerIdToEdit = intent.getLongExtra("COMPUTER_ID", -1);

            if (computerIdToEdit != -1) {
                computerToEdit = dbHelper.getComputerById(computerIdToEdit);
                if (computerToEdit != null) {
                    populateForm(computerToEdit);
                }
            }
        }

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateAndProceed();
            }
        });
    }

    private void setupRamSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.ram_levels, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ramSpinner.setAdapter(adapter);
    }

    private void setupSsdSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.ssd_levels, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ssdSpinner.setAdapter(adapter);
    }

    private void validateAndProceed() {
        String name = computerName.getText().toString().trim();
        String vga = computerVga.getText().toString().trim();
        boolean isValid = true;

        if (TextUtils.isEmpty(name)) {
            computerName.setError("Name is required");
            isValid = false;
        }

        if (TextUtils.isEmpty(vga)) {
            computerVga.setError("Vga is required");
            isValid = false;
        }
        if (isValid) {
            int ram = Integer.parseInt(ramSpinner.getSelectedItem().toString());
            int ssd = Integer.parseInt(ssdSpinner.getSelectedItem().toString());

            if (mode.equals("ADD")) {
                Computer newComputer = new Computer(name, vga, ram, ssd);
                boolean isInserted = dbHelper.addComputer(newComputer);
                if (isInserted) {
                    Toast.makeText(this, "Computer saved!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Error saving computer.", Toast.LENGTH_SHORT).show();
                }

            } else {
                Computer updatedComputer = new Computer(
                        computerIdToEdit,
                        name, vga, ram, ssd
                );
                boolean isUpdated = dbHelper.updateComputer(updatedComputer);
                if (isUpdated) {
                    Toast.makeText(this, "Computer updated!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Error updating Computer.", Toast.LENGTH_SHORT).show();
                }
            }

            Intent mainIntent = new Intent(AddEditComputerActivity.this, MainActivity.class);
            mainIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(mainIntent);
            finish();
        }
    }
    private void populateForm(Computer computer) {
        computerName.setText(computer.getName());
        computerVga.setText(computer.getVga());

        ArrayAdapter<CharSequence> ramAdapter = (ArrayAdapter<CharSequence>) ramSpinner.getAdapter();
        int spinnerRamPosition = ramAdapter.getPosition(String.valueOf(computer.getRam()));
        ramSpinner.setSelection(spinnerRamPosition);

        ArrayAdapter<CharSequence> ssdAdapter = (ArrayAdapter<CharSequence>) ssdSpinner.getAdapter();
        int spinnerSsdPosition = ssdAdapter.getPosition(String.valueOf(computer.getSsd()));
        ssdSpinner.setSelection(spinnerSsdPosition);

        saveButton.setText("Update");
    }
}