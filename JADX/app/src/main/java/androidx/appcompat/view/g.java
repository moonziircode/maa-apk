package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.a;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.as;
import androidx.appcompat.widget.z;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class<?>[] f351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Class<?>[] f352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Object[] f353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object[] f354d;
    Context e;
    private Object f;

    static {
        Class<?>[] clsArr = {Context.class};
        f351a = clsArr;
        f352b = clsArr;
    }

    public g(Context context) {
        super(context);
        this.e = context;
        Object[] objArr = {context};
        this.f353c = objArr;
        this.f354d = objArr;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof androidx.core.a.a.a)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.e.getResources().getLayout(i);
                    a(layout, Xml.asAttributeSet(layout), menu);
                } catch (IOException e) {
                    throw new InflateException("Error inflating menu XML", e);
                }
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } finally {
            if (layout != null) {
                layout.close();
            }
        }
    }

    private void a(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name2.equals("group")) {
                        bVar.a();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            if (bVar.f358a != null && bVar.f358a.c()) {
                                bVar.c();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.a(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.b(attributeSet);
                } else if (name3.equals("menu")) {
                    a(xmlPullParser, attributeSet, bVar.c());
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object a() {
        if (this.f == null) {
            this.f = a(this.e);
        }
        return this.f;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Class<?>[] f355a = {MenuItem.class};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f357c;

        public a(Object obj, String str) {
            this.f356b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f357c = cls.getMethod(str, f355a);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f357c.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f357c.invoke(this.f356b, menuItem)).booleanValue();
                }
                this.f357c.invoke(this.f356b, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    private class b {
        private String A;
        private String B;
        private CharSequence C;
        private CharSequence D;
        private ColorStateList E = null;
        private PorterDuff.Mode F = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.core.g.b f358a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Menu f360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f361d;
        private int e;
        private int f;
        private int g;
        private boolean h;
        private boolean i;
        private boolean j;
        private int k;
        private int l;
        private CharSequence m;
        private CharSequence n;
        private int o;
        private char p;
        private int q;
        private char r;
        private int s;
        private int t;
        private boolean u;
        private boolean v;
        private boolean w;
        private int x;
        private int y;
        private String z;

        public b(Menu menu) {
            this.f360c = menu;
            a();
        }

        public void a() {
            this.f361d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = true;
            this.i = true;
        }

        public void a(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.e.obtainStyledAttributes(attributeSet, a.j.br);
            this.f361d = typedArrayObtainStyledAttributes.getResourceId(a.j.bt, 0);
            this.e = typedArrayObtainStyledAttributes.getInt(a.j.bv, 0);
            this.f = typedArrayObtainStyledAttributes.getInt(a.j.bw, 0);
            this.g = typedArrayObtainStyledAttributes.getInt(a.j.bx, 0);
            this.h = typedArrayObtainStyledAttributes.getBoolean(a.j.bu, true);
            this.i = typedArrayObtainStyledAttributes.getBoolean(a.j.bs, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void b(AttributeSet attributeSet) {
            as asVarA = as.a(g.this.e, attributeSet, a.j.by);
            this.k = asVarA.g(a.j.bB, 0);
            this.l = (asVarA.a(a.j.bE, this.e) & (-65536)) | (asVarA.a(a.j.bF, this.f) & 65535);
            this.m = asVarA.c(a.j.bG);
            this.n = asVarA.c(a.j.bH);
            this.o = asVarA.g(a.j.bz, 0);
            this.p = a(asVarA.d(a.j.bI));
            this.q = asVarA.a(a.j.bP, 4096);
            this.r = a(asVarA.d(a.j.bJ));
            this.s = asVarA.a(a.j.bT, 4096);
            if (asVarA.g(a.j.bK)) {
                this.t = asVarA.a(a.j.bK, false) ? 1 : 0;
            } else {
                this.t = this.g;
            }
            this.u = asVarA.a(a.j.bC, false);
            this.v = asVarA.a(a.j.bD, this.h);
            this.w = asVarA.a(a.j.bA, this.i);
            this.x = asVarA.a(a.j.bU, -1);
            this.B = asVarA.d(a.j.bL);
            this.y = asVarA.g(a.j.bM, 0);
            this.z = asVarA.d(a.j.bO);
            String strD = asVarA.d(a.j.bN);
            this.A = strD;
            boolean z = strD != null;
            if (z && this.y == 0 && this.z == null) {
                this.f358a = (androidx.core.g.b) a(strD, g.f352b, g.this.f354d);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f358a = null;
            }
            this.C = asVarA.c(a.j.bQ);
            this.D = asVarA.c(a.j.bV);
            if (asVarA.g(a.j.bS)) {
                this.F = z.a(asVarA.a(a.j.bS, -1), this.F);
            } else {
                this.F = null;
            }
            if (asVarA.g(a.j.bR)) {
                this.E = asVarA.e(a.j.bR);
            } else {
                this.E = null;
            }
            asVarA.b();
            this.j = false;
        }

        private char a(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private void a(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.u).setVisible(this.v).setEnabled(this.w).setCheckable(this.t >= 1).setTitleCondensed(this.n).setIcon(this.o);
            int i = this.x;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.B != null) {
                if (g.this.e.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.a(), this.B));
            }
            if (this.t >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.i) {
                    ((androidx.appcompat.view.menu.i) menuItem).a(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).a(true);
                }
            }
            String str = this.z;
            if (str != null) {
                menuItem.setActionView((View) a(str, g.f351a, g.this.f353c));
                z = true;
            }
            int i2 = this.y;
            if (i2 > 0) {
                if (!z) {
                    menuItem.setActionView(i2);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            androidx.core.g.b bVar = this.f358a;
            if (bVar != null) {
                androidx.core.g.h.a(menuItem, bVar);
            }
            androidx.core.g.h.a(menuItem, this.C);
            androidx.core.g.h.b(menuItem, this.D);
            androidx.core.g.h.b(menuItem, this.p, this.q);
            androidx.core.g.h.a(menuItem, this.r, this.s);
            PorterDuff.Mode mode = this.F;
            if (mode != null) {
                androidx.core.g.h.a(menuItem, mode);
            }
            ColorStateList colorStateList = this.E;
            if (colorStateList != null) {
                androidx.core.g.h.a(menuItem, colorStateList);
            }
        }

        public void b() {
            this.j = true;
            a(this.f360c.add(this.f361d, this.k, this.l, this.m));
        }

        public SubMenu c() {
            this.j = true;
            SubMenu subMenuAddSubMenu = this.f360c.addSubMenu(this.f361d, this.k, this.l, this.m);
            a(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.j;
        }

        private <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.e.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }
    }
}
