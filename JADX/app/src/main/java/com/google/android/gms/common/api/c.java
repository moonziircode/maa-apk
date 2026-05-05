package com.google.android.gms.common.api;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.b.a<com.google.android.gms.common.api.internal.b<?>, com.google.android.gms.common.b> f4941a;

    public c(androidx.b.a<com.google.android.gms.common.api.internal.b<?>, com.google.android.gms.common.b> aVar) {
        this.f4941a = aVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (com.google.android.gms.common.api.internal.b<?> bVar : this.f4941a.keySet()) {
            com.google.android.gms.common.b bVar2 = (com.google.android.gms.common.b) com.google.android.gms.common.internal.q.a(this.f4941a.get(bVar));
            if (bVar2.b()) {
                z = false;
            }
            String strA = bVar.a();
            String strValueOf = String.valueOf(bVar2);
            StringBuilder sb = new StringBuilder(String.valueOf(strA).length() + 2 + String.valueOf(strValueOf).length());
            sb.append(strA);
            sb.append(": ");
            sb.append(strValueOf);
            arrayList.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        if (z) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }
}
