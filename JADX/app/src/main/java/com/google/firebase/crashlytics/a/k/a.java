package com.google.firebase.crashlytics.a.k;

import android.content.Context;
import com.google.firebase.crashlytics.a.c.g;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10072b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f10073c;

    public a(Context context) {
        this.f10071a = context;
    }

    @Override // com.google.firebase.crashlytics.a.k.b
    public String a() {
        if (!this.f10072b) {
            this.f10073c = g.j(this.f10071a);
            this.f10072b = true;
        }
        String str = this.f10073c;
        if (str != null) {
            return str;
        }
        return null;
    }
}
