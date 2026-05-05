package com.google.firebase.messaging.a;

import com.google.android.gms.f.g.k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f10215a = new a().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.messaging.a.a f10216b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.firebase.messaging.a.a f10217a = null;

        a() {
        }

        public a a(com.google.firebase.messaging.a.a aVar) {
            this.f10217a = aVar;
            return this;
        }

        public b a() {
            return new b(this.f10217a);
        }
    }

    b(com.google.firebase.messaging.a.a aVar) {
        this.f10216b = aVar;
    }

    public static a b() {
        return new a();
    }

    public byte[] a() {
        return k.a(this);
    }

    public com.google.firebase.messaging.a.a c() {
        return this.f10216b;
    }
}
