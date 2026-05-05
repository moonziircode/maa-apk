package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class gr extends gq {
    private static final ViewDataBinding.b o = null;
    private static final SparseIntArray p;
    private final id.anteraja.maa.common.b.e q;
    private final ConstraintLayout r;
    private androidx.databinding.f s;
    private long t;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(b.f.nP, 4);
        sparseIntArray.put(b.f.ar, 5);
        sparseIntArray.put(b.f.en, 6);
        sparseIntArray.put(b.f.nM, 7);
        sparseIntArray.put(b.f.uz, 8);
        sparseIntArray.put(b.f.uf, 9);
        sparseIntArray.put(b.f.dz, 10);
        sparseIntArray.put(b.f.qn, 11);
        sparseIntArray.put(b.f.bO, 12);
    }

    public gr(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 13, o, p));
    }

    private gr(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 2, (AppCompatImageView) objArr[5], (FontButton) objArr[2], (FontButton) objArr[12], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[6], (TabLayout) objArr[7], (ConstraintLayout) objArr[4], (FontTextView) objArr[11], (FontTextView) objArr[1], (View) objArr[9], (ViewPager) objArr[8]);
        this.s = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.gr.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(gr.this.k);
                ClaimBulkyViewModel claimBulkyViewModel = gr.this.n;
                if (claimBulkyViewModel != null) {
                    androidx.lifecycle.w<String> wVarJ = claimBulkyViewModel.j();
                    if (wVarJ != null) {
                        wVarJ.b(strA);
                    }
                }
            }
        };
        this.t = -1L;
        this.f11491d.setTag(null);
        this.q = objArr[3] != null ? id.anteraja.maa.common.b.e.a((View) objArr[3]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.r = constraintLayout;
        constraintLayout.setTag(null);
        this.k.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.t = 8L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.t != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.gq
    public void a(ClaimBulkyViewModel claimBulkyViewModel) {
        this.n = claimBulkyViewModel;
        synchronized (this) {
            this.t |= 4;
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
            this.t |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.t |= 2;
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
            long r0 = r14.t     // Catch: java.lang.Throwable -> L7d
            r2 = 0
            r14.t = r2     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L7d
            id.anteraja.maa.agent.f.e r4 = r14.n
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
            androidx.lifecycle.w r5 = r4.j()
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
            androidx.lifecycle.w r4 = r4.t()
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
            id.anteraja.maa.common.utils.ui.FontButton r6 = r14.f11491d
            id.anteraja.maa.common.utils.binding.a.b(r6, r4)
        L5b:
            long r6 = r0 & r7
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L66
            id.anteraja.maa.common.utils.ui.FontTextView r4 = r14.k
            androidx.databinding.a.c.a(r4, r5)
        L66:
            r4 = 8
            long r0 = r0 & r4
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L7c
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r14.k
            r1 = r11
            androidx.databinding.a.c$b r1 = (androidx.databinding.a.c.b) r1
            r2 = r11
            androidx.databinding.a.c$c r2 = (androidx.databinding.a.c.InterfaceC0051c) r2
            androidx.databinding.a.c$a r11 = (androidx.databinding.a.c.a) r11
            androidx.databinding.f r3 = r14.s
            androidx.databinding.a.c.a(r0, r1, r2, r11, r3)
        L7c:
            return
        L7d:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L7d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.gr.b():void");
    }
}
