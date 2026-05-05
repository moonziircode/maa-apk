package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.ChipGroup;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ju extends jt {
    private static final ViewDataBinding.b p = null;
    private static final SparseIntArray q;
    private final ConstraintLayout r;
    private long s;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        q = sparseIntArray;
        sparseIntArray.put(b.f.eO, 1);
        sparseIntArray.put(b.f.aA, 2);
        sparseIntArray.put(b.f.nQ, 3);
        sparseIntArray.put(b.f.aY, 4);
        sparseIntArray.put(b.f.ix, 5);
        sparseIntArray.put(b.f.ga, 6);
        sparseIntArray.put(b.f.il, 7);
        sparseIntArray.put(b.f.co, 8);
        sparseIntArray.put(b.f.mo, 9);
        sparseIntArray.put(b.f.dS, 10);
        sparseIntArray.put(b.f.jE, 11);
        sparseIntArray.put(b.f.jF, 12);
        sparseIntArray.put(b.f.jG, 13);
    }

    public ju(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 14, p, q));
    }

    private ju(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ImageView) objArr[2], (ConstraintLayout) objArr[4], (ChipGroup) objArr[8], (ConstraintLayout) objArr[10], (CoordinatorLayout) objArr[1], (TextView) objArr[6], (HorizontalScrollView) objArr[7], (AppCompatImageView) objArr[5], (AppCompatImageView) objArr[11], (TextView) objArr[12], (TextView) objArr[13], (RecyclerView) objArr[9], (FontTextView) objArr[3]);
        this.s = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.r = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.s = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.s = 0L;
        }
    }
}
