package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.jr;
import id.anteraja.maa.agent.viewmodel.MaaSerahInfoViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.al, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J&\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaSerahRecipientFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaSerahInfoBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaSerahInfoBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaSerahInfoBinding;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSerahInfoViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaSerahInfoViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaSerahInfoViewModel;)V", "initView", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSerahRecipientFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jr f14370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaSerahInfoViewModel f14371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f14372c;

    public void a() {
        HashMap map = this.f14372c;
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
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(requireActivity()).a(MaaSerahInfoViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…nfoViewModel::class.java)");
        this.f14371b = (MaaSerahInfoViewModel) aeVarA;
        jr jrVarA = jr.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) jrVarA, "FragmentMaaSerahInfoBind…flater, container, false)");
        this.f14370a = jrVarA;
        if (jrVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaSerahInfoViewModel maaSerahInfoViewModel = this.f14371b;
        if (maaSerahInfoViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        jrVarA.a(maaSerahInfoViewModel);
        jr jrVar = this.f14370a;
        if (jrVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return jrVar.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b();
    }

    private final void b() {
        jr jrVar = this.f14370a;
        if (jrVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = jrVar.i;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvName");
        MaaSerahInfoViewModel maaSerahInfoViewModel = this.f14371b;
        if (maaSerahInfoViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        fontTextView.setText(maaSerahInfoViewModel.j());
        jr jrVar2 = this.f14370a;
        if (jrVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView2 = jrVar2.j;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvPhone");
        MaaSerahInfoViewModel maaSerahInfoViewModel2 = this.f14371b;
        if (maaSerahInfoViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        fontTextView2.setText(maaSerahInfoViewModel2.k());
    }
}
