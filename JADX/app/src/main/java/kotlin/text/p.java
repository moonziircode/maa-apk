package kotlin.text;

import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\u001a!\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0002\b\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0002¢\u0006\u0002\b\u0007\u001a\u0014\u0010\b\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001aJ\u0010\t\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0082\b¢\u0006\u0002\b\u000e\u001a\u0014\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u001a\u001e\u0010\u0011\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u001a\n\u0010\u0013\u001a\u00020\u0002*\u00020\u0002\u001a\u0014\u0010\u0014\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002¨\u0006\u0015"}, d2 = {"getIndentFunction", "Lkotlin/Function1;", BuildConfig.FLAVOR, "indent", "getIndentFunction$StringsKt__IndentKt", "indentWidth", BuildConfig.FLAVOR, "indentWidth$StringsKt__IndentKt", "prependIndent", "reindent", BuildConfig.FLAVOR, "resultSizeEstimate", "indentAddFunction", "indentCutFunction", "reindent$StringsKt__IndentKt", "replaceIndent", "newIndent", "replaceIndentByMargin", "marginPrefix", "trimIndent", "trimMargin", "kotlin-stdlib"}, k = 5, mv = {1, 4, 1}, xi = 1, xs = "kotlin/text/StringsKt")
public class p extends o {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "line", "invoke"}, k = 3, mv = {1, 4, 1})
    static final class a extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f17463a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String a(String str) {
            j.d(str, "line");
            return str;
        }
    }

    public static /* synthetic */ String a(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return n.a(str, str2);
    }

    public static final String a(String str, String str2) {
        j.d(str, "$this$trimMargin");
        j.d(str2, "marginPrefix");
        return n.a(str, BuildConfig.FLAVOR, str2);
    }

    public static final String a(String str, String str2, String str3) {
        int i;
        String strA;
        j.d(str, "$this$replaceIndentByMargin");
        j.d(str2, "newIndent");
        j.d(str3, "marginPrefix");
        if (!(!n.a((CharSequence) str3))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List<String> listF = n.f(str);
        int length = str.length() + (str2.length() * listF.size());
        Function1<String, String> function1C = c(str2);
        int iA = kotlin.collections.j.a((List) listF);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : listF) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.j.b();
            }
            String str4 = (String) obj;
            String strSubstring = null;
            if ((i2 != 0 && i2 != iA) || !n.a((CharSequence) str4)) {
                int length2 = str4.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i = -1;
                        break;
                    }
                    if (!kotlin.text.a.a(r0.charAt(i4))) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
                if (i != -1) {
                    int i5 = i;
                    if (n.a(str4, str3, i, false, 4, (Object) null)) {
                        int length3 = i5 + str3.length();
                        Objects.requireNonNull(str4, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str4.substring(length3);
                        j.b(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    }
                }
                if (strSubstring != null && (strA = function1C.a(strSubstring)) != null) {
                    str4 = strA;
                }
                strSubstring = str4;
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i2 = i3;
        }
        String string = ((StringBuilder) kotlin.collections.j.a(arrayList, new StringBuilder(length), (R.styleable.AppCompatTheme_windowNoTitle & 2) != 0 ? ", " : "\n", (R.styleable.AppCompatTheme_windowNoTitle & 4) != 0 ? BuildConfig.FLAVOR : null, (R.styleable.AppCompatTheme_windowNoTitle & 8) != 0 ? BuildConfig.FLAVOR : null, (R.styleable.AppCompatTheme_windowNoTitle & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowNoTitle & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowNoTitle & 64) != 0 ? (Function1) null : null)).toString();
        j.b(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static final String a(String str) {
        j.d(str, "$this$trimIndent");
        return n.b(str, BuildConfig.FLAVOR);
    }

    public static final String b(String str, String str2) {
        String str3;
        String strA;
        j.d(str, "$this$replaceIndent");
        j.d(str2, "newIndent");
        List<String> listF = n.f(str);
        List<String> list = listF;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!n.a((CharSequence) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(kotlin.collections.j.a((Iterable) arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(b((String) it.next())));
        }
        Integer num = (Integer) kotlin.collections.j.f((Iterable) arrayList3);
        int i = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listF.size());
        Function1<String, String> function1C = c(str2);
        int iA = kotlin.collections.j.a((List) listF);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.j.b();
            }
            String str4 = (String) obj2;
            if ((i == 0 || i == iA) && n.a((CharSequence) str4)) {
                str3 = null;
            } else {
                String strC = n.c(str4, iIntValue);
                if (strC != null && (strA = function1C.a(strC)) != null) {
                    str4 = strA;
                }
                str3 = str4;
            }
            if (str3 != null) {
                arrayList4.add(str3);
            }
            i = i2;
        }
        String string = ((StringBuilder) kotlin.collections.j.a(arrayList4, new StringBuilder(length), (R.styleable.AppCompatTheme_windowNoTitle & 2) != 0 ? ", " : "\n", (R.styleable.AppCompatTheme_windowNoTitle & 4) != 0 ? BuildConfig.FLAVOR : null, (R.styleable.AppCompatTheme_windowNoTitle & 8) != 0 ? BuildConfig.FLAVOR : null, (R.styleable.AppCompatTheme_windowNoTitle & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowNoTitle & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowNoTitle & 64) != 0 ? (Function1) null : null)).toString();
        j.b(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    private static final int b(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (!kotlin.text.a.a(r0.charAt(i))) {
                break;
            }
            i++;
        }
        return i == -1 ? str.length() : i;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "line", "invoke"}, k = 3, mv = {1, 4, 1})
    static final class b extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f17464a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f17464a = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public final String a(String str) {
            j.d(str, "line");
            return this.f17464a + str;
        }
    }

    private static final Function1<String, String> c(String str) {
        return str.length() == 0 ? a.f17463a : new b(str);
    }
}
