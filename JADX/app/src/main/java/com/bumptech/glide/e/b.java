package com.bumptech.glide.e;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f3808a = new ArrayList();

    public synchronized List<ImageHeaderParser> a() {
        return this.f3808a;
    }

    public synchronized void a(ImageHeaderParser imageHeaderParser) {
        this.f3808a.add(imageHeaderParser);
    }
}
