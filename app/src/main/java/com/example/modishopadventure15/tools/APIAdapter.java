package com.example.modishopadventure15.tools;



import android.content.Context;
import android.database.DataSetObserver;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class APIAdapter extends ArrayAdapter {
    String[] valuesArr;
    final int MAX_VALUES = 10;
    int valuesCounter = 0;

    public APIAdapter(@NonNull Context context, int resource) {
        super(context, resource);
    }

    public APIAdapter(@NonNull Context context, int resource, int textViewResourceId) {
        super(context, resource, textViewResourceId);
    }

    public APIAdapter(@NonNull Context context, int resource, @NonNull Object[] objects) {
        super(context, resource, objects);
    }

    public APIAdapter(@NonNull Context context, int resource, int textViewResourceId, @NonNull Object[] objects) {
        super(context, resource, textViewResourceId, objects);
    }

    public APIAdapter(@NonNull Context context, int resource, @NonNull List objects) {
        super(context, resource, objects);
    }

    public APIAdapter(@NonNull Context context, int resource, int textViewResourceId, @NonNull List objects) {
        super(context, resource, textViewResourceId, objects);
    }

    @androidx.annotation.Nullable
    @Override
    public Object getItem(int position) {
        return "Hallo"; // super.getItem(position);
    }


}
