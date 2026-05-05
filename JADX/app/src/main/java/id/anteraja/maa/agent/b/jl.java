package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jl extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView f11677c;

    protected jl(Object obj, View view, int i, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11677c = recyclerView;
    }

    public static jl a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static jl a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (jl) ViewDataBinding.a(layoutInflater, b.g.ch, viewGroup, z, obj);
    }
}
