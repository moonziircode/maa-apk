package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public abstract Context a();

    public abstract com.google.android.datatransport.runtime.e.a b();

    public abstract com.google.android.datatransport.runtime.e.a c();

    public abstract String d();

    public static h a(Context context, com.google.android.datatransport.runtime.e.a aVar, com.google.android.datatransport.runtime.e.a aVar2, String str) {
        return new c(context, aVar, aVar2, str);
    }
}
