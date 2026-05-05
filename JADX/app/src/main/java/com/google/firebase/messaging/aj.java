package com.google.firebase.messaging;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.messaging.b;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class aj extends com.google.android.gms.common.internal.a.a {
    public static final Parcelable.Creator<aj> CREATOR = new ak();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f10234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f10235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f10236c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f10238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f10239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f10240d;
        private final String e;
        private final String[] f;
        private final String g;
        private final String h;
        private final String i;
        private final String j;
        private final String k;
        private final String l;
        private final String m;
        private final Uri n;
        private final String o;
        private final Integer p;
        private final Integer q;
        private final Integer r;
        private final int[] s;
        private final Long t;
        private final boolean u;
        private final boolean v;
        private final boolean w;
        private final boolean x;
        private final boolean y;
        private final long[] z;

        private a(ai aiVar) {
            this.f10237a = aiVar.a("gcm.n.title");
            this.f10238b = aiVar.e("gcm.n.title");
            this.f10239c = a(aiVar, "gcm.n.title");
            this.f10240d = aiVar.a("gcm.n.body");
            this.e = aiVar.e("gcm.n.body");
            this.f = a(aiVar, "gcm.n.body");
            this.g = aiVar.a("gcm.n.icon");
            this.i = aiVar.e();
            this.j = aiVar.a("gcm.n.tag");
            this.k = aiVar.a("gcm.n.color");
            this.l = aiVar.a("gcm.n.click_action");
            this.m = aiVar.a("gcm.n.android_channel_id");
            this.n = aiVar.d();
            this.h = aiVar.a("gcm.n.image");
            this.o = aiVar.a("gcm.n.ticker");
            this.p = aiVar.c("gcm.n.notification_priority");
            this.q = aiVar.c("gcm.n.visibility");
            this.r = aiVar.c("gcm.n.notification_count");
            this.u = aiVar.b("gcm.n.sticky");
            this.v = aiVar.b("gcm.n.local_only");
            this.w = aiVar.b("gcm.n.default_sound");
            this.x = aiVar.b("gcm.n.default_vibrate_timings");
            this.y = aiVar.b("gcm.n.default_light_settings");
            this.t = aiVar.d("gcm.n.event_time");
            this.s = aiVar.g();
            this.z = aiVar.f();
        }

        private static String[] a(ai aiVar, String str) {
            Object[] objArrF = aiVar.f(str);
            if (objArrF == null) {
                return null;
            }
            String[] strArr = new String[objArrF.length];
            for (int i = 0; i < objArrF.length; i++) {
                strArr[i] = String.valueOf(objArrF[i]);
            }
            return strArr;
        }

        public String a() {
            return this.f10237a;
        }

        public String b() {
            return this.f10240d;
        }
    }

    public aj(Bundle bundle) {
        this.f10234a = bundle;
    }

    public Map<String, String> a() {
        if (this.f10235b == null) {
            this.f10235b = b.a.a(this.f10234a);
        }
        return this.f10235b;
    }

    public a b() {
        if (this.f10236c == null && ai.a(this.f10234a)) {
            this.f10236c = new a(new ai(this.f10234a));
        }
        return this.f10236c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ak.a(this, parcel, i);
    }
}
