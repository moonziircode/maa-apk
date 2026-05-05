package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends com.google.android.gms.common.internal.a.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4931b;

    Scope(int i, String str) {
        com.google.android.gms.common.internal.q.a(str, (Object) "scopeUri must not be null or empty");
        this.f4930a = i;
        this.f4931b = str;
    }

    public Scope(String str) {
        this(1, str);
    }

    public final String a() {
        return this.f4931b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f4931b.equals(((Scope) obj).f4931b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4931b.hashCode();
    }

    public final String toString() {
        return this.f4931b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f4930a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, a(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
