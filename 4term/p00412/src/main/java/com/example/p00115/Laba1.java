package com.example.p00115;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import android.view.View;

import android.widget.EditText;
import android.widget.TextView;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.Toast;

public class Laba1 extends AppCompatActivity {
    private EditText inputSourceValueEditText;

    private LinearLayout linearLayout;

    private TextView outputResultTextView;

    private TextView outputOpenFileTextBox;

    private CheckBox celsiusSourceCheckBox;
    private CheckBox fahrenheitSourceCheckBox;
    private CheckBox kelvinSourceCheckBox;
    private CheckBox celsiusConvertCheckBox;
    private CheckBox fahrenheitConvertCheckBox;
    private CheckBox kelvinConvertCheckBox;

    private final static String fileName = "report.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_laba1);

        inputSourceValueEditText = findViewById(R.id.inputSourceValue);
        outputResultTextView = findViewById(R.id.outputResultTextView);
        outputOpenFileTextBox=findViewById((R.id.OutPutOpenFileTextBox));
        celsiusSourceCheckBox = findViewById(R.id.celsius_Source);
        fahrenheitSourceCheckBox = findViewById(R.id.fahrenheit_Source);
        kelvinSourceCheckBox = findViewById(R.id.kelvin_Source);
        linearLayout = findViewById(R.id.searchLinearLayout);
        celsiusConvertCheckBox = findViewById(R.id.celsius_Search);
        fahrenheitConvertCheckBox = findViewById(R.id.fahrenheit_Search);
        kelvinConvertCheckBox = findViewById(R.id.kelvin_Search);

        linearLayout.setVisibility(View.INVISIBLE);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // метод установки значения видимости контейнера для преобразования
    public void setVisibilityContainer(boolean isCheckedBox){
        if (isCheckedBox) {
            linearLayout.setVisibility(View.VISIBLE);
        }
        else {
            linearLayout.setVisibility(View.INVISIBLE);
        }
    }

    public void celsiusOnChecked(View view) {
        setVisibilityContainer(celsiusSourceCheckBox.isChecked());
        celsiusConvertCheckBox.setVisibility(View.INVISIBLE);
        fahrenheitConvertCheckBox.setVisibility(View.VISIBLE);
        kelvinConvertCheckBox.setVisibility(View.VISIBLE);
    }

    public void FahrenheitOnChecked(View view) {
        setVisibilityContainer(fahrenheitSourceCheckBox.isChecked());
        fahrenheitConvertCheckBox.setVisibility(View.INVISIBLE);
        celsiusConvertCheckBox.setVisibility(View.VISIBLE);
        kelvinConvertCheckBox.setVisibility(View.VISIBLE);
    }

    public void kelvinOnChecked(View view) {
        setVisibilityContainer(kelvinSourceCheckBox.isChecked());
        kelvinConvertCheckBox.setVisibility(View.INVISIBLE);
        celsiusConvertCheckBox.setVisibility(View.VISIBLE);
        fahrenheitConvertCheckBox.setVisibility(View.VISIBLE);
    }

    // метод преобразования из градуса Цельсия
    public double ConvertFromCelsius(boolean isConvertToFahrenheit,
                                     boolean isConvertToKelvin) {
        String degreeSourceToString = inputSourceValueEditText.getText().toString();

        if (isConvertToFahrenheit){
            return Double.parseDouble(degreeSourceToString) * 1.8 + 32.0;
        }
        if (isConvertToKelvin){
            return Double.parseDouble(degreeSourceToString) + 273.15;
        }

        return 0;
    }

    // метод преобразования из градуса Фаренгейта
    public double ConvertFromFahrenheit(boolean isConvertToCelsius,
                                        boolean isConvertToKelvin) {
        String degreeSourceToString = inputSourceValueEditText.getText().toString();

        if (isConvertToCelsius){
            return (Double.parseDouble(degreeSourceToString) - 32.0) / 1.8;
        }
        if (isConvertToKelvin){
            return (Double.parseDouble(degreeSourceToString) + 459.67) / 1.8;
        }

        return 0;
    }

    // метод преобразвания из Кельвина
    public double ConvertFromKelvin(boolean isConvertToCelsius,
                                    boolean isConvertToFahrenheit) {
        String degreeSourceToString = inputSourceValueEditText.getText().toString();

        if (isConvertToCelsius){
            return Double.parseDouble(degreeSourceToString) - 273.15;
        }
        if (isConvertToFahrenheit){
            return Double.parseDouble(degreeSourceToString) * 1.8 - 459.67;
        }

        return 0;
    }

