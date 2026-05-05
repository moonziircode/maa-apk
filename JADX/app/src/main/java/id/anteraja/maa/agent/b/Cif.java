package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;

/* JADX INFO: renamed from: id.anteraja.maa.agent.b.if, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Cif extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView f11604c;

    protected Cif(Object obj, View view, int i, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11604c = recyclerView;
    }

    public static Cif a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static Cif a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (Cif) ViewDataBinding.a(layoutInflater, b.g.bQ, viewGroup, z, obj);
    }
}
