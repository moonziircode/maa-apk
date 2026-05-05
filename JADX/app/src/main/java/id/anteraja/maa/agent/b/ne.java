package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.RadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ne extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RadioButton f11936d;
    public final View e;

    protected ne(Object obj, View view, int i, ConstraintLayout constraintLayout, RadioButton radioButton, View view2) {
        super(obj, view, i);
        this.f11935c = constraintLayout;
        this.f11936d = radioButton;
        this.e = view2;
    }
}
