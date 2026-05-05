package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.as;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements AdapterView.OnItemClickListener, g.b, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f374a = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f376c;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        as asVarA = as.a(context, attributeSet, f374a, i, 0);
        if (asVarA.g(0)) {
            setBackgroundDrawable(asVarA.a(0));
        }
        if (asVarA.g(1)) {
            setDivider(asVarA.a(1));
        }
        asVarA.b();
    }

    @Override // androidx.appcompat.view.menu.n
    public void a(g gVar) {
        this.f375b = gVar;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // androidx.appcompat.view.menu.g.b
    public boolean a(i iVar) {
        return this.f375b.a(iVar, 0);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((i) getAdapter().getItem(i));
    }

    public int getWindowAnimations() {
        return this.f376c;
    }
}
