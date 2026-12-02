package com.bitopibd.gatemanagement;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private SharedPreferences prefs;
    private TextView stats;
    private TextView list;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = getSharedPreferences("gate", MODE_PRIVATE);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(36, 36, 36, 36);
        root.setBackgroundColor(Color.rgb(238, 242, 255));
        scroll.addView(root);

        TextView title = text("Gate Management System", 28, true, Color.rgb(49, 46, 129));
        root.addView(title);
        root.addView(text("Baridhi Garments Limited • Visitor, Employee, Vehicle & Material Gate", 15, false, Color.DKGRAY));

        stats = text("", 18, true, Color.rgb(124, 58, 237));
        stats.setPadding(0, 24, 0, 12);
        root.addView(stats);

        EditText name = input("Visitor / Employee / Vehicle name");
        EditText company = input("Company / Department");
        EditText purpose = input("Purpose / Material details");
        root.addView(name); root.addView(company); root.addView(purpose);

        Button visitor = button("Visitor Entry");
        visitor.setOnClickListener(v -> addEntry("Visitor", name, company, purpose));
        root.addView(visitor);

        Button employee = button("Employee Gate Pass");
        employee.setOnClickListener(v -> addEntry("Employee Pass", name, company, purpose));
        root.addView(employee);

        Button vehicle = button("Vehicle / Material Entry");
        vehicle.setOnClickListener(v -> addEntry("Vehicle/Material", name, company, purpose));
        root.addView(vehicle);

        Button exit = button("Mark Latest Exit");
        exit.setOnClickListener(v -> markExit());
        root.addView(exit);

        root.addView(text("Live Gate Activity", 20, true, Color.rgb(49, 46, 129)));
        list = text("", 15, false, Color.BLACK);
        root.addView(list);

        setContentView(scroll);
        refresh();
    }

    private void addEntry(String type, EditText name, EditText company, EditText purpose) {
        String n = name.getText().toString().trim();
        if (n.isEmpty()) { Toast.makeText(this, "Name required", Toast.LENGTH_SHORT).show(); return; }
        String time = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(new Date());
        String entry = type + " • " + n + " • " + company.getText().toString().trim() + " • " + purpose.getText().toString().trim() + " • IN " + time;
        String old = prefs.getString("entries", "");
        prefs.edit().putString("entries", entry + "\n" + old).apply();
        name.setText(""); company.setText(""); purpose.setText("");
        refresh();
        Toast.makeText(this, "Entry saved", Toast.LENGTH_SHORT).show();
    }

    private void markExit() {
        String old = prefs.getString("entries", "");
        if (old.isEmpty()) { Toast.makeText(this, "No entry found", Toast.LENGTH_SHORT).show(); return; }
        String time = new SimpleDateFormat("hh:mm a", Locale.US).format(new Date());
        prefs.edit().putString("entries", old.replaceFirst("IN", "OUT " + time + " • IN")).apply();
        refresh();
    }

    private void refresh() {
        String entries = prefs.getString("entries", "");
        int count = entries.isEmpty() ? 0 : entries.split("\n").length;
        stats.setText("Today entries: " + count + "   •   Gate status: Live");
        list.setText(entries.isEmpty() ? "No gate activity yet." : entries);
    }

    private TextView text(String s, int sp, boolean bold, int color) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(sp); t.setTextColor(color);
        if (bold) t.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        return t;
    }
    private EditText input(String hint) {
        EditText e = new EditText(this); e.setHint(hint); e.setSingleLine(true); e.setPadding(20, 18, 20, 18);
        return e;
    }
    private Button button(String s) {
        Button b = new Button(this); b.setText(s); b.setGravity(Gravity.CENTER); b.setPadding(12, 18, 12, 18);
        return b;
    }
}
