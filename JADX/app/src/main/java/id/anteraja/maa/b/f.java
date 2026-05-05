package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.viewmodel.MaaSettingViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class f extends e {
    private static final ViewDataBinding.b l = null;
    private static final SparseIntArray m;
    private final id.anteraja.maa.common.b.e n;
    private long o;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        m = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.arrowBack, 3);
        sparseIntArray.put(R.id.parentMenu, 4);
        sparseIntArray.put(R.id.llMenu, 5);
        sparseIntArray.put(R.id.labelChangePassword, 6);
        sparseIntArray.put(R.id.labelAbout, 7);
        sparseIntArray.put(R.id.tvVersion, 8);
    }

    public f(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 9, l, m));
    }

    private f(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[0], (FontTextView) objArr[7], (FontTextView) objArr[6], (LinearLayout) objArr[5], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[2], (FontTextView) objArr[8]);
        this.o = -1L;
        this.f16421d.setTag(null);
        this.n = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.o = 2L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.o != 0;
        }
    }

    @Override // id.anteraja.maa.b.e
    public void a(MaaSettingViewModel maaSettingViewModel) {
        this.k = maaSettingViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.o = 0L;
        }
    }
}
