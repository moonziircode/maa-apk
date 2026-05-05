package com.google.android.gms.g;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.google.android.gms.common.internal.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[][] f7386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f7387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f7389d;
    private final byte[][] e;
    private final byte[][] f;
    private final byte[][] g;
    private final byte[][] h;
    private final int[] i;
    private final byte[][] j;
    public static final Parcelable.Creator<a> CREATOR = new g();
    private static final InterfaceC0142a k = new c();
    private static final InterfaceC0142a l = new d();
    private static final InterfaceC0142a m = new e();
    private static final InterfaceC0142a n = new f();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.google.android.gms.g.a$a, reason: collision with other inner class name */
    interface InterfaceC0142a {
    }

    static {
        byte[][] bArr = new byte[0][];
        f7386a = bArr;
        f7387b = new a(BuildConfig.FLAVOR, null, bArr, bArr, bArr, bArr, null, null);
    }

    public a(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6) {
        this.f7388c = str;
        this.f7389d = bArr;
        this.e = bArr2;
        this.f = bArr3;
        this.g = bArr4;
        this.h = bArr5;
        this.i = iArr;
        this.j = bArr6;
    }

    private static List<Integer> a(int[] iArr) {
        if (iArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static List<String> a(byte[][] bArr) {
        if (bArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte[] bArr2 : bArr) {
            arrayList.add(Base64.encodeToString(bArr2, 3));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static void a(StringBuilder sb, String str, byte[][] bArr) {
        String str2;
        sb.append(str);
        sb.append("=");
        if (bArr == null) {
            str2 = "null";
        } else {
            sb.append("(");
            int length = bArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                byte[] bArr2 = bArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append("'");
                sb.append(Base64.encodeToString(bArr2, 3));
                sb.append("'");
                i++;
                z = false;
            }
            str2 = ")";
        }
        sb.append(str2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (j.a(this.f7388c, aVar.f7388c) && Arrays.equals(this.f7389d, aVar.f7389d) && j.a(a(this.e), a(aVar.e)) && j.a(a(this.f), a(aVar.f)) && j.a(a(this.g), a(aVar.g)) && j.a(a(this.h), a(aVar.h)) && j.a(a(this.i), a(aVar.i)) && j.a(a(this.j), a(aVar.j))) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder("ExperimentTokens");
        sb.append("(");
        String str = this.f7388c;
        if (str == null) {
            string = "null";
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 2);
            sb2.append("'");
            sb2.append(str);
            sb2.append("'");
            string = sb2.toString();
        }
        sb.append(string);
        sb.append(", ");
        byte[] bArr = this.f7389d;
        sb.append("direct");
        sb.append("=");
        if (bArr == null) {
            sb.append("null");
        } else {
            sb.append("'");
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(", ");
        a(sb, "GAIA", this.e);
        sb.append(", ");
        a(sb, "PSEUDO", this.f);
        sb.append(", ");
        a(sb, "ALWAYS", this.g);
        sb.append(", ");
        a(sb, "OTHER", this.h);
        sb.append(", ");
        int[] iArr = this.i;
        sb.append("weak");
        sb.append("=");
        if (iArr == null) {
            sb.append("null");
        } else {
            sb.append("(");
            int length = iArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                int i2 = iArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append(i2);
                i++;
                z = false;
            }
            sb.append(")");
        }
        sb.append(", ");
        a(sb, "directs", this.j);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, this.f7388c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, this.f7389d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, this.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, this.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, this.g, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, this.h, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, this.i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 9, this.j, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }
}
