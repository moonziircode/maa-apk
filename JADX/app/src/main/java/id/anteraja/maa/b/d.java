package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class d extends c {
    private static final ViewDataBinding.b g = null;
    private static final SparseIntArray h;
    private final CardView i;
    private long j;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        h = sparseIntArray;
        sparseIntArray.put(R.id.layoutItems, 1);
        sparseIntArray.put(R.id.labelTitle, 2);
        sparseIntArray.put(R.id.labelContent, 3);
        sparseIntArray.put(R.id.labelFooter, 4);
    }

    public d(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 5, g, h));
    }

    private d(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (FontTextView) objArr[3], (FontTextView) objArr[4], (FontTextView) objArr[2], (ConstraintLayout) objArr[1]);
        this.j = -1L;
        CardView cardView = (CardView) objArr[0];
        this.i = cardView;
        cardView.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.j = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.j != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.j = 0L;
        }
    }
}
