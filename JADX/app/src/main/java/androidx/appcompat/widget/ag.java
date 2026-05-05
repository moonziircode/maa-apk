package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.g;

/* JADX INFO: loaded from: classes.dex */
public class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.appcompat.view.menu.l f594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f597d;
    private final androidx.appcompat.view.menu.g e;
    private final View f;

    public interface a {
        void a(ag agVar);
    }

    public interface b {
        boolean a(MenuItem menuItem);
    }

    public ag(Context context, View view, int i, int i2, int i3) {
        this.f597d = context;
        this.f = view;
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        this.e = gVar;
        gVar.a(new g.a() { // from class: androidx.appcompat.widget.ag.1
            @Override // androidx.appcompat.view.menu.g.a
            public void a(androidx.appcompat.view.menu.g gVar2) {
            }

            @Override // androidx.appcompat.view.menu.g.a
            public boolean a(androidx.appcompat.view.menu.g gVar2, MenuItem menuItem) {
                if (ag.this.f595b != null) {
                    return ag.this.f595b.a(menuItem);
                }
                return false;
            }
        });
        androidx.appcompat.view.menu.l lVar = new androidx.appcompat.view.menu.l(context, gVar, view, false, i2, i3);
        this.f594a = lVar;
        lVar.a(i);
        lVar.a(new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.widget.ag.2
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (ag.this.f596c != null) {
                    ag.this.f596c.a(ag.this);
                }
            }
        });
    }

    public Menu a() {
        return this.e;
    }

    public MenuInflater b() {
        return new androidx.appcompat.view.g(this.f597d);
    }

    public void a(int i) {
        b().inflate(i, this.e);
    }

    public void c() {
        this.f594a.a();
    }

    public void a(b bVar) {
        this.f595b = bVar;
    }
}
