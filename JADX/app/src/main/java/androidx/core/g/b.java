package androidx.core.g;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f2074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0048b f2075c;

    public interface a {
        void d(boolean z);
    }

    /* JADX INFO: renamed from: androidx.core.g.b$b, reason: collision with other inner class name */
    public interface InterfaceC0048b {
        void a(boolean z);
    }

    public abstract View a();

    public void a(SubMenu subMenu) {
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    public boolean d() {
        return false;
    }

    public boolean e() {
        return true;
    }

    public b(Context context) {
        this.f2073a = context;
    }

    public View a(MenuItem menuItem) {
        return a();
    }

    public void a(boolean z) {
        a aVar = this.f2074b;
        if (aVar != null) {
            aVar.d(z);
        }
    }

    public void a(a aVar) {
        this.f2074b = aVar;
    }

    public void a(InterfaceC0048b interfaceC0048b) {
        if (this.f2075c != null && interfaceC0048b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f2075c = interfaceC0048b;
    }

    public void f() {
        this.f2075c = null;
        this.f2074b = null;
    }
}
