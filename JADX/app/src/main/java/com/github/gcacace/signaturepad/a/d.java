package com.github.gcacace.signaturepad.a;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Character f4583a = 'c';

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Character f4584b = 'M';

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f4585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f4586d;
    private final e e;
    private e f;

    public d(e eVar, Integer num) {
        this.f4586d = num;
        this.e = eVar;
        this.f = eVar;
        StringBuilder sb = new StringBuilder();
        this.f4585c = sb;
        sb.append(f4583a);
    }

    public final Integer a() {
        return this.f4586d;
    }

    public final e b() {
        return this.f;
    }

    public d a(e eVar, e eVar2, e eVar3) {
        this.f4585c.append(b(eVar, eVar2, eVar3));
        this.f = eVar3;
        return this;
    }

    public String toString() {
        return "<path stroke-width=\"" + this.f4586d + "\" d=\"" + f4584b + this.e + ((CharSequence) this.f4585c) + "\"/>";
    }

    private String b(e eVar, e eVar2, e eVar3) {
        String str = eVar.a(this.f) + " " + eVar2.a(this.f) + " " + eVar3.a(this.f) + " ";
        return "c0 0 0 0 0 0".equals(str) ? BuildConfig.FLAVOR : str;
    }
}
