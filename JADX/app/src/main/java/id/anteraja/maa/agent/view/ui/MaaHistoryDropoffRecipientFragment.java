package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.ix;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.agent.view.adapter.MaaHistoryDropoffAdapter;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.aa, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J&\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaHistoryDropoffRecipientFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaHistoryDropoffInfoBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaHistoryDropoffInfoBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaHistoryDropoffInfoBinding;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;)V", "initView", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populateList", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryDropoffRecipientFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ix f14204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaHistoryDropoffAdapter f14205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f14206c;

    public void a() {
        HashMap map = this.f14206c;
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
        ix ixVarA = ix.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) ixVarA, "FragmentMaaHistoryDropof…flater, container, false)");
        this.f14204a = ixVarA;
        if (ixVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ixVarA.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b();
    }

    private final void b() {
        c();
        ix ixVar = this.f14204a;
        if (ixVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = ixVar.e;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireActivity(), 1, false));
        MaaHistoryDropoffAdapter maaHistoryDropoffAdapter = this.f14205b;
        if (maaHistoryDropoffAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(maaHistoryDropoffAdapter);
        ix ixVar2 = this.f14204a;
        if (ixVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = ixVar2.g;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvName");
        fontTextView.setText("Albert Martono");
        ix ixVar3 = this.f14204a;
        if (ixVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView2 = ixVar3.h;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvPhone");
        fontTextView2.setText("081999222333");
        ix ixVar4 = this.f14204a;
        if (ixVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView3 = ixVar4.f;
        kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvAddress");
        fontTextView3.setText("Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340");
    }

    private final void c() {
        MaaPaket maaPaket = new MaaPaket("Menunggu Anteraja", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null);
        MaaPaket maaPaket2 = new MaaPaket("Menunggu Anteraja", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null);
        MaaPaket maaPaket3 = new MaaPaket("Menunggu Anteraja", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null);
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f14205b = new MaaHistoryDropoffAdapter(fVarRequireActivity, kotlin.collections.j.d(maaPaket, maaPaket2, maaPaket3));
    }
}
