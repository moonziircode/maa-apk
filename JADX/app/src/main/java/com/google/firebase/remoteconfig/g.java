package com.google.firebase.remoteconfig;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10558b;

    private g(a aVar) {
        this.f10557a = aVar.f10559a;
        this.f10558b = aVar.f10560b;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f10559a = 60;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f10560b = com.google.firebase.remoteconfig.internal.c.f10582a;

        public a a(long j) throws IllegalArgumentException {
            if (j < 0) {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j)));
            }
            this.f10559a = j;
            return this;
        }

        public a b(long j) {
            if (j < 0) {
                throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j + " is an invalid argument");
            }
            this.f10560b = j;
            return this;
        }

        public g a() {
            return new g(this);
        }
    }
}
