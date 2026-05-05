package com.google.c.f.a.a.a;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
final class b extends f {
    @Override // com.google.c.f.a.a.a.i
    protected int a(int i) {
        return i < 10000 ? i : i - ModuleDescriptor.MODULE_VERSION;
    }

    b(com.google.c.c.a aVar) {
        super(aVar);
    }

    @Override // com.google.c.f.a.a.a.i
    protected void a(StringBuilder sb, int i) {
        if (i < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }
}
