package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.viewmodel.MaaHomeViewModel;

/* JADX INFO: loaded from: classes2.dex */
public class s extends r {
    private static final ViewDataBinding.b H = null;
    private static final SparseIntArray I;
    private final id.anteraja.maa.common.b.e J;
    private long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.icNotif, 6);
        sparseIntArray.put(R.id.viewMenu, 7);
        sparseIntArray.put(R.id.gState, 8);
        sparseIntArray.put(R.id.countDropOff, 9);
        sparseIntArray.put(R.id.labelDropOff, 10);
        sparseIntArray.put(R.id.clContentBtn, 11);
        sparseIntArray.put(R.id.labelFeature, 12);
        sparseIntArray.put(R.id.cvPickup, 13);
        sparseIntArray.put(R.id.btnPickup, 14);
        sparseIntArray.put(R.id.ftPickup, 15);
        sparseIntArray.put(R.id.cvDelivery, 16);
        sparseIntArray.put(R.id.btnDelivery, 17);
        sparseIntArray.put(R.id.ftDelivery, 18);
        sparseIntArray.put(R.id.cvCekOngkir, 19);
        sparseIntArray.put(R.id.btnCekOngkir, 20);
        sparseIntArray.put(R.id.ftCekOngkir, 21);
        sparseIntArray.put(R.id.cvPrinter, 22);
        sparseIntArray.put(R.id.btnPrinter, 23);
        sparseIntArray.put(R.id.ftPrinter, 24);
        sparseIntArray.put(R.id.cvHistory, 25);
        sparseIntArray.put(R.id.btnHistory, 26);
        sparseIntArray.put(R.id.ftHistory, 27);
        sparseIntArray.put(R.id.cvSerah, 28);
        sparseIntArray.put(R.id.btnSerah, 29);
        sparseIntArray.put(R.id.ftSerah, 30);
    }

    public s(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 31, H, I));
    }

    private s(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 4, (AppCompatImageView) objArr[20], (AppCompatImageView) objArr[17], (AppCompatImageView) objArr[26], (AppCompatImageView) objArr[14], (AppCompatImageView) objArr[23], (AppCompatImageView) objArr[29], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[0], (FontTextView) objArr[9], (CardView) objArr[19], (CardView) objArr[16], (CardView) objArr[25], (CardView) objArr[13], (CardView) objArr[22], (CardView) objArr[28], (FontTextView) objArr[21], (FontTextView) objArr[18], (FontTextView) objArr[27], (FontTextView) objArr[15], (FontTextView) objArr[24], (FontTextView) objArr[30], (Guideline) objArr[8], (AppCompatImageView) objArr[6], (AppCompatImageView) objArr[2], (FontTextView) objArr[10], (FontTextView) objArr[12], (AppCompatImageView) objArr[3], (AppCompatImageView) objArr[4], (FontTextView) objArr[1], (CardView) objArr[7]);
        this.K = -1L;
        this.j.setTag(null);
        this.z.setTag(null);
        this.J = objArr[5] != null ? id.anteraja.maa.common.b.e.a((View) objArr[5]) : null;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.K = 32L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.K != 0;
        }
    }

    @Override // id.anteraja.maa.b.r
    public void a(MaaHomeViewModel maaHomeViewModel) {
        this.G = maaHomeViewModel;
        synchronized (this) {
            this.K |= 16;
        }
        a(3);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i == 1) {
            return b((androidx.lifecycle.w<Integer>) obj, i2);
        }
        if (i == 2) {
            return c((androidx.lifecycle.w) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return d((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 8;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.b.s.b():void");
    }
}
