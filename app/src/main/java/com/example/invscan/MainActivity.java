package com.example.invscan;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.etebarian.meowbottomnavigation.MeowBottomNavigation;
import com.example.invscan.interfaces.MenuListener;

public class MainActivity extends AppCompatActivity implements MenuListener {
    // Set up the navigation bar
    MeowBottomNavigation bottomNav;

    public static String SELECTED_ITEM_INVENTORY = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Navigation bar view
        bottomNav = findViewById(R.id.bottomNav);

        // Navigation bar items
        bottomNav.add(new MeowBottomNavigation.Model(1,R.drawable.ic_home));
        bottomNav.add(new MeowBottomNavigation.Model(2,R.drawable.ic_search));

        // Show the navigation bar
        bottomNav.setOnShowListener(new MeowBottomNavigation.ShowListener() {
            @Override
            public void onShowItem(MeowBottomNavigation.Model item) {
                // Set up the page to show
                Fragment fragment = null;
                if (item.getId()==1) {
                    fragment = new HomeFragment();
                }else if (item.getId()==2) {
                    fragment = new SearchFragment();
                }

                // Show the page
                loadFragment(fragment);
            };
        });

        // Set up the selected item
        bottomNav.show(1,true);
        // On a menu tap
        bottomNav.setOnClickMenuListener(new MeowBottomNavigation.ClickListener() {
            @Override
            public void onClickItem(MeowBottomNavigation.Model item) {
                // Highlight the selected item
                /*Toast.makeText(getApplicationContext(),"You clicked "+item.getId(), Toast.LENGTH_SHORT).show();*/
            }
        });

        // When an item is reselected
        bottomNav.setOnReselectListener(new MeowBottomNavigation.ReselectListener() {
            @Override
            public void onReselectItem(MeowBottomNavigation.Model item) {
                /*Toast.makeText(getApplicationContext(),"You clicked "+item.getId(), Toast.LENGTH_SHORT).show();*/
            }
        });
    }

    public void loadFragment(Fragment fragment) {
        // Switch pages
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.nav_host_fragment_container,fragment, null)
                .commit();
    }

    @Override
    public void onMenuClick(int menuOption) {
        if (menuOption == 2) {
            ////loadFragment(SearchFragment.newInstance(classroomNum));
            //// Set up the selected item
            bottomNav.show(2,true);
        }
    }
}