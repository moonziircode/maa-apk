package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class hb extends ha {
    private static final ViewDataBinding.b S = null;
    private static final SparseIntArray T;
    private final id.anteraja.maa.common.b.e U;
    private final ConstraintLayout V;
    private long W;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(b.f.nP, 2);
        sparseIntArray.put(b.f.ar, 3);
        sparseIntArray.put(b.f.en, 4);
        sparseIntArray.put(b.f.fa, 5);
        sparseIntArray.put(b.f.dB, 6);
        sparseIntArray.put(b.f.hB, 7);
        sparseIntArray.put(b.f.pR, 8);
        sparseIntArray.put(b.f.eQ, 9);
        sparseIntArray.put(b.f.tx, 10);
        sparseIntArray.put(b.f.pS, 11);
        sparseIntArray.put(b.f.eR, 12);
        sparseIntArray.put(b.f.ty, 13);
        sparseIntArray.put(b.f.pT, 14);
        sparseIntArray.put(b.f.eS, 15);
        sparseIntArray.put(b.f.tz, 16);
        sparseIntArray.put(b.f.pU, 17);
        sparseIntArray.put(b.f.eT, 18);
        sparseIntArray.put(b.f.tA, 19);
        sparseIntArray.put(b.f.uc, 20);
        sparseIntArray.put(b.f.pV, 21);
        sparseIntArray.put(b.f.tB, 22);
        sparseIntArray.put(b.f.hG, 23);
        sparseIntArray.put(b.f.lE, 24);
        sparseIntArray.put(b.f.eW, 25);
        sparseIntArray.put(b.f.dj, 26);
        sparseIntArray.put(b.f.hD, 27);
        sparseIntArray.put(b.f.tN, 28);
        sparseIntArray.put(b.f.cg, 29);
        sparseIntArray.put(b.f.tR, 30);
        sparseIntArray.put(b.f.tO, 31);
        sparseIntArray.put(b.f.ch, 32);
        sparseIntArray.put(b.f.tS, 33);
        sparseIntArray.put(b.f.tP, 34);
        sparseIntArray.put(b.f.ci, 35);
        sparseIntArray.put(b.f.tT, 36);
        sparseIntArray.put(b.f.tQ, 37);
        sparseIntArray.put(b.f.cj, 38);
        sparseIntArray.put(b.f.tU, 39);
        sparseIntArray.put(b.f.aH, 40);
        sparseIntArray.put(b.f.aE, 41);
        sparseIntArray.put(b.f.aw, 42);
        sparseIntArray.put(b.f.bf, 43);
    }

    public hb(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 44, S, T));
    }

    private hb(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (AppCompatImageView) objArr[3], (FontEditText) objArr[42], (FontEditText) objArr[41], (FontEditText) objArr[40], (FontEditText) objArr[43], (FontTextView) objArr[29], (FontTextView) objArr[32], (FontTextView) objArr[35], (FontTextView) objArr[38], (ConstraintLayout) objArr[26], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[4], (FontTextView) objArr[9], (FontTextView) objArr[12], (FontTextView) objArr[15], (FontTextView) objArr[18], (CardView) objArr[25], (CardView) objArr[5], (Guideline) objArr[7], (Guideline) objArr[27], (RadioGroup) objArr[23], (RadioButton) objArr[24], (ConstraintLayout) objArr[2], (FontTextView) objArr[8], (FontTextView) objArr[11], (FontTextView) objArr[14], (FontTextView) objArr[17], (FontTextView) objArr[21], (FontTextView) objArr[10], (FontTextView) objArr[13], (FontTextView) objArr[16], (FontTextView) objArr[19], (FontTextView) objArr[22], (FontTextView) objArr[28], (FontTextView) objArr[31], (FontTextView) objArr[34], (FontTextView) objArr[37], (FontTextView) objArr[30], (FontTextView) objArr[33], (FontTextView) objArr[36], (FontTextView) objArr[39], (View) objArr[20]);
        this.W = -1L;
        this.U = objArr[1] != null ? id.anteraja.maa.common.b.e.a((View) objArr[1]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.V = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.W = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.W != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.W = 0L;
        }
    }
}
