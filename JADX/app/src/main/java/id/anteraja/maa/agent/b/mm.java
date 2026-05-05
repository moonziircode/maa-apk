package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.District;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mm extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11916d;
    protected District e;

    public abstract void a(District district);

    protected mm(Object obj, View view, int i, ConstraintLayout constraintLayout, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11915c = constraintLayout;
        this.f11916d = fontTextView;
    }

    public static mm a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static mm a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (mm) ViewDataBinding.a(layoutInflater, b.g.ds, viewGroup, z, obj);
    }
}
