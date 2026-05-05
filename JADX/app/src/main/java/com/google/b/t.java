package com.google.b;

import com.google.b.aa;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class t implements Comparable<t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f9096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f9097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f9098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9099d;
    private final Field e;
    private final int f;
    private final boolean g;
    private final boolean h;
    private final az i;
    private final Field j;
    private final Class<?> k;
    private final Object l;
    private final aa.e m;

    public int a() {
        return this.f9099d;
    }

    public Field b() {
        return this.f9096a;
    }

    public v c() {
        return this.f9097b;
    }

    public az d() {
        return this.i;
    }

    public aa.e e() {
        return this.m;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(t tVar) {
        return this.f9099d - tVar.f9099d;
    }

    public Field f() {
        return this.e;
    }

    public Object g() {
        return this.l;
    }

    public int h() {
        return this.f;
    }

    public boolean i() {
        return this.g;
    }

    public boolean j() {
        return this.h;
    }

    public Field k() {
        return this.j;
    }

    /* JADX INFO: renamed from: com.google.b.t$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9100a;

        static {
            int[] iArr = new int[v.values().length];
            f9100a = iArr;
            try {
                iArr[v.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9100a[v.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9100a[v.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9100a[v.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Class<?> l() {
        int i = AnonymousClass1.f9100a[this.f9097b.ordinal()];
        if (i == 1 || i == 2) {
            Field field = this.f9096a;
            return field != null ? field.getType() : this.k;
        }
        if (i == 3 || i == 4) {
            return this.f9098c;
        }
        return null;
    }
}
