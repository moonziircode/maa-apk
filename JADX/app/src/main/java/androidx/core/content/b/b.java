package androidx.core.content.b;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Shader f1938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f1939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1940c;

    private b(Shader shader, ColorStateList colorStateList, int i) {
        this.f1938a = shader;
        this.f1939b = colorStateList;
        this.f1940c = i;
    }

    static b a(Shader shader) {
        return new b(shader, null, 0);
    }

    static b a(ColorStateList colorStateList) {
        return new b(null, colorStateList, colorStateList.getDefaultColor());
    }

    static b a(int i) {
        return new b(null, null, i);
    }

    public Shader a() {
        return this.f1938a;
    }

    public int b() {
        return this.f1940c;
    }

    public void b(int i) {
        this.f1940c = i;
    }

    public boolean c() {
        return this.f1938a != null;
    }

    public boolean d() {
        ColorStateList colorStateList;
        return this.f1938a == null && (colorStateList = this.f1939b) != null && colorStateList.isStateful();
    }

    public boolean a(int[] iArr) {
        if (d()) {
            ColorStateList colorStateList = this.f1939b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.f1940c) {
                this.f1940c = colorForState;
                return true;
            }
        }
        return false;
    }

    public boolean e() {
        return c() || this.f1940c != 0;
    }

    public static b a(Resources resources, int i, Resources.Theme theme) {
        try {
            return b(resources, i, theme);
        } catch (Exception e) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
            return null;
        }
    }

    private static b b(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.hashCode();
        if (name.equals("gradient")) {
            return a(d.a(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return a(a.a(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }
}
