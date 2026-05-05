package id.anteraja.maa.agent.view.ui.claimrevamp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.jv;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimrevamp/MoreOptionsBsdFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMoreOptionsBsdBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMoreOptionsBsdBinding;", "binding$delegate", "Lkotlin/Lazy;", "selectedOpt", BuildConfig.FLAVOR, "getSelectedOpt", "()Ljava/lang/String;", "setSelectedOpt", "(Ljava/lang/String;)V", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MoreOptionsBsdFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15013a = {t.a(new r(t.b(MoreOptionsBsdFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentMoreOptionsBsdBinding;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15014b = i.a(new b());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15015c = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f15016d;

    private final jv i() {
        Lazy lazy = this.f15014b;
        KProperty kProperty = f15013a[0];
        return (jv) lazy.b();
    }

    public void h() {
        HashMap map = this.f15016d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        h();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentMoreOptionsBsdBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class b extends Lambda implements Function0<jv> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final jv a() {
            return jv.a(MoreOptionsBsdFragment.this.getLayoutInflater());
        }
    }

    public final void a(String str) {
        j.c(str, "<set-?>");
        this.f15015c = str;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF15015c() {
        return this.f15015c;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        jv jvVarI = i();
        j.a((Object) jvVarI, "binding");
        return jvVarI.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j();
        k();
    }

    private final void j() {
        LinearLayout linearLayout = i().f11688a;
        j.a((Object) linearLayout, "binding.llDelete");
        linearLayout.setBackground(androidx.core.content.a.a(requireContext(), b.e.U));
    }

    private final void k() {
        i().f11688a.setOnClickListener(new a());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(MoreOptionsBsdFragment.this.requireContext(), b.e.W));
            MoreOptionsBsdFragment.this.a("DELETE");
            MoreOptionsBsdFragment.this.getParentFragmentManager().a("submitDialog", androidx.core.c.a.a(kotlin.r.a("selectedOpt", MoreOptionsBsdFragment.this.getF15015c())));
            MoreOptionsBsdFragment.this.a();
        }
    }
}
