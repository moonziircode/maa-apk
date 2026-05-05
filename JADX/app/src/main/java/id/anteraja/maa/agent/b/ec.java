package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaTutupTokoFormViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ec extends eb {
    private static final ViewDataBinding.b q = null;
    private static final SparseIntArray r;
    private final id.anteraja.maa.common.b.e s;
    private final ConstraintLayout t;
    private androidx.databinding.f u;
    private long v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        r = sparseIntArray;
        sparseIntArray.put(b.f.nP, 5);
        sparseIntArray.put(b.f.ar, 6);
        sparseIntArray.put(b.f.en, 7);
        sparseIntArray.put(b.f.ia, 8);
        sparseIntArray.put(b.f.ib, 9);
        sparseIntArray.put(b.f.ie, 10);
        sparseIntArray.put(b.f.qp, 11);
        sparseIntArray.put(b.f.bK, 12);
        sparseIntArray.put(b.f.eN, 13);
        sparseIntArray.put(b.f.cf, 14);
    }

    public ec(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 15, q, r));
    }

    private ec(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 3, (AppCompatImageView) objArr[6], (FontButton) objArr[3], (LinearLayout) objArr[12], (CheckBox) objArr[14], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[13], (TextInputEditText) objArr[2], (Guideline) objArr[8], (Guideline) objArr[9], (Guideline) objArr[10], (TextInputLayout) objArr[1], (ConstraintLayout) objArr[5], (FontTextView) objArr[11]);
        this.u = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ec.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ec.this.i);
                MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = ec.this.p;
                if (maaTutupTokoFormViewModel != null) {
                    androidx.lifecycle.w<String> wVarC = maaTutupTokoFormViewModel.c();
                    if (wVarC != null) {
                        wVarC.b(strA);
                    }
                }
            }
        };
        this.v = -1L;
        this.f11368d.setTag(null);
        this.i.setTag(null);
        this.s = objArr[4] != null ? id.anteraja.maa.common.b.e.a((View) objArr[4]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.t = constraintLayout;
        constraintLayout.setTag(null);
        this.m.setTag(null);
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

    @Override // id.anteraja.maa.agent.b.eb
    public void a(MaaTutupTokoFormViewModel maaTutupTokoFormViewModel) {
        this.p = maaTutupTokoFormViewModel;
        synchronized (this) {
            this.v |= 8;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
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
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.v |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.v |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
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
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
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
            long r2 = r1.v     // Catch: java.lang.Throwable -> La7
            r4 = 0
            r1.v = r4     // Catch: java.lang.Throwable -> La7
            monitor-exit(r18)     // Catch: java.lang.Throwable -> La7
            id.anteraja.maa.agent.f.cr r0 = r1.p
            r6 = 31
            long r6 = r6 & r2
            r8 = 26
            r10 = 25
            r12 = 28
            r14 = 0
            int r15 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r15 == 0) goto L6f
            long r6 = r2 & r10
            int r15 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r15 == 0) goto L35
            if (r0 == 0) goto L27
            androidx.lifecycle.w r6 = r0.g()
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
            androidx.lifecycle.w r7 = r0.c()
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
            if (r0 == 0) goto L5f
            androidx.lifecycle.w r0 = r0.k()
            goto L60
        L5f:
            r0 = r14
        L60:
            r15 = 2
            r1.a(r15, r0)
            if (r0 == 0) goto L72
            java.lang.Object r15 = r0.a()
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            goto L72
        L6d:
            r0 = r14
            goto L72
        L6f:
            r0 = r14
            r6 = r0
            r7 = r6
        L72:
            long r12 = r12 & r2
            int r15 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r15 == 0) goto L7c
            id.anteraja.maa.common.utils.ui.FontButton r12 = r1.f11368d
            id.anteraja.maa.common.utils.binding.a.b(r12, r0)
        L7c:
            long r8 = r8 & r2
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 == 0) goto L86
            com.google.android.material.textfield.TextInputEditText r0 = r1.i
            androidx.databinding.a.c.a(r0, r7)
        L86:
            r7 = 16
            long r7 = r7 & r2
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 == 0) goto L9c
            com.google.android.material.textfield.TextInputEditText r0 = r1.i
            r7 = r14
            androidx.databinding.a.c$b r7 = (androidx.databinding.a.c.b) r7
            r8 = r14
            androidx.databinding.a.c$c r8 = (androidx.databinding.a.c.InterfaceC0051c) r8
            androidx.databinding.a.c$a r14 = (androidx.databinding.a.c.a) r14
            androidx.databinding.f r9 = r1.u
            androidx.databinding.a.c.a(r0, r7, r8, r14, r9)
        L9c:
            long r2 = r2 & r10
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto La6
            com.google.android.material.textfield.TextInputLayout r0 = r1.m
            r0.setError(r6)
        La6:
            return
        La7:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> La7
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ec.b():void");
    }
}
