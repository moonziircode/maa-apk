package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f346b;

    public f(Context context, b bVar) {
        this.f345a = context;
        this.f346b = bVar;
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f346b.j();
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f346b.a(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f346b.b(charSequence);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f346b.a(charSequence);
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f346b.d();
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f346b.c();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f345a, (androidx.core.a.a.a) this.f346b.b());
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f346b.f();
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f346b.a(i);
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f346b.g();
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f346b.b(i);
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f346b.i();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f346b.a(view);
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f346b.a();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f346b.k();
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f346b.a(z);
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f346b.h();
    }

    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<f> f349c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final androidx.b.g<Menu, Menu> f350d = new androidx.b.g<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f348b = context;
            this.f347a = callback;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(b bVar, Menu menu) {
            return this.f347a.onCreateActionMode(b(bVar), a(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f347a.onPrepareActionMode(b(bVar), a(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(b bVar, MenuItem menuItem) {
            return this.f347a.onActionItemClicked(b(bVar), new j(this.f348b, (androidx.core.a.a.b) menuItem));
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.f347a.onDestroyActionMode(b(bVar));
        }

        private Menu a(Menu menu) {
            Menu menu2 = this.f350d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f348b, (androidx.core.a.a.a) menu);
            this.f350d.put(menu, oVar);
            return oVar;
        }

        public ActionMode b(b bVar) {
            int size = this.f349c.size();
            for (int i = 0; i < size; i++) {
                f fVar = this.f349c.get(i);
                if (fVar != null && fVar.f346b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f348b, bVar);
            this.f349c.add(fVar2);
            return fVar2;
        }
    }
}
