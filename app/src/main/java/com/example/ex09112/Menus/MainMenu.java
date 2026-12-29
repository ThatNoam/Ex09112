package com.example.ex09112.Menus;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import com.example.ex09112.R;

public class MainMenu {

    public static void inflate(MenuInflater inflater, Menu menu) {
        inflater.inflate(R.menu.main_menu, menu);
    }

    public static String getOperation(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_add) {
            return "+";
        } else if (id == R.id.menu_sub) {
            return "-";
        } else if (id == R.id.menu_mul) {
            return "*";
        } else if (id == R.id.menu_div) {
            return "/";
        } else if (id == R.id.menu_clear) {
            return "C";
        }
        return null;
    }
}