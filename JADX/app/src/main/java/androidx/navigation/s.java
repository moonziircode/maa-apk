package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.navigation.h;
import androidx.navigation.t;
import androidx.navigation.y;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f2856a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x f2858c;

    public s(Context context, x xVar) {
        this.f2857b = context;
        this.f2858c = xVar;
    }

    public p a(int i) {
        int next;
        Resources resources = this.f2857b.getResources();
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i) + " line " + xml.getLineNumber(), e);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        n nVarA = a(resources, xml, attributeSetAsAttributeSet, i);
        if (!(nVarA instanceof p)) {
            throw new IllegalArgumentException("Root element <" + name + "> did not inflate into a NavGraph");
        }
        return (p) nVarA;
    }

    private n a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i) throws XmlPullParserException, IOException {
        int depth;
        n nVarC = this.f2858c.a(xmlResourceParser.getName()).c();
        nVarC.a(this.f2857b, attributeSet);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name = xmlResourceParser.getName();
                if ("argument".equals(name)) {
                    a(resources, nVarC, attributeSet, i);
                } else if ("deepLink".equals(name)) {
                    a(resources, nVarC, attributeSet);
                } else if ("action".equals(name)) {
                    a(resources, nVarC, attributeSet, xmlResourceParser, i);
                } else if ("include".equals(name) && (nVarC instanceof p)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, y.b.E);
                    ((p) nVarC).a((n) a(typedArrayObtainAttributes.getResourceId(y.b.F, 0)));
                    typedArrayObtainAttributes.recycle();
                } else if (nVarC instanceof p) {
                    ((p) nVarC).a(a(resources, xmlResourceParser, attributeSet, i));
                }
            }
        }
        return nVarC;
    }

    private void a(Resources resources, n nVar, AttributeSet attributeSet, int i) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, y.b.v);
        String string = typedArrayObtainAttributes.getString(y.b.w);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        nVar.a(string, a(typedArrayObtainAttributes, resources, i));
        typedArrayObtainAttributes.recycle();
    }

    private void a(Resources resources, Bundle bundle, AttributeSet attributeSet, int i) throws XmlPullParserException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, y.b.v);
        String string = typedArrayObtainAttributes.getString(y.b.w);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        h hVarA = a(typedArrayObtainAttributes, resources, i);
        if (hVarA.a()) {
            hVarA.a(string, bundle);
        }
        typedArrayObtainAttributes.recycle();
    }

    private h a(TypedArray typedArray, Resources resources, int i) throws XmlPullParserException {
        h.a aVar = new h.a();
        aVar.a(typedArray.getBoolean(y.b.z, false));
        ThreadLocal<TypedValue> threadLocal = f2856a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(y.b.y);
        Object objD = null;
        u<?> uVarA = string != null ? u.a(string, resources.getResourcePackageName(i)) : null;
        if (typedArray.getValue(y.b.x, typedValue)) {
            if (uVarA == u.f2868b) {
                if (typedValue.resourceId != 0) {
                    objD = Integer.valueOf(typedValue.resourceId);
                } else if (typedValue.type == 16 && typedValue.data == 0) {
                    objD = 0;
                } else {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + uVarA.b() + ". Must be a reference to a resource.");
                }
            } else if (typedValue.resourceId != 0) {
                if (uVarA == null) {
                    uVarA = u.f2868b;
                    objD = Integer.valueOf(typedValue.resourceId);
                } else {
                    throw new XmlPullParserException("unsupported value '" + ((Object) typedValue.string) + "' for " + uVarA.b() + ". You must use a \"" + u.f2868b.b() + "\" type to reference other resources.");
                }
            } else if (uVarA == u.j) {
                objD = typedArray.getString(y.b.x);
            } else {
                int i2 = typedValue.type;
                if (i2 == 3) {
                    String string2 = typedValue.string.toString();
                    if (uVarA == null) {
                        uVarA = u.b(string2);
                    }
                    objD = uVarA.d(string2);
                } else if (i2 == 4) {
                    uVarA = a(typedValue, uVarA, u.f, string, "float");
                    objD = Float.valueOf(typedValue.getFloat());
                } else if (i2 == 5) {
                    uVarA = a(typedValue, uVarA, u.f2867a, string, "dimension");
                    objD = Integer.valueOf((int) typedValue.getDimension(resources.getDisplayMetrics()));
                } else if (i2 == 18) {
                    uVarA = a(typedValue, uVarA, u.h, string, "boolean");
                    objD = Boolean.valueOf(typedValue.data != 0);
                } else if (typedValue.type >= 16 && typedValue.type <= 31) {
                    uVarA = a(typedValue, uVarA, u.f2867a, string, "integer");
                    objD = Integer.valueOf(typedValue.data);
                } else {
                    throw new XmlPullParserException("unsupported argument type " + typedValue.type);
                }
            }
        }
        if (objD != null) {
            aVar.a(objD);
        }
        if (uVarA != null) {
            aVar.a(uVarA);
        }
        return aVar.a();
    }

    private static u a(TypedValue typedValue, u uVar, u uVar2, String str, String str2) throws XmlPullParserException {
        if (uVar == null || uVar == uVar2) {
            return uVar != null ? uVar : uVar2;
        }
        throw new XmlPullParserException("Type is " + str + " but found " + str2 + ": " + typedValue.data);
    }

    private void a(Resources resources, n nVar, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, y.b.A);
        String string = typedArrayObtainAttributes.getString(y.b.B);
        if (TextUtils.isEmpty(string)) {
            throw new IllegalArgumentException("Every <deepLink> must include an app:uri");
        }
        nVar.d(string.replace("${applicationId}", this.f2857b.getPackageName()));
        typedArrayObtainAttributes.recycle();
    }

    private void a(Resources resources, n nVar, AttributeSet attributeSet, XmlResourceParser xmlResourceParser, int i) throws XmlPullParserException, IOException {
        int depth;
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, y.b.l);
        int resourceId = typedArrayObtainAttributes.getResourceId(y.b.m, 0);
        d dVar = new d(typedArrayObtainAttributes.getResourceId(y.b.n, 0));
        t.a aVar = new t.a();
        aVar.a(typedArrayObtainAttributes.getBoolean(y.b.q, false));
        aVar.a(typedArrayObtainAttributes.getResourceId(y.b.t, -1), typedArrayObtainAttributes.getBoolean(y.b.u, false));
        aVar.a(typedArrayObtainAttributes.getResourceId(y.b.o, -1));
        aVar.b(typedArrayObtainAttributes.getResourceId(y.b.p, -1));
        aVar.c(typedArrayObtainAttributes.getResourceId(y.b.r, -1));
        aVar.d(typedArrayObtainAttributes.getResourceId(y.b.s, -1));
        dVar.a(aVar.a());
        Bundle bundle = new Bundle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && "argument".equals(xmlResourceParser.getName())) {
                a(resources, bundle, attributeSet, i);
            }
        }
        if (!bundle.isEmpty()) {
            dVar.a(bundle);
        }
        nVar.a(resourceId, dVar);
        typedArrayObtainAttributes.recycle();
    }
}
