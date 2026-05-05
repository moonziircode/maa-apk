package com.google.android.gms.d;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<a> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Intent f5262a;

    public a(Intent intent) {
        this.f5262a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, (Parcelable) this.f5262a, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    public final Intent a() {
        return this.f5262a;
    }
}
