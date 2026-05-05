package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends com.google.android.gms.common.internal.a.a implements k, ReflectedParcelable {
    private final int h;
    private final int i;
    private final String j;
    private final PendingIntent k;
    private final com.google.android.gms.common.b l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Status f4932a = new Status(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Status f4933b = new Status(14);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Status f4934c = new Status(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Status f4935d = new Status(15);
    public static final Status e = new Status(16);
    private static final Status g = new Status(17);
    public static final Status f = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new r();

    Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this(i, i2, str, pendingIntent, null);
    }

    @Override // com.google.android.gms.common.api.k
    public final Status a() {
        return this;
    }

    Status(int i, int i2, String str, PendingIntent pendingIntent, com.google.android.gms.common.b bVar) {
        this.h = i;
        this.i = i2;
        this.j = str;
        this.k = pendingIntent;
        this.l = bVar;
    }

    public Status(int i) {
        this(i, (String) null);
    }

    public Status(int i, String str) {
        this(1, i, str, null);
    }

    public Status(int i, String str, PendingIntent pendingIntent) {
        this(1, i, str, pendingIntent);
    }

    public Status(com.google.android.gms.common.b bVar, String str) {
        this(bVar, str, 17);
    }

    @Deprecated
    public Status(com.google.android.gms.common.b bVar, String str, int i) {
        this(1, i, str, bVar.d(), bVar);
    }

    public final String b() {
        return this.j;
    }

    public final com.google.android.gms.common.b c() {
        return this.l;
    }

    public final boolean d() {
        return this.k != null;
    }

    public final boolean e() {
        return this.i <= 0;
    }

    public final int f() {
        return this.i;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.a(Integer.valueOf(this.h), Integer.valueOf(this.i), this.j, this.k, this.l);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.h == status.h && this.i == status.i && com.google.android.gms.common.internal.p.a(this.j, status.j) && com.google.android.gms.common.internal.p.a(this.k, status.k) && com.google.android.gms.common.internal.p.a(this.l, status.l);
    }

    public final String g() {
        String str = this.j;
        return str != null ? str : d.getStatusCodeString(this.i);
    }

    public final String toString() {
        return com.google.android.gms.common.internal.p.a(this).a("statusCode", g()).a("resolution", this.k).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, f());
        com.google.android.gms.common.internal.a.c.a(parcel, 2, b(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, (Parcelable) this.k, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, (Parcelable) c(), i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS, this.h);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
