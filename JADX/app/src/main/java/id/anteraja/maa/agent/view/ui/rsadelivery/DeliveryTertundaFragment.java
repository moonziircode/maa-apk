package id.anteraja.maa.agent.view.ui.rsadelivery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.e;
import androidx.fragment.app.f;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.hf;
import id.anteraja.maa.agent.model.DeliveryTask;
import id.anteraja.maa.agent.view.adapter.DeliveryTaskAdapter;
import id.anteraja.maa.common.utils.w;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.rsadelivery.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u0013H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/view/ui/rsadelivery/DeliveryTertundaFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentDeliveryTertundaBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentDeliveryTertundaBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentDeliveryTertundaBinding;)V", "deliveryListener", "id/anteraja/maa/agent/view/ui/rsadelivery/DeliveryTertundaFragment$deliveryListener$1", "Lid/anteraja/maa/agent/view/ui/rsadelivery/DeliveryTertundaFragment$deliveryListener$1;", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter;)V", "initView", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populateList", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryTertundaFragment extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public hf f16185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DeliveryTaskAdapter f16186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f16187c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f16188d;

    public void a() {
        HashMap map = this.f16188d;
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
        j.c(inflater, "inflater");
        hf hfVarA = hf.a(inflater, container, false);
        j.a((Object) hfVarA, "FragmentDeliveryTertunda…flater, container, false)");
        this.f16185a = hfVarA;
        if (hfVarA == null) {
            j.b("binding");
        }
        return hfVarA.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b();
    }

    private final void b() {
        c();
        hf hfVar = this.f16185a;
        if (hfVar == null) {
            j.b("binding");
        }
        RecyclerView recyclerView = hfVar.f11528c;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireActivity(), 1, false));
        DeliveryTaskAdapter deliveryTaskAdapter = this.f16186b;
        if (deliveryTaskAdapter == null) {
            j.b("listAdapter");
        }
        recyclerView.setAdapter(deliveryTaskAdapter);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.rsadelivery.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/rsadelivery/DeliveryTertundaFragment$deliveryListener$1", "Lid/anteraja/maa/agent/view/adapter/DeliveryTaskAdapter$DeliveryTaskListener;", "onClickedListener", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/DeliveryTask;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a implements DeliveryTaskAdapter.b {
        a() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.DeliveryTaskAdapter.b
        public void a(DeliveryTask deliveryTask) {
            j.c(deliveryTask, "task");
            f fVarRequireActivity = DeliveryTertundaFragment.this.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            DeliveryTertundaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, DetailPaketActivity.class));
        }
    }

    private final void c() {
        this.f16186b = new DeliveryTaskAdapter(this.f16187c);
    }
}
