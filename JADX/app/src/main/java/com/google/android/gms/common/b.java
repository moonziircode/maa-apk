package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.google.android.gms.common.internal.a.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PendingIntent f5069d;
    private final String e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5066a = new b(0);
    public static final Parcelable.Creator<b> CREATOR = new o();

    b(int i, int i2, PendingIntent pendingIntent, String str) {
        this.f5067b = i;
        this.f5068c = i2;
        this.f5069d = pendingIntent;
        this.e = str;
    }

    public b(int i) {
        this(i, null, null);
    }

    public b(int i, PendingIntent pendingIntent) {
        this(i, pendingIntent, null);
    }

    public b(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str);
    }

    public final boolean a() {
        return (this.f5068c == 0 || this.f5069d == null) ? false : true;
    }

    public final boolean b() {
        return this.f5068c == 0;
    }

    public final int c() {
        return this.f5068c;
    }

    public final PendingIntent d() {
        return this.f5069d;
    }

    public final String e() {
        return this.e;
    }

    static String a(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    default:
                        StringBuilder sb = new StringBuilder(31);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5068c == bVar.f5068c && com.google.android.gms.common.internal.p.a(this.f5069d, bVar.f5069d) && com.google.android.gms.common.internal.p.a(this.e, bVar.e);
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.a(Integer.valueOf(this.f5068c), this.f5069d, this.e);
    }

    public final String toString() {
        return com.google.android.gms.common.internal.p.a(this).a("statusCode", a(this.f5068c)).a("resolution", this.f5069d).a("message", this.e).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f5067b);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, c());
        com.google.android.gms.common.internal.a.c.a(parcel, 3, (Parcelable) d(), i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, e(), false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
