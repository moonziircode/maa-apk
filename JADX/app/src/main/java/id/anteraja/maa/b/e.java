package id.anteraja.maa.b;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.viewmodel.MaaSettingViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f16420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f16421d;
    public final FontTextView e;
    public final FontTextView f;
    public final LinearLayout g;
    public final ConstraintLayout h;
    public final ConstraintLayout i;
    public final FontTextView j;
    protected MaaSettingViewModel k;

    public abstract void a(MaaSettingViewModel maaSettingViewModel);

    protected e(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, FontTextView fontTextView, FontTextView fontTextView2, LinearLayout linearLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontTextView fontTextView3) {
        super(obj, view, i);
        this.f16420c = appCompatImageView;
        this.f16421d = constraintLayout;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = linearLayout;
        this.h = constraintLayout2;
        this.i = constraintLayout3;
        this.j = fontTextView3;
    }
}
