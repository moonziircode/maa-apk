package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ma extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f11903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CardView f11904d;
    public final FontTextView e;

    protected ma(Object obj, View view, int i, ImageView imageView, CardView cardView, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11903c = imageView;
        this.f11904d = cardView;
        this.e = fontTextView;
    }

    public static ma a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static ma a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ma) ViewDataBinding.a(layoutInflater, b.g.dj, viewGroup, z, obj);
    }
}
