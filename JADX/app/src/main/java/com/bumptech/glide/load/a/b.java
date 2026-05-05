package com.bumptech.glide.load.a;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.load.a.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetManager f3945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f3946c;

    protected abstract T a(AssetManager assetManager, String str) throws IOException;

    protected abstract void a(T t) throws IOException;

    @Override // com.bumptech.glide.load.a.d
    public void c() {
    }

    public b(AssetManager assetManager, String str) {
        this.f3945b = assetManager;
        this.f3944a = str;
    }

    @Override // com.bumptech.glide.load.a.d
    public void a(com.bumptech.glide.f fVar, d.a<? super T> aVar) {
        try {
            T tA = a(this.f3945b, this.f3944a);
            this.f3946c = tA;
            aVar.a(tA);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            aVar.a((Exception) e);
        }
    }

    @Override // com.bumptech.glide.load.a.d
    public void b() {
        T t = this.f3946c;
        if (t == null) {
            return;
        }
        try {
            a(t);
        } catch (IOException unused) {
        }
    }

    @Override // com.bumptech.glide.load.a.d
    public com.bumptech.glide.load.a d() {
        return com.bumptech.glide.load.a.LOCAL;
    }
}
