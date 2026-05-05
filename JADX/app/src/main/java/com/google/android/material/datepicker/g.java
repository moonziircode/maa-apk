package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.a;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class g extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f8451d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f8452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8454c;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    static {
        f8451d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public g() {
        Calendar calendarC = s.c();
        this.f8452a = calendarC;
        this.f8453b = calendarC.getMaximum(7);
        this.f8454c = calendarC.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i) {
        if (i >= this.f8453b) {
            return null;
        }
        return Integer.valueOf(b(i));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f8453b;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(a.h.k, viewGroup, false);
        }
        this.f8452a.set(7, b(i));
        textView.setText(this.f8452a.getDisplayName(7, f8451d, Locale.getDefault()));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(a.j.m), this.f8452a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    private int b(int i) {
        int i2 = i + this.f8454c;
        int i3 = this.f8453b;
        return i2 > i3 ? i2 - i3 : i2;
    }
}
