package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    g f412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f413b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f415d;
    private final LayoutInflater e;
    private final int f;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public f(g gVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.f415d = z;
        this.e = layoutInflater;
        this.f412a = gVar;
        this.f = i;
        b();
    }

    public void a(boolean z) {
        this.f414c = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<i> arrayListM = this.f415d ? this.f412a.m() : this.f412a.j();
        if (this.f413b < 0) {
            return arrayListM.size();
        }
        return arrayListM.size() - 1;
    }

    public g a() {
        return this.f412a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public i getItem(int i) {
        ArrayList<i> arrayListM = this.f415d ? this.f412a.m() : this.f412a.j();
        int i2 = this.f413b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return arrayListM.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f412a.b() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        n.a aVar = (n.a) view;
        if (this.f414c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.a(getItem(i), 0);
        return view;
    }

    void b() {
        i iVarS = this.f412a.s();
        if (iVarS != null) {
            ArrayList<i> arrayListM = this.f412a.m();
            int size = arrayListM.size();
            for (int i = 0; i < size; i++) {
                if (arrayListM.get(i) == iVarS) {
                    this.f413b = i;
                    return;
                }
            }
        }
        this.f413b = -1;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        b();
        super.notifyDataSetChanged();
    }
}
