package com.google.android.gms.c;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.a.a.a.k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.common.util.i;
import com.google.android.gms.f.d.de;
import com.google.android.gms.f.d.fl;
import com.google.android.gms.f.d.gi;
import com.google.android.gms.f.d.gl;
import com.google.android.gms.f.d.gr;
import com.google.android.gms.f.d.gt;
import java.util.ArrayList;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final com.google.android.gms.common.api.a<a.d.C0128d> f4910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a.g<gl> f4911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a.AbstractC0126a<gl, a.d.C0128d> f4912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.gms.g.a[] f4913d;
    private static final String[] e;
    private static final byte[][] f;
    private final Context g;
    private final String h;
    private final int i;
    private String j;
    private int k;
    private String l;
    private final boolean n;
    private fl.v.b o;
    private final com.google.android.gms.c.c p;
    private final com.google.android.gms.common.util.f q;
    private final b s;
    private String m = null;
    private d r = new d();

    /* JADX INFO: renamed from: com.google.android.gms.c.a$a, reason: collision with other inner class name */
    public class C0124a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f4917d;
        private fl.v.b e;
        private final c f;
        private ArrayList<Integer> g;
        private ArrayList<String> h;
        private ArrayList<Integer> i;
        private ArrayList<com.google.android.gms.g.a> j;
        private ArrayList<byte[]> k;
        private boolean l;
        private final gi m;
        private boolean n;

        private C0124a(a aVar, byte[] bArr) {
            this(bArr, (c) null);
        }

        private C0124a(byte[] bArr, c cVar) {
            this.f4914a = a.this.k;
            this.f4915b = a.this.j;
            this.f4916c = a.this.l;
            this.f4917d = null;
            this.e = a.this.o;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
            this.l = true;
            gi giVar = new gi();
            this.m = giVar;
            this.n = false;
            this.f4916c = a.this.l;
            this.f4917d = null;
            giVar.i = com.google.android.gms.f.d.b.a(a.this.g);
            giVar.f5659c = a.this.q.a();
            giVar.f5660d = a.this.q.b();
            d unused = a.this.r;
            giVar.g = TimeZone.getDefault().getOffset(giVar.f5659c) / k.DEFAULT_IMAGE_TIMEOUT_MS;
            if (bArr != null) {
                giVar.f = bArr;
            }
            this.f = null;
        }

        /* synthetic */ C0124a(a aVar, byte[] bArr, com.google.android.gms.c.b bVar) {
            this(aVar, bArr);
        }

        public void a() {
            if (this.n) {
                throw new IllegalStateException("do not reuse LogEventBuilder");
            }
            this.n = true;
            f fVar = new f(new gt(a.this.h, a.this.i, this.f4914a, this.f4915b, this.f4916c, this.f4917d, a.this.n, this.e), this.m, null, null, a.a((ArrayList) null), null, a.a((ArrayList) null), null, null, this.l);
            if (a.this.s.a(fVar)) {
                a.this.p.a(fVar);
            } else {
                h.a(Status.f4932a, null);
            }
        }
    }

    public interface b {
        boolean a(f fVar);
    }

    public interface c {
        byte[] a();
    }

    public static class d {
    }

    static {
        a.g<gl> gVar = new a.g<>();
        f4911b = gVar;
        com.google.android.gms.c.b bVar = new com.google.android.gms.c.b();
        f4912c = bVar;
        f4910a = new com.google.android.gms.common.api.a<>("ClearcutLogger.API", bVar, gVar);
        f4913d = new com.google.android.gms.g.a[0];
        e = new String[0];
        f = new byte[0][];
    }

    private a(Context context, int i, String str, String str2, String str3, boolean z, com.google.android.gms.c.c cVar, com.google.android.gms.common.util.f fVar, d dVar, b bVar) {
        this.k = -1;
        this.o = fl.v.b.DEFAULT;
        this.g = context;
        this.h = context.getPackageName();
        this.i = a(context);
        this.k = -1;
        this.j = str;
        this.l = str2;
        this.n = z;
        this.p = cVar;
        this.q = fVar;
        this.o = fl.v.b.DEFAULT;
        this.s = bVar;
        if (z) {
            q.b(str2 == null, "can't be anonymous with an upload account");
        }
    }

    private static int a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.wtf("ClearcutLogger", "This can't happen.", e2);
            return 0;
        }
    }

    public static a a(Context context, String str) {
        return new a(context, -1, str, null, null, true, de.a(context), i.d(), null, new gr(context));
    }

    static /* synthetic */ int[] a(ArrayList arrayList) {
        return b((ArrayList<Integer>) null);
    }

    private static int[] b(ArrayList<Integer> arrayList) {
        if (arrayList == null) {
            return null;
        }
        int[] iArr = new int[arrayList.size()];
        ArrayList<Integer> arrayList2 = arrayList;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            Integer num = arrayList2.get(i);
            i++;
            iArr[i2] = num.intValue();
            i2++;
        }
        return iArr;
    }

    public final C0124a a(byte[] bArr) {
        return new C0124a(this, bArr, (com.google.android.gms.c.b) null);
    }
}
