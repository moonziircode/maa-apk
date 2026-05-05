package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.f;
import com.karumi.dexter.BuildConfig;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<com.google.android.datatransport.runtime.h> f4713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f4714b;

    private a(Iterable<com.google.android.datatransport.runtime.h> iterable, byte[] bArr) {
        this.f4713a = iterable;
        this.f4714b = bArr;
    }

    @Override // com.google.android.datatransport.runtime.backends.f
    public Iterable<com.google.android.datatransport.runtime.h> a() {
        return this.f4713a;
    }

    @Override // com.google.android.datatransport.runtime.backends.f
    public byte[] b() {
        return this.f4714b;
    }

    public String toString() {
        return "BackendRequest{events=" + this.f4713a + ", extras=" + Arrays.toString(this.f4714b) + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f4713a.equals(fVar.a())) {
            if (Arrays.equals(this.f4714b, fVar instanceof a ? ((a) fVar).f4714b : fVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4713a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f4714b);
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.backends.a$a, reason: collision with other inner class name */
    static final class C0120a extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable<com.google.android.datatransport.runtime.h> f4715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f4716b;

        C0120a() {
        }

        @Override // com.google.android.datatransport.runtime.backends.f.a
        public f.a a(Iterable<com.google.android.datatransport.runtime.h> iterable) {
            Objects.requireNonNull(iterable, "Null events");
            this.f4715a = iterable;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.backends.f.a
        public f.a a(byte[] bArr) {
            this.f4716b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.backends.f.a
        public f a() {
            Iterable<com.google.android.datatransport.runtime.h> iterable = this.f4715a;
            String str = BuildConfig.FLAVOR;
            if (iterable == null) {
                str = BuildConfig.FLAVOR + " events";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new a(this.f4715a, this.f4716b);
        }
    }
}
