package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.ItemDetailViewModel;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class hq extends hp {
    private static final ViewDataBinding.b H = null;
    private static final SparseIntArray I;
    private final ConstraintLayout J;
    private long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(b.f.aA, 2);
        sparseIntArray.put(b.f.nQ, 3);
        sparseIntArray.put(b.f.hS, 4);
        sparseIntArray.put(b.f.mP, 5);
        sparseIntArray.put(b.f.pI, 6);
        sparseIntArray.put(b.f.no, 7);
        sparseIntArray.put(b.f.fJ, 8);
        sparseIntArray.put(b.f.nd, 9);
        sparseIntArray.put(b.f.fA, 10);
        sparseIntArray.put(b.f.nz, 11);
        sparseIntArray.put(b.f.fW, 12);
        sparseIntArray.put(b.f.nk, 13);
        sparseIntArray.put(b.f.pK, 14);
        sparseIntArray.put(b.f.nl, 15);
        sparseIntArray.put(b.f.fG, 16);
        sparseIntArray.put(b.f.nC, 17);
        sparseIntArray.put(b.f.fZ, 18);
        sparseIntArray.put(b.f.nh, 19);
        sparseIntArray.put(b.f.fF, 20);
        sparseIntArray.put(b.f.nr, 21);
        sparseIntArray.put(b.f.fL, 22);
        sparseIntArray.put(b.f.tK, 23);
        sparseIntArray.put(b.f.nB, 24);
        sparseIntArray.put(b.f.fY, 25);
        sparseIntArray.put(b.f.tH, 26);
        sparseIntArray.put(b.f.nA, 27);
        sparseIntArray.put(b.f.fX, 28);
        sparseIntArray.put(b.f.bf, 29);
        sparseIntArray.put(b.f.kX, 30);
    }

    public hq(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 31, H, I));
    }

    private hq(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (ImageView) objArr[2], (FontTextView) objArr[29], (FontEditText) objArr[10], (FontEditText) objArr[20], (FontEditText) objArr[1], (FontEditText) objArr[16], (FontEditText) objArr[8], (FontEditText) objArr[22], (FontEditText) objArr[12], (FontEditText) objArr[28], (FontEditText) objArr[25], (FontEditText) objArr[18], (Guideline) objArr[4], (ProgressBar) objArr[30], (ScrollView) objArr[5], (TextInputLayout) objArr[9], (TextInputLayout) objArr[19], (TextInputLayout) objArr[13], (TextInputLayout) objArr[15], (TextInputLayout) objArr[7], (TextInputLayout) objArr[21], (TextInputLayout) objArr[11], (TextInputLayout) objArr[27], (TextInputLayout) objArr[24], (TextInputLayout) objArr[17], (FontTextView) objArr[3], (FontTextView) objArr[6], (FontTextView) objArr[14], (FontTextView) objArr[26], (FontTextView) objArr[23]);
        this.K = -1L;
        this.g.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.J = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.K = 4L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.K != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.hp
    public void a(ItemDetailViewModel itemDetailViewModel) {
        this.G = itemDetailViewModel;
        synchronized (this) {
            this.K |= 2;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((androidx.lifecycle.w<String>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        synchronized (this) {
            j = this.K;
            this.K = 0L;
        }
        ItemDetailViewModel itemDetailViewModel = this.G;
        long j2 = j & 7;
        String strA = null;
        if (j2 != 0) {
            androidx.lifecycle.w<String> wVarC = itemDetailViewModel != null ? itemDetailViewModel.c() : null;
            a(0, wVarC);
            if (wVarC != null) {
                strA = wVarC.a();
            }
        }
        if (j2 != 0) {
            androidx.databinding.a.c.a(this.g, strA);
        }
    }
}
