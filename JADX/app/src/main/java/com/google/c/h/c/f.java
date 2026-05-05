package com.google.c.h.c;

import com.google.c.h.a.h;
import com.google.c.h.a.j;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f9491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.c.h.a.f f9492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f9493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9494d = -1;
    private b e;

    public static boolean b(int i) {
        return i >= 0 && i < 8;
    }

    public b a() {
        return this.e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f9491a);
        sb.append("\n ecLevel: ");
        sb.append(this.f9492b);
        sb.append("\n version: ");
        sb.append(this.f9493c);
        sb.append("\n maskPattern: ");
        sb.append(this.f9494d);
        if (this.e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.e);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    public void a(h hVar) {
        this.f9491a = hVar;
    }

    public void a(com.google.c.h.a.f fVar) {
        this.f9492b = fVar;
    }

    public void a(j jVar) {
        this.f9493c = jVar;
    }

    public void a(int i) {
        this.f9494d = i;
    }

    public void a(b bVar) {
        this.e = bVar;
    }
}
