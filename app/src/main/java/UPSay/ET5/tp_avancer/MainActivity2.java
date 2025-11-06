package UPSay.ET5.tp_avancer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity2 extends AppCompatActivity {

    public static final String EXTRA = "message";
    Fragment page1 = new FragmentHaut();
    Fragment page2 = new FragmentBas();
    FragmentManager fm = getSupportFragmentManager();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void renvoyerMessage(View view) {
        EditText monTexte = findViewById(R.id.editTextText2);
        String message = monTexte.getText().toString();
        Intent resultIntent = new Intent();
        resultIntent.putExtra(EXTRA, message);

        setResult(Activity.RESULT_OK, resultIntent);

        finish();
    }
    public void lancePage1(View view) {
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.frame, page1);
        ft.addToBackStack(null);
        ft.commit();
    }
    public void lancePage2(View view) {
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.frame, page2);
        ft.addToBackStack(null);
        ft.commit();
    }
}
