package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.l;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f5195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5196b;

    public s(Context context) {
        q.a(context);
        Resources resources = context.getResources();
        this.f5195a = resources;
        this.f5196b = resources.getResourcePackageName(l.a.f5214a);
    }

    public String a(String str) {
        int identifier = this.f5195a.getIdentifier(str, "string", this.f5196b);
        if (identifier == 0) {
            return null;
        }
        return this.f5195a.getString(identifier);
    }
}
