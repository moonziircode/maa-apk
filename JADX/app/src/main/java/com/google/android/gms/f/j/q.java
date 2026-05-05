package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface q {
    public static final q f = new v();
    public static final q g = new o();
    public static final q h = new h("continue");
    public static final q i = new h("break");
    public static final q j = new h("return");
    public static final q k = new g(Boolean.TRUE);
    public static final q l = new g(Boolean.FALSE);
    public static final q m = new u(BuildConfig.FLAVOR);

    q a(String str, et etVar, List<q> list);

    q c();

    Boolean d();

    Double e();

    String f();

    Iterator<q> h();
}
