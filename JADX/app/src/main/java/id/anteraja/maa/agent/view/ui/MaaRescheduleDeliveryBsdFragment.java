package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.mg;
import id.anteraja.maa.agent.base.MaaWheelView;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ak, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J&\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0016\u001a\u00020\nH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaRescheduleDeliveryBsdFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/MaaBottomSheetRescheduleDeliveryBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaBottomSheetRescheduleDeliveryBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/MaaBottomSheetRescheduleDeliveryBinding;)V", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populatePickTime", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRescheduleDeliveryBsdFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public mg f14367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f14368b;

    private final void h() {
    }

    public void g() {
        HashMap map = this.f14368b;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        g();
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        mg mgVarA = mg.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) mgVarA, "MaaBottomSheetReschedule…flater, container, false)");
        this.f14367a = mgVarA;
        if (mgVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return mgVarA.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        h();
        i();
        j();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ak$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRescheduleDeliveryBsdFragment.this.a();
        }
    }

    private final void i() {
        mg mgVar = this.f14367a;
        if (mgVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        mgVar.f.setOnClickListener(new a());
    }

    private final void j() {
        mg mgVar = this.f14367a;
        if (mgVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaWheelView maaWheelView = mgVar.g;
        String[] stringArray = maaWheelView.getResources().getStringArray(b.C0237b.f11188c);
        kotlin.jvm.internal.j.a((Object) stringArray, "resources.getStringArray(R.array.pickupday_list)");
        maaWheelView.setItems(kotlin.collections.d.h(stringArray));
        maaWheelView.setSeletion(0);
        maaWheelView.setOnWheelViewListener(new b());
        mg mgVar2 = this.f14367a;
        if (mgVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaWheelView maaWheelView2 = mgVar2.h;
        String[] stringArray2 = maaWheelView2.getResources().getStringArray(b.C0237b.f11189d);
        kotlin.jvm.internal.j.a((Object) stringArray2, "resources.getStringArray(R.array.pickuptime_list)");
        maaWheelView2.setItems(kotlin.collections.d.h(stringArray2));
        maaWheelView2.setSeletion(0);
        maaWheelView2.setOnWheelViewListener(new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ak$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRescheduleDeliveryBsdFragment$populatePickTime$1$1", "Lid/anteraja/maa/agent/base/MaaWheelView$OnWheelViewListener;", "onSelected", BuildConfig.FLAVOR, "selectedIndex", BuildConfig.FLAVOR, "item", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b extends MaaWheelView.a {
        @Override // id.anteraja.maa.agent.base.MaaWheelView.a
        public void a(int i, String str) {
        }

        b() {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ak$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRescheduleDeliveryBsdFragment$populatePickTime$2$1", "Lid/anteraja/maa/agent/base/MaaWheelView$OnWheelViewListener;", "onSelected", BuildConfig.FLAVOR, "selectedIndex", BuildConfig.FLAVOR, "item", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c extends MaaWheelView.a {
        c() {
        }

        @Override // id.anteraja.maa.agent.base.MaaWheelView.a
        public void a(int i, String str) {
            super.a(i, str);
        }
    }
}
