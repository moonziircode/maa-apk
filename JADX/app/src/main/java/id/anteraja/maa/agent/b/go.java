package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaShipper;
import id.anteraja.maa.agent.model.response.TaskBulkyDetail;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class go extends gn {
    private static final ViewDataBinding.b i = null;
    private static final SparseIntArray j;
    private final ConstraintLayout k;
    private long l;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        j = sparseIntArray;
        sparseIntArray.put(b.f.en, 4);
        sparseIntArray.put(b.f.dU, 5);
    }

    public go(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 6, i, j));
    }

    private go(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[4], (FontTextView) objArr[1], (FontTextView) objArr[2], (FontTextView) objArr[3]);
        this.l = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.k = constraintLayout;
        constraintLayout.setTag(null);
        this.e.setTag(null);
        this.f.setTag(null);
        this.g.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.l = 4L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.l != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.gn
    public void a(ClaimBulkyViewModel claimBulkyViewModel) {
        this.h = claimBulkyViewModel;
        synchronized (this) {
            this.l |= 2;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i2, Object obj, int i3) {
        if (i2 != 0) {
            return false;
        }
        return a((androidx.lifecycle.w<TaskBulkyDetail>) obj, i3);
    }

    private boolean a(androidx.lifecycle.w<TaskBulkyDetail> wVar, int i2) {
        if (i2 != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.l |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j2;
        String str;
        String address;
        String waybillNo;
        MaaShipper shipperInfo;
        synchronized (this) {
            j2 = this.l;
            this.l = 0L;
        }
        ClaimBulkyViewModel claimBulkyViewModel = this.h;
        long j3 = j2 & 7;
        String str2 = null;
        if (j3 != 0) {
            androidx.lifecycle.w<TaskBulkyDetail> wVarQ = claimBulkyViewModel != null ? claimBulkyViewModel.q() : null;
            a(0, wVarQ);
            TaskBulkyDetail taskBulkyDetailA = wVarQ != null ? wVarQ.a() : null;
            if (taskBulkyDetailA != null) {
                shipperInfo = taskBulkyDetailA.getShipperInfo();
                waybillNo = taskBulkyDetailA.getWaybillNo();
            } else {
                waybillNo = null;
                shipperInfo = null;
            }
            if (shipperInfo != null) {
                String name = shipperInfo.getName();
                address = shipperInfo.getAddress();
                str2 = waybillNo;
                str = name;
            } else {
                address = null;
                str2 = waybillNo;
                str = null;
            }
        } else {
            str = null;
            address = null;
        }
        if (j3 != 0) {
            androidx.databinding.a.c.a(this.e, str2);
            androidx.databinding.a.c.a(this.f, address);
            androidx.databinding.a.c.a(this.g, str);
        }
    }
}
