package okhttp3;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntProgression;

/* JADX INFO: renamed from: okhttp3.u, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 '2\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0002&'B\u0015\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0086\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u0003J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u0003H\u0007J\b\u0010\u0017\u001a\u00020\tH\u0016J\u001b\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0019H\u0096\u0002J\u000e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\tJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\r\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\u001fJ\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\"0!J\b\u0010#\u001a\u00020\u0003H\u0016J\u000e\u0010$\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\tJ\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\"2\u0006\u0010\u0012\u001a\u00020\u0003R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006("}, d2 = {"Lokhttp3/Headers;", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, "namesAndValues", BuildConfig.FLAVOR, "([Ljava/lang/String;)V", "[Ljava/lang/String;", "size", BuildConfig.FLAVOR, "()I", "byteCount", BuildConfig.FLAVOR, "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "get", "name", "getDate", "Ljava/util/Date;", "getInstant", "Ljava/time/Instant;", "hashCode", "iterator", BuildConfig.FLAVOR, "index", "names", BuildConfig.FLAVOR, "newBuilder", "Lokhttp3/Headers$Builder;", "-deprecated_size", "toMultimap", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "toString", "value", "values", "Builder", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Headers implements Iterable<Pair<? extends String, ? extends String>>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f18169a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f18170b;

    public static final Headers a(String... strArr) {
        return f18169a.a(strArr);
    }

    private Headers(String[] strArr) {
        this.f18170b = strArr;
    }

    public /* synthetic */ Headers(String[] strArr, kotlin.jvm.internal.g gVar) {
        this(strArr);
    }

    public final String a(String str) {
        kotlin.jvm.internal.j.d(str, "name");
        return f18169a.a(this.f18170b, str);
    }

    public final int a() {
        return this.f18170b.length / 2;
    }

    public final String a(int i) {
        return this.f18170b[i * 2];
    }

    public final String b(int i) {
        return this.f18170b[(i * 2) + 1];
    }

    public final List<String> b(String str) {
        kotlin.jvm.internal.j.d(str, "name");
        ArrayList arrayList = (List) null;
        int iA = a();
        for (int i = 0; i < iA; i++) {
            if (kotlin.text.n.a(str, a(i), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(b(i));
            }
        }
        if (arrayList != null) {
            List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.j.b(listUnmodifiableList, "Collections.unmodifiableList(result)");
            return listUnmodifiableList;
        }
        return kotlin.collections.j.a();
    }

    @Override // java.lang.Iterable
    public Iterator<Pair<? extends String, ? extends String>> iterator() {
        int iA = a();
        Pair[] pairArr = new Pair[iA];
        for (int i = 0; i < iA; i++) {
            pairArr[i] = kotlin.r.a(a(i), b(i));
        }
        return kotlin.jvm.internal.b.a(pairArr);
    }

    public final a b() {
        a aVar = new a();
        kotlin.collections.j.a((Collection) aVar.a(), (Object[]) this.f18170b);
        return aVar;
    }

    public boolean equals(Object other) {
        return (other instanceof Headers) && Arrays.equals(this.f18170b, ((Headers) other).f18170b);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f18170b);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int iA = a();
        for (int i = 0; i < iA; i++) {
            String strA = a(i);
            String strB = b(i);
            sb.append(strA);
            sb.append(": ");
            if (okhttp3.internal.b.c(strA)) {
                strB = "██";
            }
            sb.append(strB);
            sb.append("\n");
        }
        String string = sb.toString();
        kotlin.jvm.internal.j.b(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final Map<String, List<String>> c() {
        TreeMap treeMap = new TreeMap(kotlin.text.n.a(StringCompanionObject.f17404a));
        int iA = a();
        for (int i = 0; i < iA; i++) {
            String strA = a(i);
            Locale locale = Locale.US;
            kotlin.jvm.internal.j.b(locale, "Locale.US");
            Objects.requireNonNull(strA, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = strA.toLowerCase(locale);
            kotlin.jvm.internal.j.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(b(i));
        }
        return treeMap;
    }

    /* JADX INFO: renamed from: okhttp3.u$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0016\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\rJ\u0016\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u0016\u0010\u0013\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0010J\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0086\u0002J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u0019\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0087\u0002J\u0019\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\rH\u0086\u0002J\u0019\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0086\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lokhttp3/Headers$Builder;", BuildConfig.FLAVOR, "()V", "namesAndValues", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "getNamesAndValues$okhttp", "()Ljava/util/List;", "add", "line", "name", "value", "Ljava/time/Instant;", "Ljava/util/Date;", "addAll", "headers", "Lokhttp3/Headers;", "addLenient", "addLenient$okhttp", "addUnsafeNonAscii", "build", "get", "removeAll", "set", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f18171a = new ArrayList(20);

        public final List<String> a() {
            return this.f18171a;
        }

        public final a a(String str) {
            kotlin.jvm.internal.j.d(str, "line");
            a aVar = this;
            int iA = kotlin.text.n.a((CharSequence) str, ':', 1, false, 4, (Object) null);
            if (iA != -1) {
                String strSubstring = str.substring(0, iA);
                kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iA + 1);
                kotlin.jvm.internal.j.b(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                aVar.c(strSubstring, strSubstring2);
            } else if (str.charAt(0) == ':') {
                String strSubstring3 = str.substring(1);
                kotlin.jvm.internal.j.b(strSubstring3, "(this as java.lang.String).substring(startIndex)");
                aVar.c(BuildConfig.FLAVOR, strSubstring3);
            } else {
                aVar.c(BuildConfig.FLAVOR, str);
            }
            return aVar;
        }

        public final a a(String str, String str2) {
            kotlin.jvm.internal.j.d(str, "name");
            kotlin.jvm.internal.j.d(str2, "value");
            a aVar = this;
            Headers.f18169a.a(str);
            Headers.f18169a.a(str2, str);
            aVar.c(str, str2);
            return aVar;
        }

        public final a b(String str, String str2) {
            kotlin.jvm.internal.j.d(str, "name");
            kotlin.jvm.internal.j.d(str2, "value");
            a aVar = this;
            Headers.f18169a.a(str);
            aVar.c(str, str2);
            return aVar;
        }

        public final a c(String str, String str2) {
            kotlin.jvm.internal.j.d(str, "name");
            kotlin.jvm.internal.j.d(str2, "value");
            a aVar = this;
            aVar.f18171a.add(str);
            aVar.f18171a.add(kotlin.text.n.b((CharSequence) str2).toString());
            return aVar;
        }

        public final a b(String str) {
            kotlin.jvm.internal.j.d(str, "name");
            a aVar = this;
            int i = 0;
            while (i < aVar.f18171a.size()) {
                if (kotlin.text.n.a(str, aVar.f18171a.get(i), true)) {
                    aVar.f18171a.remove(i);
                    aVar.f18171a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return aVar;
        }

        public final a d(String str, String str2) {
            kotlin.jvm.internal.j.d(str, "name");
            kotlin.jvm.internal.j.d(str2, "value");
            a aVar = this;
            Headers.f18169a.a(str);
            Headers.f18169a.a(str2, str);
            aVar.b(str);
            aVar.c(str, str2);
            return aVar;
        }

        public final String c(String str) {
            kotlin.jvm.internal.j.d(str, "name");
            IntProgression intProgressionA = kotlin.ranges.d.a(kotlin.ranges.d.a(this.f18171a.size() - 2, 0), 2);
            int f17412b = intProgressionA.getF17412b();
            int f17413c = intProgressionA.getF17413c();
            int f17414d = intProgressionA.getF17414d();
            if (f17414d >= 0) {
                if (f17412b > f17413c) {
                    return null;
                }
            } else if (f17412b < f17413c) {
                return null;
            }
            while (!kotlin.text.n.a(str, this.f18171a.get(f17412b), true)) {
                if (f17412b == f17413c) {
                    return null;
                }
                f17412b += f17414d;
            }
            return this.f18171a.get(f17412b + 1);
        }

        public final Headers b() {
            Object[] array = this.f18171a.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            return new Headers((String[]) array, null);
        }
    }

    /* JADX INFO: renamed from: okhttp3.u$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J%\u0010\t\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\fJ#\u0010\r\u001a\u00020\u000e2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000b\"\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000b\"\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0013H\u0007¢\u0006\u0002\b\u0011J\u001d\u0010\u0014\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0013H\u0007¢\u0006\u0002\b\u000f¨\u0006\u0015"}, d2 = {"Lokhttp3/Headers$Companion;", BuildConfig.FLAVOR, "()V", "checkName", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "checkValue", "value", "get", "namesAndValues", BuildConfig.FLAVOR, "([Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "headersOf", "Lokhttp3/Headers;", "of", "([Ljava/lang/String;)Lokhttp3/Headers;", "-deprecated_of", "headers", BuildConfig.FLAVOR, "toHeaders", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String a(String[] strArr, String str) {
            IntProgression intProgressionA = kotlin.ranges.d.a(kotlin.ranges.d.a(strArr.length - 2, 0), 2);
            int f17412b = intProgressionA.getF17412b();
            int f17413c = intProgressionA.getF17413c();
            int f17414d = intProgressionA.getF17414d();
            if (f17414d >= 0) {
                if (f17412b > f17413c) {
                    return null;
                }
            } else if (f17412b < f17413c) {
                return null;
            }
            while (!kotlin.text.n.a(str, strArr[f17412b], true)) {
                if (f17412b == f17413c) {
                    return null;
                }
                f17412b += f17414d;
            }
            return strArr[f17412b + 1];
        }

        public final Headers a(String... strArr) throws CloneNotSupportedException {
            kotlin.jvm.internal.j.d(strArr, "namesAndValues");
            if (!(strArr.length % 2 == 0)) {
                throw new IllegalArgumentException("Expected alternating header names and values".toString());
            }
            Object objClone = strArr.clone();
            Objects.requireNonNull(objClone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            String[] strArr2 = (String[]) objClone;
            int length = strArr2.length;
            for (int i = 0; i < length; i++) {
                if (!(strArr2[i] != null)) {
                    throw new IllegalArgumentException("Headers cannot be null".toString());
                }
                String str = strArr2[i];
                Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
                strArr2[i] = kotlin.text.n.b((CharSequence) str).toString();
            }
            IntProgression intProgressionA = kotlin.ranges.d.a(kotlin.collections.d.e(strArr2), 2);
            int f17412b = intProgressionA.getF17412b();
            int f17413c = intProgressionA.getF17413c();
            int f17414d = intProgressionA.getF17414d();
            if (f17414d < 0 ? f17412b >= f17413c : f17412b <= f17413c) {
                while (true) {
                    String str2 = strArr2[f17412b];
                    String str3 = strArr2[f17412b + 1];
                    b bVar = this;
                    bVar.a(str2);
                    bVar.a(str3, str2);
                    if (f17412b == f17413c) {
                        break;
                    }
                    f17412b += f17414d;
                }
            }
            return new Headers(strArr2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(String str) {
            String str2 = str;
            if (!(str2.length() > 0)) {
                throw new IllegalArgumentException("name is empty".toString());
            }
            int length = str2.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (!('!' <= cCharAt && '~' >= cCharAt)) {
                    throw new IllegalArgumentException(okhttp3.internal.b.a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(String str, String str2) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (!(cCharAt == '\t' || (' ' <= cCharAt && '~' >= cCharAt))) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(okhttp3.internal.b.a("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i), str2));
                    sb.append(okhttp3.internal.b.c(str2) ? BuildConfig.FLAVOR : ": " + str);
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
        }
    }
}
