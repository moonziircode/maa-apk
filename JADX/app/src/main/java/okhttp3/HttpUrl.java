package okhttp3;

import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ranges.IntProgression;
import kotlin.text.Regex;
import okio.Buffer;

/* JADX INFO: renamed from: okhttp3.v, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 J2\u00020\u0001:\u0002IJBa\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b!J\r\u0010\u0011\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\"J\r\u0010\u0012\u001a\u00020\u0003H\u0007¢\u0006\u0002\b#J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0007¢\u0006\u0002\b$J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b%J\r\u0010\u0016\u001a\u00020\u0003H\u0007¢\u0006\u0002\b&J\u0013\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u000f\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b)J\b\u0010*\u001a\u00020\bH\u0016J\r\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0002\b+J\u0006\u0010,\u001a\u00020-J\u0010\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\u0003J\r\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0002\b/J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0007¢\u0006\u0002\b0J\r\u0010\u001a\u001a\u00020\bH\u0007¢\u0006\u0002\b1J\r\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\b2J\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b3J\u0010\u00104\u001a\u0004\u0018\u00010\u00032\u0006\u00105\u001a\u00020\u0003J\u000e\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\bJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0007¢\u0006\u0002\b8J\u0010\u00109\u001a\u0004\u0018\u00010\u00032\u0006\u00107\u001a\u00020\bJ\u0016\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n2\u0006\u00105\u001a\u00020\u0003J\r\u0010 \u001a\u00020\bH\u0007¢\u0006\u0002\b;J\u0006\u0010<\u001a\u00020\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u00002\u0006\u0010.\u001a\u00020\u0003J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b>J\b\u0010?\u001a\u00020\u0003H\u0016J\r\u0010@\u001a\u00020AH\u0007¢\u0006\u0002\bBJ\r\u0010C\u001a\u00020DH\u0007¢\u0006\u0002\b\rJ\b\u0010E\u001a\u0004\u0018\u00010\u0003J\r\u0010B\u001a\u00020AH\u0007¢\u0006\u0002\bFJ\r\u0010\r\u001a\u00020DH\u0007¢\u0006\u0002\bGJ\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\bHR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\f\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0010R\u0013\u0010\u0006\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0019R\u0013\u0010\u0005\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0011\u0010\u001a\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0018\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001fR\u0011\u0010 \u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b \u0010\u001bR\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010¨\u0006K"}, d2 = {"Lokhttp3/HttpUrl;", BuildConfig.FLAVOR, "scheme", BuildConfig.FLAVOR, "username", "password", "host", "port", BuildConfig.FLAVOR, "pathSegments", BuildConfig.FLAVOR, "queryNamesAndValues", "fragment", "url", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "encodedFragment", "()Ljava/lang/String;", "encodedPassword", "encodedPath", "encodedPathSegments", "()Ljava/util/List;", "encodedQuery", "encodedUsername", "isHttps", BuildConfig.FLAVOR, "()Z", "pathSize", "()I", "query", "queryParameterNames", BuildConfig.FLAVOR, "()Ljava/util/Set;", "querySize", "-deprecated_encodedFragment", "-deprecated_encodedPassword", "-deprecated_encodedPath", "-deprecated_encodedPathSegments", "-deprecated_encodedQuery", "-deprecated_encodedUsername", "equals", "other", "-deprecated_fragment", "hashCode", "-deprecated_host", "newBuilder", "Lokhttp3/HttpUrl$Builder;", "link", "-deprecated_password", "-deprecated_pathSegments", "-deprecated_pathSize", "-deprecated_port", "-deprecated_query", "queryParameter", "name", "queryParameterName", "index", "-deprecated_queryParameterNames", "queryParameterValue", "queryParameterValues", "-deprecated_querySize", "redact", "resolve", "-deprecated_scheme", "toString", "toUri", "Ljava/net/URI;", "uri", "toUrl", "Ljava/net/URL;", "topPrivateDomain", "-deprecated_uri", "-deprecated_url", "-deprecated_username", "Builder", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class HttpUrl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f18172a = new b(null);
    private static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18175d;
    private final String e;
    private final String f;
    private final int g;
    private final List<String> h;
    private final List<String> i;
    private final String j;
    private final String k;

    public static final HttpUrl c(String str) {
        return f18172a.d(str);
    }

    public HttpUrl(String str, String str2, String str3, String str4, int i, List<String> list, List<String> list2, String str5, String str6) {
        kotlin.jvm.internal.j.d(str, "scheme");
        kotlin.jvm.internal.j.d(str2, "username");
        kotlin.jvm.internal.j.d(str3, "password");
        kotlin.jvm.internal.j.d(str4, "host");
        kotlin.jvm.internal.j.d(list, "pathSegments");
        kotlin.jvm.internal.j.d(str6, "url");
        this.f18174c = str;
        this.f18175d = str2;
        this.e = str3;
        this.f = str4;
        this.g = i;
        this.h = list;
        this.i = list2;
        this.j = str5;
        this.k = str6;
        this.f18173b = kotlin.jvm.internal.j.a((Object) str, (Object) "https");
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getF18174c() {
        return this.f18174c;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getG() {
        return this.g;
    }

    public final List<String> p() {
        return this.h;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getF18173b() {
        return this.f18173b;
    }

    public final URL b() {
        try {
            return new URL(this.k);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public final URI c() {
        String string = l().b().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").a(string, BuildConfig.FLAVOR));
                kotlin.jvm.internal.j.b(uriCreate, "try {\n        val stripp…e) // Unexpected!\n      }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final String d() {
        if (this.f18175d.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        int length = this.f18174c.length() + 3;
        String str = this.k;
        int iA = okhttp3.internal.b.a(str, ":@", length, str.length());
        String str2 = this.k;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str2.substring(length, iA);
        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String e() {
        if (this.e.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        int iA = kotlin.text.n.a((CharSequence) this.k, ':', this.f18174c.length() + 3, false, 4, (Object) null) + 1;
        int iA2 = kotlin.text.n.a((CharSequence) this.k, '@', 0, false, 6, (Object) null);
        String str = this.k;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(iA, iA2);
        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String f() {
        int iA = kotlin.text.n.a((CharSequence) this.k, '/', this.f18174c.length() + 3, false, 4, (Object) null);
        String str = this.k;
        int iA2 = okhttp3.internal.b.a(str, "?#", iA, str.length());
        String str2 = this.k;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str2.substring(iA, iA2);
        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final List<String> g() {
        int iA = kotlin.text.n.a((CharSequence) this.k, '/', this.f18174c.length() + 3, false, 4, (Object) null);
        String str = this.k;
        int iA2 = okhttp3.internal.b.a(str, "?#", iA, str.length());
        ArrayList arrayList = new ArrayList();
        while (iA < iA2) {
            int i = iA + 1;
            int iA3 = okhttp3.internal.b.a(this.k, '/', i, iA2);
            String str2 = this.k;
            Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = str2.substring(i, iA3);
            kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iA = iA3;
        }
        return arrayList;
    }

    public final String h() {
        if (this.i == null) {
            return null;
        }
        int iA = kotlin.text.n.a((CharSequence) this.k, '?', 0, false, 6, (Object) null) + 1;
        String str = this.k;
        int iA2 = okhttp3.internal.b.a(str, '#', iA, str.length());
        String str2 = this.k;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str2.substring(iA, iA2);
        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String i() {
        if (this.i == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f18172a.b(this.i, sb);
        return sb.toString();
    }

    public final String j() {
        if (this.j == null) {
            return null;
        }
        int iA = kotlin.text.n.a((CharSequence) this.k, '#', 0, false, 6, (Object) null) + 1;
        String str = this.k;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(iA);
        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final String k() {
        a aVarB = b("/...");
        kotlin.jvm.internal.j.a(aVarB);
        return aVarB.g(BuildConfig.FLAVOR).h(BuildConfig.FLAVOR).c().getK();
    }

    public final HttpUrl a(String str) {
        kotlin.jvm.internal.j.d(str, "link");
        a aVarB = b(str);
        if (aVarB != null) {
            return aVarB.c();
        }
        return null;
    }

    public final a l() {
        a aVar = new a();
        aVar.a(this.f18174c);
        aVar.b(d());
        aVar.c(e());
        aVar.d(this.f);
        aVar.a(this.g != f18172a.a(this.f18174c) ? this.g : -1);
        aVar.a().clear();
        aVar.a().addAll(g());
        aVar.k(h());
        aVar.e(j());
        return aVar;
    }

    public final a b(String str) {
        kotlin.jvm.internal.j.d(str, "link");
        try {
            return new a().a(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public boolean equals(Object other) {
        return (other instanceof HttpUrl) && kotlin.jvm.internal.j.a((Object) ((HttpUrl) other).k, (Object) this.k);
    }

    public int hashCode() {
        return this.k.hashCode();
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getK() {
        return this.k;
    }

    /* JADX INFO: renamed from: okhttp3.v$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0017\u0018\u0000 V2\u00020\u0001:\u0001VB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004J\u0018\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0004J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0004J\u0018\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.H\u0002J\u0018\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u00010\u0004J\u0006\u00102\u001a\u000203J\b\u00104\u001a\u00020\u001bH\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J\u000e\u00105\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0004J\u0010\u00106\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0004J\u0010\u00107\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004J\u0010\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020\u0004H\u0002J\u0010\u0010:\u001a\u00020.2\u0006\u00109\u001a\u00020\u0004H\u0002J\u001f\u0010;\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u0001032\u0006\u00109\u001a\u00020\u0004H\u0000¢\u0006\u0002\b=J\u000e\u0010>\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0004J\b\u0010?\u001a\u00020@H\u0002J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bJ0\u0010A\u001a\u00020@2\u0006\u00109\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020.2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010E\u001a\u00020\u00002\b\u0010E\u001a\u0004\u0018\u00010\u0004J\r\u0010F\u001a\u00020\u0000H\u0000¢\u0006\u0002\bGJ\u0010\u0010H\u001a\u00020@2\u0006\u0010I\u001a\u00020\u0004H\u0002J\u000e\u0010J\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0004J\u000e\u0010K\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0004J\u000e\u0010L\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001bJ \u0010N\u001a\u00020@2\u0006\u00109\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001bH\u0002J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0004J\u0016\u0010P\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0004J\u0018\u0010Q\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u0016\u0010R\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u0004J\u0018\u0010S\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u00010\u0004J\b\u0010T\u001a\u00020\u0004H\u0016J\u000e\u0010U\u001a\u00020\u00002\u0006\u0010U\u001a\u00020\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\b¨\u0006W"}, d2 = {"Lokhttp3/HttpUrl$Builder;", BuildConfig.FLAVOR, "()V", "encodedFragment", BuildConfig.FLAVOR, "getEncodedFragment$okhttp", "()Ljava/lang/String;", "setEncodedFragment$okhttp", "(Ljava/lang/String;)V", "encodedPassword", "getEncodedPassword$okhttp", "setEncodedPassword$okhttp", "encodedPathSegments", BuildConfig.FLAVOR, "getEncodedPathSegments$okhttp", "()Ljava/util/List;", "encodedQueryNamesAndValues", "getEncodedQueryNamesAndValues$okhttp", "setEncodedQueryNamesAndValues$okhttp", "(Ljava/util/List;)V", "encodedUsername", "getEncodedUsername$okhttp", "setEncodedUsername$okhttp", "host", "getHost$okhttp", "setHost$okhttp", "port", BuildConfig.FLAVOR, "getPort$okhttp", "()I", "setPort$okhttp", "(I)V", "scheme", "getScheme$okhttp", "setScheme$okhttp", "addEncodedPathSegment", "encodedPathSegment", "addEncodedPathSegments", "addEncodedQueryParameter", "encodedName", "encodedValue", "addPathSegment", "pathSegment", "addPathSegments", "pathSegments", "alreadyEncoded", BuildConfig.FLAVOR, "addQueryParameter", "name", "value", "build", "Lokhttp3/HttpUrl;", "effectivePort", "encodedPath", "encodedQuery", "fragment", "isDot", "input", "isDotDot", "parse", "base", "parse$okhttp", "password", "pop", BuildConfig.FLAVOR, "push", "pos", "limit", "addTrailingSlash", "query", "reencodeForUri", "reencodeForUri$okhttp", "removeAllCanonicalQueryParameters", "canonicalName", "removeAllEncodedQueryParameters", "removeAllQueryParameters", "removePathSegment", "index", "resolvePath", "startPos", "setEncodedPathSegment", "setEncodedQueryParameter", "setPathSegment", "setQueryParameter", "toString", "username", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0279a f18176a = new C0279a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f18177b;
        private String e;
        private final List<String> g;
        private List<String> h;
        private String i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f18178c = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f18179d = BuildConfig.FLAVOR;
        private int f = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.g = arrayList;
            arrayList.add(BuildConfig.FLAVOR);
        }

        public final void a(String str) {
            this.f18177b = str;
        }

        public final void b(String str) {
            kotlin.jvm.internal.j.d(str, "<set-?>");
            this.f18178c = str;
        }

        public final void c(String str) {
            kotlin.jvm.internal.j.d(str, "<set-?>");
            this.f18179d = str;
        }

        public final void d(String str) {
            this.e = str;
        }

        public final void a(int i) {
            this.f = i;
        }

        public final List<String> a() {
            return this.g;
        }

        public final void e(String str) {
            this.i = str;
        }

        public final a f(String str) {
            kotlin.jvm.internal.j.d(str, "scheme");
            a aVar = this;
            if (kotlin.text.n.a(str, "http", true)) {
                aVar.f18177b = "http";
            } else {
                if (!kotlin.text.n.a(str, "https", true)) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                aVar.f18177b = "https";
            }
            return aVar;
        }

        public final a g(String str) {
            kotlin.jvm.internal.j.d(str, "username");
            a aVar = this;
            aVar.f18178c = b.a(HttpUrl.f18172a, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return aVar;
        }

        public final a h(String str) {
            kotlin.jvm.internal.j.d(str, "password");
            a aVar = this;
            aVar.f18179d = b.a(HttpUrl.f18172a, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return aVar;
        }

        public final a i(String str) {
            kotlin.jvm.internal.j.d(str, "host");
            a aVar = this;
            String strA = okhttp3.internal.a.a(b.a(HttpUrl.f18172a, str, 0, 0, false, 7, null));
            if (strA == null) {
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            aVar.e = strA;
            return aVar;
        }

        public final a b(int i) {
            a aVar = this;
            if (!(1 <= i && 65535 >= i)) {
                throw new IllegalArgumentException(("unexpected port: " + i).toString());
            }
            aVar.f = i;
            return aVar;
        }

        private final int d() {
            int i = this.f;
            if (i != -1) {
                return i;
            }
            b bVar = HttpUrl.f18172a;
            String str = this.f18177b;
            kotlin.jvm.internal.j.a((Object) str);
            return bVar.a(str);
        }

        public final a j(String str) {
            String strA;
            a aVar = this;
            aVar.h = (str == null || (strA = b.a(HttpUrl.f18172a, str, 0, 0, " \"'<>#", false, false, true, false, null, 219, null)) == null) ? null : HttpUrl.f18172a.b(strA);
            return aVar;
        }

        public final a k(String str) {
            String strA;
            a aVar = this;
            aVar.h = (str == null || (strA = b.a(HttpUrl.f18172a, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null)) == null) ? null : HttpUrl.f18172a.b(strA);
            return aVar;
        }

        public final a a(String str, String str2) {
            kotlin.jvm.internal.j.d(str, "name");
            a aVar = this;
            if (aVar.h == null) {
                aVar.h = new ArrayList();
            }
            List<String> list = aVar.h;
            kotlin.jvm.internal.j.a(list);
            list.add(b.a(HttpUrl.f18172a, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            List<String> list2 = aVar.h;
            kotlin.jvm.internal.j.a(list2);
            list2.add(str2 != null ? b.a(HttpUrl.f18172a, str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null) : null);
            return aVar;
        }

        public final a b(String str, String str2) {
            kotlin.jvm.internal.j.d(str, "encodedName");
            a aVar = this;
            if (aVar.h == null) {
                aVar.h = new ArrayList();
            }
            List<String> list = aVar.h;
            kotlin.jvm.internal.j.a(list);
            list.add(b.a(HttpUrl.f18172a, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            List<String> list2 = aVar.h;
            kotlin.jvm.internal.j.a(list2);
            list2.add(str2 != null ? b.a(HttpUrl.f18172a, str2, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null) : null);
            return aVar;
        }

        public final a l(String str) {
            a aVar = this;
            aVar.i = str != null ? b.a(HttpUrl.f18172a, str, 0, 0, BuildConfig.FLAVOR, false, false, false, true, null, 187, null) : null;
            return aVar;
        }

        public final a b() {
            a aVar = this;
            String str = aVar.e;
            aVar.e = str != null ? new Regex("[\"<>^`{|}]").a(str, BuildConfig.FLAVOR) : null;
            int size = aVar.g.size();
            for (int i = 0; i < size; i++) {
                aVar.g.set(i, b.a(HttpUrl.f18172a, aVar.g.get(i), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List<String> list = aVar.h;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str2 = list.get(i2);
                    list.set(i2, str2 != null ? b.a(HttpUrl.f18172a, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = aVar.i;
            aVar.i = str3 != null ? b.a(HttpUrl.f18172a, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return aVar;
        }

        public final HttpUrl c() {
            ArrayList arrayList;
            String str = this.f18177b;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            String strA = b.a(HttpUrl.f18172a, this.f18178c, 0, 0, false, 7, null);
            String strA2 = b.a(HttpUrl.f18172a, this.f18179d, 0, 0, false, 7, null);
            String str2 = this.e;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iD = d();
            List<String> list = this.g;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.j.a((Iterable) list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.a(HttpUrl.f18172a, (String) it.next(), 0, 0, false, 7, null));
            }
            ArrayList arrayList3 = arrayList2;
            List<String> list2 = this.h;
            if (list2 != null) {
                List<String> list3 = list2;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.j.a((Iterable) list3, 10));
                for (String str3 : list3) {
                    arrayList4.add(str3 != null ? b.a(HttpUrl.f18172a, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList4;
            } else {
                arrayList = null;
            }
            String str4 = this.i;
            return new HttpUrl(str, strA, strA2, str2, iD, arrayList3, arrayList, str4 != null ? b.a(HttpUrl.f18172a, str4, 0, 0, false, 7, null) : null, toString());
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                Method dump skipped, instruction units count: 213
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.a.toString():java.lang.String");
        }

        public final a a(HttpUrl httpUrl, String str) {
            int iA;
            int i;
            int i2;
            String str2;
            int i3;
            String str3;
            int i4;
            boolean z;
            boolean z2;
            kotlin.jvm.internal.j.d(str, "input");
            int iA2 = okhttp3.internal.b.a(str, 0, 0, 3, null);
            int iB = okhttp3.internal.b.b(str, iA2, 0, 2, null);
            C0279a c0279a = f18176a;
            int iA3 = c0279a.a(str, iA2, iB);
            String str4 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
            byte b2 = -1;
            if (iA3 != -1) {
                if (kotlin.text.n.a(str, "https:", iA2, true)) {
                    this.f18177b = "https";
                    iA2 += 6;
                } else if (kotlin.text.n.a(str, "http:", iA2, true)) {
                    this.f18177b = "http";
                    iA2 += 5;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring = str.substring(0, iA3);
                    kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    sb.append(strSubstring);
                    sb.append("'");
                    throw new IllegalArgumentException(sb.toString());
                }
            } else if (httpUrl != null) {
                this.f18177b = httpUrl.getF18174c();
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int iB2 = c0279a.b(str, iA2, iB);
            byte b3 = 63;
            byte b4 = 35;
            if (iB2 >= 2 || httpUrl == null || (!kotlin.jvm.internal.j.a((Object) httpUrl.getF18174c(), (Object) this.f18177b))) {
                int i5 = iA2 + iB2;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    iA = okhttp3.internal.b.a(str, "@/\\?#", i5, iB);
                    byte bCharAt = iA != iB ? str.charAt(iA) : (byte) -1;
                    if (bCharAt == b2 || bCharAt == b4 || bCharAt == 47 || bCharAt == 92 || bCharAt == b3) {
                        break;
                    }
                    if (bCharAt != 64) {
                        str3 = str4;
                        i3 = iB;
                    } else {
                        if (!z3) {
                            int iA4 = okhttp3.internal.b.a(str, ':', i5, iA);
                            i3 = iB;
                            String str5 = str4;
                            String strA = b.a(HttpUrl.f18172a, str, i5, iA4, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z4) {
                                strA = this.f18178c + "%40" + strA;
                            }
                            this.f18178c = strA;
                            if (iA4 != iA) {
                                this.f18179d = b.a(HttpUrl.f18172a, str, iA4 + 1, iA, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z2 = true;
                            } else {
                                z2 = z3;
                            }
                            z3 = z2;
                            str3 = str5;
                            z = true;
                            i4 = iA;
                        } else {
                            i3 = iB;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.f18179d);
                            sb2.append("%40");
                            str3 = str4;
                            i4 = iA;
                            sb2.append(b.a(HttpUrl.f18172a, str, i5, iA, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f18179d = sb2.toString();
                            z = z4;
                        }
                        i5 = i4 + 1;
                        z4 = z;
                    }
                    iB = i3;
                    str4 = str3;
                    b4 = 35;
                    b3 = 63;
                    b2 = -1;
                }
                String str6 = str4;
                i = iB;
                C0279a c0279a2 = f18176a;
                int iC = c0279a2.c(str, i5, iA);
                int i6 = iC + 1;
                if (i6 < iA) {
                    i2 = i5;
                    this.e = okhttp3.internal.a.a(b.a(HttpUrl.f18172a, str, i5, iC, false, 4, null));
                    int iD = c0279a2.d(str, i6, iA);
                    this.f = iD;
                    if (!(iD != -1)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String strSubstring2 = str.substring(i6, iA);
                        kotlin.jvm.internal.j.b(strSubstring2, str6);
                        sb3.append(strSubstring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                    str2 = str6;
                } else {
                    i2 = i5;
                    str2 = str6;
                    this.e = okhttp3.internal.a.a(b.a(HttpUrl.f18172a, str, i2, iC, false, 4, null));
                    b bVar = HttpUrl.f18172a;
                    String str7 = this.f18177b;
                    kotlin.jvm.internal.j.a((Object) str7);
                    this.f = bVar.a(str7);
                }
                if (!(this.e != null)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String strSubstring3 = str.substring(i2, iC);
                    kotlin.jvm.internal.j.b(strSubstring3, str2);
                    sb4.append(strSubstring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                iA2 = iA;
            } else {
                this.f18178c = httpUrl.d();
                this.f18179d = httpUrl.e();
                this.e = httpUrl.getF();
                this.f = httpUrl.getG();
                this.g.clear();
                this.g.addAll(httpUrl.g());
                if (iA2 == iB || str.charAt(iA2) == '#') {
                    k(httpUrl.h());
                }
                i = iB;
            }
            int i7 = i;
            int iA5 = okhttp3.internal.b.a(str, "?#", iA2, i7);
            a(str, iA2, iA5);
            if (iA5 < i7 && str.charAt(iA5) == '?') {
                int iA6 = okhttp3.internal.b.a(str, '#', iA5, i7);
                this.h = HttpUrl.f18172a.b(b.a(HttpUrl.f18172a, str, iA5 + 1, iA6, " \"'<>#", true, false, true, false, null, 208, null));
                iA5 = iA6;
            }
            if (iA5 < i7 && str.charAt(iA5) == '#') {
                this.i = b.a(HttpUrl.f18172a, str, iA5 + 1, i7, BuildConfig.FLAVOR, true, false, false, true, null, 176, null);
            }
            return this;
        }

        private final void a(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.g.clear();
                this.g.add(BuildConfig.FLAVOR);
                i++;
            } else {
                List<String> list = this.g;
                list.set(list.size() - 1, BuildConfig.FLAVOR);
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = okhttp3.internal.b.a(str, "/\\", i3, i2);
                boolean z = i < i2;
                a(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        private final void a(String str, int i, int i2, boolean z, boolean z2) {
            String strA = b.a(HttpUrl.f18172a, str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, false, null, 240, null);
            if (m(strA)) {
                return;
            }
            if (n(strA)) {
                e();
                return;
            }
            List<String> list = this.g;
            if (list.get(list.size() - 1).length() == 0) {
                List<String> list2 = this.g;
                list2.set(list2.size() - 1, strA);
            } else {
                this.g.add(strA);
            }
            if (z) {
                this.g.add(BuildConfig.FLAVOR);
            }
        }

        private final boolean m(String str) {
            return kotlin.jvm.internal.j.a((Object) str, (Object) ".") || kotlin.text.n.a(str, "%2e", true);
        }

        private final boolean n(String str) {
            return kotlin.jvm.internal.j.a((Object) str, (Object) "..") || kotlin.text.n.a(str, "%2e.", true) || kotlin.text.n.a(str, ".%2e", true) || kotlin.text.n.a(str, "%2e%2e", true);
        }

        private final void e() {
            List<String> list = this.g;
            if ((list.remove(list.size() - 1).length() == 0) && (!this.g.isEmpty())) {
                List<String> list2 = this.g;
                list2.set(list2.size() - 1, BuildConfig.FLAVOR);
            } else {
                this.g.add(BuildConfig.FLAVOR);
            }
        }

        /* JADX INFO: renamed from: okhttp3.v$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J \u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u001c\u0010\f\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lokhttp3/HttpUrl$Builder$Companion;", BuildConfig.FLAVOR, "()V", "INVALID_HOST", BuildConfig.FLAVOR, "parsePort", BuildConfig.FLAVOR, "input", "pos", "limit", "portColonOffset", "schemeDelimiterOffset", "slashCount", "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class C0279a {
            private C0279a() {
            }

            public /* synthetic */ C0279a(kotlin.jvm.internal.g gVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int a(String str, int i, int i2) {
                if (i2 - i < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i);
                if ((kotlin.jvm.internal.j.a(cCharAt, 97) < 0 || kotlin.jvm.internal.j.a(cCharAt, R.styleable.AppCompatTheme_windowMinWidthMajor) > 0) && (kotlin.jvm.internal.j.a(cCharAt, 65) < 0 || kotlin.jvm.internal.j.a(cCharAt, 90) > 0)) {
                    return -1;
                }
                while (true) {
                    i++;
                    if (i >= i2) {
                        return -1;
                    }
                    char cCharAt2 = str.charAt(i);
                    if ('a' > cCharAt2 || 'z' < cCharAt2) {
                        if ('A' > cCharAt2 || 'Z' < cCharAt2) {
                            if ('0' > cCharAt2 || '9' < cCharAt2) {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                    return -1;
                                }
                            }
                        }
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int b(String str, int i, int i2) {
                int i3 = 0;
                while (i < i2) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i3++;
                    i++;
                }
                return i3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int c(String str, int i, int i2) {
                while (i < i2) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == ':') {
                        return i;
                    }
                    if (cCharAt == '[') {
                        do {
                            i++;
                            if (i < i2) {
                            }
                        } while (str.charAt(i) != ']');
                    }
                    i++;
                }
                return i2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int d(String str, int i, int i2) {
                try {
                    int i3 = Integer.parseInt(b.a(HttpUrl.f18172a, str, i, i2, BuildConfig.FLAVOR, false, false, false, false, null, 248, null));
                    if (1 <= i3 && 65535 >= i3) {
                        return i3;
                    }
                    return -1;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.v$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004H\u0007J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¢\u0006\u0002\b\u0018J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0002\b\u0018J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0002\b\u0018J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0002\b\u001cJa\u0010\u001d\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0000¢\u0006\u0002\b(J\u001c\u0010)\u001a\u00020\"*\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0012H\u0002J/\u0010*\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020\"H\u0000¢\u0006\u0002\b+J\u0011\u0010,\u001a\u00020\u0015*\u00020\u0004H\u0007¢\u0006\u0002\b\u0014J\u0013\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u0017H\u0007¢\u0006\u0002\b\u0014J\u0013\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u001aH\u0007¢\u0006\u0002\b\u0014J\u0013\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u0004H\u0007¢\u0006\u0002\b\u001bJ#\u0010.\u001a\u00020/*\b\u0012\u0004\u0012\u00020\u0004002\n\u00101\u001a\u000602j\u0002`3H\u0000¢\u0006\u0002\b4J\u0019\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000406*\u00020\u0004H\u0000¢\u0006\u0002\b7J%\u00108\u001a\u00020/*\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004002\n\u00101\u001a\u000602j\u0002`3H\u0000¢\u0006\u0002\b9JV\u0010:\u001a\u00020/*\u00020;2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J,\u0010=\u001a\u00020/*\u00020;2\u0006\u0010>\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\"H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lokhttp3/HttpUrl$Companion;", BuildConfig.FLAVOR, "()V", "FORM_ENCODE_SET", BuildConfig.FLAVOR, "FRAGMENT_ENCODE_SET", "FRAGMENT_ENCODE_SET_URI", "HEX_DIGITS", BuildConfig.FLAVOR, "PASSWORD_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET_URI", "QUERY_COMPONENT_ENCODE_SET", "QUERY_COMPONENT_ENCODE_SET_URI", "QUERY_COMPONENT_REENCODE_SET", "QUERY_ENCODE_SET", "USERNAME_ENCODE_SET", "defaultPort", BuildConfig.FLAVOR, "scheme", "get", "Lokhttp3/HttpUrl;", "uri", "Ljava/net/URI;", "-deprecated_get", "url", "Ljava/net/URL;", "parse", "-deprecated_parse", "canonicalize", "pos", "limit", "encodeSet", "alreadyEncoded", BuildConfig.FLAVOR, "strict", "plusIsSpace", "unicodeAllowed", "charset", "Ljava/nio/charset/Charset;", "canonicalize$okhttp", "isPercentEncoded", "percentDecode", "percentDecode$okhttp", "toHttpUrl", "toHttpUrlOrNull", "toPathString", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "out", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "toPathString$okhttp", "toQueryNamesAndValues", BuildConfig.FLAVOR, "toQueryNamesAndValues$okhttp", "toQueryString", "toQueryString$okhttp", "writeCanonicalized", "Lokio/Buffer;", "input", "writePercentDecoded", "encoded", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final int a(String str) {
            kotlin.jvm.internal.j.d(str, "scheme");
            int iHashCode = str.hashCode();
            if (iHashCode == 3213448) {
                if (str.equals("http")) {
                    return 80;
                }
            } else if (iHashCode == 99617003 && str.equals("https")) {
                return 443;
            }
            return -1;
        }

        public final void a(List<String> list, StringBuilder sb) {
            kotlin.jvm.internal.j.d(list, "$this$toPathString");
            kotlin.jvm.internal.j.d(sb, "out");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append(list.get(i));
            }
        }

        public final void b(List<String> list, StringBuilder sb) {
            kotlin.jvm.internal.j.d(list, "$this$toQueryString");
            kotlin.jvm.internal.j.d(sb, "out");
            IntProgression intProgressionA = kotlin.ranges.d.a(kotlin.ranges.d.b(0, list.size()), 2);
            int f17412b = intProgressionA.getF17412b();
            int f17413c = intProgressionA.getF17413c();
            int f17414d = intProgressionA.getF17414d();
            if (f17414d >= 0) {
                if (f17412b > f17413c) {
                    return;
                }
            } else if (f17412b < f17413c) {
                return;
            }
            while (true) {
                String str = list.get(f17412b);
                String str2 = list.get(f17412b + 1);
                if (f17412b > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (f17412b == f17413c) {
                    return;
                } else {
                    f17412b += f17414d;
                }
            }
        }

        public final List<String> b(String str) {
            kotlin.jvm.internal.j.d(str, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                String str2 = str;
                int iA = kotlin.text.n.a((CharSequence) str2, '&', i, false, 4, (Object) null);
                if (iA == -1) {
                    iA = str.length();
                }
                int i2 = iA;
                int iA2 = kotlin.text.n.a((CharSequence) str2, '=', i, false, 4, (Object) null);
                if (iA2 == -1 || iA2 > i2) {
                    String strSubstring = str.substring(i, i2);
                    kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i, iA2);
                    kotlin.jvm.internal.j.b(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iA2 + 1, i2);
                    kotlin.jvm.internal.j.b(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i = i2 + 1;
            }
            return arrayList;
        }

        public final HttpUrl c(String str) {
            kotlin.jvm.internal.j.d(str, "$this$toHttpUrl");
            return new a().a((HttpUrl) null, str).c();
        }

        public final HttpUrl d(String str) {
            kotlin.jvm.internal.j.d(str, "$this$toHttpUrlOrNull");
            try {
                return c(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public static /* synthetic */ String a(b bVar, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            return bVar.a(str, i, i2, z);
        }

        public final String a(String str, int i, int i2, boolean z) {
            kotlin.jvm.internal.j.d(str, "$this$percentDecode");
            for (int i3 = i; i3 < i2; i3++) {
                char cCharAt = str.charAt(i3);
                if (cCharAt == '%' || (cCharAt == '+' && z)) {
                    Buffer buffer = new Buffer();
                    buffer.a(str, i, i3);
                    a(buffer, str, i3, i2, z);
                    return buffer.s();
                }
            }
            String strSubstring = str.substring(i, i2);
            kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        private final void a(Buffer buffer, String str, int i, int i2, boolean z) {
            int i3;
            while (i < i2) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                int iCodePointAt = str.codePointAt(i);
                if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                    int iA = okhttp3.internal.b.a(str.charAt(i + 1));
                    int iA2 = okhttp3.internal.b.a(str.charAt(i3));
                    if (iA != -1 && iA2 != -1) {
                        buffer.c((iA << 4) + iA2);
                        i = Character.charCount(iCodePointAt) + i3;
                    } else {
                        buffer.a(iCodePointAt);
                        i += Character.charCount(iCodePointAt);
                    }
                } else if (iCodePointAt == 43 && z) {
                    buffer.c(32);
                    i++;
                } else {
                    buffer.a(iCodePointAt);
                    i += Character.charCount(iCodePointAt);
                }
            }
        }

        private final boolean a(String str, int i, int i2) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && okhttp3.internal.b.a(str.charAt(i + 1)) != -1 && okhttp3.internal.b.a(str.charAt(i3)) != -1;
        }

        public static /* synthetic */ String a(b bVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
            return bVar.a(str, (i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? str.length() : i2, str2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? false : z4, (i3 & 128) != 0 ? (Charset) null : charset);
        }

        public final String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            kotlin.jvm.internal.j.d(str, "$this$canonicalize");
            kotlin.jvm.internal.j.d(str2, "encodeSet");
            int iCharCount = i;
            while (iCharCount < i2) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || kotlin.text.n.a((CharSequence) str2, (char) iCodePointAt, false, 2, (Object) null) || ((iCodePointAt == 37 && (!z || (z2 && !a(str, iCharCount, i2)))) || (iCodePointAt == 43 && z3)))) {
                    Buffer buffer = new Buffer();
                    buffer.a(str, i, iCharCount);
                    a(buffer, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                    return buffer.s();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i, i2);
            kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        private final void a(Buffer buffer, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            Buffer buffer2 = (Buffer) null;
            int iCharCount = i;
            while (iCharCount < i2) {
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z3) {
                        buffer.b(z ? "+" : "%2B");
                    } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || kotlin.text.n.a((CharSequence) str2, (char) iCodePointAt, false, 2, (Object) null) || (iCodePointAt == 37 && (!z || (z2 && !a(str, iCharCount, i2)))))) {
                        if (buffer2 == null) {
                            buffer2 = new Buffer();
                        }
                        if (charset == null || kotlin.jvm.internal.j.a(charset, StandardCharsets.UTF_8)) {
                            buffer2.a(iCodePointAt);
                        } else {
                            buffer2.a(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!buffer2.g()) {
                            int iK = buffer2.k() & 255;
                            buffer.c(37);
                            buffer.c((int) HttpUrl.l[(iK >> 4) & 15]);
                            buffer.c((int) HttpUrl.l[iK & 15]);
                        }
                    } else {
                        buffer.a(iCodePointAt);
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
    }
}
