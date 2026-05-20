package br.ulbra.sportney;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText edtPassos;
    RadioButton rbCurto, rbMedio, rbLongo;
    CheckBox checkCorrida;
    TextView txtResultado;
    Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtPassos = findViewById(R.id.edtPassos);
        rbCurto = findViewById(R.id.rbCurto);
        rbMedio = findViewById(R.id.rbMedio);
        rbLongo = findViewById(R.id.rbLongo);
        checkCorrida = findViewById(R.id.checkCorrida);
        txtResultado = findViewById(R.id.txtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int passos = Integer.parseInt(edtPassos.getText().toString());
                double tamanho = 0;

                if (rbCurto.isChecked()) {
                    tamanho = 0.5;
                }

                if (rbMedio.isChecked()) {
                    tamanho = 0.7;
                }

                if (rbLongo.isChecked()) {
                    tamanho = 1.0;
                }

                double distancia = passos * tamanho;

                if (checkCorrida.isChecked()) {
                    distancia = distancia + (distancia * 0.10);
                }

                txtResultado.setText("Distância: " + distancia + " metros");
            }
        });
    }
}