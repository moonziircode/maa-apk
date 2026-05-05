package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.GridView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class o extends n {
    private static final ViewDataBinding.b s = null;
    private static final SparseIntArray t;
    private final id.anteraja.maa.common.b.e u;
    private long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        t = sparseIntArray;
        sparseIntArray.put(R.id.icNotif, 5);
        sparseIntArray.put(R.id.viewMenu, 6);
        sparseIntArray.put(R.id.gState, 7);
        sparseIntArray.put(R.id.countDropOff, 8);
        sparseIntArray.put(R.id.labelDropOff, 9);
        sparseIntArray.put(R.id.clSakuajaBalance, 10);
        sparseIntArray.put(R.id.iconWallet, 11);
        sparseIntArray.put(R.id.labelSakuaja, 12);
        sparseIntArray.put(R.id.clContentBtn, 13);
        sparseIntArray.put(R.id.labelFeature, 14);
        sparseIntArray.put(R.id.gvMenu, 15);
    }

    public o(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 16, s, t));
    }

    private o(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 3, (ConstraintLayout) objArr[13], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[10], (FontTextView) objArr[8], (Guideline) objArr[7], (GridView) objArr[15], (AppCompatImageView) objArr[5], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[11], (FontTextView) objArr[9], (FontTextView) objArr[14], (FontTextView) objArr[12], (FontTextView) objArr[3], (FontTextView) objArr[1], (CardView) objArr[6]);
        this.v = -1L;
        this.f16431d.setTag(null);
        this.j.setTag(null);
        this.o.setTag(null);
        this.u = objArr[4] != null ? id.anteraja.maa.common.b.e.a((View) objArr[4]) : null;
        this.p.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.v = 16L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i == 1) {
            return b((androidx.lifecycle.w<Integer>) obj, i2);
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
            this.v |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.v |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.v |= 4;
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
            long r2 = r1.v     // Catch: java.lang.Throwable -> L92
            r4 = 0
            r1.v = r4     // Catch: java.lang.Throwable -> L92
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L92
            id.anteraja.maa.f.a r0 = r1.r
            r6 = 31
            long r6 = r6 & r2
            r8 = 28
            r10 = 25
            r12 = 26
            r14 = 0
            int r15 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r15 == 0) goto L70
            long r6 = r2 & r10
            int r15 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r15 == 0) goto L35
            if (r0 == 0) goto L27
            androidx.lifecycle.w r6 = r0.o()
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
            long r15 = r2 & r12
            int r7 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r7 == 0) goto L51
            if (r0 == 0) goto L43
            androidx.lifecycle.w r7 = r0.e()
            goto L44
        L43:
            r7 = r14
        L44:
            r15 = 1
            r1.a(r15, r7)
            if (r7 == 0) goto L52
            java.lang.Object r15 = r7.a()
            java.lang.Integer r15 = (java.lang.Integer) r15
            goto L52
        L51:
            r7 = r14
        L52:
            long r15 = r2 & r8
            int r17 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r17 == 0) goto L6d
            if (r0 == 0) goto L5f
            androidx.lifecycle.w r0 = r0.n()
            goto L60
        L5f:
            r0 = r14
        L60:
            r15 = 2
            r1.a(r15, r0)
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r0.a()
            r14 = r0
            java.lang.String r14 = (java.lang.String) r14
        L6d:
            r0 = r14
            r14 = r7
            goto L72
        L70:
            r0 = r14
            r6 = r0
        L72:
            long r12 = r12 & r2
            int r7 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r7 == 0) goto L7c
            androidx.appcompat.widget.AppCompatImageView r7 = r1.j
            id.anteraja.maa.common.utils.binding.a.a(r7, r14)
        L7c:
            long r7 = r2 & r8
            int r9 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r9 == 0) goto L87
            id.anteraja.maa.common.utils.ui.FontTextView r7 = r1.o
            androidx.databinding.a.c.a(r7, r0)
        L87:
            long r2 = r2 & r10
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L91
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r1.p
            androidx.databinding.a.c.a(r0, r6)
        L91:
            return
        L92:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L92
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.b.o.b():void");
    }
}
