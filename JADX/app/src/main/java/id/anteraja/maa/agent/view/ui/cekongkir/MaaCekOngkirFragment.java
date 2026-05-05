package id.anteraja.maa.agent.view.ui.cekongkir;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ht;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.view.ui.MaaDistrictActivity;
import id.anteraja.maa.agent.view.ui.MaaSopWebViewActivity;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.m;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.model.District;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.n;
import kotlin.v;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0002\n\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\"\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J&\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u001a\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020-H\u0002J\u0006\u0010.\u001a\u00020\u0018J\"\u0010/\u001a\u00020\u0018*\u00020\"2\b\b\u0002\u00100\u001a\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001803J\u0012\u00104\u001a\u00020\u0018*\u0002052\u0006\u00106\u001a\u000207R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u00068"}, d2 = {"Lid/anteraja/maa/agent/view/ui/cekongkir/MaaCekOngkirFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaCekOngkirBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaCekOngkirBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaCekOngkirBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/cekongkir/MaaCekOngkirFragment$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/cekongkir/MaaCekOngkirFragment$dialogListener$1;", "dimensionTextWatcher", "id/anteraja/maa/agent/view/ui/cekongkir/MaaCekOngkirFragment$dimensionTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/cekongkir/MaaCekOngkirFragment$dimensionTextWatcher$1;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "sendLogEvent", "event", BuildConfig.FLAVOR, "showCoverageAlertDialog", "blockingClickListener", "debounceTime", BuildConfig.FLAVOR, "action", "Lkotlin/Function0;", "safeNavigate", "Landroidx/navigation/NavController;", "direction", "Landroidx/navigation/NavDirections;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCekOngkirFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaCreateOrderViewModel f14714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ht f14715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FirebaseAnalytics f14716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f14717d = new i();
    private final j e = new j();
    private HashMap f;

    public void d() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<v> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ v a() {
            b();
            return v.f17480a;
        }

        public final void b() {
            if (MaaCekOngkirFragment.this.a().ba() && MaaCekOngkirFragment.this.a().bf()) {
                MaaCekOngkirFragment.this.a("confirm_check_rate_click");
                MaaCekOngkirFragment.this.a().bs();
            }
        }
    }

    public final MaaCreateOrderViewModel a() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14714a;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaCreateOrderViewModel;
    }

    public final ht b() {
        ht htVar = this.f14715b;
        if (htVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return htVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaCreateOrderViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.f14714a = (MaaCreateOrderViewModel) aeVarA;
        ht htVarA = ht.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) htVarA, "FragmentMaaCekOngkirBind…flater, container, false)");
        this.f14715b = htVarA;
        if (htVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        htVarA.a((p) this);
        ht htVar = this.f14715b;
        if (htVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14714a;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        htVar.a(maaCreateOrderViewModel);
        ht htVar2 = this.f14715b;
        if (htVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return htVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.f14716c = FirebaseAnalytics.getInstance(requireContext());
        e();
        g();
        f();
    }

    private final void e() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14714a;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.aZ();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<ArrayList<MaaTariff>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f14722a = new e();

        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTariff> arrayList) {
            ArrayList<MaaTariff> arrayList2 = arrayList;
            if (arrayList2 != null) {
                arrayList2.isEmpty();
            }
        }
    }

    private final void f() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14714a;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.af().a(getViewLifecycleOwner(), e.f14722a);
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f14714a;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.ai().a(getViewLifecycleOwner(), new f());
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f14714a;
        if (maaCreateOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel3.g().a(getViewLifecycleOwner(), new g());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b$f */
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
            MaaCekOngkirFragment.this.a().ai().b(true);
            MaaCekOngkirFragment.this.c();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = MaaCekOngkirFragment.this.b().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, str);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCekOngkirFragment.this.a("ext_link_check_rate_click");
            androidx.fragment.app.f fVarRequireActivity = MaaCekOngkirFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentB = w.b(fVarRequireActivity, MaaSopWebViewActivity.class);
            intentB.putExtra("WebViewActivity.INTENT_WEBVIEW_URL", "https://anteraja.id/cek-ongkir");
            intentB.putExtra("titlePage", MaaCekOngkirFragment.this.getString(b.l.aT));
            MaaCekOngkirFragment.this.startActivity(intentB);
        }
    }

    private final void g() {
        ht htVar = this.f14715b;
        if (htVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        htVar.E.setOnClickListener(new a());
        ht htVar2 = this.f14715b;
        if (htVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        htVar2.f11557c.setOnClickListener(new b());
        ht htVar3 = this.f14715b;
        if (htVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        htVar3.i.setOnClickListener(new c());
        ht htVar4 = this.f14715b;
        if (htVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontButton fontButton = htVar4.f11558d;
        kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
        a(this, fontButton, 0L, new d(), 1, null);
        ht htVar5 = this.f14715b;
        if (htVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        htVar5.h.addTextChangedListener(this.e);
        ht htVar6 = this.f14715b;
        if (htVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        htVar6.k.addTextChangedListener(this.e);
        ht htVar7 = this.f14715b;
        if (htVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        htVar7.n.addTextChangedListener(this.e);
        ht htVar8 = this.f14715b;
        if (htVar8 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        htVar8.j.addTextChangedListener(this.e);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = MaaCekOngkirFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
            MaaCekOngkirFragment.this.requireActivity().finish();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaCekOngkirFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaCekOngkirFragment.this.startActivityForResult(w.c(fVarRequireActivity, MaaDistrictActivity.class), 1002);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/cekongkir/MaaCekOngkirFragment$blockingClickListener$1", "Landroid/view/View$OnClickListener;", "lastClickTime", BuildConfig.FLAVOR, "onClick", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f14725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f14726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f14727c;

        h(long j, Function0 function0) {
            this.f14725a = j;
            this.f14726b = function0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            kotlin.jvm.internal.j.c(v, "v");
            if (SystemClock.elapsedRealtime() - this.f14727c < this.f14725a) {
                return;
            }
            this.f14726b.a();
            this.f14727c = SystemClock.elapsedRealtime();
        }
    }

    public static /* synthetic */ void a(MaaCekOngkirFragment maaCekOngkirFragment, View view, long j2, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = 1200;
        }
        maaCekOngkirFragment.a(view, j2, function0);
    }

    public final void a(View view, long j2, Function0<v> function0) {
        kotlin.jvm.internal.j.c(view, "$this$blockingClickListener");
        kotlin.jvm.internal.j.c(function0, "action");
        view.setOnClickListener(new h(j2, function0));
    }

    public final void c() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        String string = CommonLib.f16471b.a().getString(b.l.x);
        kotlin.jvm.internal.j.a((Object) string, "CommonLib.mContext.getSt…a_input_isoutof_coverage)");
        m.a((Activity) fVarRequireActivity, false, (CharSequence) BuildConfig.FLAVOR, (CharSequence) string, "Ok", BuildConfig.FLAVOR, true, (CustomNoIconDialogListener) this.f14717d);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/cekongkir/MaaCekOngkirFragment$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements CustomNoIconDialogListener {
        i() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            Button button2 = Button.YES;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.cekongkir.b$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/cekongkir/MaaCekOngkirFragment$dimensionTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        j() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTextChanged(java.lang.CharSequence r19, int r20, int r21, int r22) {
            /*
                Method dump skipped, instruction units count: 347
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.cekongkir.MaaCekOngkirFragment.j.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }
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
            MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14714a;
            if (maaCreateOrderViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaCreateOrderViewModel.b(district);
            n.b((CharSequence) district.getPostalCode(), new String[]{","}, false, 0, 6, (Object) null);
            MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f14714a;
            if (maaCreateOrderViewModel2 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaCreateOrderViewModel2.h(district.getFullName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        FirebaseAnalytics firebaseAnalytics;
        if (kotlin.jvm.internal.j.a((Object) str, (Object) "confirm_check_rate_click")) {
            Bundle bundle = new Bundle();
            MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14714a;
            if (maaCreateOrderViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            District districtA = maaCreateOrderViewModel.x().a();
            String string = null;
            bundle.putString("choose_city", districtA != null ? districtA.getCityName() : null);
            MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f14714a;
            if (maaCreateOrderViewModel2 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            District districtA2 = maaCreateOrderViewModel2.x().a();
            bundle.putString("choose_district", districtA2 != null ? districtA2.getName() : null);
            MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f14714a;
            if (maaCreateOrderViewModel3 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            District districtA3 = maaCreateOrderViewModel3.x().a();
            bundle.putString("choose_province", districtA3 != null ? districtA3.getProvinceName() : null);
            MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.f14714a;
            if (maaCreateOrderViewModel4 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            String strA = maaCreateOrderViewModel4.J().a();
            bundle.putDouble("choose_item_weight", strA != null ? Double.parseDouble(strA) : 0.0d);
            MaaCreateOrderViewModel maaCreateOrderViewModel5 = this.f14714a;
            if (maaCreateOrderViewModel5 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            if (!kotlin.jvm.internal.j.a((Object) maaCreateOrderViewModel5.M().a(), (Object) BuildConfig.FLAVOR)) {
                StringBuilder sb = new StringBuilder();
                MaaCreateOrderViewModel maaCreateOrderViewModel6 = this.f14714a;
                if (maaCreateOrderViewModel6 == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                sb.append(maaCreateOrderViewModel6.M().a());
                sb.append(" x ");
                MaaCreateOrderViewModel maaCreateOrderViewModel7 = this.f14714a;
                if (maaCreateOrderViewModel7 == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                if (!kotlin.jvm.internal.j.a((Object) maaCreateOrderViewModel7.N().a(), (Object) BuildConfig.FLAVOR)) {
                    StringBuilder sb2 = new StringBuilder();
                    MaaCreateOrderViewModel maaCreateOrderViewModel8 = this.f14714a;
                    if (maaCreateOrderViewModel8 == null) {
                        kotlin.jvm.internal.j.b("viewModel");
                    }
                    sb2.append(maaCreateOrderViewModel8.N().a());
                    sb2.append(" x ");
                    MaaCreateOrderViewModel maaCreateOrderViewModel9 = this.f14714a;
                    if (maaCreateOrderViewModel9 == null) {
                        kotlin.jvm.internal.j.b("viewModel");
                    }
                    if (!kotlin.jvm.internal.j.a((Object) maaCreateOrderViewModel9.O().a(), (Object) BuildConfig.FLAVOR)) {
                        MaaCreateOrderViewModel maaCreateOrderViewModel10 = this.f14714a;
                        if (maaCreateOrderViewModel10 == null) {
                            kotlin.jvm.internal.j.b("viewModel");
                        }
                        string = maaCreateOrderViewModel10.O().a();
                    }
                    sb2.append(string);
                    string = sb2.toString();
                }
                sb.append(string);
                string = sb.toString();
            }
            bundle.putString("choose_item_dimensions", string);
            FirebaseAnalytics firebaseAnalytics2 = this.f14716c;
            if (firebaseAnalytics2 != null) {
                firebaseAnalytics2.a("confirm_check_rate_click", bundle);
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.j.a((Object) str, (Object) "ext_link_check_rate_click") || (firebaseAnalytics = this.f14716c) == null) {
            return;
        }
        firebaseAnalytics.a("ext_link_check_rate_click", new Bundle());
    }
}
