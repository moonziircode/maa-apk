package kotlin.text;

import com.karumi.dexter.BuildConfig;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: kotlin.l.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0010\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lkotlin/text/Charsets;", BuildConfig.FLAVOR, "()V", "ISO_8859_1", "Ljava/nio/charset/Charset;", "US_ASCII", "UTF_16", "UTF_16BE", "UTF_16LE", "UTF_32", "UTF32", "()Ljava/nio/charset/Charset;", "UTF_32BE", "UTF32_BE", "UTF_32LE", "UTF32_LE", "UTF_8", "utf_32", "utf_32be", "utf_32le", "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
public final class Charsets {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f17438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f17439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f17440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f17441d;
    public static final Charset e;
    public static final Charset f;
    public static final Charsets g = new Charsets();
    private static Charset h;
    private static Charset i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        j.b(charsetForName, "Charset.forName(\"UTF-8\")");
        f17438a = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        j.b(charsetForName2, "Charset.forName(\"UTF-16\")");
        f17439b = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        j.b(charsetForName3, "Charset.forName(\"UTF-16BE\")");
        f17440c = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        j.b(charsetForName4, "Charset.forName(\"UTF-16LE\")");
        f17441d = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        j.b(charsetForName5, "Charset.forName(\"US-ASCII\")");
        e = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        j.b(charsetForName6, "Charset.forName(\"ISO-8859-1\")");
        f = charsetForName6;
    }

    private Charsets() {
    }

    public final Charset a() {
        Charset charset = h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        j.b(charsetForName, "Charset.forName(\"UTF-32LE\")");
        h = charsetForName;
        return charsetForName;
    }

    public final Charset b() {
        Charset charset = i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        j.b(charsetForName, "Charset.forName(\"UTF-32BE\")");
        i = charsetForName;
        return charsetForName;
    }
}
