package id.anteraja.maa.agent.viewmodel;

import android.content.Context;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.common.app.CommonLib;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ay, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020\tJ\u0006\u0010%\u001a\u00020&R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaHistoryDropoffInfoViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "historyDetail", "Landroidx/lifecycle/MutableLiveData;", "Lid/anteraja/maa/agent/model/MaaTask;", "getHistoryDetail", "()Landroidx/lifecycle/MutableLiveData;", "itemCategory", BuildConfig.FLAVOR, "getItemCategory", "itemName", "getItemName", "recAddress", "getRecAddress", "recPhone", "getRecPhone", "service", "getService", "shipperPhone", "getShipperPhone", "status", "getStatus", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "weight", "getWeight", "getDimensi", "item", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "getOrderId", "showHistoryDetail", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryDropoffInfoViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<String> f12212a = new w<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<String> f12213b = new w<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<String> f12214c = new w<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<String> f12215d = new w<>();
    private final w<String> e = new w<>();
    private final w<String> f = new w<>();
    private final w<String> g = new w<>();
    private final w<String> h = new w<>();
    private final w<MaaTask> i = new w<>();

    public final w<String> b() {
        return this.f12212a;
    }

    public final w<String> c() {
        return this.f12213b;
    }

    public final w<String> e() {
        return this.f12214c;
    }

    public final w<String> f() {
        return this.f12215d;
    }

    public final w<MaaTask> g() {
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            r5 = this;
            androidx.lifecycle.w<java.lang.String> r0 = r5.f12212a
            androidx.lifecycle.w<id.anteraja.maa.agent.model.MaaTask> r1 = r5.i
            java.lang.Object r1 = r1.a()
            id.anteraja.maa.agent.model.MaaTask r1 = (id.anteraja.maa.agent.model.MaaTask) r1
            r2 = 0
            if (r1 == 0) goto L12
            java.lang.String r1 = r1.getTaskStatus()
            goto L13
        L12:
            r1 = r2
        L13:
            if (r1 != 0) goto L16
            goto L4f
        L16:
            int r3 = r1.hashCode()
            r4 = -1260873523(0xffffffffb4d898cd, float:-4.0344312E-7)
            if (r3 == r4) goto L3a
            r4 = -1031784143(0xffffffffc2803931, float:-64.1117)
            if (r3 == r4) goto L25
            goto L4f
        L25:
            java.lang.String r3 = "CANCELLED"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L4f
            id.anteraja.maa.common.a.a$a r1 = id.anteraja.maa.common.app.CommonLib.f16471b
            android.content.Context r1 = r1.a()
            int r3 = id.anteraja.maa.agent.b.l.av
            java.lang.String r1 = r1.getString(r3)
            goto L51
        L3a:
            java.lang.String r3 = "HANDED_OVER_SERAH"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L4f
            id.anteraja.maa.common.a.a$a r1 = id.anteraja.maa.common.app.CommonLib.f16471b
            android.content.Context r1 = r1.a()
            int r3 = id.anteraja.maa.agent.b.l.aK
            java.lang.String r1 = r1.getString(r3)
            goto L51
        L4f:
            java.lang.String r1 = ""
        L51:
            r0.b(r1)
            androidx.lifecycle.w<java.lang.String> r0 = r5.f12213b
            androidx.lifecycle.w<id.anteraja.maa.agent.model.MaaTask> r1 = r5.i
            java.lang.Object r1 = r1.a()
            id.anteraja.maa.agent.model.MaaTask r1 = (id.anteraja.maa.agent.model.MaaTask) r1
            if (r1 == 0) goto L73
            id.anteraja.maa.agent.model.SenderRecipient r1 = r1.getShipperInfo()
            if (r1 == 0) goto L73
            java.lang.String r1 = r1.getPhone()
            if (r1 == 0) goto L73
            id.anteraja.maa.common.utils.x r3 = id.anteraja.maa.common.utils.StringUtils.f16651a
            java.lang.String r1 = r3.e(r1)
            goto L74
        L73:
            r1 = r2
        L74:
            r0.b(r1)
            androidx.lifecycle.w<java.lang.String> r0 = r5.f12214c
            androidx.lifecycle.w<id.anteraja.maa.agent.model.MaaTask> r1 = r5.i
            java.lang.Object r1 = r1.a()
            id.anteraja.maa.agent.model.MaaTask r1 = (id.anteraja.maa.agent.model.MaaTask) r1
            if (r1 == 0) goto L8e
            id.anteraja.maa.agent.model.SenderRecipient r1 = r1.getRecipientInfo()
            if (r1 == 0) goto L8e
            java.lang.String r1 = r1.getAddress()
            goto L8f
        L8e:
            r1 = r2
        L8f:
            r0.b(r1)
            androidx.lifecycle.w<java.lang.String> r0 = r5.f12215d
            androidx.lifecycle.w<id.anteraja.maa.agent.model.MaaTask> r1 = r5.i
            java.lang.Object r1 = r1.a()
            id.anteraja.maa.agent.model.MaaTask r1 = (id.anteraja.maa.agent.model.MaaTask) r1
            if (r1 == 0) goto Lb0
            id.anteraja.maa.agent.model.SenderRecipient r1 = r1.getRecipientInfo()
            if (r1 == 0) goto Lb0
            java.lang.String r1 = r1.getPhone()
            if (r1 == 0) goto Lb0
            id.anteraja.maa.common.utils.x r2 = id.anteraja.maa.common.utils.StringUtils.f16651a
            java.lang.String r2 = r2.e(r1)
        Lb0:
            r0.b(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.MaaHistoryDropoffInfoViewModel.h():void");
    }

    public final String a(MaaDropoffItem maaDropoffItem) {
        j.c(maaDropoffItem, "item");
        if (maaDropoffItem.getLength() == null || maaDropoffItem.getWidth() == null || maaDropoffItem.getHeight() == null) {
            return "-";
        }
        return String.valueOf(maaDropoffItem.getLength()) + " x " + String.valueOf(maaDropoffItem.getWidth()) + " x " + String.valueOf(maaDropoffItem.getHeight());
    }

    public final String i() {
        MaaTask maaTaskA = this.i.a();
        String waybillNo = maaTaskA != null ? maaTaskA.getWaybillNo() : null;
        if (!(waybillNo == null || waybillNo.length() == 0)) {
            Context contextA = CommonLib.f16471b.a();
            int i = b.l.aq;
            Object[] objArr = new Object[1];
            MaaTask maaTaskA2 = this.i.a();
            objArr[0] = maaTaskA2 != null ? maaTaskA2.getWaybillNo() : null;
            String string = contextA.getString(i, objArr);
            j.a((Object) string, "CommonLib.mContext.getSt…?.waybillNo\n            )");
            return string;
        }
        MaaTask maaTaskA3 = this.i.a();
        String sourceOrderNo = maaTaskA3 != null ? maaTaskA3.getSourceOrderNo() : null;
        if (!(sourceOrderNo == null || sourceOrderNo.length() == 0)) {
            Context contextA2 = CommonLib.f16471b.a();
            int i2 = b.l.au;
            Object[] objArr2 = new Object[1];
            MaaTask maaTaskA4 = this.i.a();
            objArr2[0] = maaTaskA4 != null ? maaTaskA4.getSourceOrderNo() : null;
            String string2 = contextA2.getString(i2, objArr2);
            j.a((Object) string2, "CommonLib.mContext.getSt…urceOrderNo\n            )");
            return string2;
        }
        Context contextA3 = CommonLib.f16471b.a();
        int i3 = b.l.au;
        Object[] objArr3 = new Object[1];
        MaaTask maaTaskA5 = this.i.a();
        objArr3[0] = maaTaskA5 != null ? maaTaskA5.getTaskCode() : null;
        String string3 = contextA3.getString(i3, objArr3);
        j.a((Object) string3, "CommonLib.mContext.getSt…e?.taskCode\n            )");
        return string3;
    }
}
