package vn.edu.usth.weather;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ForecastFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ForecastFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
//        TextView thurs = new TextView(getContext());
//        thurs.setText("Thursday");
//
//        ImageView img = new ImageView(getContext());
//        img.setImageResource(R.drawable.ic_action_namei);
//
//        View view = new View(getContext());
//        view.setBackgroundColor(0x20FF0000);

//        LinearLayout i = new LinearLayout(getContext());
//        i.setOrientation(LinearLayout.VERTICAL);
//        i.addView(thurs);
//        i.addView(img);
//        return view;
        return inflater.inflate(R.layout.fragment_forecast, container, false);

//        return i;
    }
}