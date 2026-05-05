package id.anteraja.maa.agent.view.ui.editorder;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ip;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.view.adapter.MaaDurationListAdapter;
import id.anteraja.maa.agent.viewmodel.MaaEditOrderViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016J\u001a\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lid/anteraja/maa/agent/view/ui/editorder/MaaEditOrderDurationFragment;", "Landroidx/fragment/app/Fragment;", "()V", "adapterDuration", "Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaEditOrderDurationBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaEditOrderDurationBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaEditOrderDurationBinding;)V", "listener", "id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderDurationFragment$listener$1", "Lid/anteraja/maa/agent/view/ui/editorder/MaaEditOrderDurationFragment$listener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaEditOrderViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "populateList", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaEditOrderDurationFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ip f15676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MaaEditOrderViewModel f15677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaDurationListAdapter f15678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f15679d = new g();
    private HashMap e;

    public void b() {
        HashMap map = this.e;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    public static final /* synthetic */ MaaEditOrderViewModel a(MaaEditOrderDurationFragment maaEditOrderDurationFragment) {
        MaaEditOrderViewModel maaEditOrderViewModel = maaEditOrderDurationFragment.f15677b;
        if (maaEditOrderViewModel == null) {
            j.b("viewModel");
        }
        return maaEditOrderViewModel;
    }

    public static final /* synthetic */ MaaDurationListAdapter b(MaaEditOrderDurationFragment maaEditOrderDurationFragment) {
        MaaDurationListAdapter maaDurationListAdapter = maaEditOrderDurationFragment.f15678c;
        if (maaDurationListAdapter == null) {
            j.b("adapterDuration");
        }
        return maaDurationListAdapter;
    }

    public final ip a() {
        ip ipVar = this.f15676a;
        if (ipVar == null) {
            j.b("binding");
        }
        return ipVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaEditOrderViewModel.class);
        j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.f15677b = (MaaEditOrderViewModel) aeVarA;
        ip ipVarA = ip.a(inflater, container, false);
        j.a((Object) ipVarA, "FragmentMaaEditOrderDura…flater, container, false)");
        this.f15676a = ipVarA;
        if (ipVarA == null) {
            j.b("binding");
        }
        return ipVarA.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        c();
        d();
        e();
    }

    private final void c() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f15678c = new MaaDurationListAdapter(fVarRequireActivity, new ArrayList(), this.f15679d);
        ip ipVar = this.f15676a;
        if (ipVar == null) {
            j.b("binding");
        }
        RecyclerView recyclerView = ipVar.h;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        MaaDurationListAdapter maaDurationListAdapter = this.f15678c;
        if (maaDurationListAdapter == null) {
            j.b("adapterDuration");
        }
        recyclerView.setAdapter(maaDurationListAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaEditOrderDurationFragment.this.requireActivity().onBackPressed();
        }
    }

    private final void d() {
        ip ipVar = this.f15676a;
        if (ipVar == null) {
            j.b("binding");
        }
        ipVar.f11631c.setOnClickListener(new a());
        ip ipVar2 = this.f15676a;
        if (ipVar2 == null) {
            j.b("binding");
        }
        ipVar2.f11632d.setOnClickListener(new b());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).ar()) {
                if (MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).getG() != null) {
                    androidx.fragment.app.f fVarRequireActivity = MaaEditOrderDurationFragment.this.requireActivity();
                    j.a((Object) fVarRequireActivity, "requireActivity()");
                    Intent intent = fVarRequireActivity.getIntent();
                    intent.putExtra("onFinishUpdate", MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).aw());
                    intent.putExtra("position", MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).getE());
                    MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).aL();
                    MaaEditOrderDurationFragment.this.requireActivity().setResult(-1, intent);
                    MaaEditOrderDurationFragment.this.requireActivity().finish();
                    return;
                }
                androidx.fragment.app.f fVarRequireActivity2 = MaaEditOrderDurationFragment.this.requireActivity();
                j.a((Object) fVarRequireActivity2, "requireActivity()");
                Intent intent2 = fVarRequireActivity2.getIntent();
                intent2.putExtra("onFinishUpdate", MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).av());
                intent2.putExtra("position", MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).getE());
                MaaEditOrderDurationFragment.this.requireActivity().setResult(-1, intent2);
                MaaEditOrderDurationFragment.this.requireActivity().finish();
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            ConstraintLayout constraintLayout = MaaEditOrderDurationFragment.this.a().e;
            j.a((Object) constraintLayout, "binding.clCreateOrder");
            ConstraintLayout constraintLayout2 = constraintLayout;
            String strA = MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).V().a();
            if (strA == null) {
                j.a();
            }
            j.a((Object) strA, "viewModel.errDuration.value!!");
            uiHelper.a(constraintLayout2, strA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements x<String> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaEditOrderDurationFragment.this.a().d();
            j.a((Object) viewD, "binding.root");
            String strA = MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).aa().a();
            if (strA == null) {
                j.a();
            }
            j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void e() {
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15677b;
        if (maaEditOrderViewModel == null) {
            j.b("viewModel");
        }
        MaaEditOrderDurationFragment maaEditOrderDurationFragment = this;
        maaEditOrderViewModel.aa().a(maaEditOrderDurationFragment, new c());
        MaaEditOrderViewModel maaEditOrderViewModel2 = this.f15677b;
        if (maaEditOrderViewModel2 == null) {
            j.b("viewModel");
        }
        maaEditOrderViewModel2.I().a(maaEditOrderDurationFragment, new d());
        MaaEditOrderViewModel maaEditOrderViewModel3 = this.f15677b;
        if (maaEditOrderViewModel3 == null) {
            j.b("viewModel");
        }
        maaEditOrderViewModel3.Y().a(maaEditOrderDurationFragment, new e());
        MaaEditOrderViewModel maaEditOrderViewModel4 = this.f15677b;
        if (maaEditOrderViewModel4 == null) {
            j.b("viewModel");
        }
        maaEditOrderViewModel4.J().a(maaEditOrderDurationFragment, new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements x<ArrayList<MaaTariff>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTariff> arrayList) {
            if (arrayList != null) {
                ArrayList<MaaTariff> arrayList2 = new ArrayList<>();
                for (T t : arrayList) {
                    if (j.a((Object) ((MaaTariff) t).getStatus(), (Object) "ACTIVE")) {
                        arrayList2.add(t);
                    }
                }
                MaaEditOrderDurationFragment.b(MaaEditOrderDurationFragment.this).a(arrayList2);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = MaaEditOrderDurationFragment.this.a().g;
                j.a((Object) progressBar, "binding.progressBar");
                progressBar.setVisibility(0);
            } else {
                ProgressBar progressBar2 = MaaEditOrderDurationFragment.this.a().g;
                j.a((Object) progressBar2, "binding.progressBar");
                progressBar2.setVisibility(8);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (!(str2 == null || str2.length() == 0)) {
                FontTextView fontTextView = MaaEditOrderDurationFragment.this.a().i;
                j.a((Object) fontTextView, "binding.serviceExceedTime");
                fontTextView.setText(MaaEditOrderDurationFragment.this.getString(b.l.aH, MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).h().a(), MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).J().a()));
                FontTextView fontTextView2 = MaaEditOrderDurationFragment.this.a().i;
                j.a((Object) fontTextView2, "binding.serviceExceedTime");
                fontTextView2.setVisibility(0);
                return;
            }
            FontTextView fontTextView3 = MaaEditOrderDurationFragment.this.a().i;
            j.a((Object) fontTextView3, "binding.serviceExceedTime");
            fontTextView3.setVisibility(8);
        }
    }

    private final void f() {
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15677b;
        if (maaEditOrderViewModel == null) {
            j.b("viewModel");
        }
        maaEditOrderViewModel.ak();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderDurationFragment$listener$1", "Lid/anteraja/maa/agent/view/adapter/MaaDurationListAdapter$DurationListener;", "onSelectDisableDuration", BuildConfig.FLAVOR, "onSelectDuration", "tariff", "Lid/anteraja/maa/agent/model/MaaTariff;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements MaaDurationListAdapter.a {
        @Override // id.anteraja.maa.agent.view.adapter.MaaDurationListAdapter.a
        public void a() {
        }

        g() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaDurationListAdapter.a
        public void a(MaaTariff maaTariff) {
            j.c(maaTariff, "tariff");
            MaaEditOrderDurationFragment.a(MaaEditOrderDurationFragment.this).a(maaTariff);
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        f();
    }
}
