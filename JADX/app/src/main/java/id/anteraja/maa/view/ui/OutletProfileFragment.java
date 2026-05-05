package id.anteraja.maa.view.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.t;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.view.ui.BsdTransactionReportFilterFragment;
import id.anteraja.maa.agent.view.ui.CommissionActivity;
import id.anteraja.maa.agent.view.ui.MaaAddressBookActivity;
import id.anteraja.maa.agent.view.ui.MaaDialogChangePasswordFragment;
import id.anteraja.maa.agent.view.ui.MaaDocActivity;
import id.anteraja.maa.agent.view.ui.MaaLoginActivity;
import id.anteraja.maa.agent.view.ui.PrinterSettingActivity;
import id.anteraja.maa.agent.view.ui.ProfileDetailsOutletActivity;
import id.anteraja.maa.agent.viewmodel.MaaPartnerViewModel;
import id.anteraja.maa.b.ab;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaPackagingsRepository;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.UserPreferenceRepository;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.v;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: renamed from: id.anteraja.maa.view.ui.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\n*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0002J&\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J-\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#2\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0%2\u0006\u0010'\u001a\u00020(H\u0016¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020\u0015H\u0016J\u001a\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010-\u001a\u00020\u0015H\u0002J\b\u0010.\u001a\u00020\u0015H\u0002J\u0010\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020&H\u0002J\b\u00101\u001a\u00020\u0015H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u00062"}, d2 = {"Lid/anteraja/maa/view/ui/OutletProfileFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/databinding/FragmentOutletProfileBinding;", "getBinding", "()Lid/anteraja/maa/databinding/FragmentOutletProfileBinding;", "setBinding", "(Lid/anteraja/maa/databinding/FragmentOutletProfileBinding;)V", "listener", "id/anteraja/maa/view/ui/OutletProfileFragment$listener$1", "Lid/anteraja/maa/view/ui/OutletProfileFragment$listener$1;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPartnerViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaPartnerViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaPartnerViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "callPhone", "createCustomDialog", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "onViewCreated", "view", "populateList", "requestPermissionCall", "sendEventLog", "answer", "showFilterToast", "app_release"}, k = 1, mv = {1, 1, 15})
public final class OutletProfileFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ab f17033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaPartnerViewModel f17034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FirebaseAnalytics f17035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f17036d = new m();
    private HashMap e;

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

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", BuildConfig.FLAVOR, "bundle", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class n extends Lambda implements Function2<String, Bundle, v> {
        n() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ v a(String str, Bundle bundle) {
            a2(str, bundle);
            return v.f17480a;
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final void a2(String str, Bundle bundle) {
            kotlin.jvm.internal.j.c(str, "<anonymous parameter 0>");
            kotlin.jvm.internal.j.c(bundle, "bundle");
            String string = bundle.getString("periode");
            if (string == null || kotlin.text.n.a((CharSequence) string)) {
                return;
            }
            OutletProfileFragment.this.f();
        }
    }

    public final ab a() {
        ab abVar = this.f17033a;
        if (abVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return abVar;
    }

    public final MaaPartnerViewModel b() {
        MaaPartnerViewModel maaPartnerViewModel = this.f17034b;
        if (maaPartnerViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaPartnerViewModel;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        OutletProfileFragment outletProfileFragment = this;
        t.a(childFragmentManager, "submitFilter", outletProfileFragment, new n());
        ae aeVarA = new ah(requireActivity()).a(MaaPartnerViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…nerViewModel::class.java)");
        this.f17034b = (MaaPartnerViewModel) aeVarA;
        ab abVarA = ab.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) abVarA, "FragmentOutletProfileBin…flater, container, false)");
        this.f17033a = abVarA;
        if (abVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        abVarA.a((p) outletProfileFragment);
        ab abVar = this.f17033a;
        if (abVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaPartnerViewModel maaPartnerViewModel = this.f17034b;
        if (maaPartnerViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        abVar.a(maaPartnerViewModel);
        MaaPartnerViewModel maaPartnerViewModel2 = this.f17034b;
        if (maaPartnerViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPartnerViewModel2.a(com.d.a.a.a.a("addressBookEnabled", false));
        ab abVar2 = this.f17033a;
        if (abVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return abVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e();
        d();
        MaaPartnerViewModel maaPartnerViewModel = this.f17034b;
        if (maaPartnerViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPartnerViewModel.q();
        MaaPartnerViewModel maaPartnerViewModel2 = this.f17034b;
        if (maaPartnerViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPartnerViewModel2.n();
        ab abVar = this.f17033a;
        if (abVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = abVar.F;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvName");
        MaaPartnerViewModel maaPartnerViewModel3 = this.f17034b;
        if (maaPartnerViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        fontTextView.setText(maaPartnerViewModel3.i().a());
        ab abVar2 = this.f17033a;
        if (abVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView2 = abVar2.I;
        kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvVersion");
        fontTextView2.setText(CommonLib.f16471b.a().getString(R.string.maa_label_version, "2.2.2"));
        this.f17035c = FirebaseAnalytics.getInstance(requireActivity());
        g();
    }

    private final void d() {
        MaaPartnerViewModel maaPartnerViewModel = this.f17034b;
        if (maaPartnerViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        UserPreferenceRepository.a aVar = UserPreferenceRepository.f16698a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        maaPartnerViewModel.a(aVar.a(fVarRequireActivity));
        MaaPartnerViewModel maaPartnerViewModel2 = this.f17034b;
        if (maaPartnerViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPartnerViewModel2.h().a(requireActivity(), j.f17046a);
        MaaPartnerViewModel maaPartnerViewModel3 = this.f17034b;
        if (maaPartnerViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPartnerViewModel3.m().a(getViewLifecycleOwner(), new k());
        MaaPartnerViewModel maaPartnerViewModel4 = this.f17034b;
        if (maaPartnerViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPartnerViewModel4.g().a(requireActivity(), new l());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 \u0005*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", "Lkotlin/Pair;", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<Pair<? extends Boolean, ? extends Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f17046a = new j();

        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<Boolean, Boolean> pair) {
            if (pair.a().booleanValue()) {
                MaaUserRepository.f16690a.a().c();
                MaaPackagingsRepository.f16687a.a().b();
                UserPreferenceRepository.f16698a.a(CommonLib.f16471b.a()).b("orderSettingVersion");
                Intent intentB = w.b(CommonLib.f16471b.a(), MaaLoginActivity.class);
                intentB.addFlags(67108864);
                intentB.addFlags(32768);
                intentB.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
                CommonLib.f16471b.a().startActivity(intentB);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements x<Integer> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            OutletProfileFragment.this.b().p();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements x<Boolean> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                ConstraintLayout constraintLayout = OutletProfileFragment.this.a().t;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.cvDetailKomisi");
                constraintLayout.setVisibility(0);
            } else {
                ConstraintLayout constraintLayout2 = OutletProfileFragment.this.a().t;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.cvDetailKomisi");
                constraintLayout2.setVisibility(8);
            }
        }
    }

    private final void e() {
        ab abVar = this.f17033a;
        if (abVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        abVar.o.setOnClickListener(new a());
        ab abVar2 = this.f17033a;
        if (abVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        abVar2.q.setOnClickListener(new b());
        ab abVar3 = this.f17033a;
        if (abVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        abVar3.p.setOnClickListener(new c());
        ab abVar4 = this.f17033a;
        if (abVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        abVar4.i.setOnClickListener(new d());
        ab abVar5 = this.f17033a;
        if (abVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        abVar5.t.setOnClickListener(new e());
        ab abVar6 = this.f17033a;
        if (abVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        abVar6.l.setOnClickListener(new f());
        ab abVar7 = this.f17033a;
        if (abVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        abVar7.k.setOnClickListener(new g());
        ab abVar8 = this.f17033a;
        if (abVar8 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        abVar8.r.setOnClickListener(new h());
        ab abVar9 = this.f17033a;
        if (abVar9 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        abVar9.j.setOnClickListener(new i());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = OutletProfileFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            OutletProfileFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, ProfileDetailsOutletActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = OutletProfileFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            OutletProfileFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, MaaSettingActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = OutletProfileFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            OutletProfileFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, PrinterSettingActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OutletProfileFragment.this.i();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = OutletProfileFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            OutletProfileFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, CommissionActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = OutletProfileFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentB = w.b(fVarRequireActivity, MaaDocActivity.class);
            intentB.putExtra("sopUrl", OutletProfileFragment.this.b().e().a());
            intentB.putExtra("mouUrl", OutletProfileFragment.this.b().f().a());
            OutletProfileFragment.this.requireActivity().startActivity(intentB);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = OutletProfileFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            OutletProfileFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, MaaAddressBookActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdTransactionReportFilterFragment bsdTransactionReportFilterFragment = new BsdTransactionReportFilterFragment();
            bsdTransactionReportFilterFragment.a(true);
            bsdTransactionReportFilterFragment.a(OutletProfileFragment.this.getChildFragmentManager(), OutletProfileFragment.this.getString(R.string.maa_tag_bsd_reschedule));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new MaaDialogChangePasswordFragment().a(OutletProfileFragment.this.getParentFragmentManager(), "MaaDialogChangePasswordFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        UiHelper uiHelper = UiHelper.f16652a;
        LayoutInflater layoutInflater = getLayoutInflater();
        kotlin.jvm.internal.j.a((Object) layoutInflater, "layoutInflater");
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        uiHelper.a(layoutInflater, fVarRequireActivity, "Laporan terkirim, silahkan cek email anda");
    }

    private final void g() {
        kotlin.collections.j.d("Detail Komisi", "Dokumentasi", "Jadwal", "Pengajuan", "Pengaturan");
    }

    private final void h() {
        MaaPartnerViewModel maaPartnerViewModel = this.f17034b;
        if (maaPartnerViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        UserPreferenceRepository.a aVar = UserPreferenceRepository.f16698a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        maaPartnerViewModel.a(aVar.a(fVarRequireActivity));
        Intent intent = new Intent("android.intent.action.CALL");
        StringBuilder sb = new StringBuilder();
        sb.append("tel:");
        MaaPartnerViewModel maaPartnerViewModel2 = this.f17034b;
        if (maaPartnerViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        sb.append(maaPartnerViewModel2.c().a());
        intent.setData(Uri.parse(sb.toString()));
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.b(fVarRequireActivity, true, Integer.valueOf(R.drawable.maa_ic_check), "Anda yakin mau keluar?", "Ya", "Tidak", false, this.f17036d);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.i$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/view/ui/OutletProfileFragment$listener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements CustomDialogListener {
        m() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = id.anteraja.maa.view.ui.j.$EnumSwitchMapping$0[button.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                OutletProfileFragment.this.a("NO");
            } else {
                OutletProfileFragment.this.a("YES");
                MaaUser maaUserA = OutletProfileFragment.this.b().b().a();
                com.d.a.a.a.b("LAST_USER", maaUserA != null ? maaUserA.getUserId() : null);
                OutletProfileFragment.this.b().p();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("answer_button", str);
        FirebaseAnalytics firebaseAnalytics = this.f17035c;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a("log_out", bundle);
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        MaaPartnerViewModel maaPartnerViewModel = this.f17034b;
        if (maaPartnerViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPartnerViewModel.o();
    }

    @Override // androidx.fragment.app.e
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1013) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                h();
            }
        }
    }
}
