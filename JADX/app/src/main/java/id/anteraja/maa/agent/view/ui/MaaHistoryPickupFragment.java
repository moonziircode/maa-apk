package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.iv;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ac, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaHistoryPickupFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaHistoryBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaHistoryBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaHistoryBinding;)V", "pickupAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryShipperAdapter;", "getPickupAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaHistoryShipperAdapter;", "setPickupAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaHistoryShipperAdapter;)V", "pickupListener", "id/anteraja/maa/agent/view/ui/MaaHistoryPickupFragment$pickupListener$1", "Lid/anteraja/maa/agent/view/ui/MaaHistoryPickupFragment$pickupListener$1;", "initView", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryPickupFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public iv f14210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f14211b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f14212c;

    private final void b() {
    }

    public void a() {
        HashMap map = this.f14212c;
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
        iv ivVarA = iv.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) ivVarA, "FragmentMaaHistoryBindin…flater, container, false)");
        this.f14210a = ivVarA;
        if (ivVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ivVarA.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ac$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaHistoryPickupFragment$pickupListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryShipperAdapter$HistoryListener;", "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaPaket;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        a() {
        }
    }
}
