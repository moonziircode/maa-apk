package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ah extends ag {
    private static final ViewDataBinding.b k = null;
    private static final SparseIntArray l;
    private long m;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        l = sparseIntArray;
        sparseIntArray.put(R.id.clContentGrey, 1);
        sparseIntArray.put(R.id.tvTimeGrey, 2);
        sparseIntArray.put(R.id.tvMessageGrey, 3);
        sparseIntArray.put(R.id.clContentPink, 4);
        sparseIntArray.put(R.id.tvTimePink, 5);
        sparseIntArray.put(R.id.tvMessagePink, 6);
        sparseIntArray.put(R.id.ivUnmark, 7);
    }

    public ah(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 8, k, l));
    }

    private ah(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[4], (AppCompatImageView) objArr[7], (FontTextView) objArr[3], (FontTextView) objArr[6], (FontTextView) objArr[2], (FontTextView) objArr[5]);
        this.m = -1L;
        this.f16412c.setTag(null);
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
