package com.google.mlkit.vision.barcode;

import com.google.android.gms.common.internal.p;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f10888b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f10889a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Executor f10890b;

        public c a() {
            return new c(this.f10889a, this.f10890b, null);
        }
    }

    /* synthetic */ c(int i, Executor executor, e eVar) {
        this.f10887a = i;
        this.f10888b = executor;
    }

    public final int a() {
        return this.f10887a;
    }

    public final Executor b() {
        return this.f10888b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof c) && this.f10887a == ((c) obj).f10887a;
    }

    public int hashCode() {
        return p.a(Integer.valueOf(this.f10887a));
    }
}
