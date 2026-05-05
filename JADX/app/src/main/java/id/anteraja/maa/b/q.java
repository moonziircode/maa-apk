package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.viewmodel.MaaHomeViewModel;

/* JADX INFO: loaded from: classes2.dex */
public class q extends p {
    private static final ViewDataBinding.b T = null;
    private static final SparseIntArray U;
    private long V;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(R.id.icNotif, 8);
        sparseIntArray.put(R.id.icPriority, 9);
        sparseIntArray.put(R.id.tvNotifCount, 10);
        sparseIntArray.put(R.id.clHeader, 11);
        sparseIntArray.put(R.id.viewMenu, 12);
        sparseIntArray.put(R.id.labelSummary, 13);
        sparseIntArray.put(R.id.llCommission, 14);
        sparseIntArray.put(R.id.clSumDropoff, 15);
        sparseIntArray.put(R.id.labelDropOff, 16);
        sparseIntArray.put(R.id.clSumDropoffSr, 17);
        sparseIntArray.put(R.id.labelSerah, 18);
        sparseIntArray.put(R.id.clSumTitip, 19);
        sparseIntArray.put(R.id.labelTitip, 20);
        sparseIntArray.put(R.id.clSumSerahTp, 21);
        sparseIntArray.put(R.id.labelTitipSr, 22);
        sparseIntArray.put(R.id.clSumCommission, 23);
        sparseIntArray.put(R.id.icWallet, 24);
        sparseIntArray.put(R.id.tvCommLabel, 25);
        sparseIntArray.put(R.id.icCev, 26);
        sparseIntArray.put(R.id.mainFeature, 27);
        sparseIntArray.put(R.id.dropoffLabel, 28);
        sparseIntArray.put(R.id.gLineMid, 29);
        sparseIntArray.put(R.id.claim, 30);
        sparseIntArray.put(R.id.icClaim, 31);
        sparseIntArray.put(R.id.labelClaim, 32);
        sparseIntArray.put(R.id.descClaim, 33);
        sparseIntArray.put(R.id.createOrder, 34);
        sparseIntArray.put(R.id.icCreateOrder, 35);
        sparseIntArray.put(R.id.labelCreateOrder, 36);
        sparseIntArray.put(R.id.descCreateOrder, 37);
        sparseIntArray.put(R.id.line1, 38);
        sparseIntArray.put(R.id.addFeature, 39);
        sparseIntArray.put(R.id.addFeatureLabel, 40);
        sparseIntArray.put(R.id.recyclerView, 41);
    }

    public q(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 42, T, U));
    }

    private q(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 7, (ConstraintLayout) objArr[39], (TextView) objArr[40], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[23], (ConstraintLayout) objArr[15], (ConstraintLayout) objArr[17], (ConstraintLayout) objArr[21], (ConstraintLayout) objArr[19], (ConstraintLayout) objArr[30], (ConstraintLayout) objArr[34], (AppCompatTextView) objArr[33], (AppCompatTextView) objArr[37], (TextView) objArr[28], (Guideline) objArr[29], (AppCompatImageView) objArr[26], (AppCompatImageView) objArr[31], (AppCompatImageView) objArr[35], (ImageView) objArr[8], (ImageView) objArr[9], (AppCompatImageView) objArr[24], (AppCompatTextView) objArr[32], (AppCompatTextView) objArr[36], (FontTextView) objArr[16], (FontTextView) objArr[18], (AppCompatTextView) objArr[13], (FontTextView) objArr[20], (FontTextView) objArr[22], (View) objArr[38], (LinearLayout) objArr[14], (ConstraintLayout) objArr[27], (RecyclerView) objArr[41], (FontTextView) objArr[3], (FontTextView) objArr[4], (FontTextView) objArr[5], (FontTextView) objArr[6], (TextView) objArr[7], (TextView) objArr[25], (FontTextView) objArr[2], (FontTextView) objArr[1], (FontTextView) objArr[10], (CardView) objArr[12]);
        this.V = -1L;
        this.e.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.O.setTag(null);
        this.P.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.V = 256L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.V != 0;
        }
    }

    @Override // id.anteraja.maa.b.p
    public void a(MaaHomeViewModel maaHomeViewModel) {
        this.S = maaHomeViewModel;
        synchronized (this) {
            this.V |= 128;
        }
        a(3);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return a((androidx.lifecycle.w<String>) obj, i2);
            case 1:
                return b((androidx.lifecycle.w<String>) obj, i2);
            case 2:
                return c((androidx.lifecycle.w) obj, i2);
            case 3:
                return d((androidx.lifecycle.w) obj, i2);
            case 4:
                return e((androidx.lifecycle.w) obj, i2);
            case 5:
                return f((androidx.lifecycle.w) obj, i2);
            case 6:
                return g((androidx.lifecycle.w) obj, i2);
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.V |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.V |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.V |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.V |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.V |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.V |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.V |= 64;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00dd  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.b.q.b():void");
    }
}
