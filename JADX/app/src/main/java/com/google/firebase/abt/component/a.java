package com.google.firebase.abt.component;

import android.content.Context;
import com.google.firebase.abt.c;
import com.google.firebase.e.b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, c> f9528a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f9529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<com.google.firebase.analytics.connector.a> f9530c;

    protected a(Context context, b<com.google.firebase.analytics.connector.a> bVar) {
        this.f9529b = context;
        this.f9530c = bVar;
    }

    public synchronized c a(String str) {
        if (!this.f9528a.containsKey(str)) {
            this.f9528a.put(str, b(str));
        }
        return this.f9528a.get(str);
    }

    protected c b(String str) {
        return new c(this.f9529b, this.f9530c, str);
    }
}
