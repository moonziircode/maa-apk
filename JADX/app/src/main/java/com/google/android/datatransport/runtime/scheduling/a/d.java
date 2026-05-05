package com.google.android.datatransport.runtime.scheduling.a;

import com.google.android.datatransport.runtime.scheduling.a.a;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final d f4789a = f().a(10485760L).a(200).b(ModuleDescriptor.MODULE_VERSION).b(604800000L).c(81920).a();

    abstract long a();

    abstract int b();

    abstract int c();

    abstract long d();

    abstract int e();

    d() {
    }

    static a f() {
        return new a.C0121a();
    }

    static abstract class a {
        abstract a a(int i);

        abstract a a(long j);

        abstract d a();

        abstract a b(int i);

        abstract a b(long j);

        abstract a c(int i);

        a() {
        }
    }
}
