package androidx.core.content.b;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import androidx.core.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class c {

    public interface a {
    }

    public static final class d implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.core.d.a f1946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f1948c;

        public d(androidx.core.d.a aVar, int i, int i2) {
            this.f1946a = aVar;
            this.f1948c = i;
            this.f1947b = i2;
        }

        public androidx.core.d.a a() {
            return this.f1946a;
        }

        public int b() {
            return this.f1948c;
        }

        public int c() {
            return this.f1947b;
        }
    }

    /* JADX INFO: renamed from: androidx.core.content.b.c$c, reason: collision with other inner class name */
    public static final class C0039c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f1942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1944c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f1945d;
        private int e;
        private int f;

        public C0039c(String str, int i, boolean z, String str2, int i2, int i3) {
            this.f1942a = str;
            this.f1943b = i;
            this.f1944c = z;
            this.f1945d = str2;
            this.e = i2;
            this.f = i3;
        }

        public String a() {
            return this.f1942a;
        }

        public int b() {
            return this.f1943b;
        }

        public boolean c() {
            return this.f1944c;
        }

        public String d() {
            return this.f1945d;
        }

        public int e() {
            return this.e;
        }

        public int f() {
            return this.f;
        }
    }

    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0039c[] f1941a;

        public b(C0039c[] c0039cArr) {
            this.f1941a = c0039cArr;
        }

        public C0039c[] a() {
            return this.f1941a;
        }
    }

    public static a a(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        return b(xmlPullParser, resources);
    }

    private static a b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return c(xmlPullParser, resources);
        }
        a(xmlPullParser);
        return null;
    }

    private static a c(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a.d.e);
        String string = typedArrayObtainAttributes.getString(a.d.f);
        String string2 = typedArrayObtainAttributes.getString(a.d.j);
        String string3 = typedArrayObtainAttributes.getString(a.d.k);
        int resourceId = typedArrayObtainAttributes.getResourceId(a.d.g, 0);
        int integer = typedArrayObtainAttributes.getInteger(a.d.h, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(a.d.i, 500);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                a(xmlPullParser);
            }
            return new d(new androidx.core.d.a(string, string2, string3, a(resources, resourceId)), integer, integer2);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(d(xmlPullParser, resources));
                } else {
                    a(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new b((C0039c[]) arrayList.toArray(new C0039c[arrayList.size()]));
    }

    private static int a(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    public static List<List<byte[]>> a(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(a(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(a(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static List<byte[]> a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    private static C0039c d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a.d.l);
        if (typedArrayObtainAttributes.hasValue(a.d.u)) {
            i = a.d.u;
        } else {
            i = a.d.n;
        }
        int i6 = typedArrayObtainAttributes.getInt(i, 400);
        if (typedArrayObtainAttributes.hasValue(a.d.s)) {
            i2 = a.d.s;
        } else {
            i2 = a.d.o;
        }
        boolean z = 1 == typedArrayObtainAttributes.getInt(i2, 0);
        if (typedArrayObtainAttributes.hasValue(a.d.v)) {
            i3 = a.d.v;
        } else {
            i3 = a.d.p;
        }
        if (typedArrayObtainAttributes.hasValue(a.d.t)) {
            i4 = a.d.t;
        } else {
            i4 = a.d.q;
        }
        String string = typedArrayObtainAttributes.getString(i4);
        int i7 = typedArrayObtainAttributes.getInt(i3, 0);
        if (typedArrayObtainAttributes.hasValue(a.d.r)) {
            i5 = a.d.r;
        } else {
            i5 = a.d.m;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i5, 0);
        String string2 = typedArrayObtainAttributes.getString(i5);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            a(xmlPullParser);
        }
        return new C0039c(string2, i6, z, string, i7, resourceId);
    }

    private static void a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }
}
