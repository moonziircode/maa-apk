package androidx.core.e;

import android.text.SpannableStringBuilder;
import com.karumi.dexter.BuildConfig;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final d f1996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final a f1997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final a f1998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1999d;
    private static final String e;
    private final boolean f;
    private final int g;
    private final d h;

    static {
        d dVar = e.f2023c;
        f1996a = dVar;
        f1999d = Character.toString((char) 8206);
        e = Character.toString((char) 8207);
        f1997b = new a(false, 2, dVar);
        f1998c = new a(true, 2, dVar);
    }

    /* JADX INFO: renamed from: androidx.core.e.a$a, reason: collision with other inner class name */
    public static final class C0042a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f2002c;

        public C0042a() {
            a(a.a(Locale.getDefault()));
        }

        private void a(boolean z) {
            this.f2000a = z;
            this.f2002c = a.f1996a;
            this.f2001b = 2;
        }

        private static a b(boolean z) {
            return z ? a.f1998c : a.f1997b;
        }

        public a a() {
            if (this.f2001b == 2 && this.f2002c == a.f1996a) {
                return b(this.f2000a);
            }
            return new a(this.f2000a, this.f2001b, this.f2002c);
        }
    }

    public static a a() {
        return new C0042a().a();
    }

    a(boolean z, int i, d dVar) {
        this.f = z;
        this.g = i;
        this.h = dVar;
    }

    public boolean b() {
        return (this.g & 2) != 0;
    }

    private String a(CharSequence charSequence, d dVar) {
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        if (this.f || !(zA || b(charSequence) == 1)) {
            return this.f ? (!zA || b(charSequence) == -1) ? e : BuildConfig.FLAVOR : BuildConfig.FLAVOR;
        }
        return f1999d;
    }

    private String b(CharSequence charSequence, d dVar) {
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        if (this.f || !(zA || c(charSequence) == 1)) {
            return this.f ? (!zA || c(charSequence) == -1) ? e : BuildConfig.FLAVOR : BuildConfig.FLAVOR;
        }
        return f1999d;
    }

    public String a(String str, d dVar, boolean z) {
        if (str == null) {
            return null;
        }
        return a((CharSequence) str, dVar, z).toString();
    }

    public CharSequence a(CharSequence charSequence, d dVar, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (b() && z) {
            spannableStringBuilder.append((CharSequence) b(charSequence, zA ? e.f2022b : e.f2021a));
        }
        if (zA != this.f) {
            spannableStringBuilder.append(zA ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) a(charSequence, zA ? e.f2022b : e.f2021a));
        }
        return spannableStringBuilder;
    }

    public String a(String str) {
        return a(str, this.h, true);
    }

    public CharSequence a(CharSequence charSequence) {
        return a(charSequence, this.h, true);
    }

    static boolean a(Locale locale) {
        return f.a(locale) == 1;
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).b();
    }

    private static int c(CharSequence charSequence) {
        return new b(charSequence, false).a();
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final byte[] f2003a = new byte[1792];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f2004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f2005c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f2006d;
        private int e;
        private char f;

        static {
            for (int i = 0; i < 1792; i++) {
                f2003a[i] = Character.getDirectionality(i);
            }
        }

        b(CharSequence charSequence, boolean z) {
            this.f2004b = charSequence;
            this.f2005c = z;
            this.f2006d = charSequence.length();
        }

        int a() {
            this.e = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.e < this.f2006d && i == 0) {
                byte bC = c();
                if (bC != 0) {
                    if (bC == 1 || bC == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (bC != 9) {
                        switch (bC) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.e > 0) {
                switch (d()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                }
                i3--;
            }
            return 0;
        }

        int b() {
            this.e = this.f2006d;
            int i = 0;
            int i2 = 0;
            while (this.e > 0) {
                byte bD = d();
                if (bD == 0) {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                        i2 = i;
                    }
                } else if (bD == 1 || bD == 2) {
                    if (i == 0) {
                        return 1;
                    }
                    if (i2 == 0) {
                        i2 = i;
                    }
                } else if (bD != 9) {
                    switch (bD) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                        default:
                            if (i2 == 0) {
                                i2 = i;
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }

        private static byte a(char c2) {
            return c2 < 1792 ? f2003a[c2] : Character.getDirectionality(c2);
        }

        byte c() {
            char cCharAt = this.f2004b.charAt(this.e);
            this.f = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f2004b, this.e);
                this.e += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.e++;
            byte bA = a(this.f);
            if (!this.f2005c) {
                return bA;
            }
            char c2 = this.f;
            if (c2 == '<') {
                return e();
            }
            return c2 == '&' ? g() : bA;
        }

        byte d() {
            char cCharAt = this.f2004b.charAt(this.e - 1);
            this.f = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f2004b, this.e);
                this.e -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.e--;
            byte bA = a(this.f);
            if (!this.f2005c) {
                return bA;
            }
            char c2 = this.f;
            if (c2 == '>') {
                return f();
            }
            return c2 == ';' ? h() : bA;
        }

        private byte e() {
            char cCharAt;
            int i = this.e;
            while (true) {
                int i2 = this.e;
                if (i2 < this.f2006d) {
                    CharSequence charSequence = this.f2004b;
                    this.e = i2 + 1;
                    char cCharAt2 = charSequence.charAt(i2);
                    this.f = cCharAt2;
                    if (cCharAt2 == '>') {
                        return (byte) 12;
                    }
                    if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                        do {
                            int i3 = this.e;
                            if (i3 < this.f2006d) {
                                CharSequence charSequence2 = this.f2004b;
                                this.e = i3 + 1;
                                cCharAt = charSequence2.charAt(i3);
                                this.f = cCharAt;
                            }
                        } while (cCharAt != cCharAt2);
                    }
                } else {
                    this.e = i;
                    this.f = '<';
                    return (byte) 13;
                }
            }
        }

        private byte f() {
            char cCharAt;
            int i = this.e;
            while (true) {
                int i2 = this.e;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f2004b;
                int i3 = i2 - 1;
                this.e = i3;
                char cCharAt2 = charSequence.charAt(i3);
                this.f = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i4 = this.e;
                        if (i4 > 0) {
                            CharSequence charSequence2 = this.f2004b;
                            int i5 = i4 - 1;
                            this.e = i5;
                            cCharAt = charSequence2.charAt(i5);
                            this.f = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
            this.e = i;
            this.f = '>';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i = this.e;
                if (i >= this.f2006d) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f2004b;
                this.e = i + 1;
                cCharAt = charSequence.charAt(i);
                this.f = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i = this.e;
            do {
                int i2 = this.e;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f2004b;
                int i3 = i2 - 1;
                this.e = i3;
                cCharAt = charSequence.charAt(i3);
                this.f = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.e = i;
            this.f = ';';
            return (byte) 13;
        }
    }
}
