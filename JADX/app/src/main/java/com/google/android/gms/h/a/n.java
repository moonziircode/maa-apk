package com.google.android.gms.h.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ac;

/* JADX INFO: loaded from: classes.dex */
public final class n extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<n> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.b f7405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ac f7406c;

    n(int i, com.google.android.gms.common.b bVar, ac acVar) {
        this.f7404a = i;
        this.f7405b = bVar;
        this.f7406c = acVar;
    }

    public n(int i) {
        this(new com.google.android.gms.common.b(8, null), null);
    }

    private n(com.google.android.gms.common.b bVar, ac acVar) {
        this(1, bVar, null);
    }

    public final com.google.android.gms.common.b a() {
        return this.f7405b;
    }

    public final ac b() {
        return this.f7406c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f7404a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, (Parcelable) this.f7405b, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, (Parcelable) this.f7406c, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
