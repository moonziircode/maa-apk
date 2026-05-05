package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class em extends el {
    private static final ViewDataBinding.b i = null;
    private static final SparseIntArray j;
    private final id.anteraja.maa.common.b.e k;
    private final ConstraintLayout l;
    private long m;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i2, Object obj, int i3) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        j = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.nH, 4);
        sparseIntArray.put(b.f.ey, 5);
        sparseIntArray.put(b.f.uD, 6);
        sparseIntArray.put(b.f.ls, 7);
    }

    public em(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 8, i, j));
    }

    private em(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[5], (ProgressBar) objArr[7], (FontTextView) objArr[4], (ConstraintLayout) objArr[2], (WebView) objArr[6]);
        this.m = -1L;
        this.k = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.l = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.m = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.m != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.m = 0L;
        }
    }
}
