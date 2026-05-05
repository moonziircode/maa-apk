package com.google.c.f.a.a.a;

import com.karumi.dexter.R;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.c.a f9317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f9318b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f9319c = new StringBuilder();

    s(com.google.c.c.a aVar) {
        this.f9317a = aVar;
    }

    String a(StringBuilder sb, int i) throws com.google.c.k, com.google.c.g {
        String str = null;
        while (true) {
            o oVarA = a(i, str);
            String strA = r.a(oVarA.a());
            if (strA != null) {
                sb.append(strA);
            }
            String strValueOf = oVarA.b() ? String.valueOf(oVarA.c()) : null;
            if (i != oVarA.e()) {
                i = oVarA.e();
                str = strValueOf;
            } else {
                return sb.toString();
            }
        }
    }

    private boolean a(int i) {
        if (i + 7 > this.f9317a.a()) {
            return i + 4 <= this.f9317a.a();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 < i3) {
                if (this.f9317a.a(i2)) {
                    return true;
                }
                i2++;
            } else {
                return this.f9317a.a(i3);
            }
        }
    }

    private p b(int i) throws com.google.c.g {
        int i2 = i + 7;
        if (i2 > this.f9317a.a()) {
            int iA = a(i, 4);
            if (iA == 0) {
                return new p(this.f9317a.a(), 10, 10);
            }
            return new p(this.f9317a.a(), iA - 1, 10);
        }
        int iA2 = a(i, 7) - 8;
        return new p(i2, iA2 / 11, iA2 % 11);
    }

    int a(int i, int i2) {
        return a(this.f9317a, i, i2);
    }

    static int a(com.google.c.c.a aVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (aVar.a(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    o a(int i, String str) throws com.google.c.g {
        this.f9319c.setLength(0);
        if (str != null) {
            this.f9319c.append(str);
        }
        this.f9318b.a(i);
        o oVarA = a();
        if (oVarA != null && oVarA.b()) {
            return new o(this.f9318b.a(), this.f9319c.toString(), oVarA.c());
        }
        return new o(this.f9318b.a(), this.f9319c.toString());
    }

    private o a() throws com.google.c.g {
        l lVarB;
        boolean zB;
        do {
            int iA = this.f9318b.a();
            if (this.f9318b.b()) {
                lVarB = d();
                zB = lVarB.b();
            } else if (this.f9318b.c()) {
                lVarB = c();
                zB = lVarB.b();
            } else {
                lVarB = b();
                zB = lVarB.b();
            }
            if (!(iA != this.f9318b.a()) && !zB) {
                break;
            }
        } while (!zB);
        return lVarB.a();
    }

    private l b() throws com.google.c.g {
        o oVar;
        while (a(this.f9318b.a())) {
            p pVarB = b(this.f9318b.a());
            this.f9318b.a(pVarB.e());
            if (pVarB.c()) {
                if (pVarB.d()) {
                    oVar = new o(this.f9318b.a(), this.f9319c.toString());
                } else {
                    oVar = new o(this.f9318b.a(), this.f9319c.toString(), pVarB.b());
                }
                return new l(oVar, true);
            }
            this.f9319c.append(pVarB.a());
            if (pVarB.d()) {
                return new l(new o(this.f9318b.a(), this.f9319c.toString()), true);
            }
            this.f9319c.append(pVarB.b());
        }
        if (i(this.f9318b.a())) {
            this.f9318b.e();
            this.f9318b.b(4);
        }
        return new l(false);
    }

    private l c() throws com.google.c.g {
        while (c(this.f9318b.a())) {
            n nVarD = d(this.f9318b.a());
            this.f9318b.a(nVarD.e());
            if (nVarD.b()) {
                return new l(new o(this.f9318b.a(), this.f9319c.toString()), true);
            }
            this.f9319c.append(nVarD.a());
        }
        if (h(this.f9318b.a())) {
            this.f9318b.b(3);
            this.f9318b.d();
        } else if (g(this.f9318b.a())) {
            if (this.f9318b.a() + 5 < this.f9317a.a()) {
                this.f9318b.b(5);
            } else {
                this.f9318b.a(this.f9317a.a());
            }
            this.f9318b.e();
        }
        return new l(false);
    }

    private l d() {
        while (e(this.f9318b.a())) {
            n nVarF = f(this.f9318b.a());
            this.f9318b.a(nVarF.e());
            if (nVarF.b()) {
                return new l(new o(this.f9318b.a(), this.f9319c.toString()), true);
            }
            this.f9319c.append(nVarF.a());
        }
        if (h(this.f9318b.a())) {
            this.f9318b.b(3);
            this.f9318b.d();
        } else if (g(this.f9318b.a())) {
            if (this.f9318b.a() + 5 < this.f9317a.a()) {
                this.f9318b.b(5);
            } else {
                this.f9318b.a(this.f9317a.a());
            }
            this.f9318b.f();
        }
        return new l(false);
    }

    private boolean c(int i) {
        int iA;
        if (i + 5 > this.f9317a.a()) {
            return false;
        }
        int iA2 = a(i, 5);
        if (iA2 >= 5 && iA2 < 16) {
            return true;
        }
        if (i + 7 > this.f9317a.a()) {
            return false;
        }
        int iA3 = a(i, 7);
        if (iA3 < 64 || iA3 >= 116) {
            return i + 8 <= this.f9317a.a() && (iA = a(i, 8)) >= 232 && iA < 253;
        }
        return true;
    }

    private n d(int i) throws com.google.c.g {
        char c2;
        int iA = a(i, 5);
        if (iA == 15) {
            return new n(i + 5, '$');
        }
        if (iA >= 5 && iA < 15) {
            return new n(i + 5, (char) ((iA + 48) - 5));
        }
        int iA2 = a(i, 7);
        if (iA2 >= 64 && iA2 < 90) {
            return new n(i + 7, (char) (iA2 + 1));
        }
        if (iA2 >= 90 && iA2 < 116) {
            return new n(i + 7, (char) (iA2 + 7));
        }
        switch (a(i, 8)) {
            case 232:
                c2 = '!';
                break;
            case 233:
                c2 = '\"';
                break;
            case 234:
                c2 = '%';
                break;
            case 235:
                c2 = '&';
                break;
            case 236:
                c2 = '\'';
                break;
            case 237:
                c2 = '(';
                break;
            case 238:
                c2 = ')';
                break;
            case 239:
                c2 = '*';
                break;
            case 240:
                c2 = '+';
                break;
            case 241:
                c2 = ',';
                break;
            case 242:
                c2 = '-';
                break;
            case 243:
                c2 = '.';
                break;
            case 244:
                c2 = '/';
                break;
            case 245:
                c2 = ':';
                break;
            case 246:
                c2 = ';';
                break;
            case 247:
                c2 = '<';
                break;
            case 248:
                c2 = '=';
                break;
            case 249:
                c2 = '>';
                break;
            case SQLiteDatabase.MAX_SQL_CACHE_SIZE /* 250 */:
                c2 = '?';
                break;
            case 251:
                c2 = '_';
                break;
            case 252:
                c2 = ' ';
                break;
            default:
                throw com.google.c.g.a();
        }
        return new n(i + 8, c2);
    }

    private boolean e(int i) {
        int iA;
        if (i + 5 > this.f9317a.a()) {
            return false;
        }
        int iA2 = a(i, 5);
        if (iA2 < 5 || iA2 >= 16) {
            return i + 6 <= this.f9317a.a() && (iA = a(i, 6)) >= 16 && iA < 63;
        }
        return true;
    }

    private n f(int i) {
        char c2;
        int iA = a(i, 5);
        if (iA == 15) {
            return new n(i + 5, '$');
        }
        if (iA >= 5 && iA < 15) {
            return new n(i + 5, (char) ((iA + 48) - 5));
        }
        int iA2 = a(i, 6);
        if (iA2 >= 32 && iA2 < 58) {
            return new n(i + 6, (char) (iA2 + 33));
        }
        switch (iA2) {
            case 58:
                c2 = '*';
                break;
            case 59:
                c2 = ',';
                break;
            case 60:
                c2 = '-';
                break;
            case 61:
                c2 = '.';
                break;
            case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                c2 = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(iA2)));
        }
        return new n(i + 6, c2);
    }

    private boolean g(int i) {
        int i2;
        if (i + 1 > this.f9317a.a()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.f9317a.a(); i3++) {
            if (i3 == 2) {
                if (!this.f9317a.a(i + 2)) {
                    return false;
                }
            } else if (this.f9317a.a(i2)) {
                return false;
            }
        }
        return true;
    }

    private boolean h(int i) {
        int i2 = i + 3;
        if (i2 > this.f9317a.a()) {
            return false;
        }
        while (i < i2) {
            if (this.f9317a.a(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    private boolean i(int i) {
        int i2;
        if (i + 1 > this.f9317a.a()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.f9317a.a(); i3++) {
            if (this.f9317a.a(i2)) {
                return false;
            }
        }
        return true;
    }
}
