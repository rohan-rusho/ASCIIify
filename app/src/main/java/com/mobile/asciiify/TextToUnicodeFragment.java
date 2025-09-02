package com.mobile.asciiify;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

public class TextToUnicodeFragment extends Fragment {

    private AppCompatEditText inputValue;
    private TextView textResultPlaceholder, textResult;
    private AppCompatButton btnConvert, btnCopy, btnShare;

    public TextToUnicodeFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_text_to_unicode, container, false);

        inputValue = view.findViewById(R.id.inputValue);
        textResultPlaceholder = view.findViewById(R.id.textResultPlaceholder);
        textResult = view.findViewById(R.id.textResult);
        btnConvert = view.findViewById(R.id.btnConvert);
        btnCopy = view.findViewById(R.id.btnCopy);
        btnShare = view.findViewById(R.id.btnShare);

        btnConvert.setOnClickListener(v -> {
            String input = inputValue.getText().toString().trim();
            if (TextUtils.isEmpty(input)) {
                Toast.makeText(getContext(), "Please enter text", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder unicodeOutput = new StringBuilder();
            for (char c : input.toCharArray()) {
                unicodeOutput.append("\\u").append(String.format("%04x", (int) c)).append(" ");
            }

            String result = unicodeOutput.toString().trim();
            textResult.setText(result);
            textResultPlaceholder.setVisibility(View.GONE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnCopy.setOnClickListener(v -> copyText());
        btnShare.setOnClickListener(v -> shareText());

        return view;
    }

    private void copyText() {
        String result = textResult.getText().toString();
        if (!TextUtils.isEmpty(result)) {
            ClipboardManager clipboard = (ClipboardManager) requireContext()
                    .getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Unicode Result", result);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(getContext(), "Copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareText() {
        String result = textResult.getText().toString();
        if (!TextUtils.isEmpty(result)) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, result);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        }
    }
}
