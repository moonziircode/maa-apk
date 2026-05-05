package com.journeyapps.barcodescanner.a;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10991a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10992b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10993c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10994d = false;
    private boolean e = true;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private a i = a.AUTO;

    public enum a {
        AUTO,
        CONTINUOUS,
        INFINITY,
        MACRO
    }

    public int a() {
        return this.f10991a;
    }

    public void a(int i) {
        this.f10991a = i;
    }

    public boolean b() {
        return this.f10992b;
    }

    public boolean c() {
        return this.f10993c;
    }

    public boolean d() {
        return this.g;
    }

    public boolean e() {
        return this.f10994d;
    }

    public boolean f() {
        return this.e;
    }

    public a g() {
        return this.i;
    }

    public boolean h() {
        return this.h;
    }
}
