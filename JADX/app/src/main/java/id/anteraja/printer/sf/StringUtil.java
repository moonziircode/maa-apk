package id.anteraja.printer.sf;

import com.karumi.dexter.BuildConfig;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.a.a.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\n\u001a\u00020\u00042\u0016\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010\r\u001a\u00020\u0004J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0010J3\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0017\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u0004J\u0016\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0015J\u0010\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004J\u0010\u0010 \u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u0004J\u0016\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004J\u0012\u0010$\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010%\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004J\"\u0010&\u001a\u00020\u00042\u0010\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010\u0004J\u0012\u0010*\u001a\u0004\u0018\u00010\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004J(\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040(2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010,\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lid/anteraja/printer/sf/StringUtil;", BuildConfig.FLAVOR, "()V", "DEFAULT_VALUE_LOGIN_SESSION_ORIGIN_CODE", BuildConfig.FLAVOR, "EMPTY", "numberPattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "whiteSpacePattern", "formatFromMap", "map", BuildConfig.FLAVOR, "str", "formatPrice", "price", BuildConfig.FLAVOR, "formatTemplateString", "context", "Landroid/content/Context;", "templateId", BuildConfig.FLAVOR, "params", BuildConfig.FLAVOR, "(Landroid/content/Context;I[Ljava/lang/Object;)Ljava/lang/String;", "getCityCodeString", "originCode", "getString", "resId", "isBlank", BuildConfig.FLAVOR, "text", "isEmpty", "input", "isEqual", "target", "isNotBlank", "isNumber", "join", "lst", BuildConfig.FLAVOR, "element", "removeAllWhiteSpace", "stringToList", "maxRowCount", "limitRowLength", "printer_release"}, k = 1, mv = {1, 1, 15})
public final class StringUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StringUtil f11145a = new StringUtil();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f11146b = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f11147c = Pattern.compile("\\d+");

    private StringUtil() {
    }

    public final boolean a(String str) {
        return str == null || j.a((Object) BuildConfig.FLAVOR, (Object) str) || j.a((Object) "null", (Object) str);
    }
}
