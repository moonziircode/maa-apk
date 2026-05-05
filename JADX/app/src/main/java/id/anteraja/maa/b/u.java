package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class u extends t {
    private static final ViewDataBinding.b x = null;
    private static final SparseIntArray y;
    private long A;
    private final id.anteraja.maa.common.b.e z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(R.id.icCircle, 5);
        sparseIntArray.put(R.id.icLogo, 6);
        sparseIntArray.put(R.id.icSignOut, 7);
        sparseIntArray.put(R.id.clKomisi, 8);
        sparseIntArray.put(R.id.tvKomisi, 9);
        sparseIntArray.put(R.id.line, 10);
        sparseIntArray.put(R.id.clMenu, 11);
        sparseIntArray.put(R.id.llMenu, 12);
        sparseIntArray.put(R.id.labelDetailKomisi, 13);
        sparseIntArray.put(R.id.labelDoc, 14);
        sparseIntArray.put(R.id.labelJadwal, 15);
        sparseIntArray.put(R.id.labelPengajuan, 16);
        sparseIntArray.put(R.id.labelSetting, 17);
        sparseIntArray.put(R.id.btnCallCs, 18);
        sparseIntArray.put(R.id.tvVersion, 19);
        sparseIntArray.put(R.id.tvAppName, 20);
    }

    public u(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 21, x, y));
    }

    private u(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 3, (FontButton) objArr[18], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[0], (AppCompatImageView) objArr[5], (AppCompatImageView) objArr[6], (AppCompatImageView) objArr[7], (FontTextView) objArr[13], (FontTextView) objArr[14], (FontTextView) objArr[15], (FontTextView) objArr[16], (FontTextView) objArr[17], (View) objArr[10], (LinearLayout) objArr[12], (FontTextView) objArr[20], (FontTextView) objArr[3], (FontTextView) objArr[9], (FontTextView) objArr[2], (FontTextView) objArr[1], (FontTextView) objArr[19]);
        this.A = -1L;
        this.f.setTag(null);
        this.z = objArr[4] != null ? id.anteraja.maa.common.b.e.a((View) objArr[4]) : null;
        this.r.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.A = 16L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.A != 0;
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
            this.A |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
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
            long r2 = r1.A     // Catch: java.lang.Throwable -> L91
            r4 = 0
            r1.A = r4     // Catch: java.lang.Throwable -> L91
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L91
            id.anteraja.maa.agent.f.bh r0 = r1.w
            r6 = 31
            long r6 = r6 & r2
            r8 = 28
            r10 = 26
            r12 = 25
            r14 = 0
            int r15 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r15 == 0) goto L70
            long r6 = r2 & r12
            int r15 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r15 == 0) goto L35
            if (r0 == 0) goto L27
            androidx.lifecycle.w r6 = r0.j()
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
            long r15 = r2 & r10
            int r7 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r7 == 0) goto L51
            if (r0 == 0) goto L43
            androidx.lifecycle.w r7 = r0.k()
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
            long r15 = r2 & r8
            int r17 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r17 == 0) goto L6d
            if (r0 == 0) goto L5f
            androidx.lifecycle.w r0 = r0.i()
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
            r14 = r6
            goto L72
        L70:
            r0 = r14
            r7 = r0
        L72:
            long r12 = r12 & r2
            int r6 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r6 == 0) goto L7c
            id.anteraja.maa.common.utils.ui.FontTextView r6 = r1.r
            androidx.databinding.a.c.a(r6, r14)
        L7c:
            long r10 = r10 & r2
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 == 0) goto L86
            id.anteraja.maa.common.utils.ui.FontTextView r6 = r1.t
            androidx.databinding.a.c.a(r6, r7)
        L86:
            long r2 = r2 & r8
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L90
            id.anteraja.maa.common.utils.ui.FontTextView r2 = r1.u
            androidx.databinding.a.c.a(r2, r0)
        L90:
            return
        L91:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L91
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.b.u.b():void");
    }
}
