package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gn extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11485d;
    public final FontTextView e;
    public final FontTextView f;
    public final FontTextView g;
    protected ClaimBulkyViewModel h;

    public abstract void a(ClaimBulkyViewModel claimBulkyViewModel);

    protected gn(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3) {
        super(obj, view, i);
        this.f11484c = constraintLayout;
        this.f11485d = constraintLayout2;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = fontTextView3;
    }

    public static gn a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static gn a(LayoutInflater layoutInflater, Object obj) {
        return (gn) ViewDataBinding.a(layoutInflater, b.g.bp, (ViewGroup) null, false, obj);
    }
}
