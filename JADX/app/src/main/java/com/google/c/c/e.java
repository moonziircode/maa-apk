package com.google.c.c;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<byte[]> f9230d;
    private final String e;
    private Integer f;
    private Integer g;
    private Object h;
    private final int i;
    private final int j;

    public e(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public e(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2) {
        this.f9227a = bArr;
        this.f9228b = bArr == null ? 0 : bArr.length * 8;
        this.f9229c = str;
        this.f9230d = list;
        this.e = str2;
        this.i = i2;
        this.j = i;
    }

    public byte[] a() {
        return this.f9227a;
    }

    public int b() {
        return this.f9228b;
    }

    public void a(int i) {
        this.f9228b = i;
    }

    public String c() {
        return this.f9229c;
    }

    public List<byte[]> d() {
        return this.f9230d;
    }

    public String e() {
        return this.e;
    }

    public void a(Integer num) {
        this.f = num;
    }

    public void b(Integer num) {
        this.g = num;
    }

    public Object f() {
        return this.h;
    }

    public void a(Object obj) {
        this.h = obj;
    }

    public boolean g() {
        return this.i >= 0 && this.j >= 0;
    }

    public int h() {
        return this.i;
    }

    public int i() {
        return this.j;
    }
}
