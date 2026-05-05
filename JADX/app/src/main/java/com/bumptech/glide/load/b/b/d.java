package com.bumptech.glide.load.b.b;

import com.bumptech.glide.load.b.b.a;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d implements a.InterfaceC0100a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4022b;

    public interface a {
        File a();
    }

    public d(a aVar, long j) {
        this.f4021a = j;
        this.f4022b = aVar;
    }

    @Override // com.bumptech.glide.load.b.b.a.InterfaceC0100a
    public com.bumptech.glide.load.b.b.a a() {
        File fileA = this.f4022b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.mkdirs() || (fileA.exists() && fileA.isDirectory())) {
            return e.a(fileA, this.f4021a);
        }
        return null;
    }
}
