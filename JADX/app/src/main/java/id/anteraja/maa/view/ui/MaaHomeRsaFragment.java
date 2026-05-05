package id.anteraja.maa.view.ui;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.Toast;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.x;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import id.anteraja.maa.agent.view.ui.MaaFirstChangePasswordActivity;
import id.anteraja.maa.agent.view.ui.MaaHistoryActivity;
import id.anteraja.maa.agent.view.ui.MaaPrinterSettingActivity;
import id.anteraja.maa.agent.view.ui.MaaSerahActivity;
import id.anteraja.maa.agent.view.ui.MaaSopWebViewActivity;
import id.anteraja.maa.agent.view.ui.MaaTrackingActivity;
import id.anteraja.maa.agent.view.ui.rsadelivery.DeliveryTaskActivity;
import id.anteraja.maa.agent.viewmodel.MaaChangePasswordViewModel;
import id.anteraja.maa.b.r;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.UpdateVersionListener;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.repository.MaaPackagingsRepository;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.UserPreferenceRepository;
import id.anteraja.maa.viewmodel.MaaHomeViewModel;
import id.anteraja.maa.viewmodel.MaaMainHomeViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.t;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.v;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: renamed from: id.anteraja.maa.view.ui.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\f\u000f\u0018\u0000 c2\u00020\u0001:\u0001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u000205H\u0002J\u0006\u00107\u001a\u000205J\b\u00108\u001a\u000205H\u0002J\b\u00109\u001a\u000205H\u0002J\b\u0010:\u001a\u000205H\u0002J\b\u0010;\u001a\u000205H\u0002J\u0006\u0010<\u001a\u00020=J\b\u0010>\u001a\u000205H\u0002J\"\u0010?\u001a\u0002052\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J&\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016J\b\u0010L\u001a\u000205H\u0016J-\u0010M\u001a\u0002052\u0006\u0010@\u001a\u00020\u00142\u000e\u0010N\u001a\n\u0012\u0006\b\u0001\u0012\u00020P0O2\u0006\u0010Q\u001a\u00020RH\u0016¢\u0006\u0002\u0010SJ\b\u0010T\u001a\u000205H\u0016J\u001a\u0010U\u001a\u0002052\u0006\u0010V\u001a\u00020E2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016J\b\u0010W\u001a\u000205H\u0002J\b\u0010X\u001a\u000205H\u0002J\b\u0010Y\u001a\u000205H\u0002J\u0010\u0010Z\u001a\u0002052\u0006\u0010[\u001a\u00020PH\u0002J\b\u0010\\\u001a\u000205H\u0002J&\u0010]\u001a\u0002052\u0006\u0010^\u001a\u00020P2\u0006\u0010_\u001a\u00020P2\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020=R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\u00020#X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020/X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006d"}, d2 = {"Lid/anteraja/maa/view/ui/MaaHomeRsaFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/databinding/FragmentMaaHomeRsaBinding;", "getBinding", "()Lid/anteraja/maa/databinding/FragmentMaaHomeRsaBinding;", "setBinding", "(Lid/anteraja/maa/databinding/FragmentMaaHomeRsaBinding;)V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "dialogListener", "id/anteraja/maa/view/ui/MaaHomeRsaFragment$dialogListener$1", "Lid/anteraja/maa/view/ui/MaaHomeRsaFragment$dialogListener$1;", "dialogListenerChangePassword", "id/anteraja/maa/view/ui/MaaHomeRsaFragment$dialogListenerChangePassword$1", "Lid/anteraja/maa/view/ui/MaaHomeRsaFragment$dialogListenerChangePassword$1;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "status", BuildConfig.FLAVOR, "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "<set-?>", "updateState", "getUpdateState", "()I", "setUpdateState", "(I)V", "updateState$delegate", "Lkotlin/properties/ReadWriteProperty;", "viewModel", "Lid/anteraja/maa/viewmodel/MaaHomeViewModel;", "getViewModel", "()Lid/anteraja/maa/viewmodel/MaaHomeViewModel;", "setViewModel", "(Lid/anteraja/maa/viewmodel/MaaHomeViewModel;)V", "viewModelChangePassword", "Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "getViewModelChangePassword", "()Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "setViewModelChangePassword", "(Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;)V", "viewModelMainActivity", "Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;", "getViewModelMainActivity", "()Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;", "setViewModelMainActivity", "(Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;)V", "bindViewModel", BuildConfig.FLAVOR, "bindingViewEvent", "bypassInstall", "checkStoragePermission", "checkUpdate", "checkUpdateFinish", "doLogout", "enqueueDownload", "Landroid/app/DownloadManager;", "initView", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "onViewCreated", "view", "requestPermission", "requestStoragePermission", "sendEventLog", "sendLogEvent", "event", "setSakuajaVisibility", "showInstallOption", "publicDest", "destination", "uri", "Landroid/net/Uri;", "downloadManager", "Companion", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHomeRsaFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16984a = {t.a(new kotlin.jvm.internal.n(t.b(MaaHomeRsaFragment.class), "updateState", "getUpdateState()I"))};
    public static final a f = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f16985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaHomeViewModel f16986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MaaChangePasswordViewModel f16987d;
    public MaaMainHomeViewModel e;
    private androidx.appcompat.app.c h;
    private FirebaseAnalytics i;
    private HashMap l;
    private final ReadWriteProperty g = Delegates.f17406a.a();
    private final p j = new p();
    private final o k = new o();

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class l implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f16998a = new l();

        l() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    private final void a(int i2) {
        this.g.a(this, f16984a[0], Integer.valueOf(i2));
    }

    private final int f() {
        return ((Number) this.g.a(this, f16984a[0])).intValue();
    }

    private final void j() {
    }

    public void e() {
        HashMap map = this.l;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        e();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$q */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class q extends Lambda implements Function1<View, v> {
        q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ v a(View view) {
            a2(view);
            return v.f17480a;
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final void a2(View view) {
            kotlin.jvm.internal.j.c(view, "it");
            id.anteraja.maa.utils.a.a(MaaHomeRsaFragment.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
        }
    }

    public static final /* synthetic */ androidx.appcompat.app.c a(MaaHomeRsaFragment maaHomeRsaFragment) {
        androidx.appcompat.app.c cVar = maaHomeRsaFragment.h;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    public final r a() {
        r rVar = this.f16985b;
        if (rVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return rVar;
    }

    public final MaaHomeViewModel b() {
        MaaHomeViewModel maaHomeViewModel = this.f16986c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaHomeViewModel;
    }

    public final MaaMainHomeViewModel c() {
        MaaMainHomeViewModel maaMainHomeViewModel = this.e;
        if (maaMainHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModelMainActivity");
        }
        return maaMainHomeViewModel;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lid/anteraja/maa/view/ui/MaaHomeRsaFragment$Companion;", BuildConfig.FLAVOR, "()V", "APP_INSTALL_PATH", BuildConfig.FLAVOR, "FILE_BASE_PATH", "MIME_TYPE", "PERMISSION_REQUEST_STORAGE", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        MaaHomeRsaFragment maaHomeRsaFragment = this;
        ae aeVarA = new ah(maaHomeRsaFragment).a(MaaHomeViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…omeViewModel::class.java)");
        this.f16986c = (MaaHomeViewModel) aeVarA;
        ae aeVarA2 = new ah(requireActivity()).a(MaaMainHomeViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA2, "ViewModelProvider(requir…omeViewModel::class.java)");
        this.e = (MaaMainHomeViewModel) aeVarA2;
        ae aeVarA3 = new ah(maaHomeRsaFragment).a(MaaChangePasswordViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA3, "ViewModelProvider(this).…ordViewModel::class.java)");
        this.f16987d = (MaaChangePasswordViewModel) aeVarA3;
        r rVarA = r.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) rVarA, "FragmentMaaHomeRsaBindin…flater, container, false)");
        this.f16985b = rVarA;
        a(com.d.a.a.a.a("UPDATE_STATE", 0));
        MaaHomeViewModel maaHomeViewModel = this.f16986c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel.w().b(com.d.a.a.a.a("APK_URL", "https://anteraja.id"));
        MaaHomeViewModel maaHomeViewModel2 = this.f16986c;
        if (maaHomeViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel2.x().b(com.d.a.a.a.a("orderSettingVersion", "1"));
        MaaHomeViewModel maaHomeViewModel3 = this.f16986c;
        if (maaHomeViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel3.z().b(Integer.valueOf(com.d.a.a.a.a("ORDER_SETTING_STATE", 0)));
        MaaHomeViewModel maaHomeViewModel4 = this.f16986c;
        if (maaHomeViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel4.O();
        r rVar = this.f16985b;
        if (rVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaHomeViewModel maaHomeViewModel5 = this.f16986c;
        if (maaHomeViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        rVar.a(maaHomeViewModel5);
        r rVar2 = this.f16985b;
        if (rVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar2.a((androidx.lifecycle.p) this);
        this.i = FirebaseAnalytics.getInstance(requireContext());
        g();
        h();
        i();
        r rVar3 = this.f16985b;
        if (rVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return rVar3.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
    }

    private final void g() {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.h = uiHelper.b(fVarRequireActivity);
        com.d.a.a.a.a("IS_PICKUP_ENABLED", false);
        com.d.a.a.a.a("IS_DELIVERY_ENABLED", false);
        j();
        MaaHomeViewModel maaHomeViewModel = this.f16986c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        UserPreferenceRepository.a aVar = UserPreferenceRepository.f16698a;
        androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
        maaHomeViewModel.a(aVar.a(fVarRequireActivity2));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHomeRsaFragment.this.b().f().b(0);
            MaaHomeRsaFragment.this.b().g().b(8);
            FontTextView fontTextView = MaaHomeRsaFragment.this.a().A;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.labelDropOff");
            fontTextView.setText("Delivery");
            FontTextView fontTextView2 = MaaHomeRsaFragment.this.a().k;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.countDropOff");
            fontTextView2.setText("20");
        }
    }

    private final void h() {
        r rVar = this.f16985b;
        if (rVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar.D.setOnClickListener(new f());
        r rVar2 = this.f16985b;
        if (rVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar2.C.setOnClickListener(new g());
        r rVar3 = this.f16985b;
        if (rVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar3.p.setOnClickListener(new h());
        r rVar4 = this.f16985b;
        if (rVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar4.m.setOnClickListener(new i());
        r rVar5 = this.f16985b;
        if (rVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar5.q.setOnClickListener(new j());
        r rVar6 = this.f16985b;
        if (rVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar6.n.setOnClickListener(new k());
        r rVar7 = this.f16985b;
        if (rVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar7.l.setOnClickListener(l.f16998a);
        r rVar8 = this.f16985b;
        if (rVar8 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        rVar8.y.setOnClickListener(new m());
        MaaHomeViewModel maaHomeViewModel = this.f16986c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel.u().a(getViewLifecycleOwner(), new n());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHomeRsaFragment.this.b().g().b(0);
            MaaHomeRsaFragment.this.b().f().b(8);
            FontTextView fontTextView = MaaHomeRsaFragment.this.a().A;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.labelDropOff");
            fontTextView.setText("Pick Up");
            FontTextView fontTextView2 = MaaHomeRsaFragment.this.a().k;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.countDropOff");
            fontTextView2.setText("16");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaHomeRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaHomeRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, MaaPrinterSettingActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaHomeRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaHomeRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, DeliveryTaskActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaHomeRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaHomeRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, MaaSerahActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaHomeRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaHomeRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, MaaHistoryActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHomeRsaFragment.this.a("notif_button_click");
            androidx.fragment.app.f fVarRequireActivity = MaaHomeRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaHomeRsaFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, MaaNotificationActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements x<Boolean> {
        n() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaHomeRsaFragment.a(MaaHomeRsaFragment.this).show();
            } else {
                MaaHomeRsaFragment.a(MaaHomeRsaFragment.this).dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements x<String> {
        b() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaHomeRsaFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaHomeRsaFragment.this.b().v().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void i() {
        MaaHomeViewModel maaHomeViewModel = this.f16986c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel.v().a(getViewLifecycleOwner(), new b());
        MaaHomeViewModel maaHomeViewModel2 = this.f16986c;
        if (maaHomeViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel2.B().a(getViewLifecycleOwner(), new c());
        MaaHomeViewModel maaHomeViewModel3 = this.f16986c;
        if (maaHomeViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel3.D().a(getViewLifecycleOwner(), new d());
        MaaHomeViewModel maaHomeViewModel4 = this.f16986c;
        if (maaHomeViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel4.F().a(getViewLifecycleOwner(), new e());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements x<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (!bool.booleanValue() || MaaHomeRsaFragment.this.b().A().a() == null) {
                return;
            }
            Intent intent = new Intent(MaaHomeRsaFragment.this.getActivity(), (Class<?>) MaaTrackingActivity.class);
            intent.putExtra("awb", MaaHomeRsaFragment.this.b().y().a());
            MaaHomeRsaFragment.this.startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements x<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool == null || bool.booleanValue()) {
                return;
            }
            androidx.fragment.app.f fVarRequireActivity = MaaHomeRsaFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaHomeRsaFragment.this.startActivityForResult(w.c(fVarRequireActivity, MaaFirstChangePasswordActivity.class), 1016);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaHomeRsaFragment.this.c().c().b(MaaHomeRsaFragment.this.d());
            }
        }
    }

    private final void k() {
        if (com.d.a.a.a.a("JUST_FINISHED_UPDATE", false)) {
            n();
        }
    }

    private final void l() {
        int iF = f();
        if (iF == 1) {
            androidx.fragment.app.f fVarRequireActivity = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            id.anteraja.maa.common.utils.m.a((Context) fVarRequireActivity, false, "2.0.0", (UpdateVersionListener) this.k);
        } else {
            if (iF != 2) {
                return;
            }
            androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            id.anteraja.maa.common.utils.m.a((Context) fVarRequireActivity2, true, "2.0.0", (UpdateVersionListener) this.k);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$p */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/view/ui/MaaHomeRsaFragment$dialogListenerChangePassword$1", "Lid/anteraja/maa/common/utils/CustomChangePasswordDialogListener;", "onButtonYesClicked", BuildConfig.FLAVOR, "oldPassword", BuildConfig.FLAVOR, "newPassword", "newPasswordConfirm", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class p {
        p() {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.c$o */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/view/ui/MaaHomeRsaFragment$dialogListener$1", "Lid/anteraja/maa/common/utils/UpdateVersionListener;", "onUpdateClicked", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements UpdateVersionListener {
        o() {
        }

        @Override // id.anteraja.maa.common.utils.UpdateVersionListener
        public void a() {
            if (androidx.core.content.a.b(MaaHomeRsaFragment.this.requireActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                MaaHomeRsaFragment.this.p();
            } else {
                MaaHomeRsaFragment.this.m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        if (id.anteraja.maa.utils.a.a(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            if (!com.d.a.a.a.a("IS_DOWNLOADING", false)) {
                MaaHomeViewModel maaHomeViewModel = this.f16986c;
                if (maaHomeViewModel == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaHomeViewModel.F().b(true);
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            r rVar = this.f16985b;
            if (rVar == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            View viewD = rVar.d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, "Download masih berlangsung");
            return;
        }
        o();
    }

    public final DownloadManager d() {
        MaaHomeViewModel maaHomeViewModel = this.f16986c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String strGuessFileName = URLUtil.guessFileName(maaHomeViewModel.w().a(), null, null);
        String str = (Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).toString() + "/") + strGuessFileName;
        String str2 = (String.valueOf(requireContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)) + "/") + strGuessFileName;
        Uri uri = Uri.parse("file://" + str2);
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
        Object systemService = requireContext().getSystemService("download");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.DownloadManager");
        }
        DownloadManager downloadManager = (DownloadManager) systemService;
        MaaHomeViewModel maaHomeViewModel2 = this.f16986c;
        if (maaHomeViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(maaHomeViewModel2.w().a()));
        request.setMimeType("application/vnd.android.package-archive");
        MaaHomeViewModel maaHomeViewModel3 = this.f16986c;
        if (maaHomeViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        request.setTitle(URLUtil.guessFileName(maaHomeViewModel3.w().a(), null, null));
        request.setDescription("Downloading Mitraaja...");
        request.setDestinationUri(uri);
        request.setNotificationVisibility(1);
        MaaMainHomeViewModel maaMainHomeViewModel = this.e;
        if (maaMainHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModelMainActivity");
        }
        maaMainHomeViewModel.e().b(Long.valueOf(downloadManager.enqueue(request)));
        com.d.a.a.a.b("IS_DOWNLOADING", true);
        kotlin.jvm.internal.j.a((Object) uri, "uri");
        a(str, str2, uri, downloadManager);
        Toast.makeText(getContext(), "Downloading Mitraaja...", 1).show();
        Toast.makeText(getContext(), "Menutup aplikasi akan menghentikan proses download", 1).show();
        return downloadManager;
    }

    public final void a(String str, String str2, Uri uri, DownloadManager downloadManager) {
        kotlin.jvm.internal.j.c(str, "publicDest");
        kotlin.jvm.internal.j.c(str2, "destination");
        kotlin.jvm.internal.j.c(uri, "uri");
        kotlin.jvm.internal.j.c(downloadManager, "downloadManager");
        com.d.a.a.a.b("FILEPATH_DESTINATION", str2);
        com.d.a.a.a.b("PUBLIC_FILEPATH_DESTINATION", str);
    }

    private final void n() {
        MaaPackagingsRepository.f16687a.a().b();
        UserPreferenceRepository.a aVar = UserPreferenceRepository.f16698a;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
        aVar.a(contextRequireContext).b("orderSettingVersion");
        MaaUserRepository.f16690a.a().c();
        Intent intent = new Intent(getContext(), (Class<?>) MaaSplashActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(32768);
        intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        com.d.a.a.a.b("LAST_VERSION", "2.2.2");
        com.d.a.a.a.b("JUST_FINISHED_UPDATE", false);
        requireContext().startActivity(intent);
    }

    private final void o() {
        if (id.anteraja.maa.utils.a.b(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            r rVar = this.f16985b;
            if (rVar == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            View viewD = rVar.d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            id.anteraja.maa.utils.a.a(viewD, "Storage access is required to downloading the file.", -2, "OK", new q());
            return;
        }
        id.anteraja.maa.utils.a.a(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        if (androidx.core.content.a.b(requireActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1015);
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        boolean z = requireActivity() instanceof MaaMainActivity;
        k();
        l();
        MaaHomeViewModel maaHomeViewModel = this.f16986c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel.A().b((ArrayList<MaaHistoryTracking>) null);
        MaaHomeViewModel maaHomeViewModel2 = this.f16986c;
        if (maaHomeViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel2.T();
    }

    @Override // androidx.fragment.app.e
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1015) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                androidx.fragment.app.f fVarRequireActivity = requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                Intent intentB = w.b(fVarRequireActivity, MaaSopWebViewActivity.class);
                MaaHomeViewModel maaHomeViewModel = this.f16986c;
                if (maaHomeViewModel == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                intentB.putExtra("WebViewActivity.INTENT_WEBVIEW_URL", maaHomeViewModel.w().a());
                intentB.putExtra("titlePage", "Download Update");
                requireActivity().startActivity(intentB);
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1016) {
            MaaHomeViewModel maaHomeViewModel = this.f16986c;
            if (maaHomeViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            androidx.lifecycle.w<Boolean> wVarD = maaHomeViewModel.D();
            if (data == null) {
                kotlin.jvm.internal.j.a();
            }
            Bundle extras = data.getExtras();
            if (extras == null) {
                kotlin.jvm.internal.j.a();
            }
            Object obj = extras.get("hasChangePass");
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            wVarD.b((Boolean) obj);
        }
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        super.onDestroy();
        if (com.d.a.a.a.a("IN_BACKGROUND", false)) {
            MaaMainHomeViewModel maaMainHomeViewModel = this.e;
            if (maaMainHomeViewModel == null) {
                kotlin.jvm.internal.j.b("viewModelMainActivity");
            }
            if (maaMainHomeViewModel.c().a() != null) {
                MaaMainHomeViewModel maaMainHomeViewModel2 = this.e;
                if (maaMainHomeViewModel2 == null) {
                    kotlin.jvm.internal.j.b("viewModelMainActivity");
                }
                DownloadManager downloadManagerA = maaMainHomeViewModel2.c().a();
                if (downloadManagerA == null) {
                    kotlin.jvm.internal.j.a();
                }
                DownloadManager downloadManager = downloadManagerA;
                long[] jArr = new long[1];
                MaaMainHomeViewModel maaMainHomeViewModel3 = this.e;
                if (maaMainHomeViewModel3 == null) {
                    kotlin.jvm.internal.j.b("viewModelMainActivity");
                }
                Long lA = maaMainHomeViewModel3.e().a();
                if (lA == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) lA, "viewModelMainActivity.downloadId.value!!");
                jArr[0] = lA.longValue();
                downloadManager.remove(jArr);
                com.d.a.a.a.b("IS_DOWNLOADING", false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        FirebaseAnalytics firebaseAnalytics;
        if (kotlin.jvm.internal.j.a((Object) str, (Object) "notif_button_click")) {
            FirebaseAnalytics firebaseAnalytics2 = this.i;
            if (firebaseAnalytics2 != null) {
                firebaseAnalytics2.a("notif_button_click", new Bundle());
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.j.a((Object) str, (Object) "check_rate_button_click") || (firebaseAnalytics = this.i) == null) {
            return;
        }
        firebaseAnalytics.a("check_rate_button_click", new Bundle());
    }
}
