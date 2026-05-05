package id.anteraja.maa.agent.view.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.jl;
import id.anteraja.maa.agent.view.adapter.MaaPickupOrderAdapter;
import id.anteraja.maa.agent.view.ui.MaaPickupOrderActivity;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.af, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPickupOrderPendingFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaPickupOrderBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaPickupOrderBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaPickupOrderBinding;)V", "pickupAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter;", "getPickupAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter;", "setPickupAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter;)V", "pickupListener", "id/anteraja/maa/agent/view/ui/MaaPickupOrderPendingFragment$pickupListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPickupOrderPendingFragment$pickupListener$1;", "initView", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPickupOrderPendingFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jl f14329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaPickupOrderAdapter f14330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f14331c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f14332d;

    public void a() {
        HashMap map = this.f14332d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        jl jlVarA = jl.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) jlVarA, "FragmentMaaPickupOrderBi…flater, container, false)");
        this.f14329a = jlVarA;
        if (jlVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return jlVarA.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b();
    }

    private final void b() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("paket") : null;
        if (serializable == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<id.anteraja.maa.agent.view.ui.MaaPickupOrderActivity.MaaPaketCollection>");
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
        this.f14330b = new MaaPickupOrderAdapter(contextRequireContext, (List) serializable, this.f14331c);
        jl jlVar = this.f14329a;
        if (jlVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = jlVar.f11677c;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        MaaPickupOrderAdapter maaPickupOrderAdapter = this.f14330b;
        if (maaPickupOrderAdapter == null) {
            kotlin.jvm.internal.j.b("pickupAdapter");
        }
        recyclerView.setAdapter(maaPickupOrderAdapter);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.af$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPickupOrderPendingFragment$pickupListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter$PickupOrderListener;", "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/view/ui/MaaPickupOrderActivity$MaaPaketCollection;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a implements MaaPickupOrderAdapter.b {
        a() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaPickupOrderAdapter.b
        public void a(MaaPickupOrderActivity.MaaPaketCollection aVar) {
            kotlin.jvm.internal.j.c(aVar, "paket");
            Context contextRequireContext = MaaPickupOrderPendingFragment.this.requireContext();
            kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
            MaaPickupOrderPendingFragment.this.startActivity(id.anteraja.maa.common.utils.w.b(contextRequireContext, MaaPickupInfoActivity.class));
        }
    }
}
