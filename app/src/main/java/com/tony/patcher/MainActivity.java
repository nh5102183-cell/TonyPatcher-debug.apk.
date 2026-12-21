package com.tony.patcher;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.graphics.Color;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int PICK_APK = 1001;
    private TextView selectedFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(28, 36, 28, 28);
        root.setBackgroundColor(Color.rgb(18, 22, 30));

        TextView title = new TextView(this);
        title.setText("TONY PATCHER");
        title.setTextColor(Color.WHITE);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, 1);
        root.addView(title, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView subtitle = new TextView(this);
        subtitle.setText("APK Utility • Android 9+ • Non-root");
        subtitle.setTextColor(Color.rgb(160, 190, 220));
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        subParams.topMargin = 10;
        root.addView(subtitle, subParams);

        Button choose = new Button(this);
        choose.setText("PILIH FILE APK");
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        buttonParams.topMargin = 36;
        root.addView(choose, buttonParams);
        choose.setOnClickListener(v -> openApkPicker());

        selectedFile = new TextView(this);
        selectedFile.setText("Belum ada APK dipilih.");
        selectedFile.setTextColor(Color.WHITE);
        selectedFile.setTextSize(15);
        selectedFile.setPadding(8, 24, 8, 24);
        root.addView(selectedFile);

        TextView note = new TextView(this);
        note.setText("Versi awal: memilih dan mengenali file APK secara lokal.\n\nAplikasi ini belum mengubah APK. Android non-root membatasi modifikasi aplikasi lain; fitur patch hanya dapat ditambahkan untuk penggunaan yang sah dan didukung.");
        note.setTextColor(Color.rgb(190, 195, 205));
        note.setTextSize(13);
        note.setPadding(8, 18, 8, 8);
        root.addView(note);

        setContentView(root);
    }

    private void openApkPicker() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("application/vnd.android.package-archive");
        startActivityForResult(intent, PICK_APK);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_APK && resultCode == RESULT_OK && data != null) {
            Uri uri = data.getData();
            String name = "APK terpilih";
            Cursor cursor = getContentResolver().query(uri, null, null, null, null);
            if (cursor != null) {
                try {
                    int index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                    if (cursor.moveToFirst() && index >= 0) name = cursor.getString(index);
                } finally {
                    cursor.close();
                }
            }
            selectedFile.setText("File dipilih:\n" + name + "\n\nFile tetap berada di penyimpanan perangkat.");
        }
    }
}
