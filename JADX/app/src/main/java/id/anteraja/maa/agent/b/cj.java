package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cj extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontButton f11303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11304d;

    protected cj(Object obj, View view, int i, FontButton fontButton, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11303c = fontButton;
        this.f11304d = fontTextView;
    }
}
