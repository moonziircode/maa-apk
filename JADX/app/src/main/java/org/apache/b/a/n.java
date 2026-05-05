package org.apache.b.a;

import java.io.Serializable;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public class n extends ZipException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f18254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient u f18255b;

    public n(a aVar, u uVar) {
        super("unsupported feature " + aVar + " used in entry " + uVar.getName());
        this.f18254a = aVar;
        this.f18255b = uVar;
    }

    public static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f18256a = new a("encryption");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f18257b = new a("compression method");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f18258c = new a("data descriptor");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f18259d;

        private a(String str) {
            this.f18259d = str;
        }

        public String toString() {
            return this.f18259d;
        }
    }
}
