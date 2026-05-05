package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class f extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<f> CREATOR = new ah();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f5166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f5169d;
    private final int e;

    f(r rVar, boolean z, boolean z2, int[] iArr, int i) {
        this.f5166a = rVar;
        this.f5167b = z;
        this.f5168c = z2;
        this.f5169d = iArr;
        this.e = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, (Parcelable) this.f5166a, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f5167b);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f5168c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.f5169d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.e);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
