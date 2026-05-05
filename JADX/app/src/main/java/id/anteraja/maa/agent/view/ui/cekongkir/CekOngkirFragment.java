package id.anteraja.maa.agent.view.ui.cekongkir;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.navigation.o;
import androidx.navigation.v;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.gp;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.view.ui.MaaDistrictActivity;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.m;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.model.District;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.text.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0002\n\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\"\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0006\u0010%\u001a\u00020\u001dJ&\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u001a\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0010\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u000202H\u0002J\u0006\u00103\u001a\u00020\u001dJ\b\u00104\u001a\u00020\u001dH\u0002J\u0012\u00105\u001a\u00020\u001d*\u0002062\u0006\u00107\u001a\u000208R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u0019\u0010\u001a¨\u00069"}, d2 = {"Lid/anteraja/maa/agent/view/ui/cekongkir/CekOngkirFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentCekOngkirBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentCekOngkirBinding;", "binding$delegate", "Lkotlin/Lazy;", "dialogListener", "id/anteraja/maa/agent/view/ui/cekongkir/CekOngkirFragment$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/cekongkir/CekOngkirFragment$dialogListener$1;", "dimensionTextWatcher", "id/anteraja/maa/agent/view/ui/cekongkir/CekOngkirFragment$dimensionTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/cekongkir/CekOngkirFragment$dimensionTextWatcher$1;", "district", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "getDistrict", "()Lid/anteraja/maa/db/service/model/MaaDistrict;", "setDistrict", "(Lid/anteraja/maa/db/service/model/MaaDistrict;)V", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "sendLogEvent", "event", BuildConfig.FLAVOR, "showCoverageAlertDialog", "submitDetail", "safeNavigate", "Landroidx/navigation/NavController;", "direction", "Landroidx/navigation/NavDirections;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CekOngkirFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14686a = {t.a(new r(t.b(CekOngkirFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentCekOngkirBinding;")), t.a(new r(t.b(CekOngkirFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FirebaseAnalytics f14689d;
    private HashMap g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14687b = kotlin.i.a(new i());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14688c = ae.a(this, t.b(MaaCreateOrderViewModel.class), new a(this), new b(this));
    private final k e = new k();
    private final j f = new j();

    /* JADX INFO: Access modifiers changed from: private */
    public final gp c() {
        Lazy lazy = this.f14687b;
        KProperty kProperty = f14686a[0];
        return (gp) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MaaCreateOrderViewModel d() {
        Lazy lazy = this.f14688c;
        KProperty kProperty = f14686a[1];
        return (MaaCreateOrderViewModel) lazy.b();
    }

    public void b() {
        HashMap map = this.g;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentCekOngkirBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class i extends Lambda implements Function0<gp> {
        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final gp a() {
            return gp.a(CekOngkirFragment.this.getLayoutInflater());
        }
    }

    public CekOngkirFragment() {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        gp gpVarC = c();
        kotlin.jvm.internal.j.a((Object) gpVarC, "binding");
        return gpVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        f();
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool.booleanValue()) {
                return;
            }
            CekOngkirFragment.this.d().ai().b(true);
            CekOngkirFragment.this.a();
        }
    }

    private final void e() {
        d().ai().a(requireActivity(), new f());
        d().af().a(getViewLifecycleOwner(), new g());
        d().g().a(getViewLifecycleOwner(), new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<ArrayList<MaaTariff>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTariff> arrayList) {
            ArrayList<MaaTariff> arrayList2 = arrayList;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                return;
            }
            o oVarA = id.anteraja.maa.agent.view.ui.cekongkir.a.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "CekOngkirFragmentDirecti…FragmentToRatesFragment()");
            CekOngkirFragment cekOngkirFragment = CekOngkirFragment.this;
            gp gpVarC = cekOngkirFragment.c();
            kotlin.jvm.internal.j.a((Object) gpVarC, "binding");
            androidx.navigation.j jVarA = v.a(gpVarC.a());
            kotlin.jvm.internal.j.a((Object) jVarA, "Navigation.findNavController(binding.root)");
            cekOngkirFragment.a(jVarA, oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                gp gpVarC = CekOngkirFragment.this.c();
                kotlin.jvm.internal.j.a((Object) gpVarC, "binding");
                ConstraintLayout constraintLayoutA = gpVarC.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, str);
            }
        }
    }

    private final void f() {
        c().e.setOnClickListener(new c());
        c().f11487b.setOnClickListener(new d());
        c().f11486a.setOnClickListener(new e());
        c().h.addTextChangedListener(this.e);
        c().g.addTextChangedListener(this.e);
        c().k.addTextChangedListener(this.e);
        c().f.addTextChangedListener(this.e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = CekOngkirFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            CekOngkirFragment.this.startActivityForResult(w.c(fVarRequireActivity, MaaDistrictActivity.class), 1002);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14690a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14690a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14690a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14691a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14691a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14691a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = CekOngkirFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
            CekOngkirFragment.this.g();
            if (CekOngkirFragment.this.d().ba() && CekOngkirFragment.this.d().bf()) {
                CekOngkirFragment.this.a("confirm_check_rate_click");
                CekOngkirFragment.this.d().bs();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CekOngkirFragment.this.requireActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        String strValueOf;
        String strValueOf2;
        androidx.lifecycle.w<String> wVarJ = d().J();
        FontEditText fontEditText = c().h;
        kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etWeight");
        wVarJ.b(String.valueOf(fontEditText.getText()));
        androidx.lifecycle.w<String> wVarO = d().O();
        FontEditText fontEditText2 = c().g;
        kotlin.jvm.internal.j.a((Object) fontEditText2, "binding.etLength");
        String strValueOf3 = String.valueOf(fontEditText2.getText());
        String strValueOf4 = "0";
        if (strValueOf3 == null || n.a((CharSequence) strValueOf3)) {
            strValueOf = "0";
        } else {
            FontEditText fontEditText3 = c().g;
            kotlin.jvm.internal.j.a((Object) fontEditText3, "binding.etLength");
            strValueOf = String.valueOf(fontEditText3.getText());
        }
        wVarO.b(strValueOf);
        androidx.lifecycle.w<String> wVarN = d().N();
        FontEditText fontEditText4 = c().f;
        kotlin.jvm.internal.j.a((Object) fontEditText4, "binding.etHeight");
        String strValueOf5 = String.valueOf(fontEditText4.getText());
        if (strValueOf5 == null || n.a((CharSequence) strValueOf5)) {
            strValueOf2 = "0";
        } else {
            FontEditText fontEditText5 = c().f;
            kotlin.jvm.internal.j.a((Object) fontEditText5, "binding.etHeight");
            strValueOf2 = String.valueOf(fontEditText5.getText());
        }
        wVarN.b(strValueOf2);
        androidx.lifecycle.w<String> wVarM = d().M();
        FontEditText fontEditText6 = c().k;
        kotlin.jvm.internal.j.a((Object) fontEditText6, "binding.etWidth");
        String strValueOf6 = String.valueOf(fontEditText6.getText());
        if (!(strValueOf6 == null || n.a((CharSequence) strValueOf6))) {
            FontEditText fontEditText7 = c().k;
            kotlin.jvm.internal.j.a((Object) fontEditText7, "binding.etWidth");
            strValueOf4 = String.valueOf(fontEditText7.getText());
        }
        wVarM.b(strValueOf4);
        androidx.lifecycle.w<String> wVarL = d().L();
        FontEditText fontEditText8 = c().i;
        kotlin.jvm.internal.j.a((Object) fontEditText8, "binding.etWeightCharge");
        wVarL.b(String.valueOf(fontEditText8.getText()));
    }

    public final void a(androidx.navigation.j jVar, o oVar) {
        kotlin.jvm.internal.j.c(jVar, "$this$safeNavigate");
        kotlin.jvm.internal.j.c(oVar, "direction");
        androidx.navigation.n nVarG = jVar.g();
        if (nVarG == null || nVarG.b(oVar.a()) == null) {
            return;
        }
        jVar.a(oVar);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/cekongkir/CekOngkirFragment$dimensionTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        k() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTextChanged(java.lang.CharSequence r19, int r20, int r21, int r22) {
            /*
                Method dump skipped, instruction units count: 372
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.cekongkir.CekOngkirFragment.k.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }
    }

    public final void a() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        m.a((Activity) fVarRequireActivity, false, (CharSequence) BuildConfig.FLAVOR, (CharSequence) "Maaf, Layanan tidak tersedia", "Ok", BuildConfig.FLAVOR, true, (CustomNoIconDialogListener) this.f);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/cekongkir/CekOngkirFragment$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomNoIconDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            Button button2 = Button.YES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        FirebaseAnalytics firebaseAnalytics;
        if (kotlin.jvm.internal.j.a((Object) str, (Object) "confirm_check_rate_click")) {
            Bundle bundle = new Bundle();
            District districtA = d().x().a();
            bundle.putString("choose_city", districtA != null ? districtA.getCityName() : null);
            District districtA2 = d().x().a();
            bundle.putString("choose_district", districtA2 != null ? districtA2.getName() : null);
            District districtA3 = d().x().a();
            bundle.putString("choose_province", districtA3 != null ? districtA3.getProvinceName() : null);
            String strA = d().J().a();
            bundle.putDouble("choose_item_weight", strA != null ? Double.parseDouble(strA) : 0.0d);
            if (!kotlin.jvm.internal.j.a((Object) d().M().a(), (Object) BuildConfig.FLAVOR)) {
                StringBuilder sb = new StringBuilder();
                sb.append(d().M().a());
                sb.append(" x ");
                if (!kotlin.jvm.internal.j.a((Object) d().N().a(), (Object) BuildConfig.FLAVOR)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(d().N().a());
                    sb2.append(" x ");
                    sb2.append(kotlin.jvm.internal.j.a((Object) d().O().a(), (Object) BuildConfig.FLAVOR) ? null : d().O().a());
                    string = sb2.toString();
                }
                sb.append(string);
                string = sb.toString();
            }
            bundle.putString("choose_item_dimensions", string);
            FirebaseAnalytics firebaseAnalytics2 = this.f14689d;
            if (firebaseAnalytics2 != null) {
                firebaseAnalytics2.a("confirm_check_rate_click", bundle);
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.j.a((Object) str, (Object) "ext_link_check_rate_click") || (firebaseAnalytics = this.f14689d) == null) {
            return;
        }
        firebaseAnalytics.a("ext_link_check_rate_click", new Bundle());
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1002) {
            if (data == null) {
                kotlin.jvm.internal.j.a();
            }
            Serializable serializableExtra = data.getSerializableExtra("paramDistrict");
            if (serializableExtra == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.db.service.model.MaaDistrict");
            }
            District district = (District) serializableExtra;
            d().b(district);
            n.b((CharSequence) district.getPostalCode(), new String[]{","}, false, 0, 6, (Object) null);
            d().h(district.getFullName());
            c().e.setText(district != null ? district.getFullName() : null);
        }
    }
}
