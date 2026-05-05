package okhttp3.internal.tls;

import com.karumi.dexter.BuildConfig;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.internal.a;
import okhttp3.internal.b;
import okio.ae;

/* JADX INFO: renamed from: okhttp3.internal.k.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001c\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\f\u0010\u0017\u001a\u00020\b*\u00020\bH\u0002J\f\u0010\u0018\u001a\u00020\u000e*\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/tls/OkHostnameVerifier;", "Ljavax/net/ssl/HostnameVerifier;", "()V", "ALT_DNS_NAME", BuildConfig.FLAVOR, "ALT_IPA_NAME", "allSubjectAltNames", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "certificate", "Ljava/security/cert/X509Certificate;", "getSubjectAltNames", "type", "verify", BuildConfig.FLAVOR, "host", "session", "Ljavax/net/ssl/SSLSession;", "verifyHostname", "hostname", "pattern", "verifyIpAddress", "ipAddress", "asciiToLowercase", "isAscii", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class OkHostnameVerifier implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OkHostnameVerifier f18126a = new OkHostnameVerifier();

    private OkHostnameVerifier() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String host, SSLSession session) {
        j.d(host, "host");
        j.d(session, "session");
        if (!b(host)) {
            return false;
        }
        try {
            Certificate certificate = session.getPeerCertificates()[0];
            if (certificate != null) {
                return a(host, (X509Certificate) certificate);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }

    public final boolean a(String str, X509Certificate x509Certificate) {
        j.d(str, "host");
        j.d(x509Certificate, "certificate");
        return b.b(str) ? b(str, x509Certificate) : c(str, x509Certificate);
    }

    private final boolean b(String str, X509Certificate x509Certificate) {
        String strA = a.a(str);
        List<String> listA = a(x509Certificate, 7);
        if ((listA instanceof Collection) && listA.isEmpty()) {
            return false;
        }
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            if (j.a((Object) strA, (Object) a.a((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    private final boolean c(String str, X509Certificate x509Certificate) {
        String strA = a(str);
        List<String> listA = a(x509Certificate, 2);
        if ((listA instanceof Collection) && listA.isEmpty()) {
            return false;
        }
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            if (f18126a.a(strA, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private final String a(String str) {
        if (!b(str)) {
            return str;
        }
        Locale locale = Locale.US;
        j.b(locale, "Locale.US");
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = str.toLowerCase(locale);
        j.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    private final boolean b(String str) {
        return str.length() == ((int) ae.a(str, 0, 0, 3, null));
    }

    private final boolean a(String str, String str2) {
        String str3 = str;
        if (!(str3 == null || str3.length() == 0) && !n.b(str, ".", false, 2, (Object) null) && !n.c(str, "..", false, 2, (Object) null)) {
            String str4 = str2;
            if (!(str4 == null || str4.length() == 0) && !n.b(str2, ".", false, 2, (Object) null) && !n.c(str2, "..", false, 2, (Object) null)) {
                if (!n.c(str, ".", false, 2, (Object) null)) {
                    str = str + ".";
                }
                if (!n.c(str2, ".", false, 2, (Object) null)) {
                    str2 = str2 + ".";
                }
                String strA = a(str2);
                String str5 = strA;
                if (!n.c((CharSequence) str5, (CharSequence) "*", false, 2, (Object) null)) {
                    return j.a((Object) str, (Object) strA);
                }
                if (!n.b(strA, "*.", false, 2, (Object) null) || n.a((CharSequence) str5, '*', 1, false, 4, (Object) null) != -1 || str.length() < strA.length() || j.a((Object) "*.", (Object) strA)) {
                    return false;
                }
                Objects.requireNonNull(strA, "null cannot be cast to non-null type java.lang.String");
                String strSubstring = strA.substring(1);
                j.b(strSubstring, "(this as java.lang.String).substring(startIndex)");
                if (!n.c(str, strSubstring, false, 2, (Object) null)) {
                    return false;
                }
                int length = str.length() - strSubstring.length();
                return length <= 0 || n.b((CharSequence) str, '.', length + (-1), false, 4, (Object) null) == -1;
            }
        }
        return false;
    }

    public final List<String> a(X509Certificate x509Certificate) {
        j.d(x509Certificate, "certificate");
        return kotlin.collections.j.b((Collection) a(x509Certificate, 7), (Iterable) a(x509Certificate, 2));
    }

    private final List<String> a(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return kotlin.collections.j.a();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && !(!j.a(list.get(0), Integer.valueOf(i))) && (obj = list.get(1)) != null) {
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return kotlin.collections.j.a();
        }
    }
}
