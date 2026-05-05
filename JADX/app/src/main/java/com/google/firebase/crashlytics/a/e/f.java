package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class f extends aa.d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f9896b;

    private f(String str, byte[] bArr) {
        this.f9895a = str;
        this.f9896b = bArr;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.d.b
    public String a() {
        return this.f9895a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.d.b
    public byte[] b() {
        return this.f9896b;
    }

    public String toString() {
        return "File{filename=" + this.f9895a + ", contents=" + Arrays.toString(this.f9896b) + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.d.b)) {
            return false;
        }
        aa.d.b bVar = (aa.d.b) obj;
        if (this.f9895a.equals(bVar.a())) {
            if (Arrays.equals(this.f9896b, bVar instanceof f ? ((f) bVar).f9896b : bVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f9895a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f9896b);
    }

    static final class a extends aa.d.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f9898b;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.d.b.a
        public aa.d.b.a a(String str) {
            Objects.requireNonNull(str, "Null filename");
            this.f9897a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.d.b.a
        public aa.d.b.a a(byte[] bArr) {
            Objects.requireNonNull(bArr, "Null contents");
            this.f9898b = bArr;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.d.b.a
        public aa.d.b a() {
            String str = this.f9897a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " filename";
            }
            if (this.f9898b == null) {
                str2 = str2 + " contents";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new f(this.f9897a, this.f9898b);
        }
    }
}
