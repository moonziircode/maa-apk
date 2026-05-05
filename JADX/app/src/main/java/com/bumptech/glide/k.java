package com.bumptech.glide;

import com.bumptech.glide.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class k<CHILD extends k<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bumptech.glide.f.b.e<? super TranscodeType> f3927a = com.bumptech.glide.f.b.c.a();

    private CHILD c() {
        return this;
    }

    public final CHILD a(com.bumptech.glide.f.b.e<? super TranscodeType> eVar) {
        this.f3927a = (com.bumptech.glide.f.b.e) com.bumptech.glide.h.j.a(eVar);
        return (CHILD) c();
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    final com.bumptech.glide.f.b.e<? super TranscodeType> b() {
        return this.f3927a;
    }
}
