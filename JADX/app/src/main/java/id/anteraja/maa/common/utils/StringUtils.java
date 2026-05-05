package id.anteraja.maa.common.utils;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.common.a;
import id.anteraja.maa.common.app.CommonLib;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.StringTokenizer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;

/* JADX INFO: renamed from: id.anteraja.maa.common.utils.x, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J\u001e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010J$\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004J\"\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u0004J\u0006\u0010\u001f\u001a\u00020\u0004J\u0016\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J\u001e\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020%J\u0016\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\u0004J\u000e\u0010&\u001a\u00020\u00042\u0006\u0010$\u001a\u00020%J\u0016\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u0004J\u0006\u0010*\u001a\u00020%J\u0010\u0010+\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u0004J\u001e\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0010J\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0004J\u001a\u00103\u001a\u0002012\b\u00104\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0007J\u000e\u00105\u001a\u0002012\u0006\u0010\u0018\u001a\u00020\u0004J\u001e\u00106\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u00010\u0004072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u001e\u00108\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u00010\u0004072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u000e\u00109\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004J\u0010\u0010:\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004J\f\u0010;\u001a\u00020\u0004*\u0004\u0018\u00010\u0001J \u0010<\u001a\u00020\u0004*\u0004\u0018\u00010\u00012\b\b\u0002\u0010=\u001a\u00020\u00102\b\b\u0002\u0010>\u001a\u000201¨\u0006?"}, d2 = {"Lid/anteraja/maa/common/utils/StringUtils;", BuildConfig.FLAVOR, "()V", "addWhitespaceEvery3Chars", BuildConfig.FLAVOR, "input", "convertDateFormat", "inputDate", "inputFormat", "outputFormat", "convertStringDate", "dateInput", "formatInput", "formatResult", "doubleToStringFormating", "number", BuildConfig.FLAVOR, "formatDateTime", "dateTime", "Ljava/util/Date;", "style", "local", "Ljava/util/Locale;", "formatPhoneNumberId", "value", "formatPhoneNumberReplace", "formatStringtoDate", "dateStr", "formatThousandIndonesian", "getCurrentTime", "pattern", "getCurrentTimeIso", "getDateFromIso8601", "timestamp", "frmatOrigin", "getDateFromLong", "millis", BuildConfig.FLAVOR, "getHourFromLong", "getPriorDay", "daysAgo", BuildConfig.FLAVOR, "getTimestampLong", "getTodayTime", "getVolumetricWeight", "length", "width", "height", "isAwb", BuildConfig.FLAVOR, "text", "isExceedTime", "threshold", "isPhoneNumberValid", "normalizeDialerPhoneNumber", "Lkotlin/Pair;", "normalizeWhatsappPhoneNumber", "serviceConverter", "submissionConverter", "toKgText", "toSafeIdr", "defaultValue", "allowNegative", "common_release"}, k = 1, mv = {1, 1, 15})
public final class StringUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StringUtils f16651a = new StringUtils();

    private StringUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0003  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L5
        L3:
            r9 = r0
            goto L1e
        L5:
            boolean r1 = r9 instanceof java.lang.Number
            if (r1 == 0) goto L14
            java.lang.Number r9 = (java.lang.Number) r9
            double r1 = r9.doubleValue()
            java.lang.Double r9 = java.lang.Double.valueOf(r1)
            goto L1e
        L14:
            boolean r1 = r9 instanceof java.lang.String
            if (r1 == 0) goto L3
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Double r9 = kotlin.text.n.b(r9)
        L1e:
            r1 = 1
            r2 = 0
            if (r9 == 0) goto L4c
            r3 = r9
            java.lang.Number r3 = (java.lang.Number) r3
            double r3 = r3.doubleValue()
            boolean r5 = java.lang.Double.isInfinite(r3)
            if (r5 != 0) goto L37
            boolean r5 = java.lang.Double.isNaN(r3)
            if (r5 != 0) goto L37
            r5 = 1
            goto L38
        L37:
            r5 = 0
        L38:
            if (r5 == 0) goto L41
            double r5 = (double) r2
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L41
            r3 = 1
            goto L42
        L41:
            r3 = 0
        L42:
            if (r3 == 0) goto L45
            r0 = r9
        L45:
            if (r0 == 0) goto L4c
            double r3 = r0.doubleValue()
            goto L4e
        L4c:
            r3 = 0
        L4e:
            kotlin.f.b.v r9 = kotlin.jvm.internal.StringCompanionObject.f17404a
            java.util.Locale r9 = java.util.Locale.US
            java.lang.String r0 = "Locale.US"
            kotlin.jvm.internal.j.a(r9, r0)
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r5 = 1000(0x3e8, float:1.401E-42)
            double r5 = (double) r5
            double r3 = r3 / r5
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            r0[r2] = r3
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "%.1f"
            java.lang.String r9 = java.lang.String.format(r9, r1, r0)
            java.lang.String r0 = "java.lang.String.format(locale, format, *args)"
            kotlin.jvm.internal.j.b(r9, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.common.utils.StringUtils.a(java.lang.Object):java.lang.String");
    }

    public static /* synthetic */ String a(StringUtils stringUtils, Object obj, double d2, boolean z, int i, Object obj2) {
        if ((i & 1) != 0) {
            d2 = 0.0d;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return stringUtils.a(obj, d2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0003  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a(java.lang.Object r8, double r9, boolean r11) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L5
        L3:
            r8 = r0
            goto L1e
        L5:
            boolean r1 = r8 instanceof java.lang.Number
            if (r1 == 0) goto L14
            java.lang.Number r8 = (java.lang.Number) r8
            double r1 = r8.doubleValue()
            java.lang.Double r8 = java.lang.Double.valueOf(r1)
            goto L1e
        L14:
            boolean r1 = r8 instanceof java.lang.String
            if (r1 == 0) goto L3
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Double r8 = kotlin.text.n.b(r8)
        L1e:
            r1 = 1
            r2 = 0
            if (r8 == 0) goto L4d
            r3 = r8
            java.lang.Number r3 = (java.lang.Number) r3
            double r3 = r3.doubleValue()
            boolean r5 = java.lang.Double.isInfinite(r3)
            if (r5 != 0) goto L37
            boolean r5 = java.lang.Double.isNaN(r3)
            if (r5 != 0) goto L37
            r5 = 1
            goto L38
        L37:
            r5 = 0
        L38:
            if (r5 == 0) goto L43
            if (r11 != 0) goto L41
            double r5 = (double) r2
            int r11 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r11 < 0) goto L43
        L41:
            r11 = 1
            goto L44
        L43:
            r11 = 0
        L44:
            if (r11 == 0) goto L47
            r0 = r8
        L47:
            if (r0 == 0) goto L4d
            double r9 = r0.doubleValue()
        L4d:
            kotlin.f.b.v r8 = kotlin.jvm.internal.StringCompanionObject.f17404a
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r11 = "Locale.US"
            kotlin.jvm.internal.j.a(r8, r11)
            java.lang.Object[] r11 = new java.lang.Object[r1]
            java.lang.Double r9 = java.lang.Double.valueOf(r9)
            r11[r2] = r9
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r11, r1)
            java.lang.String r10 = "%,.0f"
            java.lang.String r8 = java.lang.String.format(r8, r10, r9)
            java.lang.String r9 = "java.lang.String.format(locale, format, *args)"
            kotlin.jvm.internal.j.b(r8, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.common.utils.StringUtils.a(java.lang.Object, double, boolean):java.lang.String");
    }

    public final String a(String str) {
        kotlin.jvm.internal.j.c(str, "input");
        return kotlin.collections.j.a(kotlin.text.n.c((CharSequence) str, 3), " ", null, null, 0, null, null, 62, null);
    }

    public final String a(double d2) {
        int iA = kotlin.text.n.a((CharSequence) String.valueOf(d2), '.', 0, false, 6, (Object) null);
        if (iA != -1 && iA < r0.length() - 1) {
            return String.valueOf((int) d2);
        }
        return String.valueOf(d2);
    }

    public final String b(String str) {
        kotlin.jvm.internal.j.c(str, "value");
        int iHashCode = str.hashCode();
        if (iHashCode != 2486) {
            if (iHashCode != 2641) {
                if (iHashCode != 81012) {
                    if (iHashCode == 81954 && str.equals("SDS")) {
                        return "Same Day Service";
                    }
                } else if (str.equals("REG")) {
                    return "Reguler";
                }
            } else if (str.equals("SD")) {
                return "Same Day";
            }
        } else if (str.equals("ND")) {
            return "Next Day";
        }
        return BuildConfig.FLAVOR;
    }

    public final String c(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -847466697) {
                if (iHashCode != -798256624) {
                    if (iHashCode == -296599785 && str.equals("STORE_CLOSING")) {
                        String string = CommonLib.f16471b.a().getString(a.d.e);
                        kotlin.jvm.internal.j.a((Object) string, "CommonLib.mContext.getSt…ing.maa_label_tutup_toko)");
                        return string;
                    }
                } else if (str.equals("AWB_ROLL")) {
                    String string2 = CommonLib.f16471b.a().getString(a.d.f16462b);
                    kotlin.jvm.internal.j.a((Object) string2, "CommonLib.mContext.getSt…tring.maa_label_awb_roll)");
                    return string2;
                }
            } else if (str.equals("CONTRACT_TERMINATION")) {
                String string3 = CommonLib.f16471b.a().getString(a.d.f16464d);
                kotlin.jvm.internal.j.a((Object) string3, "CommonLib.mContext.getSt…label_terminate_contract)");
                return string3;
            }
        }
        return "UNKNOWN";
    }

    public final String d(String str) {
        kotlin.jvm.internal.j.c(str, "value");
        try {
            String strNextToken = new StringTokenizer(NumberFormat.getNumberInstance(Locale.US).format((long) Double.parseDouble(str)), ".").nextToken();
            kotlin.jvm.internal.j.a((Object) strNextToken, "result");
            return kotlin.text.n.a(strNextToken, ",", ".", false, 4, (Object) null);
        } catch (NumberFormatException unused) {
            return "ERROR NUMBER FORMAT";
        }
    }

    public final String a(Date date, String str, Locale locale) {
        SimpleDateFormat simpleDateFormat;
        kotlin.jvm.internal.j.c(date, "dateTime");
        kotlin.jvm.internal.j.c(str, "style");
        try {
            if (locale == null) {
                simpleDateFormat = new SimpleDateFormat(str);
            } else {
                simpleDateFormat = new SimpleDateFormat(str, locale);
            }
            return simpleDateFormat.format(date);
        } catch (IllegalArgumentException unused) {
            return "ERROR DATE FORMAT";
        }
    }

    public final Date a(String str, String str2, Locale locale) {
        SimpleDateFormat simpleDateFormat;
        kotlin.jvm.internal.j.c(str, "dateStr");
        kotlin.jvm.internal.j.c(str2, "style");
        try {
            if (locale == null) {
                simpleDateFormat = new SimpleDateFormat(str2);
            } else {
                simpleDateFormat = new SimpleDateFormat(str2, locale);
            }
            Date date = simpleDateFormat.parse(str);
            kotlin.jvm.internal.j.a((Object) date, "date");
            return date;
        } catch (IllegalArgumentException unused) {
            return new Date(0L);
        } catch (ParseException unused2) {
            return new Date(0L);
        }
    }

    public final String a(String str, String str2) {
        kotlin.jvm.internal.j.c(str, "timestamp");
        kotlin.jvm.internal.j.c(str2, "formatResult");
        Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").parse(str);
        kotlin.jvm.internal.j.a((Object) date, "date1");
        String strA = a(date, str2, (Locale) null);
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        return strA;
    }

    public final String a(String str, String str2, String str3) {
        kotlin.jvm.internal.j.c(str, "timestamp");
        kotlin.jvm.internal.j.c(str2, "frmatOrigin");
        kotlin.jvm.internal.j.c(str3, "formatResult");
        Date date = new SimpleDateFormat(str2).parse(str);
        kotlin.jvm.internal.j.a((Object) date, "date1");
        String strA = a(date, str3, (Locale) null);
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        return strA;
    }

    public final String b(String str, String str2, String str3) {
        kotlin.jvm.internal.j.c(str, "dateInput");
        kotlin.jvm.internal.j.c(str2, "formatInput");
        kotlin.jvm.internal.j.c(str3, "formatResult");
        Locale locale = Locale.getDefault();
        String strA = a(a(str, str2, locale), str3, locale);
        return strA != null ? strA : BuildConfig.FLAVOR;
    }

    public final String c(String str, String str2, String str3) {
        kotlin.jvm.internal.j.c(str, "inputDate");
        kotlin.jvm.internal.j.c(str2, "inputFormat");
        kotlin.jvm.internal.j.c(str3, "outputFormat");
        String str4 = new SimpleDateFormat(str3, Locale.getDefault()).format(new SimpleDateFormat(str2, Locale.getDefault()).parse(str));
        kotlin.jvm.internal.j.a((Object) str4, "outputFormat.format(date)");
        return str4;
    }

    public final String a(long j) {
        String strA = a(new Date(j), "dd MMM yyyy", (Locale) null);
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        return strA;
    }

    public final String a(long j, String str) {
        kotlin.jvm.internal.j.c(str, "style");
        String strA = a(new Date(j), str, (Locale) null);
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        return strA;
    }

    public final String b(long j) {
        String strA = a(new Date(j), "HH:mm", (Locale) null);
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        return strA;
    }

    public final String e(String str) {
        kotlin.jvm.internal.j.c(str, "value");
        return new Regex("^(0|\\+62|62)").a(str, "0");
    }

    public final String f(String str) {
        kotlin.jvm.internal.j.c(str, "value");
        return new Regex("^(0)").a(str, "62");
    }

    public final boolean g(String str) {
        kotlin.jvm.internal.j.c(str, "value");
        return new Regex("^(0|62)").b(str) && str.length() >= 10;
    }

    public final boolean b(String str, String str2) {
        kotlin.jvm.internal.j.c(str2, "pattern");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2);
            Date date = simpleDateFormat.parse(i(str2));
            String str3 = str;
            if (str3 == null || str3.length() == 0) {
                return false;
            }
            if (date.compareTo(simpleDateFormat.parse(str)) >= 0) {
                return true;
            }
        } catch (IllegalArgumentException unused) {
        }
        return false;
    }

    public final boolean h(String str) {
        kotlin.jvm.internal.j.c(str, "text");
        if (str.length() == 14) {
            if (new Regex("[0-9]+").b(str)) {
                return true;
            }
        }
        return false;
    }

    public final String a() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        kotlin.jvm.internal.j.a((Object) calendar, "today");
        String str = simpleDateFormat.format(calendar.getTime());
        kotlin.jvm.internal.j.a((Object) str, "SimpleDateFormat(\"yyyy-M…S'Z'\").format(today.time)");
        return str;
    }

    public final String i(String str) {
        kotlin.jvm.internal.j.c(str, "pattern");
        Calendar calendar = Calendar.getInstance();
        kotlin.jvm.internal.j.a((Object) calendar, "cal");
        return new SimpleDateFormat(str, Locale.getDefault()).format(calendar.getTime());
    }

    public final String a(int i, String str) {
        kotlin.jvm.internal.j.c(str, "pattern");
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, -i);
        kotlin.jvm.internal.j.a((Object) calendar, "cal");
        String str2 = new SimpleDateFormat(str, Locale.getDefault()).format(calendar.getTime());
        kotlin.jvm.internal.j.a((Object) str2, "dateFormat.format(date)");
        return str2;
    }

    public final String j(String str) {
        kotlin.jvm.internal.j.c(str, "pattern");
        Calendar calendar = Calendar.getInstance();
        kotlin.jvm.internal.j.a((Object) calendar, "cal");
        return new SimpleDateFormat(str, Locale.getDefault()).format(calendar.getTime());
    }

    public final double a(double d2, double d3, double d4) {
        double d5 = ((d2 * d3) * d4) / ((double) 6000);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f17404a;
        Locale locale = Locale.US;
        kotlin.jvm.internal.j.a((Object) locale, "Locale.US");
        String str = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d5)}, 1));
        kotlin.jvm.internal.j.b(str, "java.lang.String.format(locale, format, *args)");
        return Double.parseDouble(str);
    }

    public final Pair<Boolean, String> k(String str) {
        String str2 = str;
        if (str2 == null || kotlin.text.n.a((CharSequence) str2)) {
            return new Pair<>(false, "Nomor telepon tidak boleh kosong");
        }
        String strA = kotlin.text.n.a(kotlin.text.n.a(kotlin.text.n.a(new Regex("\\s").a(str2, BuildConfig.FLAVOR), "-", BuildConfig.FLAVOR, false, 4, (Object) null), "(", BuildConfig.FLAVOR, false, 4, (Object) null), ")", BuildConfig.FLAVOR, false, 4, (Object) null);
        if (kotlin.text.n.b(strA, "+", false, 2, (Object) null)) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type java.lang.String");
            strA = strA.substring(1);
            kotlin.jvm.internal.j.b(strA, "(this as java.lang.String).substring(startIndex)");
        }
        if (!new Regex("^\\d+$").a(strA)) {
            return new Pair<>(false, "Nomor telepon tidak valid");
        }
        if (kotlin.text.n.b(strA, "0", false, 2, (Object) null)) {
            StringBuilder sb = new StringBuilder();
            sb.append("62");
            Objects.requireNonNull(strA, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strA.substring(1);
            kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.String).substring(startIndex)");
            sb.append(strSubstring);
            strA = sb.toString();
        } else if (!kotlin.text.n.b(strA, "62", false, 2, (Object) null)) {
            return new Pair<>(false, "Nomor telepon tidak valid");
        }
        int length = strA.length();
        if (10 > length || 13 < length) {
            return new Pair<>(false, "Nomor telepon tidak valid");
        }
        return new Pair<>(true, strA);
    }

    public final Pair<Boolean, String> l(String str) {
        String str2 = str;
        if (str2 == null || kotlin.text.n.a((CharSequence) str2)) {
            return new Pair<>(false, "Nomor telepon tidak boleh kosong");
        }
        String strA = kotlin.text.n.a(kotlin.text.n.a(kotlin.text.n.a(new Regex("\\s").a(str2, BuildConfig.FLAVOR), "-", BuildConfig.FLAVOR, false, 4, (Object) null), "(", BuildConfig.FLAVOR, false, 4, (Object) null), ")", BuildConfig.FLAVOR, false, 4, (Object) null);
        if (kotlin.text.n.b(strA, "+", false, 2, (Object) null)) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type java.lang.String");
            strA = strA.substring(1);
            kotlin.jvm.internal.j.b(strA, "(this as java.lang.String).substring(startIndex)");
        }
        if (!new Regex("^\\d+$").a(strA)) {
            return new Pair<>(false, "Nomor telepon tidak valid");
        }
        if (kotlin.text.n.b(strA, "0", false, 2, (Object) null)) {
            StringBuilder sb = new StringBuilder();
            sb.append("62");
            Objects.requireNonNull(strA, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strA.substring(1);
            kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.String).substring(startIndex)");
            sb.append(strSubstring);
            strA = sb.toString();
        } else if (!kotlin.text.n.b(strA, "62", false, 2, (Object) null)) {
            return new Pair<>(false, "Nomor telepon tidak valid");
        }
        if (!kotlin.text.n.b(strA, "628", false, 2, (Object) null)) {
            return new Pair<>(false, "Nomor telepon tidak valid");
        }
        int length = strA.length();
        if (11 > length || 14 < length) {
            return new Pair<>(false, "Nomor telepon tidak valid");
        }
        return new Pair<>(true, '+' + strA);
    }
}
