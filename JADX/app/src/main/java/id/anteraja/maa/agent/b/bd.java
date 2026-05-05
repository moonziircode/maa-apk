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
public class bd extends bc {
    private static final ViewDataBinding.b q = null;
    private static final SparseIntArray r;
    private final id.anteraja.maa.common.b.e s;
    private final ConstraintLayout t;
    private androidx.databinding.f u;
    private long v;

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

    public bd(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 15, q, r));
    }

    private bd(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 2, (AppCompatImageView) objArr[5], (FontButton) objArr[2], (FontButton) objArr[14], (FontButton) objArr[13], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[6], (Guideline) objArr[11], (TabLayout) objArr[7], (ConstraintLayout) objArr[4], (FontTextView) objArr[12], (FontTextView) objArr[1], (View) objArr[9], (ViewPager) objArr[8]);
        this.u = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.bd.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(bd.this.m);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = bd.this.p;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarAc = maaDropoffViewAndEditViewModel.ac();
                    if (wVarAc != null) {
                        wVarAc.b(strA);
                    }
                }
            }
        };
        this.v = -1L;
        this.f11260d.setTag(null);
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
            this.v = 8L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.v != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.bc
    public void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel) {
        this.p = maaDropoffViewAndEditViewModel;
        synchronized (this) {
            this.v |= 4;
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
            this.v |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.v |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.v     // Catch: java.lang.Throwable -> L7d
            r2 = 0
            r14.v = r2     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L7d
            id.anteraja.maa.agent.f.au r4 = r14.p
            r5 = 15
            long r5 = r5 & r0
            r7 = 13
            r9 = 14
            r11 = 0
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 == 0) goto L4f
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
            if (r6 == 0) goto L4d
            if (r4 == 0) goto L3f
            androidx.lifecycle.w r4 = r4.ai()
            goto L40
        L3f:
            r4 = r11
        L40:
            r6 = 1
            r14.a(r6, r4)
            if (r4 == 0) goto L51
            java.lang.Object r6 = r4.a()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            goto L51
        L4d:
            r4 = r11
            goto L51
        L4f:
            r4 = r11
            r5 = r4
        L51:
            long r9 = r9 & r0
            int r6 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r6 == 0) goto L5b
            id.anteraja.maa.common.utils.ui.FontButton r6 = r14.f11260d
            id.anteraja.maa.common.utils.binding.a.b(r6, r4)
        L5b:
            long r6 = r0 & r7
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L66
            id.anteraja.maa.common.utils.ui.FontTextView r4 = r14.m
            androidx.databinding.a.c.a(r4, r5)
        L66:
            r4 = 8
            long r0 = r0 & r4
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L7c
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r14.m
            r1 = r11
            androidx.databinding.a.c$b r1 = (androidx.databinding.a.c.b) r1
            r2 = r11
            androidx.databinding.a.c$c r2 = (androidx.databinding.a.c.InterfaceC0051c) r2
            androidx.databinding.a.c$a r11 = (androidx.databinding.a.c.a) r11
            androidx.databinding.f r3 = r14.u
            androidx.databinding.a.c.a(r0, r1, r2, r11, r3)
        L7c:
            return
        L7d:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L7d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.bd.b():void");
    }
}
