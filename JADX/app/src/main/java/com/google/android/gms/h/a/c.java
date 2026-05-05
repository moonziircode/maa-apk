package com.google.android.gms.h.a;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class c extends com.google.android.gms.common.internal.a.a implements com.google.android.gms.common.api.k {
    public static final Parcelable.Creator<c> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Intent f7399c;

    c(int i, int i2, Intent intent) {
        this.f7397a = i;
        this.f7398b = i2;
        this.f7399c = intent;
    }

    public c() {
        this(0, null);
    }

    private c(int i, Intent intent) {
        this(2, 0, null);
    }

    @Override // com.google.android.gms.common.api.k
    public final Status a() {
        if (this.f7398b == 0) {
            return Status.f4932a;
        }
        return Status.e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f7397a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7398b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, (Parcelable) this.f7399c, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
