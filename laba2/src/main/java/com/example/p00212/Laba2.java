package com.example.p00212;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.p00212.domain.Student;
import com.example.p00212.domain.TargetStudent;
import com.example.p00212.domain.ContractStudent;

public class Laba2 extends AppCompatActivity {
    private LinearLayout targetLinearLayout;

    private LinearLayout contractLinearLayout;

    private Spinner spinner;

    private TextView fullName;
    private TextView numberOfGroup;
    private TextView companyName;
    private TextView numberContractTarget;
    private TextView cost;
    private TextView numberContractContract;

    private Student[] students;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_laba2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        students = new Student[] {
                new TargetStudent("Осадчий Павел Владимирович", "426-1",
                        "Элеси", 1038273742),
                new ContractStudent("Куртукова Екатерина Алексеевна", "134-1",
                        180000, 38223742)
        };

        targetLinearLayout = findViewById(R.id.LinearLayoutTarget);
        contractLinearLayout = findViewById(R.id.LinearLayoutContract);

        spinner = findViewById(R.id.spinner);

        fullName = findViewById(R.id.FullNameTextView);
        numberOfGroup = findViewById(R.id.NumberOfGroupTextView);
        companyName = findViewById(R.id.CompanyTextView);
        numberContractTarget = findViewById(R.id.TargetContractNumberTextView);
        cost = findViewById(R.id.CostTextView);
        numberContractContract = findViewById(R.id.ContractNumberTextView);

        ArrayAdapter<Student> adapter = new ArrayAdapter(this,
                android.R.layout.simple_spinner_item, students);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        AdapterView.OnItemSelectedListener itemSelectedListener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                OutputStudent(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };
        spinner.setOnItemSelectedListener(itemSelectedListener);
    }

    private void OutputStudent(int position)
    {
        Student currentStudent = students[position];

        fullName.setText(currentStudent.GetFullName());
        numberOfGroup.setText(currentStudent.GetNumberOfGroup());

        switch (currentStudent.GetPropertyStudent()) {
            case "TargetStudent":
                targetLinearLayout.setVisibility(View.VISIBLE);
                contractLinearLayout.setVisibility(View.INVISIBLE);
                companyName.setText(((TargetStudent) currentStudent).GetCompany());
                String numberOfContractString = String.valueOf(((TargetStudent)
                        currentStudent).GetContractNumber());
                numberContractTarget.setText(numberOfContractString);
                break;
            case "ContractStudent":
                targetLinearLayout.setVisibility(View.INVISIBLE);
                contractLinearLayout.setVisibility(View.VISIBLE);
                String costString = String.valueOf(((ContractStudent) currentStudent).GetCost());
                numberOfContractString = String.valueOf(((ContractStudent)
                        currentStudent).GetContractNumber());
                cost.setText(costString);
                numberContractContract.setText(numberOfContractString);
                break;
        }
    }
}