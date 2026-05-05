package id.anteraja.maa.agent.view.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.Cif;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.agent.view.adapter.MaaDeliveryAdapter;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.v, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDeliveryOrderPendingFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaDeliveryOrderBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaDeliveryOrderBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaDeliveryOrderBinding;)V", "deliveryAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter;", "getDeliveryAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter;", "setDeliveryAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter;)V", "deliveryListener", "id/anteraja/maa/agent/view/ui/MaaDeliveryOrderPendingFragment$deliveryListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDeliveryOrderPendingFragment$deliveryListener$1;", "initView", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDeliveryOrderPendingFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Cif f16360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaDeliveryAdapter f16361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f16362c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f16363d;

    public void a() {
        HashMap map = this.f16363d;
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
        Cif cifA = Cif.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) cifA, "FragmentMaaDeliveryOrder…flater, container, false)");
        this.f16360a = cifA;
        if (cifA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return cifA.d();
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
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<id.anteraja.maa.agent.model.MaaPaket>");
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
        this.f16361b = new MaaDeliveryAdapter(contextRequireContext, (List) serializable, this.f16362c);
        Cif cif = this.f16360a;
        if (cif == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = cif.f11604c;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        MaaDeliveryAdapter maaDeliveryAdapter = this.f16361b;
        if (maaDeliveryAdapter == null) {
            kotlin.jvm.internal.j.b("deliveryAdapter");
        }
        recyclerView.setAdapter(maaDeliveryAdapter);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.v$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDeliveryOrderPendingFragment$deliveryListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter$DeliveryListener;", "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaPaket;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a implements MaaDeliveryAdapter.a {
        a() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaDeliveryAdapter.a
        public void a(MaaPaket maaPaket) {
            kotlin.jvm.internal.j.c(maaPaket, "paket");
            MaaDeliveryOrderPendingFragment.this.startActivity(new Intent(MaaDeliveryOrderPendingFragment.this.requireContext(), (Class<?>) MaaDeliveryInfoActivity.class));
        }
    }
}
