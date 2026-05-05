package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.b.g<androidx.core.a.a.b, MenuItem> f390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.b.g<androidx.core.a.a.c, SubMenu> f391c;

    c(Context context) {
        this.f389a = context;
    }

    final MenuItem a(MenuItem menuItem) {
        if (!(menuItem instanceof androidx.core.a.a.b)) {
            return menuItem;
        }
        androidx.core.a.a.b bVar = (androidx.core.a.a.b) menuItem;
        if (this.f390b == null) {
            this.f390b = new androidx.b.g<>();
        }
        MenuItem menuItem2 = this.f390b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f389a, bVar);
        this.f390b.put(bVar, jVar);
        return jVar;
    }

    final SubMenu a(SubMenu subMenu) {
        if (!(subMenu instanceof androidx.core.a.a.c)) {
            return subMenu;
        }
        androidx.core.a.a.c cVar = (androidx.core.a.a.c) subMenu;
        if (this.f391c == null) {
            this.f391c = new androidx.b.g<>();
        }
        SubMenu subMenu2 = this.f391c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.f389a, cVar);
        this.f391c.put(cVar, sVar);
        return sVar;
    }

    final void a() {
        androidx.b.g<androidx.core.a.a.b, MenuItem> gVar = this.f390b;
        if (gVar != null) {
            gVar.clear();
        }
        androidx.b.g<androidx.core.a.a.c, SubMenu> gVar2 = this.f391c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    final void a(int i) {
        if (this.f390b == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.f390b.size()) {
            if (this.f390b.b(i2).getGroupId() == i) {
                this.f390b.d(i2);
                i2--;
            }
            i2++;
        }
    }

    final void b(int i) {
        if (this.f390b == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f390b.size(); i2++) {
            if (this.f390b.b(i2).getItemId() == i) {
                this.f390b.d(i2);
                return;
            }
        }
    }
}
