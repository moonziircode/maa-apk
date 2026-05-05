package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaDropoffScanViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class dh extends df {
    private static final ViewDataBinding.b o = null;
    private static final SparseIntArray p;
    private final ConstraintLayout q;
    private androidx.databinding.f r;
    private long s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        p = sparseIntArray;
        sparseIntArray.put(b.f.lr, 3);
        sparseIntArray.put(b.f.ar, 4);
        sparseIntArray.put(b.f.ia, 5);
        sparseIntArray.put(b.f.hz, 6);
        sparseIntArray.put(b.f.f11203id, 7);
        sparseIntArray.put(b.f.dz, 8);
        sparseIntArray.put(b.f.pQ, 9);
        sparseIntArray.put(b.f.bo, 10);
        sparseIntArray.put(b.f.bF, 11);
    }

    public dh(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 12, o, p));
    }

    private dh(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 2, (AppCompatImageView) objArr[4], (FontButton) objArr[10], (FontButton) objArr[11], (ConstraintLayout) objArr[8], (TextInputEditText) objArr[2], (FontTextView) objArr[6], (Guideline) objArr[5], (Guideline) objArr[7], (PreviewView) objArr[3], (TextInputLayout) objArr[1], (FontTextView) objArr[9]);
        this.r = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.dh.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(dh.this.g);
                MaaDropoffScanViewModel maaDropoffScanViewModel = dh.this.n;
                if (maaDropoffScanViewModel != null) {
                    androidx.lifecycle.w<String> wVarF = maaDropoffScanViewModel.f();
                    if (wVarF != null) {
                        wVarF.b(strA);
                    }
                }
            }
        };
        this.s = -1L;
        this.g.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.q = constraintLayout;
        constraintLayout.setTag(null);
        this.l.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.s = 8L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.s != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.df
    public void a(MaaDropoffScanViewModel maaDropoffScanViewModel) {
        this.n = maaDropoffScanViewModel;
        synchronized (this) {
            this.s |= 4;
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
        return b((androidx.lifecycle.w<String>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.s |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.s |= 2;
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
            long r0 = r14.s     // Catch: java.lang.Throwable -> L7c
            r2 = 0
            r14.s = r2     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L7c
            id.anteraja.maa.agent.f.as r4 = r14.n
            r5 = 15
            long r5 = r5 & r0
            r7 = 14
            r9 = 13
            r11 = 0
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 == 0) goto L4f
            long r5 = r0 & r9
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 == 0) goto L31
            if (r4 == 0) goto L23
            androidx.lifecycle.w r5 = r4.f()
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
            long r12 = r0 & r7
            int r6 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r6 == 0) goto L4d
            if (r4 == 0) goto L3f
            androidx.lifecycle.w r4 = r4.g()
            goto L40
        L3f:
            r4 = r11
        L40:
            r6 = 1
            r14.a(r6, r4)
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r4.a()
            java.lang.String r4 = (java.lang.String) r4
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
            com.google.android.material.textfield.TextInputEditText r6 = r14.g
            androidx.databinding.a.c.a(r6, r5)
        L5b:
            r5 = 8
            long r5 = r5 & r0
            int r9 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r9 == 0) goto L71
            com.google.android.material.textfield.TextInputEditText r5 = r14.g
            r6 = r11
            androidx.databinding.a.c$b r6 = (androidx.databinding.a.c.b) r6
            r9 = r11
            androidx.databinding.a.c$c r9 = (androidx.databinding.a.c.InterfaceC0051c) r9
            androidx.databinding.a.c$a r11 = (androidx.databinding.a.c.a) r11
            androidx.databinding.f r10 = r14.r
            androidx.databinding.a.c.a(r5, r6, r9, r11, r10)
        L71:
            long r0 = r0 & r7
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L7b
            com.google.android.material.textfield.TextInputLayout r0 = r14.l
            r0.setError(r4)
        L7b:
            return
        L7c:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L7c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.dh.b():void");
    }
}
