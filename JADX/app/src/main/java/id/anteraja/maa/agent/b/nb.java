package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class nb extends na {
    private static final ViewDataBinding.b k = null;
    private static final SparseIntArray l;
    private final FrameLayout m;
    private long n;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(b.f.uu, 1);
        sparseIntArray.put(b.f.ff, 2);
        sparseIntArray.put(b.f.uv, 3);
        sparseIntArray.put(b.f.dr, 4);
        sparseIntArray.put(b.f.sg, 5);
        sparseIntArray.put(b.f.sf, 6);
        sparseIntArray.put(b.f.f11205rx, 7);
        sparseIntArray.put(b.f.kw, 8);
    }

    public nb(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 9, k, l));
    }

    private nb(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[4], (AppCompatImageView) objArr[2], (View) objArr[8], (FontTextView) objArr[7], (FontTextView) objArr[6], (FontTextView) objArr[5], (RelativeLayout) objArr[1], (RelativeLayout) objArr[3]);
        this.n = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.m = frameLayout;
        frameLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.n = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.n != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.n = 0L;
        }
    }
}
