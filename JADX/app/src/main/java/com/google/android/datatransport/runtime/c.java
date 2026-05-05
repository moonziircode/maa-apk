package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.m;
import com.karumi.dexter.BuildConfig;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class c extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f4741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.d f4742c;

    private c(String str, byte[] bArr, com.google.android.datatransport.d dVar) {
        this.f4740a = str;
        this.f4741b = bArr;
        this.f4742c = dVar;
    }

    @Override // com.google.android.datatransport.runtime.m
    public String a() {
        return this.f4740a;
    }

    @Override // com.google.android.datatransport.runtime.m
    public byte[] b() {
        return this.f4741b;
    }

    @Override // com.google.android.datatransport.runtime.m
    public com.google.android.datatransport.d c() {
        return this.f4742c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f4740a.equals(mVar.a())) {
            if (Arrays.equals(this.f4741b, mVar instanceof c ? ((c) mVar).f4741b : mVar.b()) && this.f4742c.equals(mVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f4740a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f4741b)) * 1000003) ^ this.f4742c.hashCode();
    }

    static final class a extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f4744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.datatransport.d f4745c;

        a() {
        }

        @Override // com.google.android.datatransport.runtime.m.a
        public m.a a(String str) {
            Objects.requireNonNull(str, "Null backendName");
            this.f4743a = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.m.a
        public m.a a(byte[] bArr) {
            this.f4744b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.m.a
        public m.a a(com.google.android.datatransport.d dVar) {
            Objects.requireNonNull(dVar, "Null priority");
            this.f4745c = dVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.m.a
        public m a() {
            String str = this.f4743a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " backendName";
            }
            if (this.f4745c == null) {
                str2 = str2 + " priority";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new c(this.f4743a, this.f4744b, this.f4745c);
        }
    }
}
