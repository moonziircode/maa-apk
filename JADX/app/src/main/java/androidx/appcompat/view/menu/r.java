package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.g;

/* JADX INFO: loaded from: classes.dex */
public class r extends g implements SubMenu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f453d;
    private i e;

    public r(Context context, g gVar, i iVar) {
        super(context);
        this.f453d = gVar;
        this.e = iVar;
    }

    @Override // androidx.appcompat.view.menu.g, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f453d.setQwertyMode(z);
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean c() {
        return this.f453d.c();
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean d() {
        return this.f453d.d();
    }

    public Menu t() {
        return this.f453d;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.e;
    }

    @Override // androidx.appcompat.view.menu.g
    public void a(g.a aVar) {
        this.f453d.a(aVar);
    }

    @Override // androidx.appcompat.view.menu.g
    public g q() {
        return this.f453d.q();
    }

    @Override // androidx.appcompat.view.menu.g
    boolean a(g gVar, MenuItem menuItem) {
        return super.a(gVar, menuItem) || this.f453d.a(gVar, menuItem);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.e.setIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.e.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.a(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.e(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.a(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.d(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.a(view);
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean c(i iVar) {
        return this.f453d.c(iVar);
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean d(i iVar) {
        return this.f453d.d(iVar);
    }

    @Override // androidx.appcompat.view.menu.g
    public String a() {
        i iVar = this.e;
        int itemId = iVar != null ? iVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.a() + ":" + itemId;
    }

    @Override // androidx.appcompat.view.menu.g, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f453d.setGroupDividerEnabled(z);
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean b() {
        return this.f453d.b();
    }
}
