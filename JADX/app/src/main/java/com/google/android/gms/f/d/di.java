package com.google.android.gms.f.d;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class di {
    private int A;
    private int B;
    private Field C;
    private Object D;
    private Object E;
    private Object F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dj f5511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f5512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f5513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5514d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private final int[] n;
    private int o;
    private int p;
    private int q = Reader.READ_DONE;
    private int r = Integer.MIN_VALUE;
    private int s = 0;
    private int t = 0;
    private int u = 0;
    private int v = 0;
    private int w = 0;
    private int x;
    private int y;
    private int z;

    di(Class<?> cls, String str, Object[] objArr) {
        this.f5513c = cls;
        dj djVar = new dj(str);
        this.f5511a = djVar;
        this.f5512b = objArr;
        this.f5514d = djVar.b();
        int iB = djVar.b();
        this.e = iB;
        if (iB == 0) {
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.l = 0;
            this.k = 0;
            this.m = 0;
            this.n = null;
            return;
        }
        int iB2 = djVar.b();
        this.f = iB2;
        int iB3 = djVar.b();
        this.g = iB3;
        this.h = djVar.b();
        this.i = djVar.b();
        this.l = djVar.b();
        this.k = djVar.b();
        this.j = djVar.b();
        this.m = djVar.b();
        int iB4 = djVar.b();
        this.n = iB4 != 0 ? new int[iB4] : null;
        this.o = (iB2 << 1) + iB3;
    }

    private static Field a(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    private final Object p() {
        Object[] objArr = this.f5512b;
        int i = this.o;
        this.o = i + 1;
        return objArr[i];
    }

    private final boolean q() {
        return (this.f5514d & 1) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean a() {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.di.a():boolean");
    }

    final int b() {
        return this.x;
    }

    final int c() {
        return this.z;
    }

    final boolean d() {
        return this.z > be.MAP.a();
    }

    final Field e() {
        int i = this.A << 1;
        Object obj = this.f5512b[i];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldA = a(this.f5513c, (String) obj);
        this.f5512b[i] = fieldA;
        return fieldA;
    }

    final Field f() {
        int i = (this.A << 1) + 1;
        Object obj = this.f5512b[i];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldA = a(this.f5513c, (String) obj);
        this.f5512b[i] = fieldA;
        return fieldA;
    }

    final Field g() {
        return this.C;
    }

    final boolean h() {
        return q() && this.z <= be.GROUP.a();
    }

    final Field i() {
        int i = (this.f << 1) + (this.B / 32);
        Object obj = this.f5512b[i];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldA = a(this.f5513c, (String) obj);
        this.f5512b[i] = fieldA;
        return fieldA;
    }

    final int j() {
        return this.B % 32;
    }

    final boolean k() {
        return (this.y & 256) != 0;
    }

    final boolean l() {
        return (this.y & 512) != 0;
    }

    final Object m() {
        return this.D;
    }

    final Object n() {
        return this.E;
    }

    final Object o() {
        return this.F;
    }
}
