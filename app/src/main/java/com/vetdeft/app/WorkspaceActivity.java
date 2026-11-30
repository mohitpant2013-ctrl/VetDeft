package com.vetdeft.app;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import java.util.List;

public class WorkspaceActivity extends AppCompatActivity {
    private LocalStore store;
    private LinearLayout content, listContainer;
    private String section, role;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        role = getSharedPreferences("vetdeft_profile", MODE_PRIVATE).getString("role", "customer");
        section = getIntent().getStringExtra("section");
        if (section == null) section = "pets";
        if ("appointments".equals(section) && !"veterinarian".equals(role)) { finish(); return; }
        store = new LocalStore(this);
        ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true);
        content = new LinearLayout(this); content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(20), dp(18), dp(20), dp(28)); content.setBackgroundColor(0xFFF3F7FB);
        scroll.addView(content); setContentView(scroll);
        addText("VetDeft  /  Workspace", 13, 0xFF1769AA, true);
        String title = "appointments".equals(section) ? "Appointments" : ("customers".equals(section) ? "Customers" : "My pets");
        addText(title, 27, 0xFF123451, true);
        addText("Saved securely on this device for this early-access build.", 13, 0xFF64788B, false);
        if ("appointments".equals(section)) appointmentForm();
        else if ("customers".equals(section)) entryForm("Customer name", "Phone / notes", "customer");
        else entryForm("Pet name", "Species / breed / notes", "pet");
        addText("Saved " + title, 19, 0xFF123451, true);
        listContainer = new LinearLayout(this); listContainer.setOrientation(LinearLayout.VERTICAL); content.addView(listContainer, params(-1, -2));
        refreshList();
        MaterialButton back = new MaterialButton(this); back.setText("Back to dashboard"); back.setOnClickListener(v -> finish());
        content.addView(back, params(-1, dp(52)));
    }
    private void appointmentForm() {
        addText("Create appointment", 18, 0xFF123451, true);
        EditText customer = field("Customer name");
        EditText pet = field("Pet name");
        EditText when = field("Date and time (e.g. 12 Dec, 4:30 PM)");
        EditText reason = field("Visit reason / home address");
        MaterialButton save = new MaterialButton(this); save.setText("Save appointment");
        save.setOnClickListener(v -> {
            if (empty(customer) || empty(pet) || empty(when)) { toast("Enter customer, pet and date/time"); return; }
            store.addAppointment(value(customer), value(pet), value(when), value(reason));
            customer.setText(""); pet.setText(""); when.setText(""); reason.setText(""); refreshList(); toast("Appointment saved");
        });
        content.addView(save, params(-1, dp(52)));
    }
    private void entryForm(String firstHint, String secondHint, String kind) {
        addText("Add " + ("pet".equals(kind) ? "pet" : "customer"), 18, 0xFF123451, true);
        EditText name = field(firstHint); EditText detail = field(secondHint);
        MaterialButton save = new MaterialButton(this); save.setText("Save " + ("pet".equals(kind) ? "pet" : "customer"));
        save.setOnClickListener(v -> {
            if (empty(name)) { name.setError("Required"); return; }
            store.addEntry(kind, value(name), value(detail)); name.setText(""); detail.setText(""); refreshList(); toast("Saved on this device");
        });
        content.addView(save, params(-1, dp(52)));
    }
    private void refreshList() {
        listContainer.removeAllViews();
        List<String> rows = "appointments".equals(section) ? store.appointments() : store.entries("customers".equals(section) ? "customer" : "pet");
        if (rows.isEmpty()) {
            TextView empty = new TextView(this); empty.setText("Nothing here yet. Add your first entry above."); empty.setTextSize(14); empty.setTextColor(0xFF718398);
            listContainer.addView(empty, params(-1, -2)); return;
        }
        for (String row : rows) {
            MaterialCardView card = new MaterialCardView(this); card.setRadius(dp(14)); card.setCardElevation(dp(1));
            LinearLayout box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setPadding(dp(16),dp(14),dp(16),dp(14));
            TextView text = new TextView(this); text.setText(row); text.setTextColor(0xFF123451); text.setTextSize(15); box.addView(text);
            card.addView(box); LinearLayout.LayoutParams p = params(-1,-2); p.topMargin=dp(9); listContainer.addView(card,p);
        }
    }
    private EditText field(String hint) {
        EditText e = new EditText(this); e.setSingleLine(false); e.setHint(hint); e.setTextSize(15);
        e.setPadding(dp(14),dp(10),dp(14),dp(10));
        LinearLayout.LayoutParams p=params(-1,dp(54)); p.topMargin=dp(8); content.addView(e,p); return e;
    }
    private void addText(String s,int size,int color,boolean bold) {
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if(bold)t.setTypeface(null,1); LinearLayout.LayoutParams p=params(-1,-2); p.topMargin=dp(12); content.addView(t,p);
    }
    private LinearLayout.LayoutParams params(int w,int h){return new LinearLayout.LayoutParams(w,h);}
    private int dp(int n){return (int)(n*getResources().getDisplayMetrics().density+0.5f);}
    private String value(EditText e){return e.getText().toString().trim();}
    private boolean empty(EditText e){return value(e).isEmpty();}
    private void toast(String s){Toast.makeText(this,s,Toast.LENGTH_SHORT).show();}
}
