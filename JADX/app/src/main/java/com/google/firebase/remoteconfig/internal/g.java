package com.google.firebase.remoteconfig.internal;

/* JADX INFO: loaded from: classes2.dex */
public class g implements com.google.firebase.remoteconfig.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.g f10605c;

    private g(long j, int i, com.google.firebase.remoteconfig.g gVar) {
        this.f10603a = j;
        this.f10604b = i;
        this.f10605c = gVar;
    }

    @Override // com.google.firebase.remoteconfig.e
    public int a() {
        return this.f10604b;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f10606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.firebase.remoteconfig.g f10608c;

        private a() {
        }

        public a a(long j) {
            this.f10606a = j;
            return this;
        }

        a a(int i) {
            this.f10607b = i;
            return this;
        }

        a a(com.google.firebase.remoteconfig.g gVar) {
            this.f10608c = gVar;
            return this;
        }

        public g a() {
            return new g(this.f10606a, this.f10607b, this.f10608c);
        }
    }

    static a b() {
        return new a();
    }
}
