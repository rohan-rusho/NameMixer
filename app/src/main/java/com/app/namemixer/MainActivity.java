package com.app.namemixer;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.util.Locale;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText editTextName, editTextVibe;
    private AppCompatButton btnMix, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textNameMixerResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextName = findViewById(R.id.editTextName);
        editTextVibe = findViewById(R.id.editTextVibe);
        btnMix = findViewById(R.id.btnMixName);
        btnCopy = findViewById(R.id.btnCopyName);
        btnShare = findViewById(R.id.btnShareName);
        btnReset = findViewById(R.id.btnResetName);
        resultCard = findViewById(R.id.resultCardNameMixer);
        textNameMixerResult = findViewById(R.id.textNameMixerResult);

        resultCard.setVisibility(View.VISIBLE);
        textNameMixerResult.setText("Username will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnMix.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mixName();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void mixName() {
        String nameStr = editTextName.getText().toString().trim();
        String vibeStr = editTextVibe.getText().toString().trim().toLowerCase(Locale.ROOT);

        if (nameStr.isEmpty() || vibeStr.isEmpty()) {
            Toast.makeText(this, "Enter a name and a vibe.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Username suggestion logic
        String[] vibeWords;
        if (vibeStr.contains("cool")) {
            vibeWords = new String[]{"X", "Pro", "zz", "Flux", "Ace", "Storm"};
        } else if (vibeStr.contains("gaming")) {
            vibeWords = new String[]{"Gamer", "Plays", "Noob", "Pro", "Bot", "PvP"};
        } else if (vibeStr.contains("fun") || vibeStr.contains("silly")) {
            vibeWords = new String[]{"Wiz", "Doodle", "Socks", "Goof", "Bean", "Loo"};
        } else if (vibeStr.contains("dark") || vibeStr.contains("mystery")) {
            vibeWords = new String[]{"Night", "Shadow", "Hex", "Crypt", "Null", "Ghost"};
        } else if (vibeStr.contains("cute")) {
            vibeWords = new String[]{"Kitty", "Bear", "Bubble", "Sunny", "Peach", "Bunny"};
        } else if (vibeStr.contains("pro") || vibeStr.contains("elite")) {
            vibeWords = new String[]{"Pro", "Elite", "Prime", "XP", "Master", "One"};
        } else {
            vibeWords = new String[]{"_", "Zone", "Vibe", "Life", "Net", "Time"};
        }

        String base = nameStr.replaceAll("\\s+", "");
        String vibePiece = vibeWords[new Random().nextInt(vibeWords.length)];
        int number = 10 + new Random().nextInt(90);

        String username = "";
        int pick = new Random().nextInt(4);
        switch (pick) {
            case 0:
                username = base + vibePiece;
                break;
            case 1:
                username = vibePiece + base;
                break;
            case 2:
                username = base + vibePiece + number;
                break;
            default:
                username = vibePiece + base + number;
        }
        resultText = username;
        textNameMixerResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("NameMixer Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextName.setText("");
        editTextVibe.setText("");
        resultText = "";
        textNameMixerResult.setText("Username will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}