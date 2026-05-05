package com.google.firebase.perf.session;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.e.g;
import com.google.firebase.perf.f.r;
import com.google.firebase.perf.f.t;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.google.firebase.perf.session.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f10536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10537c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static a a() {
        a aVar = new a(UUID.randomUUID().toString().replaceAll("\\-", BuildConfig.FLAVOR), new com.google.firebase.perf.e.a());
        aVar.a(h());
        return aVar;
    }

    public a(String str, com.google.firebase.perf.e.a aVar) {
        this.f10537c = false;
        this.f10535a = str;
        this.f10536b = aVar.a();
    }

    private a(Parcel parcel) {
        this.f10537c = false;
        this.f10535a = parcel.readString();
        this.f10537c = parcel.readByte() != 0;
        this.f10536b = (g) parcel.readParcelable(g.class.getClassLoader());
    }

    public String b() {
        return this.f10535a;
    }

    public g c() {
        return this.f10536b;
    }

    public void a(boolean z) {
        this.f10537c = z;
    }

    public boolean d() {
        return this.f10537c;
    }

    public boolean e() {
        return this.f10537c;
    }

    public boolean f() {
        return TimeUnit.MICROSECONDS.toMinutes(this.f10536b.c()) > com.google.firebase.perf.config.a.a().m();
    }

    public r g() {
        r.a aVarA = r.b().a(this.f10535a);
        if (this.f10537c) {
            aVarA.a(t.GAUGES_AND_SYSTEM_EVENTS);
        }
        return aVarA.q();
    }

    public static r[] a(List<a> list) {
        if (list.isEmpty()) {
            return null;
        }
        r[] rVarArr = new r[list.size()];
        r rVarG = list.get(0).g();
        boolean z = false;
        for (int i = 1; i < list.size(); i++) {
            r rVarG2 = list.get(i).g();
            if (!z && list.get(i).e()) {
                rVarArr[0] = rVarG2;
                rVarArr[i] = rVarG;
                z = true;
            } else {
                rVarArr[i] = rVarG2;
            }
        }
        if (!z) {
            rVarArr[0] = rVarG;
        }
        return rVarArr;
    }

    public static boolean h() {
        com.google.firebase.perf.config.a aVarA = com.google.firebase.perf.config.a.a();
        return aVarA.b() && Math.random() < ((double) aVarA.h());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10535a);
        parcel.writeByte(this.f10537c ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f10536b, 0);
    }
}
