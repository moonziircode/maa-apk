package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k<?> f2442a;

    public static i a(k<?> kVar) {
        return new i((k) androidx.core.f.f.a(kVar, "callbacks == null"));
    }

    private i(k<?> kVar) {
        this.f2442a = kVar;
    }

    public n a() {
        return this.f2442a.f2445b;
    }

    public e a(String str) {
        return this.f2442a.f2445b.b(str);
    }

    public void a(e eVar) {
        n nVar = this.f2442a.f2445b;
        k<?> kVar = this.f2442a;
        nVar.a(kVar, kVar, eVar);
    }

    public View a(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f2442a.f2445b.G().onCreateView(view, str, context, attributeSet);
    }

    public void b() {
        this.f2442a.f2445b.p();
    }

    public Parcelable c() {
        return this.f2442a.f2445b.k();
    }

    public void a(Parcelable parcelable) {
        k<?> kVar = this.f2442a;
        if (!(kVar instanceof androidx.lifecycle.aj)) {
            throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
        }
        kVar.f2445b.a(parcelable);
    }

    public void d() {
        this.f2442a.f2445b.r();
    }

    public void e() {
        this.f2442a.f2445b.s();
    }

    public void f() {
        this.f2442a.f2445b.t();
    }

    public void g() {
        this.f2442a.f2445b.u();
    }

    public void h() {
        this.f2442a.f2445b.v();
    }

    public void i() {
        this.f2442a.f2445b.w();
    }

    public void j() {
        this.f2442a.f2445b.y();
    }

    public void a(boolean z) {
        this.f2442a.f2445b.b(z);
    }

    public void b(boolean z) {
        this.f2442a.f2445b.c(z);
    }

    public void a(Configuration configuration) {
        this.f2442a.f2445b.a(configuration);
    }

    public void k() {
        this.f2442a.f2445b.z();
    }

    public boolean a(Menu menu, MenuInflater menuInflater) {
        return this.f2442a.f2445b.a(menu, menuInflater);
    }

    public boolean a(Menu menu) {
        return this.f2442a.f2445b.a(menu);
    }

    public boolean a(MenuItem menuItem) {
        return this.f2442a.f2445b.a(menuItem);
    }

    public boolean b(MenuItem menuItem) {
        return this.f2442a.f2445b.b(menuItem);
    }

    public void b(Menu menu) {
        this.f2442a.f2445b.b(menu);
    }

    public boolean l() {
        return this.f2442a.f2445b.a(true);
    }
}
