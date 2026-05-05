package com.bumptech.glide.load.b.b;

import androidx.core.f.e;
import com.bumptech.glide.h.a.a;
import com.bumptech.glide.h.k;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.h.g<com.bumptech.glide.load.g, String> f4039a = new com.bumptech.glide.h.g<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a<a> f4040b = com.bumptech.glide.h.a.a.a(10, new a.InterfaceC0097a<a>() { // from class: com.bumptech.glide.load.b.b.j.1
        @Override // com.bumptech.glide.h.a.a.InterfaceC0097a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            try {
                return new a(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    });

    public String a(com.bumptech.glide.load.g gVar) {
        String strB;
        synchronized (this.f4039a) {
            strB = this.f4039a.b(gVar);
        }
        if (strB == null) {
            strB = b(gVar);
        }
        synchronized (this.f4039a) {
            this.f4039a.b(gVar, strB);
        }
        return strB;
    }

    private String b(com.bumptech.glide.load.g gVar) {
        a aVar = (a) com.bumptech.glide.h.j.a(this.f4040b.a());
        try {
            gVar.a(aVar.f4042a);
            return k.a(aVar.f4042a.digest());
        } finally {
            this.f4040b.a(aVar);
        }
    }

    private static final class a implements a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f4042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.h.a.c f4043b = com.bumptech.glide.h.a.c.a();

        a(MessageDigest messageDigest) {
            this.f4042a = messageDigest;
        }

        @Override // com.bumptech.glide.h.a.a.c
        public com.bumptech.glide.h.a.c e_() {
            return this.f4043b;
        }
    }
}
