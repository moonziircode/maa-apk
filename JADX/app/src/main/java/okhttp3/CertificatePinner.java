package okhttp3;

import com.karumi.dexter.BuildConfig;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.ByteString;

/* JADX INFO: renamed from: okhttp3.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0003!\"#B!\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J)\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011H\u0000¢\u0006\u0002\b\u0014J)\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0016\"\u00020\u0017H\u0007¢\u0006\u0002\u0010\u0018J\u001c\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006$"}, d2 = {"Lokhttp3/CertificatePinner;", BuildConfig.FLAVOR, "pins", BuildConfig.FLAVOR, "Lokhttp3/CertificatePinner$Pin;", "certificateChainCleaner", "Lokhttp3/internal/tls/CertificateChainCleaner;", "(Ljava/util/Set;Lokhttp3/internal/tls/CertificateChainCleaner;)V", "getCertificateChainCleaner$okhttp", "()Lokhttp3/internal/tls/CertificateChainCleaner;", "getPins", "()Ljava/util/Set;", "check", BuildConfig.FLAVOR, "hostname", BuildConfig.FLAVOR, "cleanedPeerCertificatesFn", "Lkotlin/Function0;", BuildConfig.FLAVOR, "Ljava/security/cert/X509Certificate;", "check$okhttp", "peerCertificates", BuildConfig.FLAVOR, "Ljava/security/cert/Certificate;", "(Ljava/lang/String;[Ljava/security/cert/Certificate;)V", "equals", BuildConfig.FLAVOR, "other", "findMatchingPins", "hashCode", BuildConfig.FLAVOR, "withCertificateChainCleaner", "withCertificateChainCleaner$okhttp", "Builder", "Companion", "Pin", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class CertificatePinner {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<c> f17765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CertificateChainCleaner f17766d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f17764b = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CertificatePinner f17763a = new a().a();

    public CertificatePinner(Set<c> set, CertificateChainCleaner certificateChainCleaner) {
        kotlin.jvm.internal.j.d(set, "pins");
        this.f17765c = set;
        this.f17766d = certificateChainCleaner;
    }

    public /* synthetic */ CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner, int i, kotlin.jvm.internal.g gVar) {
        this(set, (i & 2) != 0 ? (CertificateChainCleaner) null : certificateChainCleaner);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CertificateChainCleaner getF17766d() {
        return this.f17766d;
    }

    /* JADX INFO: renamed from: okhttp3.g$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Ljava/security/cert/X509Certificate;", "invoke"}, k = 3, mv = {1, 4, 0})
    static final class d extends Lambda implements Function0<List<? extends X509Certificate>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f17772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f17773c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List list, String str) {
            super(0);
            this.f17772b = list;
            this.f17773c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List<X509Certificate> a() {
            List<Certificate> listA;
            CertificateChainCleaner f17766d = CertificatePinner.this.getF17766d();
            if (f17766d == null || (listA = f17766d.a(this.f17772b, this.f17773c)) == null) {
                listA = this.f17772b;
            }
            List<Certificate> list = listA;
            ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) list, 10));
            for (Certificate certificate : list) {
                Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public final void a(String str, List<? extends Certificate> list) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.j.d(str, "hostname");
        kotlin.jvm.internal.j.d(list, "peerCertificates");
        a(str, new d(list, str));
    }

    public final void a(String str, Function0<? extends List<? extends X509Certificate>> function0) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.j.d(str, "hostname");
        kotlin.jvm.internal.j.d(function0, "cleanedPeerCertificatesFn");
        List<c> listA = a(str);
        if (listA.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> listA2 = function0.a();
        for (X509Certificate x509Certificate : listA2) {
            ByteString byteStringB = (ByteString) null;
            ByteString byteStringA = byteStringB;
            for (c cVar : listA) {
                String f17769b = cVar.getF17769b();
                int iHashCode = f17769b.hashCode();
                if (iHashCode == -903629273) {
                    if (f17769b.equals("sha256")) {
                        if (byteStringB == null) {
                            byteStringB = f17764b.b(x509Certificate);
                        }
                        if (kotlin.jvm.internal.j.a(cVar.getF17770c(), byteStringB)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + cVar.getF17769b());
                    }
                } else if (iHashCode == 3528965 && f17769b.equals("sha1")) {
                    if (byteStringA == null) {
                        byteStringA = f17764b.a(x509Certificate);
                    }
                    if (kotlin.jvm.internal.j.a(cVar.getF17770c(), byteStringA)) {
                        return;
                    }
                } else {
                    throw new AssertionError("unsupported hashAlgorithm: " + cVar.getF17769b());
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : listA2) {
            sb.append("\n    ");
            sb.append(f17764b.a((Certificate) x509Certificate2));
            sb.append(": ");
            Principal subjectDN = x509Certificate2.getSubjectDN();
            kotlin.jvm.internal.j.b(subjectDN, "element.subjectDN");
            sb.append(subjectDN.getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        for (c cVar2 : listA) {
            sb.append("\n    ");
            sb.append(cVar2);
        }
        String string = sb.toString();
        kotlin.jvm.internal.j.b(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public final List<c> a(String str) {
        kotlin.jvm.internal.j.d(str, "hostname");
        Set<c> set = this.f17765c;
        ArrayList arrayListA = kotlin.collections.j.a();
        for (Object obj : set) {
            if (((c) obj).a(str)) {
                if (arrayListA.isEmpty()) {
                    arrayListA = new ArrayList();
                }
                Objects.requireNonNull(arrayListA, "null cannot be cast to non-null type kotlin.collections.MutableList<T>");
                kotlin.jvm.internal.w.c(arrayListA).add(obj);
            }
        }
        return arrayListA;
    }

    public final CertificatePinner a(CertificateChainCleaner certificateChainCleaner) {
        kotlin.jvm.internal.j.d(certificateChainCleaner, "certificateChainCleaner");
        return kotlin.jvm.internal.j.a(this.f17766d, certificateChainCleaner) ? this : new CertificatePinner(this.f17765c, certificateChainCleaner);
    }

    public boolean equals(Object other) {
        if (other instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) other;
            if (kotlin.jvm.internal.j.a(certificatePinner.f17765c, this.f17765c) && kotlin.jvm.internal.j.a(certificatePinner.f17766d, this.f17766d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (1517 + this.f17765c.hashCode()) * 41;
        CertificateChainCleaner certificateChainCleaner = this.f17766d;
        return iHashCode + (certificateChainCleaner != null ? certificateChainCleaner.hashCode() : 0);
    }

    /* JADX INFO: renamed from: okhttp3.g$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0003J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lokhttp3/CertificatePinner$Pin;", BuildConfig.FLAVOR, "pattern", BuildConfig.FLAVOR, "pin", "(Ljava/lang/String;Ljava/lang/String;)V", "hash", "Lokio/ByteString;", "getHash", "()Lokio/ByteString;", "hashAlgorithm", "getHashAlgorithm", "()Ljava/lang/String;", "getPattern", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "matchesCertificate", "certificate", "Ljava/security/cert/X509Certificate;", "matchesHostname", "hostname", "toString", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f17768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f17769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ByteString f17770c;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getF17769b() {
            return this.f17769b;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ByteString getF17770c() {
            return this.f17770c;
        }

        public final boolean a(String str) {
            kotlin.jvm.internal.j.d(str, "hostname");
            if (kotlin.text.n.b(this.f17768a, "**.", false, 2, (Object) null)) {
                int length = this.f17768a.length() - 3;
                int length2 = str.length() - length;
                if (!kotlin.text.n.a(str, str.length() - length, this.f17768a, 3, length, (16 & 16) != 0 ? false : false)) {
                    return false;
                }
                if (length2 != 0 && str.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else if (kotlin.text.n.b(this.f17768a, "*.", false, 2, (Object) null)) {
                int length3 = this.f17768a.length() - 1;
                int length4 = str.length() - length3;
                if (!kotlin.text.n.a(str, str.length() - length3, this.f17768a, 1, length3, (16 & 16) != 0 ? false : false) || kotlin.text.n.b((CharSequence) str, '.', length4 - 1, false, 4, (Object) null) != -1) {
                    return false;
                }
            } else {
                return kotlin.jvm.internal.j.a((Object) str, (Object) this.f17768a);
            }
            return true;
        }

        public String toString() {
            return this.f17769b + '/' + this.f17770c.d();
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof c)) {
                return false;
            }
            c cVar = (c) other;
            return ((kotlin.jvm.internal.j.a((Object) this.f17768a, (Object) cVar.f17768a) ^ true) || (kotlin.jvm.internal.j.a((Object) this.f17769b, (Object) cVar.f17769b) ^ true) || (kotlin.jvm.internal.j.a(this.f17770c, cVar.f17770c) ^ true)) ? false : true;
        }

        public int hashCode() {
            return (((this.f17768a.hashCode() * 31) + this.f17769b.hashCode()) * 31) + this.f17770c.hashCode();
        }
    }

    /* JADX INFO: renamed from: okhttp3.g$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J'\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u000b\"\u00020\n¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lokhttp3/CertificatePinner$Builder;", BuildConfig.FLAVOR, "()V", "pins", BuildConfig.FLAVOR, "Lokhttp3/CertificatePinner$Pin;", "getPins", "()Ljava/util/List;", "add", "pattern", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "(Ljava/lang/String;[Ljava/lang/String;)Lokhttp3/CertificatePinner$Builder;", "build", "Lokhttp3/CertificatePinner;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<c> f17767a = new ArrayList();

        public final CertificatePinner a() {
            return new CertificatePinner(kotlin.collections.j.e((Iterable) this.f17767a), null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: okhttp3.g$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0007J\f\u0010\f\u001a\u00020\n*\u00020\u000bH\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lokhttp3/CertificatePinner$Companion;", BuildConfig.FLAVOR, "()V", "DEFAULT", "Lokhttp3/CertificatePinner;", "pin", BuildConfig.FLAVOR, "certificate", "Ljava/security/cert/Certificate;", "sha1Hash", "Lokio/ByteString;", "Ljava/security/cert/X509Certificate;", "sha256Hash", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final ByteString a(X509Certificate x509Certificate) {
            kotlin.jvm.internal.j.d(x509Certificate, "$this$sha1Hash");
            ByteString.a aVar = ByteString.f3409b;
            PublicKey publicKey = x509Certificate.getPublicKey();
            kotlin.jvm.internal.j.b(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            kotlin.jvm.internal.j.b(encoded, "publicKey.encoded");
            return ByteString.a.a(aVar, encoded, 0, 0, 3, null).f();
        }

        public final ByteString b(X509Certificate x509Certificate) {
            kotlin.jvm.internal.j.d(x509Certificate, "$this$sha256Hash");
            ByteString.a aVar = ByteString.f3409b;
            PublicKey publicKey = x509Certificate.getPublicKey();
            kotlin.jvm.internal.j.b(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            kotlin.jvm.internal.j.b(encoded, "publicKey.encoded");
            return ByteString.a.a(aVar, encoded, 0, 0, 3, null).g();
        }

        public final String a(Certificate certificate) {
            kotlin.jvm.internal.j.d(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
            }
            return "sha256/" + b((X509Certificate) certificate).d();
        }
    }
}
