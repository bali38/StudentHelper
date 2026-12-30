package com.example.studenthelper;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class NotesPagerAdapter extends FragmentStateAdapter {

    public NotesPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return new AllNotesFragment();
        } else {
            return new RecentNotesFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
