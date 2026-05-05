package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k<S> extends p<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d<S> f8488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f8489b;

    static <T> k<T> a(d<T> dVar, a aVar) {
        k<T> kVar = new k<>();
        Bundle bundle = new Bundle();
        bundle.putParcelable("DATE_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        kVar.setArguments(bundle);
        return kVar;
    }

    @Override // androidx.fragment.app.e
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f8488a);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f8489b);
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f8488a = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f8489b = (a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f8488a.a(layoutInflater, viewGroup, bundle, this.f8489b, new o<S>() { // from class: com.google.android.material.datepicker.k.1
            @Override // com.google.android.material.datepicker.o
            public void a(S s) {
                Iterator<o<S>> it = k.this.e.iterator();
                while (it.hasNext()) {
                    it.next().a(s);
                }
            }
        });
    }
}
