package com.google.c.d.a;

import com.google.c.g;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f9253b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f9255d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f9252a = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f9254c = {'*', '*', '*', ' ', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    private static final char[] e = {'`', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '{', '|', '}', '~', 127};

    private enum a {
        PAD_ENCODE,
        ASCII_ENCODE,
        C40_ENCODE,
        TEXT_ENCODE,
        ANSIX12_ENCODE,
        EDIFACT_ENCODE,
        BASE256_ENCODE
    }

    static {
        char[] cArr = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};
        f9253b = cArr;
        f9255d = cArr;
    }

    static com.google.c.c.e a(byte[] bArr) throws g {
        com.google.c.c.c cVar = new com.google.c.c.c(bArr);
        StringBuilder sb = new StringBuilder(100);
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        a aVarA = a.ASCII_ENCODE;
        do {
            if (aVarA == a.ASCII_ENCODE) {
                aVarA = a(cVar, sb, sb2);
            } else {
                int i = AnonymousClass1.f9256a[aVarA.ordinal()];
                if (i == 1) {
                    a(cVar, sb);
                } else if (i == 2) {
                    b(cVar, sb);
                } else if (i == 3) {
                    c(cVar, sb);
                } else if (i == 4) {
                    d(cVar, sb);
                } else if (i == 5) {
                    a(cVar, sb, arrayList);
                } else {
                    throw g.a();
                }
                aVarA = a.ASCII_ENCODE;
            }
            if (aVarA == a.PAD_ENCODE) {
                break;
            }
        } while (cVar.c() > 0);
        if (sb2.length() > 0) {
            sb.append((CharSequence) sb2);
        }
        String string = sb.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new com.google.c.c.e(bArr, string, arrayList, null);
    }

    /* JADX INFO: renamed from: com.google.c.d.a.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9256a;

        static {
            int[] iArr = new int[a.values().length];
            f9256a = iArr;
            try {
                iArr[a.C40_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9256a[a.TEXT_ENCODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9256a[a.ANSIX12_ENCODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9256a[a.EDIFACT_ENCODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9256a[a.BASE256_ENCODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static a a(com.google.c.c.c cVar, StringBuilder sb, StringBuilder sb2) throws g {
        boolean z = false;
        do {
            int iA = cVar.a(8);
            if (iA == 0) {
                throw g.a();
            }
            if (iA > 128) {
                if (iA != 129) {
                    if (iA <= 229) {
                        int i = iA - 130;
                        if (i < 10) {
                            sb.append('0');
                        }
                        sb.append(i);
                    } else {
                        switch (iA) {
                            case 230:
                                return a.C40_ENCODE;
                            case 231:
                                return a.BASE256_ENCODE;
                            case 232:
                                sb.append((char) 29);
                                break;
                            case 233:
                            case 234:
                            case 241:
                                break;
                            case 235:
                                z = true;
                                break;
                            case 236:
                                sb.append("[)>\u001e05\u001d");
                                sb2.insert(0, "\u001e\u0004");
                                break;
                            case 237:
                                sb.append("[)>\u001e06\u001d");
                                sb2.insert(0, "\u001e\u0004");
                                break;
                            case 238:
                                return a.ANSIX12_ENCODE;
                            case 239:
                                return a.TEXT_ENCODE;
                            case 240:
                                return a.EDIFACT_ENCODE;
                            default:
                                if (iA != 254 || cVar.c() != 0) {
                                    throw g.a();
                                }
                                break;
                        }
                    }
                } else {
                    return a.PAD_ENCODE;
                }
            } else {
                if (z) {
                    iA += 128;
                }
                sb.append((char) (iA - 1));
                return a.ASCII_ENCODE;
            }
        } while (cVar.c() > 0);
        return a.ASCII_ENCODE;
    }

    private static void a(com.google.c.c.c cVar, StringBuilder sb) throws g {
        int iA;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (cVar.c() != 8 && (iA = cVar.a(8)) != 254) {
            a(iA, cVar.a(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = f9253b;
                            if (i3 < cArr.length) {
                                char c2 = cArr[i3];
                                if (z) {
                                    sb.append((char) (c2 + 128));
                                    z = false;
                                } else {
                                    sb.append(c2);
                                }
                            } else if (i3 == 27) {
                                sb.append((char) 29);
                            } else {
                                if (i3 != 30) {
                                    throw g.a();
                                }
                                z = true;
                            }
                            i = 0;
                        } else {
                            if (i != 3) {
                                throw g.a();
                            }
                            if (z) {
                                sb.append((char) (i3 + 224));
                                z = false;
                                i = 0;
                            } else {
                                sb.append((char) (i3 + 96));
                                i = 0;
                            }
                        }
                    } else if (z) {
                        sb.append((char) (i3 + 128));
                        z = false;
                        i = 0;
                    } else {
                        sb.append((char) i3);
                        i = 0;
                    }
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr2 = f9252a;
                    if (i3 < cArr2.length) {
                        char c3 = cArr2[i3];
                        if (z) {
                            sb.append((char) (c3 + 128));
                            z = false;
                        } else {
                            sb.append(c3);
                        }
                    } else {
                        throw g.a();
                    }
                }
            }
            if (cVar.c() <= 0) {
                return;
            }
        }
    }

    private static void b(com.google.c.c.c cVar, StringBuilder sb) throws g {
        int iA;
        int[] iArr = new int[3];
        boolean z = false;
        int i = 0;
        while (cVar.c() != 8 && (iA = cVar.a(8)) != 254) {
            a(iA, cVar.a(8), iArr);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iArr[i2];
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            char[] cArr = f9255d;
                            if (i3 < cArr.length) {
                                char c2 = cArr[i3];
                                if (z) {
                                    sb.append((char) (c2 + 128));
                                    z = false;
                                } else {
                                    sb.append(c2);
                                }
                            } else if (i3 == 27) {
                                sb.append((char) 29);
                            } else {
                                if (i3 != 30) {
                                    throw g.a();
                                }
                                z = true;
                            }
                            i = 0;
                        } else if (i == 3) {
                            char[] cArr2 = e;
                            if (i3 < cArr2.length) {
                                char c3 = cArr2[i3];
                                if (z) {
                                    sb.append((char) (c3 + 128));
                                    z = false;
                                    i = 0;
                                } else {
                                    sb.append(c3);
                                    i = 0;
                                }
                            } else {
                                throw g.a();
                            }
                        } else {
                            throw g.a();
                        }
                    } else if (z) {
                        sb.append((char) (i3 + 128));
                        z = false;
                        i = 0;
                    } else {
                        sb.append((char) i3);
                        i = 0;
                    }
                } else if (i3 < 3) {
                    i = i3 + 1;
                } else {
                    char[] cArr3 = f9254c;
                    if (i3 < cArr3.length) {
                        char c4 = cArr3[i3];
                        if (z) {
                            sb.append((char) (c4 + 128));
                            z = false;
                        } else {
                            sb.append(c4);
                        }
                    } else {
                        throw g.a();
                    }
                }
            }
            if (cVar.c() <= 0) {
                return;
            }
        }
    }

    private static void c(com.google.c.c.c cVar, StringBuilder sb) throws g {
        int iA;
        int[] iArr = new int[3];
        while (cVar.c() != 8 && (iA = cVar.a(8)) != 254) {
            a(iA, cVar.a(8), iArr);
            for (int i = 0; i < 3; i++) {
                int i2 = iArr[i];
                if (i2 == 0) {
                    sb.append('\r');
                } else if (i2 == 1) {
                    sb.append('*');
                } else if (i2 == 2) {
                    sb.append('>');
                } else if (i2 == 3) {
                    sb.append(' ');
                } else if (i2 < 14) {
                    sb.append((char) (i2 + 44));
                } else if (i2 < 40) {
                    sb.append((char) (i2 + 51));
                } else {
                    throw g.a();
                }
            }
            if (cVar.c() <= 0) {
                return;
            }
        }
    }

    private static void a(int i, int i2, int[] iArr) {
        int i3 = ((i << 8) + i2) - 1;
        int i4 = i3 / 1600;
        iArr[0] = i4;
        int i5 = i3 - (i4 * 1600);
        int i6 = i5 / 40;
        iArr[1] = i6;
        iArr[2] = i5 - (i6 * 40);
    }

    private static void d(com.google.c.c.c cVar, StringBuilder sb) {
        while (cVar.c() > 16) {
            for (int i = 0; i < 4; i++) {
                int iA = cVar.a(6);
                if (iA == 31) {
                    int iA2 = 8 - cVar.a();
                    if (iA2 != 8) {
                        cVar.a(iA2);
                        return;
                    }
                    return;
                }
                if ((iA & 32) == 0) {
                    iA |= 64;
                }
                sb.append((char) iA);
            }
            if (cVar.c() <= 0) {
                return;
            }
        }
    }

    private static void a(com.google.c.c.c cVar, StringBuilder sb, Collection<byte[]> collection) throws g {
        int iB = cVar.b() + 1;
        int i = iB + 1;
        int iA = a(cVar.a(8), iB);
        if (iA == 0) {
            iA = cVar.c() / 8;
        } else if (iA >= 250) {
            iA = ((iA - 249) * SQLiteDatabase.MAX_SQL_CACHE_SIZE) + a(cVar.a(8), i);
            i++;
        }
        if (iA < 0) {
            throw g.a();
        }
        byte[] bArr = new byte[iA];
        int i2 = 0;
        while (i2 < iA) {
            if (cVar.c() < 8) {
                throw g.a();
            }
            bArr[i2] = (byte) a(cVar.a(8), i);
            i2++;
            i++;
        }
        collection.add(bArr);
        try {
            sb.append(new String(bArr, "ISO8859_1"));
        } catch (UnsupportedEncodingException e2) {
            throw new IllegalStateException("Platform does not support required encoding: ".concat(String.valueOf(e2)));
        }
    }

    private static int a(int i, int i2) {
        int i3 = i - (((i2 * 149) % 255) + 1);
        return i3 >= 0 ? i3 : i3 + 256;
    }
}
