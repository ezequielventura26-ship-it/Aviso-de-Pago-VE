
package com.venturave.avisodepago;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.graphics.Color;
import android.view.Gravity;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView texto = new TextView(this);
        texto.setText("AVISO DE PAGO VE\n\nBienvenido");
        texto.setTextSize(26);
        texto.setTextColor(Color.WHITE);
        texto.setGravity(Gravity.CENTER);
        texto.setBackgroundColor(Color.rgb(20, 30, 50));

        setContentView(texto);
    }
}
