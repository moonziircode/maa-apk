package com.google.firebase.perf.e;

/* JADX INFO: loaded from: classes2.dex */
public enum f {
    TERABYTES(1099511627776L) { // from class: com.google.firebase.perf.e.f.1
    },
    GIGABYTES(1073741824) { // from class: com.google.firebase.perf.e.f.2
    },
    MEGABYTES(1048576) { // from class: com.google.firebase.perf.e.f.3
    },
    KILOBYTES(1024) { // from class: com.google.firebase.perf.e.f.4
    },
    BYTES(1) { // from class: com.google.firebase.perf.e.f.5
    };

    long f;

    f(long j) {
        this.f = j;
    }

    public long a(long j) {
        return (j * this.f) / KILOBYTES.f;
    }
}
