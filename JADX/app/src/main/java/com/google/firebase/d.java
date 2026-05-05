package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.common.internal.s;
import com.google.android.gms.common.util.o;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10083d;
    private final String e;
    private final String f;
    private final String g;

    private d(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        q.a(!o.a(str), "ApplicationId must be set.");
        this.f10081b = str;
        this.f10080a = str2;
        this.f10082c = str3;
        this.f10083d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    public static d a(Context context) {
        s sVar = new s(context);
        String strA = sVar.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new d(strA, sVar.a("google_api_key"), sVar.a("firebase_database_url"), sVar.a("ga_trackingId"), sVar.a("gcm_defaultSenderId"), sVar.a("google_storage_bucket"), sVar.a("project_id"));
    }

    public String a() {
        return this.f10080a;
    }

    public String b() {
        return this.f10081b;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return p.a(this.f10081b, dVar.f10081b) && p.a(this.f10080a, dVar.f10080a) && p.a(this.f10082c, dVar.f10082c) && p.a(this.f10083d, dVar.f10083d) && p.a(this.e, dVar.e) && p.a(this.f, dVar.f) && p.a(this.g, dVar.g);
    }

    public int hashCode() {
        return p.a(this.f10081b, this.f10080a, this.f10082c, this.f10083d, this.e, this.f, this.g);
    }

    public String toString() {
        return p.a(this).a("applicationId", this.f10081b).a("apiKey", this.f10080a).a("databaseUrl", this.f10082c).a("gcmSenderId", this.e).a("storageBucket", this.f).a("projectId", this.g).toString();
    }
}
