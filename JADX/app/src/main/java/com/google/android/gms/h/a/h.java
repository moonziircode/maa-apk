package com.google.android.gms.h.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends com.google.android.gms.common.internal.a.a implements com.google.android.gms.common.api.k {
    public static final Parcelable.Creator<h> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f7400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7401b;

    public h(List<String> list, String str) {
        this.f7400a = list;
        this.f7401b = str;
    }

    @Override // com.google.android.gms.common.api.k
    public final Status a() {
        if (this.f7401b != null) {
            return Status.f4932a;
        }
        return Status.e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, this.f7400a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7401b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
