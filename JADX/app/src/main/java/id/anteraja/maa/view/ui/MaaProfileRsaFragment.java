package id.anteraja.maa.view.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.view.ui.MaaAddressBookActivity;
import id.anteraja.maa.agent.view.ui.MaaDetailCommisionActivity;
import id.anteraja.maa.agent.view.ui.MaaDocActivity;
import id.anteraja.maa.agent.view.ui.MaaLoginActivity;
import id.anteraja.maa.agent.view.ui.ProfileDetailsRsaActivity;
import id.anteraja.maa.agent.view.ui.RevampSubmissionListActivity;
import id.anteraja.maa.agent.viewmodel.MaaProfileRsaViewModel;
import id.anteraja.maa.b.x;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.m;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.repository.MaaPackagingsRepository;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.UserPreferenceRepository;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: renamed from: id.anteraja.maa.view.ui.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\t*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0002J&\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J-\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#2\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0%2\u0006\u0010'\u001a\u00020(H\u0016¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020\u0015H\u0016J\u001a\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010-\u001a\u00020\u0015H\u0002J\b\u0010.\u001a\u00020\u0015H\u0002J\u0010\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020&H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u00061"}, d2 = {"Lid/anteraja/maa/view/ui/MaaProfileRsaFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/databinding/FragmentMaaProfileRsaBinding;", "getBinding", "()Lid/anteraja/maa/databinding/FragmentMaaProfileRsaBinding;", "setBinding", "(Lid/anteraja/maa/databinding/FragmentMaaProfileRsaBinding;)V", "listener", "id/anteraja/maa/view/ui/MaaProfileRsaFragment$listener$1", "Lid/anteraja/maa/view/ui/MaaProfileRsaFragment$listener$1;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaProfileRsaViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaProfileRsaViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaProfileRsaViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "callPhone", "createCustomDialog", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "onViewCreated", "view", "populateList", "requestPermissionCall", "sendEventLog", "answer", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaProfileRsaFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f17018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaProfileRsaViewModel f17019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FirebaseAnalytics f17020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f17021d = new k();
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

    public final MaaProfileRsaViewModel a() {
        MaaProfileRsaViewModel maaProfileRsaViewModel = this.f17019b;
        if (maaProfileRsaViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaProfileRsaViewModel;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaProfileRsaViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…RsaViewModel::class.java)");
        this.f17019b = (MaaProfileRsaViewModel) aeVarA;
        x xVarA = x.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) xVarA, "FragmentMaaProfileRsaBin…flater, container, false)");
        this.f17018a = xVarA;
        if (xVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVarA.a((p) this);
        x xVar = this.f17018a;
        if (xVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaProfileRsaViewModel maaProfileRsaViewModel = this.f17019b;
        if (maaProfileRsaViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        xVar.a(maaProfileRsaViewModel);
        MaaProfileRsaViewModel maaProfileRsaViewModel2 = this.f17019b;
        if (maaProfileRsaViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaProfileRsaViewModel2.a(com.d.a.a.a.a("addressBookEnabled", false));
        x xVar2 = this.f17018a;
        if (xVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return xVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        c();
        MaaProfileRsaViewModel maaProfileRsaViewModel = this.f17019b;
        if (maaProfileRsaViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaProfileRsaViewModel.q();
        x xVar = this.f17018a;
        if (xVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = xVar.P;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvVersion");
        fontTextView.setText(CommonLib.f16471b.a().getString(R.string.maa_label_version, "2.2.2"));
        this.f17020c = FirebaseAnalytics.getInstance(requireActivity());
        e();
    }

    private final void c() {
        MaaProfileRsaViewModel maaProfileRsaViewModel = this.f17019b;
        if (maaProfileRsaViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        UserPreferenceRepository.a aVar = UserPreferenceRepository.f16698a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        maaProfileRsaViewModel.a(aVar.a(fVarRequireActivity));
        MaaProfileRsaViewModel maaProfileRsaViewModel2 = this.f17019b;
        if (maaProfileRsaViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaProfileRsaViewModel2.f().a(requireActivity(), new j());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 \u0005*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", "Lkotlin/Pair;", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<Pair<? extends Boolean, ? extends Boolean>> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<Boolean, Boolean> pair) {
            if (pair.a().booleanValue()) {
                MaaUserRepository.f16690a.a().c();
                MaaPackagingsRepository.f16687a.a().b();
                UserPreferenceRepository.a aVar = UserPreferenceRepository.f16698a;
                androidx.fragment.app.f fVarRequireActivity = MaaProfileRsaFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                aVar.a(fVarRequireActivity).b("orderSettingVersion");
                androidx.fragment.app.f fVarRequireActivity2 = MaaProfileRsaFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
                MaaProfileRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity2, MaaLoginActivity.class));
            }
        }
    }

    private final void d() {
        x xVar = this.f17018a;
        if (xVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar.p.setOnClickListener(new a());
        x xVar2 = this.f17018a;
        if (xVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar2.t.setOnClickListener(new b());
        x xVar3 = this.f17018a;
        if (xVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar3.M.setOnClickListener(new c());
        x xVar4 = this.f17018a;
        if (xVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar4.C.setOnClickListener(new d());
        x xVar5 = this.f17018a;
        if (xVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar5.B.setOnClickListener(new e());
        x xVar6 = this.f17018a;
        if (xVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar6.o.setOnClickListener(new f());
        x xVar7 = this.f17018a;
        if (xVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar7.s.setOnClickListener(new g());
        x xVar8 = this.f17018a;
        if (xVar8 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar8.q.setOnClickListener(new h());
        x xVar9 = this.f17018a;
        if (xVar9 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        xVar9.n.setOnClickListener(new i());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaProfileRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaProfileRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, ProfileDetailsRsaActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaProfileRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaProfileRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, MaaSettingActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (androidx.core.content.a.b(MaaProfileRsaFragment.this.requireActivity(), "android.permission.CALL_PHONE") != 0) {
                MaaProfileRsaFragment.this.g();
            } else {
                MaaProfileRsaFragment.this.f();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaProfileRsaFragment.this.h();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaProfileRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaProfileRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, MaaNotificationActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaProfileRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaProfileRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, MaaDetailCommisionActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaProfileRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaProfileRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, RevampSubmissionListActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaProfileRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentB = w.b(fVarRequireActivity, MaaDocActivity.class);
            intentB.putExtra("sopUrl", MaaProfileRsaFragment.this.a().c().a());
            intentB.putExtra("mouUrl", MaaProfileRsaFragment.this.a().e().a());
            MaaProfileRsaFragment.this.requireActivity().startActivity(intentB);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaProfileRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaProfileRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, MaaAddressBookActivity.class));
        }
    }

    private final void e() {
        kotlin.collections.j.d("Detail Komisi", "Dokumentasi", "Jadwal", "Pengajuan", "Pengaturan");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        MaaProfileRsaViewModel maaProfileRsaViewModel = this.f17019b;
        if (maaProfileRsaViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        UserPreferenceRepository.a aVar = UserPreferenceRepository.f16698a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        maaProfileRsaViewModel.a(aVar.a(fVarRequireActivity));
        Intent intent = new Intent("android.intent.action.CALL");
        StringBuilder sb = new StringBuilder();
        sb.append("tel:");
        MaaProfileRsaViewModel maaProfileRsaViewModel2 = this.f17019b;
        if (maaProfileRsaViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        sb.append(maaProfileRsaViewModel2.b().a());
        intent.setData(Uri.parse(sb.toString()));
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        if (androidx.core.content.a.b(requireActivity(), "android.permission.CALL_PHONE") != 0) {
            androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.CALL_PHONE"}, 1013);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        m.b(fVarRequireActivity, true, Integer.valueOf(R.drawable.maa_ic_check), "Anda yakin mau keluar?", "Ya", "Tidak", false, this.f17021d);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.f$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/view/ui/MaaProfileRsaFragment$listener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements CustomDialogListener {
        k() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = id.anteraja.maa.view.ui.g.$EnumSwitchMapping$0[button.ordinal()];
            if (i == 1) {
                MaaProfileRsaFragment.this.a("YES");
                MaaProfileRsaFragment.this.a().p();
            } else {
                if (i != 2) {
                    return;
                }
                MaaProfileRsaFragment.this.a("NO");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("answer_button", str);
        FirebaseAnalytics firebaseAnalytics = this.f17020c;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a("log_out", bundle);
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        MaaProfileRsaViewModel maaProfileRsaViewModel = this.f17019b;
        if (maaProfileRsaViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaProfileRsaViewModel.q();
    }

    @Override // androidx.fragment.app.e
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1013) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                f();
            }
        }
    }
}
