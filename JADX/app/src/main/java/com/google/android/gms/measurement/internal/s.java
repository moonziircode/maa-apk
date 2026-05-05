package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class s extends com.google.android.gms.common.internal.a.a implements Iterable<String> {
    public static final Parcelable.Creator<s> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f8182a;

    s(Bundle bundle) {
        this.f8182a = bundle;
    }

    public final int a() {
        return this.f8182a.size();
    }

    final Double a(String str) {
        return Double.valueOf(this.f8182a.getDouble("value"));
    }

    public final Bundle b() {
        return new Bundle(this.f8182a);
    }

    final Long b(String str) {
        return Long.valueOf(this.f8182a.getLong("value"));
    }

    final Object c(String str) {
        return this.f8182a.get(str);
    }

    final String d(String str) {
        return this.f8182a.getString(str);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new r(this);
    }

    public final String toString() {
        return this.f8182a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, b(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
