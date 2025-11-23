package com.example.fbauthentication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;

public class WelcomeActivity extends AppCompatActivity implements View.OnClickListener {

    private Button btnLogout, btnSave;
    private EditText etName,etType,etPrice;
    private TextView tvMyName;

    private FirebaseAuth mAuth;
    FB fb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcome);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initialization();
    }

    private void initialization() {
        // initialize

        fb = new FB(this, new ArrayList<>());
        mAuth = FirebaseAuth.getInstance();

        etName = findViewById(R.id.etName);
        etType = findViewById(R.id.etType);
        etPrice = findViewById(R.id.etPrice);


        btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(this);
        btnSave = findViewById(R.id.btnSave);
        btnSave.setOnClickListener(this);

        tvMyName = findViewById(R.id.tvMyName);

        if(mAuth != null)
        {
            tvMyName.setText(mAuth.getCurrentUser().getEmail());
        }

    }

    @Override
    public void onClick(View v) {
        if (v == btnSave) {
            String name = etName.getText().toString();
            String type = etType.getText().toString();
            int price = Integer.parseInt(etPrice.getText().toString());

            fb.setDetails(name, type, price);



        }
        if(v == btnLogout)
        {
            FirebaseAuth.getInstance().signOut();
            finish(); // close the activity
        }

    }

    public void userDataChange(MyDetailsInFb currentDetails) {
        System.out.println(currentDetails.toString());

    }
}