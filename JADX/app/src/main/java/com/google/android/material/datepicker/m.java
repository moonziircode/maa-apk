package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.a;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class m extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f8495a = s.c().getMaximum(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final l f8496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d<?> f8497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c f8498d;
    final a e;

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    m(l lVar, d<?> dVar, a aVar) {
        this.f8496b = lVar;
        this.f8497c = dVar;
        this.e = aVar;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < this.f8496b.b() || i > b()) {
            return null;
        }
        return Long.valueOf(this.f8496b.a(b(i)));
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f8496b.f8493c;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f8496b.f8494d + a();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i, View view, ViewGroup viewGroup) {
        a(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(a.h.j, viewGroup, false);
        }
        int iA = i - a();
        if (iA < 0 || iA >= this.f8496b.f8494d) {
            textView.setVisibility(8);
            textView.setEnabled(false);
        } else {
            int i2 = iA + 1;
            textView.setTag(this.f8496b);
            textView.setText(String.valueOf(i2));
            long jA = this.f8496b.a(i2);
            if (this.f8496b.f8492b == l.a().f8492b) {
                textView.setContentDescription(e.a(jA));
            } else {
                textView.setContentDescription(e.b(jA));
            }
            textView.setVisibility(0);
            textView.setEnabled(true);
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        if (this.e.a().a(item.longValue())) {
            textView.setEnabled(true);
            Iterator<Long> it = this.f8497c.c().iterator();
            while (it.hasNext()) {
                if (s.a(item.longValue()) == s.a(it.next().longValue())) {
                    this.f8498d.f8447b.a(textView);
                    return textView;
                }
            }
            if (s.b().getTimeInMillis() == item.longValue()) {
                this.f8498d.f8448c.a(textView);
                return textView;
            }
            this.f8498d.f8446a.a(textView);
            return textView;
        }
        textView.setEnabled(false);
        this.f8498d.g.a(textView);
        return textView;
    }

    private void a(Context context) {
        if (this.f8498d == null) {
            this.f8498d = new c(context);
        }
    }

    int a() {
        return this.f8496b.b();
    }

    int b() {
        return (this.f8496b.b() + this.f8496b.f8494d) - 1;
    }

    int b(int i) {
        return (i - this.f8496b.b()) + 1;
    }

    int c(int i) {
        return a() + (i - 1);
    }

    boolean d(int i) {
        return i >= a() && i <= b();
    }

    boolean e(int i) {
        return i % this.f8496b.f8493c == 0;
    }

    boolean f(int i) {
        return (i + 1) % this.f8496b.f8493c == 0;
    }
}
