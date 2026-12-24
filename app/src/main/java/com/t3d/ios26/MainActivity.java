package com.t3d.ios26;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout root;
    boolean dark = false;
boolean glass = true;

@Override
protected void onPause() {
    super.onPause();
    getPreferences(0).edit()
        .putBoolean("dark", dark)
        .putBoolean("glass", glass)
        .apply();
}
    int bg, fg, panel;

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(fg);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    void render() {
        bg = dark ? Color.rgb(17,20,32) : Color.rgb(222,232,248);
        fg = dark ? Color.WHITE : Color.rgb(35,43,65);
        panel = dark ? 0xBB242B40 : 0xAAFFFFFF;

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22,45,22,22);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackground(new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            dark
            ? new int[]{0xFF111827,0xFF343A59,0xFF101522}
            : new int[]{0xFFB9D9F5,0xFFE9DDF7,0xFF9BBBD8}
        ));
        setContentView(root);

        TextView date = text("THURSDAY  •  DECEMBER 25",14);
        root.addView(date);

        TextView clock = text("09:41",66);
        clock.setTypeface(Typeface.create("sans-serif-light",0));
        root.addView(clock);

        TextView greeting = text("T3D iOS 26",20);
        root.addView(greeting);

        Space space = new Space(this);
        root.addView(space,new LinearLayout.LayoutParams(1,0,1));

        String[][] apps = {
            {"☎","Phone"},{"✉","Mail"},{"◎","Photos"},{"⚙","Settings"},
            {"♪","Music"},{"◉","Camera"},{"▣","Files"},{"🌐","Browser"}
        };

        for(int i=0;i<2;i++){
            LinearLayout row = new LinearLayout(this);
            row.setGravity(Gravity.CENTER);
            for(int j=0;j<4;j++){
                String[] a=apps[i*4+j];
                TextView icon=text(a[0]+"\n"+a[1],19);
                icon.setTextColor(fg);
                icon.setBackground(shape(panel,24));
                LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,100,1);
                p.setMargins(5,6,5,6);
                row.addView(icon,p);
            }
            root.addView(row);
        }

        Space gap = new Space(this);
        root.addView(gap,new LinearLayout.LayoutParams(1,0,1));

        LinearLayout dock = new LinearLayout(this);
        dock.setGravity(Gravity.CENTER);
        dock.setBackground(shape(glass ? panel : bg,35));

        for(String s:new String[]{"☎","✉","◎","🌐"}){
            TextView item=text(s,28);
            dock.addView(item,new LinearLayout.LayoutParams(0,70,1));
        }
        root.addView(dock,new LinearLayout.LayoutParams(-1,75));

        Button settings = new Button(this);
        settings.setText("⚙  Liquid Glass Settings");
        root.addView(settings);

        settings.setOnClickListener(v -> showSettings());
    }

    void showSettings() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25,15,25,15);

        CheckBox glassBox = new CheckBox(this);
        glassBox.setText("Liquid Glass");
        glassBox.setChecked(glass);
        layout.addView(glassBox);

        CheckBox darkBox = new CheckBox(this);
        darkBox.setText("Dark Mode");
        darkBox.setChecked(dark);
        layout.addView(darkBox);

        new android.app.AlertDialog.Builder(this)
            .setTitle("T3D Appearance")
            .setView(layout)
            .setPositiveButton("Apply",(d,w)->{
                glass=glassBox.isChecked();
                dark=darkBox.isChecked();
                render();
            })
            .setNegativeButton("Cancel",null)
            .show();
    }

    @Override
    	public void onCreate(Bundle state) {
    super.onCreate(state);
    dark = getPreferences(0).getBoolean("dark", false);
    glass = getPreferences(0).getBoolean("glass", true);
    render();
  }
}
