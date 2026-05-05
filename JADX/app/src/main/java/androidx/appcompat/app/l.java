package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.at;
import androidx.appcompat.widget.y;
import androidx.core.g.v;
import com.karumi.dexter.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class l extends androidx.appcompat.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    y f271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Window.Callback f273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f274d;
    private boolean e;
    private ArrayList<a.b> f = new ArrayList<>();
    private final Runnable g = new Runnable() { // from class: androidx.appcompat.app.l.1
        @Override // java.lang.Runnable
        public void run() {
            l.this.i();
        }
    };
    private final Toolbar.c h;

    @Override // androidx.appcompat.app.a
    public void c(boolean z) {
    }

    @Override // androidx.appcompat.app.a
    public void e(boolean z) {
    }

    @Override // androidx.appcompat.app.a
    public void f(boolean z) {
    }

    l(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        Toolbar.c cVar = new Toolbar.c() { // from class: androidx.appcompat.app.l.2
            @Override // androidx.appcompat.widget.Toolbar.c
            public boolean a(MenuItem menuItem) {
                return l.this.f273c.onMenuItemSelected(0, menuItem);
            }
        };
        this.h = cVar;
        this.f271a = new at(toolbar, false);
        c cVar2 = new c(callback);
        this.f273c = cVar2;
        this.f271a.a(cVar2);
        toolbar.setOnMenuItemClickListener(cVar);
        this.f271a.a(charSequence);
    }

    public Window.Callback h() {
        return this.f273c;
    }

    @Override // androidx.appcompat.app.a
    public void a(float f) {
        v.b(this.f271a.a(), f);
    }

    @Override // androidx.appcompat.app.a
    public Context b() {
        return this.f271a.b();
    }

    @Override // androidx.appcompat.app.a
    public void a(Drawable drawable) {
        this.f271a.b(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void a(Configuration configuration) {
        super.a(configuration);
    }

    @Override // androidx.appcompat.app.a
    public void a(CharSequence charSequence) {
        this.f271a.b(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void b(CharSequence charSequence) {
        this.f271a.a(charSequence);
    }

    public void a(int i, int i2) {
        this.f271a.c((i & i2) | ((~i2) & this.f271a.o()));
    }

    @Override // androidx.appcompat.app.a
    public void a(boolean z) {
        a(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void b(boolean z) {
        a(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public int a() {
        return this.f271a.o();
    }

    @Override // androidx.appcompat.app.a
    public boolean c() {
        return this.f271a.k();
    }

    @Override // androidx.appcompat.app.a
    public boolean d() {
        return this.f271a.l();
    }

    @Override // androidx.appcompat.app.a
    public boolean e() {
        this.f271a.a().removeCallbacks(this.g);
        v.a(this.f271a.a(), this.g);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean f() {
        if (!this.f271a.c()) {
            return false;
        }
        this.f271a.d();
        return true;
    }

    void i() {
        Menu menuJ = j();
        androidx.appcompat.view.menu.g gVar = menuJ instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menuJ : null;
        if (gVar != null) {
            gVar.h();
        }
        try {
            menuJ.clear();
            if (!this.f273c.onCreatePanelMenu(0, menuJ) || !this.f273c.onPreparePanel(0, null, menuJ)) {
                menuJ.clear();
            }
        } finally {
            if (gVar != null) {
                gVar.i();
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            c();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean a(int i, KeyEvent keyEvent) {
        Menu menuJ = j();
        if (menuJ == null) {
            return false;
        }
        menuJ.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuJ.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    void g() {
        this.f271a.a().removeCallbacks(this.g);
    }

    @Override // androidx.appcompat.app.a
    public void g(boolean z) {
        if (z == this.e) {
            return;
        }
        this.e = z;
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            this.f.get(i).a(z);
        }
    }

    private class c extends androidx.appcompat.view.i {
        public c(Window.Callback callback) {
            super(callback);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
            if (zOnPreparePanel && !l.this.f272b) {
                l.this.f271a.m();
                l.this.f272b = true;
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            if (i == 0) {
                return new View(l.this.f271a.b());
            }
            return super.onCreatePanelView(i);
        }
    }

    private Menu j() {
        if (!this.f274d) {
            this.f271a.a(new a(), new b());
            this.f274d = true;
        }
        return this.f271a.q();
    }

    private final class a implements m.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f278b;

        a() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(androidx.appcompat.view.menu.g gVar) {
            if (l.this.f273c == null) {
                return false;
            }
            l.this.f273c.onMenuOpened(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(androidx.appcompat.view.menu.g gVar, boolean z) {
            if (this.f278b) {
                return;
            }
            this.f278b = true;
            l.this.f271a.n();
            if (l.this.f273c != null) {
                l.this.f273c.onPanelClosed(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            }
            this.f278b = false;
        }
    }

    private final class b implements g.a {
        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            return false;
        }

        b() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void a(androidx.appcompat.view.menu.g gVar) {
            if (l.this.f273c != null) {
                if (l.this.f271a.i()) {
                    l.this.f273c.onPanelClosed(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
                } else if (l.this.f273c.onPreparePanel(0, null, gVar)) {
                    l.this.f273c.onMenuOpened(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
                }
            }
        }
    }
}
