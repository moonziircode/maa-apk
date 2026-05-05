package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public class he extends hd {
    private static final ViewDataBinding.b j = null;
    private static final SparseIntArray k;
    private final id.anteraja.maa.common.b.e l;
    private final ConstraintLayout m;
    private long n;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        k = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.en, 4);
        sparseIntArray.put(b.f.nM, 5);
        sparseIntArray.put(b.f.uc, 6);
        sparseIntArray.put(b.f.uz, 7);
        sparseIntArray.put(b.f.bz, 8);
    }

    public he(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 9, j, k));
    }

    private he(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (FloatingActionButton) objArr[8], (ConstraintLayout) objArr[4], (TabLayout) objArr[5], (ConstraintLayout) objArr[2], (View) objArr[6], (ViewPager) objArr[7]);
        this.n = -1L;
        this.l = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.m = constraintLayout;
        constraintLayout.setTag(null);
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
