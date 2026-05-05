package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.CustomTabLayout;

/* JADX INFO: loaded from: classes2.dex */
public class at extends as {
    private static final ViewDataBinding.b h = null;
    private static final SparseIntArray i;
    private long j;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i2, Object obj, int i3) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        i = sparseIntArray;
        sparseIntArray.put(b.f.aA, 1);
        sparseIntArray.put(b.f.td, 2);
        sparseIntArray.put(b.f.nM, 3);
        sparseIntArray.put(b.f.uz, 4);
    }

    public at(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 5, h, i));
    }

    private at(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (ImageView) objArr[1], (ConstraintLayout) objArr[0], (CustomTabLayout) objArr[3], (TextView) objArr[2], (ViewPager2) objArr[4]);
        this.j = -1L;
        this.f11250d.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.j = 2L;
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
