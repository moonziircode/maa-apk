package id.anteraja.maa.view.ui;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import id.anteraja.maa.agent.model.NonFirebaseNotifDetail;
import id.anteraja.maa.agent.model.response.UpdateInfo;
import id.anteraja.maa.agent.view.ui.CommissionActivity;
import id.anteraja.maa.agent.view.ui.MaaFirstChangePasswordActivity;
import id.anteraja.maa.agent.view.ui.MaaLoginActivity;
import id.anteraja.maa.agent.view.ui.MaaTrackingActivity;
import id.anteraja.maa.agent.view.ui.TitipTypeBsdFragment;
import id.anteraja.maa.agent.view.ui.TrackingActivity;
import id.anteraja.maa.agent.view.ui.cekongkir.MaaCekOngkirActivity;
import id.anteraja.maa.agent.view.ui.claimrevamp.NewClaimActivity;
import id.anteraja.maa.agent.view.ui.createordernew.CreateOrderActivity;
import id.anteraja.maa.agent.view.ui.titipdelivery.DeliveryTypeBsdFragment;
import id.anteraja.maa.agent.viewmodel.MaaChangePasswordViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.UpdateVersionListener;
import id.anteraja.maa.common.utils.binding.FlexboxMarginDecoration;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.model.NonFirebaseNotifDb;
import id.anteraja.maa.db.service.repository.MaaPackagingsRepository;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.UserPreferenceRepository;
import id.anteraja.maa.model.HomeFeature;
import id.anteraja.maa.view.adapter.HomeFeatureAdapter;
import id.anteraja.maa.viewmodel.MaaHomeViewModel;
import id.anteraja.maa.viewmodel.MaaMainHomeViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.t;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.v;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: renamed from: id.anteraja.maa.view.ui.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0003\u0004\u000f\u0012\u0018\u0000 [2\u00020\u0001:\u0001[B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010?\u001a\u00020@H\u0002J\b\u0010A\u001a\u00020@H\u0002J\b\u0010B\u001a\u00020@H\u0002J\b\u0010C\u001a\u00020@H\u0002J\b\u0010D\u001a\u00020@H\u0002J\"\u0010E\u001a\u00020@2\u0006\u0010F\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020\u001c2\b\u0010H\u001a\u0004\u0018\u00010IH\u0016J&\u0010J\u001a\u0004\u0018\u00010K2\u0006\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010O2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\b\u0010R\u001a\u00020@H\u0016J\b\u0010S\u001a\u00020@H\u0016J\u001a\u0010T\u001a\u00020@2\u0006\u0010U\u001a\u00020K2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\b\u0010V\u001a\u00020@H\u0002J\u0010\u0010W\u001a\u00020@2\u0006\u0010X\u001a\u00020YH\u0002J\b\u0010Z\u001a\u00020@H\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010#\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001c8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010*\u001a\u00020+X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u000207X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0015\u0010<\u001a\u00020\u001c*\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006\\"}, d2 = {"Lid/anteraja/maa/view/ui/HomeRevampFragment;", "Landroidx/fragment/app/Fragment;", "()V", "HomeFeatureAdapterListener", "id/anteraja/maa/view/ui/HomeRevampFragment$HomeFeatureAdapterListener$1", "Lid/anteraja/maa/view/ui/HomeRevampFragment$HomeFeatureAdapterListener$1;", "binding", "Lid/anteraja/maa/databinding/FragmentMaaHomeRevampBinding;", "getBinding", "()Lid/anteraja/maa/databinding/FragmentMaaHomeRevampBinding;", "setBinding", "(Lid/anteraja/maa/databinding/FragmentMaaHomeRevampBinding;)V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "dialogListener", "id/anteraja/maa/view/ui/HomeRevampFragment$dialogListener$1", "Lid/anteraja/maa/view/ui/HomeRevampFragment$dialogListener$1;", "dialogListenerChangePassword", "id/anteraja/maa/view/ui/HomeRevampFragment$dialogListenerChangePassword$1", "Lid/anteraja/maa/view/ui/HomeRevampFragment$dialogListenerChangePassword$1;", "features", BuildConfig.FLAVOR, "Lid/anteraja/maa/model/HomeFeature;", "getFeatures", "()Ljava/util/List;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "status", BuildConfig.FLAVOR, "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "<set-?>", "updateState", "getUpdateState", "()I", "setUpdateState", "(I)V", "updateState$delegate", "Lkotlin/properties/ReadWriteProperty;", "viewModel", "Lid/anteraja/maa/viewmodel/MaaHomeViewModel;", "getViewModel", "()Lid/anteraja/maa/viewmodel/MaaHomeViewModel;", "setViewModel", "(Lid/anteraja/maa/viewmodel/MaaHomeViewModel;)V", "viewModelChangePassword", "Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "getViewModelChangePassword", "()Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "setViewModelChangePassword", "(Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;)V", "viewModelMainActivity", "Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;", "getViewModelMainActivity", "()Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;", "setViewModelMainActivity", "(Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;)V", "dp", "getDp", "(I)I", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "checkUpdateFinish", "doLogout", "initView", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onResume", "onViewCreated", "view", "requestPermission", "sendLogEvent", "event", BuildConfig.FLAVOR, "setSakuajaVisibility", "Companion", "app_release"}, k = 1, mv = {1, 1, 15})
public final class HomeRevampFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16962a = {t.a(new kotlin.jvm.internal.n(t.b(HomeRevampFragment.class), "updateState", "getUpdateState()I"))};
    public static final a f = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public id.anteraja.maa.b.p f16963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaHomeViewModel f16964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MaaChangePasswordViewModel f16965d;
    public MaaMainHomeViewModel e;
    private androidx.appcompat.app.c h;
    private FirebaseAnalytics i;
    private HashMap n;
    private final ReadWriteProperty g = Delegates.f17406a.a();
    private final List<HomeFeature> j = new ArrayList();
    private final r k = new r();
    private final q l = new q();
    private final b m = new b();

    private final void b(int i2) {
        this.g.a(this, f16962a[0], Integer.valueOf(i2));
    }

    private final void h() {
    }

    public void d() {
        HashMap map = this.n;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$s */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", BuildConfig.FLAVOR, "bundle", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class s extends Lambda implements Function2<String, Bundle, v> {
        s() {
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
            HomeRevampFragment.this.c().k();
        }
    }

    public final id.anteraja.maa.b.p a() {
        id.anteraja.maa.b.p pVar = this.f16963b;
        if (pVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return pVar;
    }

    public final MaaHomeViewModel b() {
        MaaHomeViewModel maaHomeViewModel = this.f16964c;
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

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lid/anteraja/maa/view/ui/HomeRevampFragment$Companion;", BuildConfig.FLAVOR, "()V", "APP_INSTALL_PATH", BuildConfig.FLAVOR, "FILE_BASE_PATH", "MIME_TYPE", "PERMISSION_REQUEST_STORAGE", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 1, 15})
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
        androidx.fragment.app.n childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.a((Object) childFragmentManager, "childFragmentManager");
        HomeRevampFragment homeRevampFragment = this;
        androidx.fragment.app.t.a(childFragmentManager, "submitDialog", homeRevampFragment, new s());
        HomeRevampFragment homeRevampFragment2 = this;
        ae aeVarA = new ah(homeRevampFragment2).a(MaaHomeViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…omeViewModel::class.java)");
        MaaHomeViewModel maaHomeViewModel = (MaaHomeViewModel) aeVarA;
        this.f16964c = maaHomeViewModel;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        UserPreferenceRepository.a aVar = UserPreferenceRepository.f16698a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        maaHomeViewModel.a(aVar.a(fVarRequireActivity));
        ae aeVarA2 = new ah(requireActivity()).a(MaaMainHomeViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA2, "ViewModelProvider(requir…omeViewModel::class.java)");
        this.e = (MaaMainHomeViewModel) aeVarA2;
        ae aeVarA3 = new ah(homeRevampFragment2).a(MaaChangePasswordViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA3, "ViewModelProvider(this).…ordViewModel::class.java)");
        this.f16965d = (MaaChangePasswordViewModel) aeVarA3;
        id.anteraja.maa.b.p pVarA = id.anteraja.maa.b.p.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) pVarA, "FragmentMaaHomeRevampBin…flater, container, false)");
        this.f16963b = pVarA;
        b(com.d.a.a.a.a("UPDATE_STATE", 0));
        MaaHomeViewModel maaHomeViewModel2 = this.f16964c;
        if (maaHomeViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel2.w().b(com.d.a.a.a.a("APK_URL", "https://anteraja.id"));
        MaaHomeViewModel maaHomeViewModel3 = this.f16964c;
        if (maaHomeViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel3.x().b(com.d.a.a.a.a("orderSettingVersion", "1"));
        MaaHomeViewModel maaHomeViewModel4 = this.f16964c;
        if (maaHomeViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel4.z().b(Integer.valueOf(com.d.a.a.a.a("ORDER_SETTING_STATE", 0)));
        MaaHomeViewModel maaHomeViewModel5 = this.f16964c;
        if (maaHomeViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel5.O();
        id.anteraja.maa.b.p pVar = this.f16963b;
        if (pVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaHomeViewModel maaHomeViewModel6 = this.f16964c;
        if (maaHomeViewModel6 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        pVar.a(maaHomeViewModel6);
        id.anteraja.maa.b.p pVar2 = this.f16963b;
        if (pVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        pVar2.a((androidx.lifecycle.p) homeRevampFragment);
        this.i = FirebaseAnalytics.getInstance(requireContext());
        e();
        f();
        id.anteraja.maa.b.p pVar3 = this.f16963b;
        if (pVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return pVar3.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        MaaMainHomeViewModel maaMainHomeViewModel = this.e;
        if (maaMainHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModelMainActivity");
        }
        maaMainHomeViewModel.k();
        super.onViewCreated(view, savedInstanceState);
    }

    private final void e() {
        MaaHomeViewModel maaHomeViewModel = this.f16964c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel.N();
        h();
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.h = uiHelper.b(fVarRequireActivity);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(requireActivity());
        flexboxLayoutManager.b(0);
        flexboxLayoutManager.f(1);
        flexboxLayoutManager.m(0);
        flexboxLayoutManager.n(0);
        com.d.a.a.a.a("IS_PICKUP_ENABLED", false);
        com.d.a.a.a.a("IS_DELIVERY_ENABLED", false);
        List listC = kotlin.collections.j.c(new HomeFeature(Integer.valueOf(R.mipmap.img_tarif_check), "Cek Ongkir"), new HomeFeature(Integer.valueOf(R.mipmap.img_truck), "Tracking"));
        MaaHomeViewModel maaHomeViewModel2 = this.f16964c;
        if (maaHomeViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        if (kotlin.jvm.internal.j.a((Object) maaHomeViewModel2.h().a(), (Object) true)) {
            listC.add(0, new HomeFeature(Integer.valueOf(R.mipmap.img_titip_pickup), "Titip Pickup"));
            id.anteraja.maa.b.p pVar = this.f16963b;
            if (pVar == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            ConstraintLayout constraintLayout = pVar.k;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clSumTitip");
            constraintLayout.setVisibility(0);
            id.anteraja.maa.b.p pVar2 = this.f16963b;
            if (pVar2 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            ConstraintLayout constraintLayout2 = pVar2.j;
            kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clSumSerahTp");
            constraintLayout2.setVisibility(0);
        } else {
            id.anteraja.maa.b.p pVar3 = this.f16963b;
            if (pVar3 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            ConstraintLayout constraintLayout3 = pVar3.k;
            kotlin.jvm.internal.j.a((Object) constraintLayout3, "binding.clSumTitip");
            constraintLayout3.setVisibility(8);
            id.anteraja.maa.b.p pVar4 = this.f16963b;
            if (pVar4 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            ConstraintLayout constraintLayout4 = pVar4.j;
            kotlin.jvm.internal.j.a((Object) constraintLayout4, "binding.clSumSerahTp");
            constraintLayout4.setVisibility(8);
        }
        MaaHomeViewModel maaHomeViewModel3 = this.f16964c;
        if (maaHomeViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        if (kotlin.jvm.internal.j.a((Object) maaHomeViewModel3.i().a(), (Object) true)) {
            listC.add(new HomeFeature(Integer.valueOf(R.mipmap.img_titip_delivery), "Delivery"));
        }
        id.anteraja.maa.b.p pVar5 = this.f16963b;
        if (pVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = pVar5.H;
        kotlin.jvm.internal.j.a((Object) recyclerView, "this");
        recyclerView.setLayoutManager(flexboxLayoutManager);
        recyclerView.setAdapter(new HomeFeatureAdapter(listC, this.m));
        id.anteraja.maa.b.p pVar6 = this.f16963b;
        if (pVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        pVar6.H.a(new FlexboxMarginDecoration(a(8), a(8)));
    }

    private final void f() {
        id.anteraja.maa.b.p pVar = this.f16963b;
        if (pVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        pVar.u.setOnClickListener(new c());
        id.anteraja.maa.b.p pVar2 = this.f16963b;
        if (pVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        pVar2.l.setOnClickListener(new d());
        id.anteraja.maa.b.p pVar3 = this.f16963b;
        if (pVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        pVar3.m.setOnClickListener(new e());
        id.anteraja.maa.b.p pVar4 = this.f16963b;
        if (pVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        pVar4.g.setOnClickListener(new f());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context contextRequireContext = HomeRevampFragment.this.requireContext();
            kotlin.jvm.internal.j.a((Object) contextRequireContext, "this.requireContext()");
            HomeRevampFragment.this.startActivity(w.b(contextRequireContext, NotificationActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            HomeRevampFragment.this.b().d(HomeRevampFragment.this.b().getL());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            HomeRevampFragment.this.b().d(HomeRevampFragment.this.b().getJ());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = HomeRevampFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            HomeRevampFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity, CommissionActivity.class));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                ConstraintLayout constraintLayout = HomeRevampFragment.this.a().g;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clSumCommission");
                constraintLayout.setVisibility(0);
            } else {
                ConstraintLayout constraintLayout2 = HomeRevampFragment.this.a().g;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clSumCommission");
                constraintLayout2.setVisibility(8);
            }
        }
    }

    private final void g() {
        MaaHomeViewModel maaHomeViewModel = this.f16964c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel.s().a(getViewLifecycleOwner(), new g());
        MaaHomeViewModel maaHomeViewModel2 = this.f16964c;
        if (maaHomeViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel2.H().a(getViewLifecycleOwner(), new i());
        MaaHomeViewModel maaHomeViewModel3 = this.f16964c;
        if (maaHomeViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel3.G().a(getViewLifecycleOwner(), new j());
        MaaHomeViewModel maaHomeViewModel4 = this.f16964c;
        if (maaHomeViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel4.J().a(getViewLifecycleOwner(), new k());
        MaaHomeViewModel maaHomeViewModel5 = this.f16964c;
        if (maaHomeViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel5.v().a(getViewLifecycleOwner(), new l());
        MaaHomeViewModel maaHomeViewModel6 = this.f16964c;
        if (maaHomeViewModel6 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel6.q().a(getViewLifecycleOwner(), new m());
        MaaHomeViewModel maaHomeViewModel7 = this.f16964c;
        if (maaHomeViewModel7 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel7.B().a(getViewLifecycleOwner(), new n());
        MaaHomeViewModel maaHomeViewModel8 = this.f16964c;
        if (maaHomeViewModel8 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel8.D().a(getViewLifecycleOwner(), new o());
        MaaMainHomeViewModel maaMainHomeViewModel = this.e;
        if (maaMainHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModelMainActivity");
        }
        maaMainHomeViewModel.f().a(getViewLifecycleOwner(), new p());
        MaaHomeViewModel maaHomeViewModel9 = this.f16964c;
        if (maaHomeViewModel9 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel9.C().a(requireActivity(), h.f16972a);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/NonFirebaseNotifDb;", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<List<? extends NonFirebaseNotifDb>> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<NonFirebaseNotifDb> list) {
            if (list == null || !HomeRevampFragment.this.b().K()) {
                return;
            }
            if (!list.isEmpty()) {
                HomeRevampFragment.this.b().I().b(list);
                HomeRevampFragment.this.b().c("SYNC");
            } else {
                HomeRevampFragment.this.b().c("INIT");
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<Integer> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            if (kotlin.jvm.internal.j.a(num.intValue(), 0) > 0) {
                FontTextView fontTextView = HomeRevampFragment.this.a().Q;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvNotifCount");
                fontTextView.setVisibility(0);
                FontTextView fontTextView2 = HomeRevampFragment.this.a().Q;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvNotifCount");
                fontTextView2.setText(String.valueOf(num.intValue()));
                ImageView imageView = HomeRevampFragment.this.a().v;
                kotlin.jvm.internal.j.a((Object) imageView, "binding.icPriority");
                imageView.setVisibility(8);
                return;
            }
            FontTextView fontTextView3 = HomeRevampFragment.this.a().Q;
            kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvNotifCount");
            fontTextView3.setVisibility(8);
            if (HomeRevampFragment.this.b().J().a() != null) {
                ImageView imageView2 = HomeRevampFragment.this.a().v;
                kotlin.jvm.internal.j.a((Object) imageView2, "binding.icPriority");
                imageView2.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/NonFirebaseNotifDetail;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements x<NonFirebaseNotifDetail> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(NonFirebaseNotifDetail nonFirebaseNotifDetail) {
            if (nonFirebaseNotifDetail != null) {
                Integer numA = HomeRevampFragment.this.b().G().a();
                if (numA == null) {
                    kotlin.jvm.internal.j.a();
                }
                if (kotlin.jvm.internal.j.a(numA.intValue(), 0) > 0) {
                    ImageView imageView = HomeRevampFragment.this.a().v;
                    kotlin.jvm.internal.j.a((Object) imageView, "binding.icPriority");
                    imageView.setVisibility(8);
                    return;
                } else {
                    ImageView imageView2 = HomeRevampFragment.this.a().v;
                    kotlin.jvm.internal.j.a((Object) imageView2, "binding.icPriority");
                    imageView2.setVisibility(0);
                    return;
                }
            }
            ImageView imageView3 = HomeRevampFragment.this.a().v;
            kotlin.jvm.internal.j.a((Object) imageView3, "binding.icPriority");
            imageView3.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements x<String> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = HomeRevampFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = HomeRevampFragment.this.b().v().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements x<Boolean> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                String c2 = HomeRevampFragment.this.b().getC();
                if (kotlin.jvm.internal.j.a((Object) c2, (Object) HomeRevampFragment.this.b().getL())) {
                    HomeRevampFragment.this.b().a((String) null);
                    Context contextRequireContext = HomeRevampFragment.this.requireContext();
                    kotlin.jvm.internal.j.a((Object) contextRequireContext, "this.requireContext()");
                    HomeRevampFragment.this.startActivity(w.b(contextRequireContext, NewClaimActivity.class));
                    return;
                }
                if (kotlin.jvm.internal.j.a((Object) c2, (Object) HomeRevampFragment.this.b().getJ())) {
                    HomeRevampFragment.this.b().a((String) null);
                    Context contextRequireContext2 = HomeRevampFragment.this.requireContext();
                    kotlin.jvm.internal.j.a((Object) contextRequireContext2, "this.requireContext()");
                    Intent intentB = w.b(contextRequireContext2, CreateOrderActivity.class);
                    intentB.putExtra("isAddressEnabled", HomeRevampFragment.this.b().getA());
                    HomeRevampFragment.this.startActivity(intentB);
                }
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements x<Boolean> {
        n() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (!bool.booleanValue() || HomeRevampFragment.this.b().A().a() == null) {
                return;
            }
            Intent intent = new Intent(HomeRevampFragment.this.getActivity(), (Class<?>) MaaTrackingActivity.class);
            intent.putExtra("awb", HomeRevampFragment.this.b().y().a());
            HomeRevampFragment.this.startActivity(intent);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$o */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements x<Boolean> {
        o() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool == null || bool.booleanValue()) {
                return;
            }
            androidx.fragment.app.f fVarRequireActivity = HomeRevampFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            HomeRevampFragment.this.startActivityForResult(w.c(fVarRequireActivity, MaaFirstChangePasswordActivity.class), 1016);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$p */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/UpdateInfo;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class p<T> implements x<UpdateInfo> {
        p() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(UpdateInfo updateInfo) {
            if (updateInfo != null) {
                androidx.fragment.app.f fVarRequireActivity = HomeRevampFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                androidx.fragment.app.f fVar = fVarRequireActivity;
                UpdateInfo updateInfoA = HomeRevampFragment.this.c().f().a();
                boolean forceUpdate = updateInfoA != null ? updateInfoA.getForceUpdate() : true;
                UpdateInfo updateInfoA2 = HomeRevampFragment.this.c().f().a();
                id.anteraja.maa.common.utils.m.a(fVar, forceUpdate, String.valueOf(updateInfoA2 != null ? updateInfoA2.getVersionName() : null), HomeRevampFragment.this.l);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 \u0005*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", "Lkotlin/Pair;", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<Pair<? extends Boolean, ? extends Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f16972a = new h();

        h() {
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
                com.d.a.a.a.b("LAST_VERSION", "2.2.2");
                com.d.a.a.a.b("JUST_FINISHED_UPDATE", false);
                CommonLib.f16471b.a().startActivity(intentB);
            }
        }
    }

    private final void i() {
        MaaHomeViewModel maaHomeViewModel = this.f16964c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        if (maaHomeViewModel.K() && com.d.a.a.a.a("JUST_FINISHED_UPDATE", false)) {
            j();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$r */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/view/ui/HomeRevampFragment$dialogListenerChangePassword$1", "Lid/anteraja/maa/common/utils/CustomChangePasswordDialogListener;", "onButtonYesClicked", BuildConfig.FLAVOR, "oldPassword", BuildConfig.FLAVOR, "newPassword", "newPasswordConfirm", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class r {
        r() {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$q */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/view/ui/HomeRevampFragment$dialogListener$1", "Lid/anteraja/maa/common/utils/UpdateVersionListener;", "onUpdateClicked", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class q implements UpdateVersionListener {
        q() {
        }

        @Override // id.anteraja.maa.common.utils.UpdateVersionListener
        public void a() {
            if (androidx.core.content.a.b(HomeRevampFragment.this.requireActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                HomeRevampFragment.this.k();
                return;
            }
            Bundle bundle = new Bundle();
            UpdateInfo updateInfoA = HomeRevampFragment.this.c().f().a();
            bundle.putString("UpdateUrl", updateInfoA != null ? updateInfoA.getDownloadUrl() : null);
            UpdateProgressDialogFragment updateProgressDialogFragment = new UpdateProgressDialogFragment();
            updateProgressDialogFragment.setArguments(bundle);
            updateProgressDialogFragment.a(HomeRevampFragment.this.getChildFragmentManager(), BuildConfig.FLAVOR);
        }
    }

    private final void j() {
        MaaHomeViewModel maaHomeViewModel = this.f16964c;
        if (maaHomeViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        if (androidx.core.content.a.b(requireActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1015);
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        if (requireActivity() instanceof MaaMainActivity) {
            androidx.fragment.app.f fVarRequireActivity = requireActivity();
            if (fVarRequireActivity == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.view.ui.MaaMainActivity");
            }
            if (((MaaMainActivity) fVarRequireActivity).b().o()) {
                MaaHomeViewModel maaHomeViewModel = this.f16964c;
                if (maaHomeViewModel == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaHomeViewModel.L();
            }
        }
        i();
        MaaHomeViewModel maaHomeViewModel2 = this.f16964c;
        if (maaHomeViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel2.A().b((ArrayList<MaaHistoryTracking>) null);
        MaaHomeViewModel maaHomeViewModel3 = this.f16964c;
        if (maaHomeViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel3.T();
        MaaHomeViewModel maaHomeViewModel4 = this.f16964c;
        if (maaHomeViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHomeViewModel4.M();
        g();
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1016) {
            MaaHomeViewModel maaHomeViewModel = this.f16964c;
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
        FirebaseAnalytics firebaseAnalytics = this.i;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a(str, new Bundle());
        }
    }

    public final int a(int i2) {
        Resources system = Resources.getSystem();
        kotlin.jvm.internal.j.a((Object) system, "Resources.getSystem()");
        return (int) (i2 * system.getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.b$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/view/ui/HomeRevampFragment$HomeFeatureAdapterListener$1", "Lid/anteraja/maa/view/adapter/HomeFeatureAdapter$HomeFeatureAdapterListener;", "onClickedListener", BuildConfig.FLAVOR, "item", "Lid/anteraja/maa/model/HomeFeature;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class b implements HomeFeatureAdapter.a {
        b() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // id.anteraja.maa.view.adapter.HomeFeatureAdapter.a
        public void a(HomeFeature homeFeature) {
            kotlin.jvm.internal.j.c(homeFeature, "item");
            String info = homeFeature.getInfo();
            switch (info.hashCode()) {
                case -1221239274:
                    if (info.equals("Titip Pickup")) {
                        TitipTypeBsdFragment titipTypeBsdFragment = new TitipTypeBsdFragment();
                        titipTypeBsdFragment.a(true);
                        androidx.fragment.app.f fVarRequireActivity = HomeRevampFragment.this.requireActivity();
                        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                        titipTypeBsdFragment.a(fVarRequireActivity.getSupportFragmentManager(), BuildConfig.FLAVOR);
                    }
                    break;
                case 53146467:
                    if (info.equals("Cek Ongkir")) {
                        HomeRevampFragment.this.a("check_rate_button_click");
                        androidx.fragment.app.f fVarRequireActivity2 = HomeRevampFragment.this.requireActivity();
                        kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
                        HomeRevampFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity2, MaaCekOngkirActivity.class));
                        Bundle bundle = new Bundle();
                        FirebaseAnalytics firebaseAnalytics = HomeRevampFragment.this.i;
                        if (firebaseAnalytics == null) {
                            kotlin.jvm.internal.j.a();
                        }
                        firebaseAnalytics.a("select_item", bundle);
                    }
                    break;
                case 888111124:
                    if (info.equals("Delivery")) {
                        DeliveryTypeBsdFragment deliveryTypeBsdFragment = new DeliveryTypeBsdFragment();
                        deliveryTypeBsdFragment.a(true);
                        androidx.fragment.app.f fVarRequireActivity3 = HomeRevampFragment.this.requireActivity();
                        kotlin.jvm.internal.j.a((Object) fVarRequireActivity3, "requireActivity()");
                        deliveryTypeBsdFragment.a(fVarRequireActivity3.getSupportFragmentManager(), BuildConfig.FLAVOR);
                    }
                    break;
                case 1335132887:
                    if (info.equals("Tracking")) {
                        androidx.fragment.app.f fVarRequireActivity4 = HomeRevampFragment.this.requireActivity();
                        kotlin.jvm.internal.j.a((Object) fVarRequireActivity4, "requireActivity()");
                        HomeRevampFragment.this.requireActivity().startActivity(w.b(fVarRequireActivity4, TrackingActivity.class));
                    }
                    break;
            }
        }
    }
}
