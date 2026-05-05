package id.anteraja.maa.view.ui;

import android.app.Activity;
import android.app.DownloadManager;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.x;
import com.google.android.gms.j.l;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.model.response.MaaEnableTransactionResp;
import id.anteraja.maa.agent.model.response.UpdateInfo;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.agent.view.ui.ClaimOrderScanActivity;
import id.anteraja.maa.agent.view.ui.MaaCompleteOrderScanRevampActivity;
import id.anteraja.maa.agent.view.ui.MaaLoginActivity;
import id.anteraja.maa.agent.view.ui.TasklistFragment;
import id.anteraja.maa.agent.view.ui.claimbulky.ClaimBulkyActivity;
import id.anteraja.maa.app.App;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.model.MaaService;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogScanListener;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.LocaleHelper;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.m;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.service.MaaDownloadCompleteReceiver;
import id.anteraja.maa.viewmodel.MaaMainHomeViewModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.text.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\n\u0018\u0000 @2\u00020\u0001:\u0001@B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020'H\u0002J\b\u0010)\u001a\u00020'H\u0002J\b\u0010*\u001a\u00020'H\u0002J\b\u0010+\u001a\u00020'H\u0016J\u0012\u0010,\u001a\u00020'2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\b\u0010/\u001a\u00020'H\u0014J-\u00100\u001a\u00020'2\u0006\u00101\u001a\u0002022\u000e\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u000205042\u0006\u00106\u001a\u000207H\u0016¢\u0006\u0002\u00108J\u0010\u00109\u001a\u00020'2\u0006\u0010:\u001a\u000205H\u0002J\b\u0010;\u001a\u00020'H\u0002J\u000e\u0010<\u001a\u00020'2\u0006\u0010=\u001a\u00020>J\u0006\u0010?\u001a\u00020'R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006A"}, d2 = {"Lid/anteraja/maa/view/ui/MaaMainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/databinding/ActivityMainRevampBinding;", "getBinding", "()Lid/anteraja/maa/databinding/ActivityMainRevampBinding;", "setBinding", "(Lid/anteraja/maa/databinding/ActivityMainRevampBinding;)V", "dialogListener", "id/anteraja/maa/view/ui/MaaMainActivity$dialogListener$1", "Lid/anteraja/maa/view/ui/MaaMainActivity$dialogListener$1;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "mOnNavigationItemSelectedListener", "Lcom/google/android/material/bottomnavigation/BottomNavigationView$OnNavigationItemSelectedListener;", "mainHomeViewModel", "Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;", "getMainHomeViewModel", "()Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;", "setMainHomeViewModel", "(Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;)V", "partnerType", "Lid/anteraja/maa/db/service/model/Partner;", "getPartnerType", "()Lid/anteraja/maa/db/service/model/Partner;", "setPartnerType", "(Lid/anteraja/maa/db/service/model/Partner;)V", "scanDialogListener", "Lid/anteraja/maa/common/utils/CustomDialogScanListener;", "getScanDialogListener", "()Lid/anteraja/maa/common/utils/CustomDialogScanListener;", "userType", "Lid/anteraja/maa/db/service/model/MaaUser;", "getUserType", "()Lid/anteraja/maa/db/service/model/MaaUser;", "setUserType", "(Lid/anteraja/maa/db/service/model/MaaUser;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "createDialogScanOption", "initScheduler", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "sendLogEvent", "event", "showCancelDialog", "viewFragment", "fragment", "Landroidx/fragment/app/Fragment;", "viewHomeScreen", "Companion", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaMainActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static androidx.appcompat.app.c f16899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f16900d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.b.i f16901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaMainHomeViewModel f16902b;
    private Partner e;
    private MaaUser f;
    private FirebaseAnalytics g;
    private final CustomDialogScanListener h = new g();
    private final BottomNavigationView.b i = new e();
    private final d j = new d();

    public final id.anteraja.maa.b.i a() {
        id.anteraja.maa.b.i iVar = this.f16901a;
        if (iVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return iVar;
    }

    public final MaaMainHomeViewModel b() {
        MaaMainHomeViewModel maaMainHomeViewModel = this.f16902b;
        if (maaMainHomeViewModel == null) {
            kotlin.jvm.internal.j.b("mainHomeViewModel");
        }
        return maaMainHomeViewModel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Partner getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final MaaUser getF() {
        return this.f;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lid/anteraja/maa/view/ui/MaaMainActivity$Companion;", BuildConfig.FLAVOR, "()V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Partner partnerA;
        super.onCreate(savedInstanceState);
        MaaMainActivity maaMainActivity = this;
        new LocaleHelper().a(maaMainActivity);
        MaaMainActivity maaMainActivity2 = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaMainActivity2, R.layout.activity_main_revamp);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…out.activity_main_revamp)");
        this.f16901a = (id.anteraja.maa.b.i) viewDataBindingA;
        ae aeVarA = new ah(this).a(MaaMainHomeViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…omeViewModel::class.java)");
        MaaMainHomeViewModel maaMainHomeViewModel = (MaaMainHomeViewModel) aeVarA;
        this.f16902b = maaMainHomeViewModel;
        if (maaMainHomeViewModel == null) {
            kotlin.jvm.internal.j.b("mainHomeViewModel");
        }
        maaMainHomeViewModel.m();
        LiveData<Partner> liveDataE = MaaLoginUserUtil.f12718d.e();
        if (liveDataE == null || (partnerA = liveDataE.a()) == null) {
            partnerA = null;
        }
        this.e = partnerA;
        if (kotlin.jvm.internal.j.a((Object) (partnerA != null ? partnerA.getCode() : null), (Object) "REKAN_OUTLET")) {
            LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
            this.f = liveDataD != null ? liveDataD.a() : null;
        }
        e();
        FirebaseMessaging firebaseMessagingA = FirebaseMessaging.a();
        kotlin.jvm.internal.j.a((Object) firebaseMessagingA, "FirebaseMessaging.getInstance()");
        firebaseMessagingA.c().a(f.f16907a);
        this.g = FirebaseAnalytics.getInstance(maaMainActivity);
        f16899c = UiHelper.f16652a.b(maaMainActivity2);
        f();
        g();
        MaaMainHomeViewModel maaMainHomeViewModel2 = this.f16902b;
        if (maaMainHomeViewModel2 == null) {
            kotlin.jvm.internal.j.b("mainHomeViewModel");
        }
        if (!maaMainHomeViewModel2.o()) {
            startActivity(new Intent(maaMainActivity, (Class<?>) MaaLoginActivity.class));
        } else {
            Partner partner = this.e;
            String code = partner != null ? partner.getCode() : null;
            if (code != null && code.hashCode() == -1558241561 && code.equals("REKAN_OUTLET")) {
                MaaMainHomeViewModel maaMainHomeViewModel3 = this.f16902b;
                if (maaMainHomeViewModel3 == null) {
                    kotlin.jvm.internal.j.b("mainHomeViewModel");
                }
                maaMainHomeViewModel3.l();
            }
            String stringExtra = getIntent().getStringExtra("actionTo");
            if (stringExtra != null && stringExtra.hashCode() == -1179029275 && stringExtra.equals("notifikasi")) {
                startActivity(new Intent(maaMainActivity, (Class<?>) MaaNotificationActivity.class));
            }
        }
        registerReceiver(new MaaDownloadCompleteReceiver(), new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        id.anteraja.maa.b.i iVar = this.f16901a;
        if (iVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        BottomNavigationView bottomNavigationView = iVar.f16425d;
        kotlin.jvm.internal.j.a((Object) bottomNavigationView, "binding.bottomNav");
        bottomNavigationView.setBackground((Drawable) null);
        if (getIntent().getBooleanExtra("openTasklist", false)) {
            Bundle bundle = new Bundle();
            MaaMainHomeViewModel maaMainHomeViewModel4 = this.f16902b;
            if (maaMainHomeViewModel4 == null) {
                kotlin.jvm.internal.j.b("mainHomeViewModel");
            }
            ArrayList<MaaService> arrayListA = maaMainHomeViewModel4.h().a();
            if (arrayListA == null) {
                arrayListA = kotlin.collections.j.d(new MaaService("ND", "Next Day"), new MaaService("REG", "Regular"), new MaaService("SDS", "Same Day (SDS)"), new MaaService("SD", "Same Day (SD)"), new MaaService("ECO", "Economic"));
            }
            bundle.putParcelableArrayList("ServiceList", arrayListA);
            bundle.putString("orderType", getIntent().getStringExtra("orderType"));
            bundle.putInt("subType", getIntent().getIntExtra("subType", 0));
            bundle.putString("msg", getIntent().getStringExtra("msg"));
            TasklistFragment tasklistFragment = new TasklistFragment();
            tasklistFragment.setArguments(bundle);
            id.anteraja.maa.b.i iVar2 = this.f16901a;
            if (iVar2 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            BottomNavigationView bottomNavigationView2 = iVar2.f16425d;
            kotlin.jvm.internal.j.a((Object) bottomNavigationView2, "binding.bottomNav");
            bottomNavigationView2.setSelectedItemId(R.id.item_nav_tasklist);
            a(tasklistFragment);
        }
        MaaMainHomeViewModel maaMainHomeViewModel5 = this.f16902b;
        if (maaMainHomeViewModel5 == null) {
            kotlin.jvm.internal.j.b("mainHomeViewModel");
        }
        maaMainHomeViewModel5.a(false);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "task", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onComplete"}, k = 3, mv = {1, 1, 15})
    static final class f<TResult> implements com.google.android.gms.j.f<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f16907a = new f();

        f() {
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(l<String> lVar) {
            kotlin.jvm.internal.j.c(lVar, "task");
            if (lVar.b()) {
                App.f16397c.b().edit().putString("pushToken", lVar.d()).apply();
                com.d.a.a.a.a("pushToken");
            }
        }
    }

    private final void f() {
        MaaMainHomeViewModel maaMainHomeViewModel = this.f16902b;
        if (maaMainHomeViewModel == null) {
            kotlin.jvm.internal.j.b("mainHomeViewModel");
        }
        MaaMainActivity maaMainActivity = this;
        maaMainHomeViewModel.i().a(maaMainActivity, new b());
        MaaMainHomeViewModel maaMainHomeViewModel2 = this.f16902b;
        if (maaMainHomeViewModel2 == null) {
            kotlin.jvm.internal.j.b("mainHomeViewModel");
        }
        maaMainHomeViewModel2.g().a(maaMainActivity, new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResp;", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements x<MaaEnableTransactionResp> {
        b() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaEnableTransactionResp maaEnableTransactionResp) {
            String claimBulkyEnabled;
            if (maaEnableTransactionResp == null || !MaaMainActivity.this.b().getP()) {
                return;
            }
            MaaUser f = MaaMainActivity.this.getF();
            if (f == null || (claimBulkyEnabled = f.getClaimBulkyEnabled()) == null || !Boolean.parseBoolean(claimBulkyEnabled)) {
                MaaMainActivity.this.h();
            } else {
                MaaMainActivity.this.a("scan_to_claim_ecommerce");
                MaaMainActivity.this.startActivity(w.b(MaaMainActivity.this, ClaimBulkyActivity.class));
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements x<String> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || n.a((CharSequence) str2)) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaMainActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    private final void g() {
        id.anteraja.maa.b.i iVar = this.f16901a;
        if (iVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        iVar.f16425d.setOnNavigationItemSelectedListener(this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        String string = getString(R.string.maa_msg_confirm_delivery);
        kotlin.jvm.internal.j.a((Object) string, "getString(id.anteraja.ma…maa_msg_confirm_delivery)");
        String string2 = CommonLib.f16471b.a().getString(R.string.maa_label_complete_order);
        kotlin.jvm.internal.j.a((Object) string2, "CommonLib.mContext.getSt…maa_label_complete_order)");
        String string3 = CommonLib.f16471b.a().getString(R.string.maa_label_scan_claim_order);
        kotlin.jvm.internal.j.a((Object) string3, "CommonLib.mContext.getSt…a_label_scan_claim_order)");
        m.a((Activity) this, true, (CharSequence) string, string2, string3, true, this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/view/ui/MaaMainActivity$scanDialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogScanListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements CustomDialogScanListener {
        g() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogScanListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.NO) {
                MaaMainActivity.this.a("scan_to_claim_click");
                if (MaaMainActivity.this.b().n()) {
                    MaaMainActivity.this.startActivity(w.b(MaaMainActivity.this, ClaimOrderScanActivity.class));
                    return;
                }
                return;
            }
            MaaMainActivity.this.a("scan_to_serah_click");
            MaaMainActivity.this.startActivity(w.b(MaaMainActivity.this, MaaCompleteOrderScanRevampActivity.class));
        }
    }

    public final void a(androidx.fragment.app.e eVar) {
        kotlin.jvm.internal.j.c(eVar, "fragment");
        getSupportFragmentManager().a().b(R.id.flContent, eVar, eVar.getClass().getSimpleName()).b();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        Object systemService = getSystemService("notification");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        ((NotificationManager) systemService).cancelAll();
        MaaMainHomeViewModel maaMainHomeViewModel = this.f16902b;
        if (maaMainHomeViewModel == null) {
            kotlin.jvm.internal.j.b("mainHomeViewModel");
        }
        if (maaMainHomeViewModel.c().a() != null) {
            try {
                MaaMainHomeViewModel maaMainHomeViewModel2 = this.f16902b;
                if (maaMainHomeViewModel2 == null) {
                    kotlin.jvm.internal.j.b("mainHomeViewModel");
                }
                unregisterReceiver(maaMainHomeViewModel2.b().a());
            } catch (Exception unused) {
                d.a.a.a("TimberLog").c("Failed to Unregister Download Complete Receiver", new Object[0]);
            }
            MaaMainHomeViewModel maaMainHomeViewModel3 = this.f16902b;
            if (maaMainHomeViewModel3 == null) {
                kotlin.jvm.internal.j.b("mainHomeViewModel");
            }
            DownloadManager downloadManagerA = maaMainHomeViewModel3.c().a();
            if (downloadManagerA == null) {
                kotlin.jvm.internal.j.a();
            }
            DownloadManager downloadManager = downloadManagerA;
            long[] jArr = new long[1];
            MaaMainHomeViewModel maaMainHomeViewModel4 = this.f16902b;
            if (maaMainHomeViewModel4 == null) {
                kotlin.jvm.internal.j.b("mainHomeViewModel");
            }
            Long lA = maaMainHomeViewModel4.e().a();
            if (lA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) lA, "mainHomeViewModel.downloadId.value!!");
            jArr[0] = lA.longValue();
            downloadManager.remove(jArr);
            com.d.a.a.a.b("IS_DOWNLOADING", false);
        }
        super.onDestroy();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "item", "Landroid/view/MenuItem;", "onNavigationItemSelected"}, k = 3, mv = {1, 1, 15})
    static final class e implements BottomNavigationView.b {
        e() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
        @Override // com.google.android.material.bottomnavigation.BottomNavigationView.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean a(android.view.MenuItem r7) {
            /*
                Method dump skipped, instruction units count: 266
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.view.ui.MaaMainActivity.e.a(android.view.MenuItem):boolean");
        }
    }

    public final void e() {
        Partner partner = this.e;
        String code = partner != null ? partner.getCode() : null;
        if (code != null) {
            int iHashCode = code.hashCode();
            if (iHashCode != -1558241561) {
                if (iHashCode == -1462189506 && code.equals("REKAN_SATRIA")) {
                    a(new MaaHomeRsaFragment());
                    return;
                }
            } else if (code.equals("REKAN_OUTLET")) {
                a(new HomeRevampFragment());
                return;
            }
        }
        a(new HomeRevampFragment());
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        id.anteraja.maa.b.i iVar = this.f16901a;
        if (iVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        BottomNavigationView bottomNavigationView = iVar.f16425d;
        kotlin.jvm.internal.j.a((Object) bottomNavigationView, "binding.bottomNav");
        if (bottomNavigationView.getSelectedItemId() != R.id.item_nav_home) {
            id.anteraja.maa.b.i iVar2 = this.f16901a;
            if (iVar2 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            BottomNavigationView bottomNavigationView2 = iVar2.f16425d;
            kotlin.jvm.internal.j.a((Object) bottomNavigationView2, "binding.bottomNav");
            MenuItem menuItemFindItem = bottomNavigationView2.getMenu().findItem(R.id.item_nav_home);
            kotlin.jvm.internal.j.a((Object) menuItemFindItem, "binding.bottomNav.menu.f…dItem(R.id.item_nav_home)");
            menuItemFindItem.setChecked(true);
            a(new HomeRevampFragment());
            return;
        }
        if (com.d.a.a.a.a("IS_DOWNLOADING", false)) {
            i();
        } else {
            super.onBackPressed();
        }
    }

    private final void i() {
        String string = getString(R.string.maa_btn_yes);
        kotlin.jvm.internal.j.a((Object) string, "getString(id.anteraja.ma…ent.R.string.maa_btn_yes)");
        m.a((Activity) this, true, (CharSequence) "Konfirmasi", (CharSequence) "Keluar aplikasi akan menghentikan proses download, Lanjutkan?", (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, (CustomNoIconDialogListener) this.j);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/view/ui/MaaMainActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements CustomNoIconDialogListener {
        d() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                com.d.a.a.a.b("IS_DOWNLOADING", false);
                MaaMainActivity.this.onBackPressed();
            }
            Button button2 = Button.NO;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        FirebaseAnalytics firebaseAnalytics;
        if (kotlin.jvm.internal.j.a((Object) str, (Object) "scan_to_claim_click")) {
            FirebaseAnalytics firebaseAnalytics2 = this.g;
            if (firebaseAnalytics2 != null) {
                firebaseAnalytics2.a("scan_to_claim_click", new Bundle());
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.j.a((Object) str, (Object) "scan_to_serah_click") || (firebaseAnalytics = this.g) == null) {
            return;
        }
        firebaseAnalytics.a("scan_to_serah_click", new Bundle());
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1015) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                Bundle bundle = new Bundle();
                MaaMainHomeViewModel maaMainHomeViewModel = this.f16902b;
                if (maaMainHomeViewModel == null) {
                    kotlin.jvm.internal.j.b("mainHomeViewModel");
                }
                UpdateInfo updateInfoA = maaMainHomeViewModel.f().a();
                bundle.putString("UpdateUrl", updateInfoA != null ? updateInfoA.getDownloadUrl() : null);
                UpdateProgressDialogFragment updateProgressDialogFragment = new UpdateProgressDialogFragment();
                updateProgressDialogFragment.setArguments(bundle);
                updateProgressDialogFragment.a(getSupportFragmentManager(), (String) null);
            }
        }
    }
}
