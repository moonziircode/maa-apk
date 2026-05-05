package id.anteraja.maa.agent.view.ui.cekongkir;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.e;
import androidx.fragment.app.f;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.iz;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.view.adapter.MaaOngkirListAdapter;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lid/anteraja/maa/agent/view/ui/cekongkir/MaaInfoOngkirFragment;", "Landroidx/fragment/app/Fragment;", "()V", "adapterDuration", "Lid/anteraja/maa/agent/view/adapter/MaaOngkirListAdapter;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaInfoOngkirBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaInfoOngkirBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaInfoOngkirBinding;)V", "listener", "id/anteraja/maa/agent/view/ui/cekongkir/MaaInfoOngkirFragment$listener$1", "Lid/anteraja/maa/agent/view/ui/cekongkir/MaaInfoOngkirFragment$listener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaInfoOngkirFragment extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaCreateOrderViewModel f14729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public iz f14730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaOngkirListAdapter f14731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f14732d = new c();
    private HashMap e;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14733a = new a();

        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    public void c() {
        HashMap map = this.e;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    public final MaaCreateOrderViewModel a() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14729a;
        if (maaCreateOrderViewModel == null) {
            j.b("viewModel");
        }
        return maaCreateOrderViewModel;
    }

    public final iz b() {
        iz izVar = this.f14730b;
        if (izVar == null) {
            j.b("binding");
        }
        return izVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaCreateOrderViewModel.class);
        j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.f14729a = (MaaCreateOrderViewModel) aeVarA;
        iz izVarA = iz.a(inflater, container, false);
        j.a((Object) izVarA, "FragmentMaaInfoOngkirBin…flater, container, false)");
        this.f14730b = izVarA;
        if (izVarA == null) {
            j.b("binding");
        }
        izVarA.a((p) this);
        iz izVar = this.f14730b;
        if (izVar == null) {
            j.b("binding");
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14729a;
        if (maaCreateOrderViewModel == null) {
            j.b("viewModel");
        }
        izVar.a(maaCreateOrderViewModel);
        iz izVar2 = this.f14730b;
        if (izVar2 == null) {
            j.b("binding");
        }
        return izVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        e();
        f();
    }

    private final void d() {
        Context contextA = CommonLib.f16471b.a();
        int i = b.l.aU;
        Object[] objArr = new Object[1];
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14729a;
        if (maaCreateOrderViewModel == null) {
            j.b("viewModel");
        }
        objArr[0] = maaCreateOrderViewModel.y().a();
        String string = contextA.getString(i, objArr);
        j.a((Object) string, "CommonLib.mContext.getSt…cDistrict.value\n        )");
        Context contextA2 = CommonLib.f16471b.a();
        int i2 = b.l.aV;
        Object[] objArr2 = new Object[1];
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f14729a;
        if (maaCreateOrderViewModel2 == null) {
            j.b("viewModel");
        }
        objArr2[0] = maaCreateOrderViewModel2.J().a();
        String string2 = contextA2.getString(i2, objArr2);
        j.a((Object) string2, "CommonLib.mContext.getSt…temWeight.value\n        )");
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new StyleSpan(1), 0, 7, 33);
        SpannableString spannableString2 = new SpannableString(string2);
        spannableString2.setSpan(new StyleSpan(1), 0, 5, 33);
        iz izVar = this.f14730b;
        if (izVar == null) {
            j.b("binding");
        }
        FontTextView fontTextView = izVar.l;
        j.a((Object) fontTextView, "binding.tvDestination");
        fontTextView.setText(spannableString);
        iz izVar2 = this.f14730b;
        if (izVar2 == null) {
            j.b("binding");
        }
        FontTextView fontTextView2 = izVar2.m;
        j.a((Object) fontTextView2, "binding.tvWeight");
        fontTextView2.setText(spannableString2);
        f fVarRequireActivity = requireActivity();
        j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f14731c = new MaaOngkirListAdapter(fVarRequireActivity, new ArrayList(), this.f14732d);
        iz izVar3 = this.f14730b;
        if (izVar3 == null) {
            j.b("binding");
        }
        RecyclerView recyclerView = izVar3.i;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        MaaOngkirListAdapter maaOngkirListAdapter = this.f14731c;
        if (maaOngkirListAdapter == null) {
            j.b("adapterDuration");
        }
        recyclerView.setAdapter(maaOngkirListAdapter);
        MaaOngkirListAdapter maaOngkirListAdapter2 = this.f14731c;
        if (maaOngkirListAdapter2 == null) {
            j.b("adapterDuration");
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f14729a;
        if (maaCreateOrderViewModel3 == null) {
            j.b("viewModel");
        }
        ArrayList<MaaTariff> arrayListA = maaCreateOrderViewModel3.af().a();
        if (arrayListA == null) {
            j.a();
        }
        j.a((Object) arrayListA, "viewModel.servicesList.value!!");
        maaOngkirListAdapter2.a(arrayListA);
    }

    private final void e() {
        iz izVar = this.f14730b;
        if (izVar == null) {
            j.b("binding");
        }
        izVar.f11660c.setOnClickListener(a.f14733a);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements x<String> {
        b() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (!(str2 == null || str2.length() == 0)) {
                FontTextView fontTextView = MaaInfoOngkirFragment.this.b().j;
                j.a((Object) fontTextView, "binding.serviceExceedTime");
                fontTextView.setText(MaaInfoOngkirFragment.this.getString(b.l.aH, MaaInfoOngkirFragment.this.a().y().a(), MaaInfoOngkirFragment.this.a().ag().a()));
                FontTextView fontTextView2 = MaaInfoOngkirFragment.this.b().j;
                j.a((Object) fontTextView2, "binding.serviceExceedTime");
                fontTextView2.setVisibility(0);
                return;
            }
            FontTextView fontTextView3 = MaaInfoOngkirFragment.this.b().j;
            j.a((Object) fontTextView3, "binding.serviceExceedTime");
            fontTextView3.setVisibility(8);
        }
    }

    private final void f() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14729a;
        if (maaCreateOrderViewModel == null) {
            j.b("viewModel");
        }
        maaCreateOrderViewModel.ag().a(getViewLifecycleOwner(), new b());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/cekongkir/MaaInfoOngkirFragment$listener$1", "Lid/anteraja/maa/agent/view/adapter/MaaOngkirListAdapter$DurationListener;", "onSelectDuration", BuildConfig.FLAVOR, "tariff", "Lid/anteraja/maa/agent/model/MaaTariff;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c implements MaaOngkirListAdapter.a {
        c() {
        }
    }
}
