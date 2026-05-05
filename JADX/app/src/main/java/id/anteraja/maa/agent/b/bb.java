package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class bb extends ba {
    private static final ViewDataBinding.b q = null;
    private static final SparseIntArray r;
    private final id.anteraja.maa.common.b.e s;
    private final ConstraintLayout t;
    private long u;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        r = sparseIntArray;
        sparseIntArray.put(b.f.nP, 4);
        sparseIntArray.put(b.f.ar, 5);
        sparseIntArray.put(b.f.en, 6);
        sparseIntArray.put(b.f.nM, 7);
        sparseIntArray.put(b.f.uz, 8);
        sparseIntArray.put(b.f.uf, 9);
        sparseIntArray.put(b.f.dz, 10);
        sparseIntArray.put(b.f.ij, 11);
        sparseIntArray.put(b.f.qn, 12);
        sparseIntArray.put(b.f.bO, 13);
        sparseIntArray.put(b.f.bs, 14);
    }

    public bb(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 15, q, r));
    }

    private bb(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 2, (AppCompatImageView) objArr[5], (FontButton) objArr[2], (FontButton) objArr[14], (FontButton) objArr[13], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[6], (Guideline) objArr[11], (TabLayout) objArr[7], (ConstraintLayout) objArr[4], (FontTextView) objArr[12], (FontTextView) objArr[1], (View) objArr[9], (ViewPager) objArr[8]);
        this.u = -1L;
        this.f11258d.setTag(null);
        this.s = objArr[3] != null ? id.anteraja.maa.common.b.e.a((View) objArr[3]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.t = constraintLayout;
        constraintLayout.setTag(null);
        this.m.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.u = 8L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.u != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ba
    public void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel) {
        this.p = maaDropoffViewAndEditViewModel;
        synchronized (this) {
            this.u |= 4;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return b((androidx.lifecycle.w<Boolean>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.u |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.u |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.u     // Catch: java.lang.Throwable -> L61
            r2 = 0
            r14.u = r2     // Catch: java.lang.Throwable -> L61
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L61
            id.anteraja.maa.agent.f.au r4 = r14.p
            r5 = 15
            long r5 = r5 & r0
            r7 = 13
            r9 = 14
            r11 = 0
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 == 0) goto L4b
            long r5 = r0 & r7
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 == 0) goto L31
            if (r4 == 0) goto L23
            androidx.lifecycle.w r5 = r4.ac()
            goto L24
        L23:
            r5 = r11
        L24:
            r6 = 0
            r14.a(r6, r5)
            if (r5 == 0) goto L31
            java.lang.Object r5 = r5.a()
            java.lang.String r5 = (java.lang.String) r5
            goto L32
        L31:
            r5 = r11
        L32:
            long r12 = r0 & r9
            int r6 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r6 == 0) goto L4c
            if (r4 == 0) goto L3e
            androidx.lifecycle.w r11 = r4.ai()
        L3e:
            r4 = 1
            r14.a(r4, r11)
            if (r11 == 0) goto L4c
            java.lang.Object r4 = r11.a()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            goto L4c
        L4b:
            r5 = r11
        L4c:
            long r9 = r9 & r0
            int r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r4 == 0) goto L56
            id.anteraja.maa.common.utils.ui.FontButton r4 = r14.f11258d
            id.anteraja.maa.common.utils.binding.a.b(r4, r11)
        L56:
            long r0 = r0 & r7
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L60
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r14.m
            androidx.databinding.a.c.a(r0, r5)
        L60:
            return
        L61:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L61
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.bb.b():void");
    }
}
