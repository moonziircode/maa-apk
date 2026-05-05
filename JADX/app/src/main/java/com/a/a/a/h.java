package com.a.a.a;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.a.a.g> f3597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InputStream f3599d;
    private final byte[] e;

    public h(int i, List<com.a.a.g> list) {
        this(i, list, -1, null);
    }

    public h(int i, List<com.a.a.g> list, int i2, InputStream inputStream) {
        this.f3596a = i;
        this.f3597b = list;
        this.f3598c = i2;
        this.f3599d = inputStream;
        this.e = null;
    }

    public final int a() {
        return this.f3596a;
    }

    public final List<com.a.a.g> b() {
        return Collections.unmodifiableList(this.f3597b);
    }

    public final int c() {
        return this.f3598c;
    }

    public final InputStream d() {
        InputStream inputStream = this.f3599d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.e != null) {
            return new ByteArrayInputStream(this.e);
        }
        return null;
    }
}
