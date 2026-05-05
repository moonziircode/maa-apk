package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class m extends l {
    private static final ViewDataBinding.b ak = null;
    private static final SparseIntArray al;
    private final id.anteraja.maa.common.b.e am;
    private long an;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        al = sparseIntArray;
        sparseIntArray.put(R.id.icNotif, 5);
        sparseIntArray.put(R.id.viewMenu, 6);
        sparseIntArray.put(R.id.gState, 7);
        sparseIntArray.put(R.id.countDropOff, 8);
        sparseIntArray.put(R.id.labelDropOff, 9);
        sparseIntArray.put(R.id.clSakuajaBalance, 10);
        sparseIntArray.put(R.id.iconWallet, 11);
        sparseIntArray.put(R.id.labelSakuaja, 12);
        sparseIntArray.put(R.id.clContentBtn, 13);
        sparseIntArray.put(R.id.nonSales, 14);
        sparseIntArray.put(R.id.labelFeature, 15);
        sparseIntArray.put(R.id.cvTitipDelivery, 16);
        sparseIntArray.put(R.id.btnTitipDelivery, 17);
        sparseIntArray.put(R.id.ftTitipDelivery, 18);
        sparseIntArray.put(R.id.cvTitipPickup, 19);
        sparseIntArray.put(R.id.btnTitipPickup, 20);
        sparseIntArray.put(R.id.ftTitipPickup, 21);
        sparseIntArray.put(R.id.cvCekOngkir, 22);
        sparseIntArray.put(R.id.btnCekOngkir, 23);
        sparseIntArray.put(R.id.ftCekOngkir, 24);
        sparseIntArray.put(R.id.cvDropoff, 25);
        sparseIntArray.put(R.id.btnDropoff, 26);
        sparseIntArray.put(R.id.ftDropoff, 27);
        sparseIntArray.put(R.id.cvPrinter, 28);
        sparseIntArray.put(R.id.btnPrinter, 29);
        sparseIntArray.put(R.id.ftPrinter, 30);
        sparseIntArray.put(R.id.cvSerah, 31);
        sparseIntArray.put(R.id.btnSerah, 32);
        sparseIntArray.put(R.id.ftSerah, 33);
        sparseIntArray.put(R.id.cvHistory, 34);
        sparseIntArray.put(R.id.btnHistory, 35);
        sparseIntArray.put(R.id.ftHistory, 36);
        sparseIntArray.put(R.id.cvTracking, 37);
        sparseIntArray.put(R.id.btnTracking, 38);
        sparseIntArray.put(R.id.ftTracking, 39);
        sparseIntArray.put(R.id.sales, 40);
        sparseIntArray.put(R.id.labelFeature1, 41);
        sparseIntArray.put(R.id.cvCekOngkir2, 42);
        sparseIntArray.put(R.id.btnCekOngkir2, 43);
        sparseIntArray.put(R.id.ftCekOngkir2, 44);
        sparseIntArray.put(R.id.cvPrinter2, 45);
        sparseIntArray.put(R.id.btnPrinter2, 46);
        sparseIntArray.put(R.id.ftPrinter2, 47);
        sparseIntArray.put(R.id.cvSerah2, 48);
        sparseIntArray.put(R.id.btnSerah2, 49);
        sparseIntArray.put(R.id.ftSerah2, 50);
        sparseIntArray.put(R.id.cvHistory2, 51);
        sparseIntArray.put(R.id.btnHistory2, 52);
        sparseIntArray.put(R.id.ftHistory2, 53);
        sparseIntArray.put(R.id.cvTracking2, 54);
        sparseIntArray.put(R.id.btnTracking2, 55);
        sparseIntArray.put(R.id.ftTracking2, 56);
        sparseIntArray.put(R.id.cvDummy, 57);
        sparseIntArray.put(R.id.btnDummy, 58);
        sparseIntArray.put(R.id.ftDummy, 59);
    }

    public m(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 60, ak, al));
    }

    private m(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 3, (AppCompatImageView) objArr[23], (AppCompatImageView) objArr[43], (AppCompatImageView) objArr[26], (AppCompatImageView) objArr[58], (AppCompatImageView) objArr[35], (AppCompatImageView) objArr[52], (AppCompatImageView) objArr[29], (AppCompatImageView) objArr[46], (AppCompatImageView) objArr[32], (AppCompatImageView) objArr[49], (AppCompatImageView) objArr[17], (AppCompatImageView) objArr[20], (AppCompatImageView) objArr[38], (AppCompatImageView) objArr[55], (ConstraintLayout) objArr[13], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[10], (FontTextView) objArr[8], (CardView) objArr[22], (CardView) objArr[42], (CardView) objArr[25], (CardView) objArr[57], (CardView) objArr[34], (CardView) objArr[51], (CardView) objArr[28], (CardView) objArr[45], (CardView) objArr[31], (CardView) objArr[48], (CardView) objArr[16], (CardView) objArr[19], (CardView) objArr[37], (CardView) objArr[54], (FontTextView) objArr[24], (FontTextView) objArr[44], (FontTextView) objArr[27], (FontTextView) objArr[59], (FontTextView) objArr[36], (FontTextView) objArr[53], (FontTextView) objArr[30], (FontTextView) objArr[47], (FontTextView) objArr[33], (FontTextView) objArr[50], (FontTextView) objArr[18], (FontTextView) objArr[21], (FontTextView) objArr[39], (FontTextView) objArr[56], (Guideline) objArr[7], (AppCompatImageView) objArr[5], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[11], (FontTextView) objArr[9], (FontTextView) objArr[15], (FontTextView) objArr[41], (FontTextView) objArr[12], (FontTextView) objArr[3], (LinearLayout) objArr[14], (LinearLayout) objArr[40], (FontTextView) objArr[1], (CardView) objArr[6]);
        this.an = -1L;
        this.r.setTag(null);
        this.Y.setTag(null);
        this.ae.setTag(null);
        this.am = objArr[4] != null ? id.anteraja.maa.common.b.e.a((View) objArr[4]) : null;
        this.ah.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.an = 16L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.an != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i == 1) {
            return b((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return c((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.an |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.an |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.an |= 4;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.an     // Catch: java.lang.Throwable -> L8c
            r4 = 0
            r1.an = r4     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L8c
            id.anteraja.maa.f.a r0 = r1.aj
            r6 = 31
            long r6 = r6 & r2
            r8 = 26
            r10 = 25
            r12 = 28
            r14 = 0
            int r15 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r15 == 0) goto L6b
            long r6 = r2 & r10
            int r15 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r15 == 0) goto L35
            if (r0 == 0) goto L27
            androidx.lifecycle.w r6 = r0.n()
            goto L28
        L27:
            r6 = r14
        L28:
            r7 = 0
            r1.a(r7, r6)
            if (r6 == 0) goto L35
            java.lang.Object r6 = r6.a()
            java.lang.String r6 = (java.lang.String) r6
            goto L36
        L35:
            r6 = r14
        L36:
            long r15 = r2 & r8
            int r7 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r7 == 0) goto L51
            if (r0 == 0) goto L43
            androidx.lifecycle.w r7 = r0.o()
            goto L44
        L43:
            r7 = r14
        L44:
            r15 = 1
            r1.a(r15, r7)
            if (r7 == 0) goto L51
            java.lang.Object r7 = r7.a()
            java.lang.String r7 = (java.lang.String) r7
            goto L52
        L51:
            r7 = r14
        L52:
            long r15 = r2 & r12
            int r17 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r17 == 0) goto L6d
            if (r0 == 0) goto L5e
            androidx.lifecycle.w r14 = r0.e()
        L5e:
            r0 = 2
            r1.a(r0, r14)
            if (r14 == 0) goto L6d
            java.lang.Object r0 = r14.a()
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L6d
        L6b:
            r6 = r14
            r7 = r6
        L6d:
            long r12 = r12 & r2
            int r0 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r0 == 0) goto L77
            androidx.appcompat.widget.AppCompatImageView r0 = r1.Y
            id.anteraja.maa.common.utils.binding.a.a(r0, r14)
        L77:
            long r10 = r10 & r2
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L81
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r1.ae
            androidx.databinding.a.c.a(r0, r6)
        L81:
            long r2 = r2 & r8
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L8b
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r1.ah
            androidx.databinding.a.c.a(r0, r7)
        L8b:
            return
        L8c:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L8c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.b.m.b():void");
    }
}
