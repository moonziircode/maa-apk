package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.a;
import com.google.android.material.datepicker.h;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class t extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h<?> f8511a;

    public static class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final TextView f8514a;

        a(TextView textView) {
            super(textView);
            this.f8514a = textView;
        }
    }

    t(h<?> hVar) {
        this.f8511a = hVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(a.h.o, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        int iB = b(i);
        String string = aVar.f8514a.getContext().getString(a.j.n);
        aVar.f8514a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iB)));
        aVar.f8514a.setContentDescription(String.format(string, Integer.valueOf(iB)));
        c cVarD = this.f8511a.d();
        Calendar calendarB = s.b();
        b bVar = calendarB.get(1) == iB ? cVarD.f : cVarD.f8449d;
        Iterator<Long> it = this.f8511a.c().c().iterator();
        while (it.hasNext()) {
            calendarB.setTimeInMillis(it.next().longValue());
            if (calendarB.get(1) == iB) {
                bVar = cVarD.e;
            }
        }
        bVar.a(aVar.f8514a);
        aVar.f8514a.setOnClickListener(c(iB));
    }

    private View.OnClickListener c(final int i) {
        return new View.OnClickListener() { // from class: com.google.android.material.datepicker.t.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                t.this.f8511a.a(t.this.f8511a.b().a(l.a(i, t.this.f8511a.a().f8491a)));
                t.this.f8511a.a(h.a.DAY);
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f8511a.b().f();
    }

    int a(int i) {
        return i - this.f8511a.b().b().f8492b;
    }

    int b(int i) {
        return this.f8511a.b().b().f8492b + i;
    }
}