    @SuppressLint("SetTextI18n")
    public void СountResult(View view) {
        String sourceUnitOfMeasurement = "";
        String searchUnitOfMeasurement = "";
        String sourceDegree = inputSourceValueEditText.getText().toString();
        double degreeInOther = 0.0;
        if (celsiusSourceCheckBox.isChecked()) {
            sourceUnitOfMeasurement = "°C";
            if (fahrenheitConvertCheckBox.isChecked()) {
                searchUnitOfMeasurement = "°F";
                degreeInOther = ConvertFromCelsius(true, false);
                outputResultTextView.setText("Результат из °C в °F: " + degreeInOther + "°F");
                fahrenheitConvertCheckBox.setChecked(false);
            }
            if (kelvinConvertCheckBox.isChecked()) {
                searchUnitOfMeasurement = "°K";
                degreeInOther = ConvertFromCelsius(false, true);
                outputResultTextView.setText("Результат из °C в °K: " + degreeInOther + "°K");
                kelvinConvertCheckBox.setChecked(false);
            }
            celsiusSourceCheckBox.setChecked(false);
            celsiusConvertCheckBox.setVisibility(View.VISIBLE);
        }

        if (fahrenheitSourceCheckBox.isChecked()) {
            sourceUnitOfMeasurement = "°F";
            if (celsiusConvertCheckBox.isChecked()) {
                searchUnitOfMeasurement = "°C";
                degreeInOther = ConvertFromFahrenheit(true, false);
                outputResultTextView.setText("Результат из °F в °C: " + degreeInOther + "°C");
                celsiusConvertCheckBox.setChecked(false);
            }
            if (kelvinConvertCheckBox.isChecked()) {
                searchUnitOfMeasurement = "°K";
                degreeInOther = ConvertFromFahrenheit(false, true);
                outputResultTextView.setText("Результат из °F в °K: " + degreeInOther + "°K");
                kelvinConvertCheckBox.setChecked(false);
            }
            fahrenheitSourceCheckBox.setChecked(false);
            fahrenheitConvertCheckBox.setVisibility(View.VISIBLE);
        }

        if (kelvinSourceCheckBox.isChecked()) {
            sourceUnitOfMeasurement = "°К";
            if (celsiusConvertCheckBox.isChecked()) {
                searchUnitOfMeasurement = "°С";
                degreeInOther = ConvertFromKelvin(true, false);
                outputResultTextView.setText("Результат из °K в °C: " + degreeInOther + "°C");
                celsiusConvertCheckBox.setChecked(false);
            }
            if (fahrenheitConvertCheckBox.isChecked()) {
                searchUnitOfMeasurement = "°F";
                degreeInOther = ConvertFromKelvin(false, true);
                outputResultTextView.setText("Результат из °K в °F: " + degreeInOther + "°F");
                fahrenheitConvertCheckBox.setChecked(false);
            }
            kelvinSourceCheckBox.setChecked(false);
            kelvinConvertCheckBox.setVisibility(View.VISIBLE);
        }

        linearLayout.setVisibility(View.INVISIBLE);
        createReport(sourceUnitOfMeasurement, searchUnitOfMeasurement, sourceDegree, degreeInOther);
    }

    public void createReport(String sourceUnitOfMeasurement,
                         String searchUnitOfMeasurement,
                         String degreeSourceToString,
                         double degreeInOther)
    {
        FileOutputStream fos = null;
        try {
            String sourceData = "Отчет:" + "\n" + "Дано: " + degreeSourceToString + sourceUnitOfMeasurement
                    + "\n" + "Найдено в " + searchUnitOfMeasurement + ": " + degreeInOther + searchUnitOfMeasurement;

            fos = openFileOutput(fileName, MODE_PRIVATE);
            fos.write(sourceData.getBytes());
            Toast.makeText(this,"Данные сохранены", Toast.LENGTH_SHORT).show();
        }
        catch (IOException ex)
        {
            Toast.makeText(this, ex.getMessage(), Toast.LENGTH_SHORT).show();
        }
        finally
        {
            try {
                if (fos != null)
                {
                    fos.close();
                }
            }
            catch (IOException ex)
            {
                Toast.makeText(this, ex.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    }

    public void openText(View view)
    {
        FileInputStream fin = null;
        try {
            fin = openFileInput(fileName);
            byte[] bytes = new byte[fin.available()];
            fin.read(bytes);
            String text = new String (bytes);
            outputOpenFileTextBox.setText(text);
        }
        catch (IOException ex) {
            Toast.makeText(this, ex.getMessage(), Toast.LENGTH_SHORT).show();
        }
        finally {
            try {
                if (fin != null)
                {
                    fin.close();
                }
            }
            catch (IOException ex) {
                Toast.makeText(this, ex.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    }
}