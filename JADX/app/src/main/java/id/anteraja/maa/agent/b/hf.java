package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hf extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView f11528c;

    protected hf(Object obj, View view, int i, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11528c = recyclerView;
    }

    public static hf a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static hf a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (hf) ViewDataBinding.a(layoutInflater, b.g.bA, viewGroup, z, obj);
    }
}
