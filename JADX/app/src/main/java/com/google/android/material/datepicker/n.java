package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.g.v;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.a;
import com.google.android.material.datepicker.h;

/* JADX INFO: loaded from: classes.dex */
class n extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.material.datepicker.a f8499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d<?> f8500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h.b f8501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8502d;

    n(Context context, d<?> dVar, com.google.android.material.datepicker.a aVar, h.b bVar) {
        l lVarB = aVar.b();
        l lVarC = aVar.c();
        l lVarD = aVar.d();
        if (lVarB.compareTo(lVarD) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (lVarD.compareTo(lVarC) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f8502d = (m.f8495a * h.a(context)) + (i.a(context) ? h.a(context) : 0);
        this.f8499a = aVar;
        this.f8500b = dVar;
        this.f8501c = bVar;
        setHasStableIds(true);
    }

    public static class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final TextView f8505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final MaterialCalendarGridView f8506b;

        a(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(a.f.m);
            this.f8505a = textView;
            v.c((View) textView, true);
            this.f8506b = (MaterialCalendarGridView) linearLayout.findViewById(a.f.i);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(a.h.m, viewGroup, false);
        if (i.a(viewGroup.getContext())) {
            linearLayout.setLayoutParams(new RecyclerView.j(-1, this.f8502d));
            return new a(linearLayout, true);
        }
        return new a(linearLayout, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        l lVarB = this.f8499a.b().b(i);
        aVar.f8505a.setText(lVarB.d());
        final MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.f8506b.findViewById(a.f.i);
        if (materialCalendarGridView.getAdapter() != null && lVarB.equals(materialCalendarGridView.getAdapter().f8496b)) {
            materialCalendarGridView.getAdapter().notifyDataSetChanged();
        } else {
            m mVar = new m(lVarB, this.f8500b, this.f8499a);
            materialCalendarGridView.setNumColumns(lVarB.f8493c);
            materialCalendarGridView.setAdapter((ListAdapter) mVar);
        }
        materialCalendarGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.google.android.material.datepicker.n.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                if (materialCalendarGridView.getAdapter().d(i2)) {
                    n.this.f8501c.a(materialCalendarGridView.getAdapter().getItem(i2).longValue());
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public long getItemId(int i) {
        return this.f8499a.b().b(i).c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f8499a.e();
    }

    CharSequence a(int i) {
        return b(i).d();
    }

    l b(int i) {
        return this.f8499a.b().b(i);
    }

    int a(l lVar) {
        return this.f8499a.b().b(lVar);
    }
}
