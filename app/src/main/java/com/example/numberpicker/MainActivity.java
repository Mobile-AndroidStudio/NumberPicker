package com.example.numberpicker;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.NumberPicker;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    NumberPicker np;
    int val;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Référencer les widgets
        final TextView tv = findViewById(R.id.tv);
        np = findViewById(R.id.np);

        // Définir min et max des valeurs NumberPicker
        np.setMinValue(0);
        np.setMaxValue(10);

        // Autoriser le wrap-around (cycle)
        np.setWrapSelectorWheel(true);

        // Bouton pour afficher la valeur choisie
        Button button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tv.setText("Votre choix : " + np.getValue());
            }
        });
    }
}
