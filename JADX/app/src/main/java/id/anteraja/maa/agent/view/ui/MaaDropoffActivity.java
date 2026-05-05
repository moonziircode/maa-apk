package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.DropoffFeature;
import id.anteraja.maa.agent.view.adapter.DropoffOptionsAdapter;
import id.anteraja.maa.agent.view.ui.createorder.MaaCreateOrderActivity;
import id.anteraja.maa.agent.viewmodel.MaaDropoffActivityViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\u0012\u0010!\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\b\u0010$\u001a\u00020\u001eH\u0002J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006("}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDropoffActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffBinding;)V", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getMFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setMFirebaseAnalytics", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffActivityViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaDropoffActivityViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaDropoffActivityViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateList", "sendEventLog", "event", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.au f13480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaDropoffActivityViewModel f13481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f13482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DropoffOptionsAdapter f13483d;
    private FirebaseAnalytics e;

    public final id.anteraja.maa.agent.b.au a() {
        id.anteraja.maa.agent.b.au auVar = this.f13480a;
        if (auVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return auVar;
    }

    public final MaaDropoffActivityViewModel b() {
        MaaDropoffActivityViewModel maaDropoffActivityViewModel = this.f13481b;
        if (maaDropoffActivityViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffActivityViewModel;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.e = FirebaseAnalytics.getInstance(this);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDropoffActivityViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ityViewModel::class.java)");
        this.f13481b = (MaaDropoffActivityViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.C);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…out.activity_maa_dropoff)");
        this.f13480a = (id.anteraja.maa.agent.b.au) viewDataBindingA;
        e();
        f();
        c();
    }

    private final void c() {
        d();
        this.f13482c = new LinearLayoutManager(this);
        id.anteraja.maa.agent.b.au auVar = this.f13480a;
        if (auVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = auVar.f;
        LinearLayoutManager linearLayoutManager = this.f13482c;
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        DropoffOptionsAdapter dropoffOptionsAdapter = this.f13483d;
        if (dropoffOptionsAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(dropoffOptionsAdapter);
        DropoffFeature[] dropoffFeatureArr = new DropoffFeature[5];
        dropoffFeatureArr[0] = new DropoffFeature(0, b.e.h, "Task List", true);
        dropoffFeatureArr[1] = new DropoffFeature(1, b.e.o, "Cari Order", true);
        dropoffFeatureArr[2] = new DropoffFeature(2, b.e.n, "Scan Cari", true);
        dropoffFeatureArr[3] = new DropoffFeature(3, b.e.j, "Order Baru", true);
        int i = b.e.j;
        MaaDropoffActivityViewModel maaDropoffActivityViewModel = this.f13481b;
        if (maaDropoffActivityViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        dropoffFeatureArr[4] = new DropoffFeature(4, i, "Order Baru (Biza)", Boolean.parseBoolean(maaDropoffActivityViewModel.getL()));
        ArrayList arrayListD = kotlin.collections.j.d(dropoffFeatureArr);
        DropoffOptionsAdapter dropoffOptionsAdapter2 = this.f13483d;
        if (dropoffOptionsAdapter2 == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        dropoffOptionsAdapter2.a(arrayListD);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffActivity$populateList$1", "Lid/anteraja/maa/agent/view/adapter/DropoffOptionsAdapter$listListener;", "onClickedListener", BuildConfig.FLAVOR, "option", "Lid/anteraja/maa/agent/model/DropoffFeature;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements DropoffOptionsAdapter.e {
        d() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.DropoffOptionsAdapter.e
        public void a(DropoffFeature dropoffFeature) {
            kotlin.jvm.internal.j.c(dropoffFeature, "option");
            int id2 = dropoffFeature.getId();
            if (id2 == 0) {
                MaaDropoffActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(MaaDropoffActivity.this, MaaDropoffTasklistActivity.class));
                return;
            }
            if (id2 == 1) {
                MaaDropoffActivity.this.a("cari_order_click");
                MaaDropoffActivity.this.b().a(MaaDropoffActivity.this.b().getF12153c());
                return;
            }
            if (id2 == 2) {
                MaaDropoffActivity.this.b().a(MaaDropoffActivity.this.b().getF());
                return;
            }
            if (id2 == 3) {
                MaaDropoffActivity.this.a("create_order");
                MaaDropoffActivity.this.b().a(MaaDropoffActivity.this.b().getF12154d());
            } else {
                if (id2 != 4) {
                    return;
                }
                MaaDropoffActivity.this.a("create_order_platform");
                MaaDropoffActivity.this.b().a(MaaDropoffActivity.this.b().getE());
            }
        }
    }

    private final void d() {
        this.f13483d = new DropoffOptionsAdapter(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements androidx.lifecycle.x<String> {
        a() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaDropoffActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaDropoffActivity.this.b().j().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void e() {
        MaaDropoffActivityViewModel maaDropoffActivityViewModel = this.f13481b;
        if (maaDropoffActivityViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffActivityViewModel.j().a(this, new a());
        id.anteraja.maa.agent.b.au auVar = this.f13480a;
        if (auVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        auVar.f11251c.setOnClickListener(new b());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDropoffActivity.this.onBackPressed();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                String h = MaaDropoffActivity.this.b().getH();
                if (kotlin.jvm.internal.j.a((Object) h, (Object) MaaDropoffActivity.this.b().getF12153c())) {
                    MaaDropoffActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(MaaDropoffActivity.this, MaaDropoffCariOrderActivity.class));
                    return;
                }
                if (kotlin.jvm.internal.j.a((Object) h, (Object) MaaDropoffActivity.this.b().getF())) {
                    MaaDropoffActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(MaaDropoffActivity.this, DropoffScanCariActivity.class));
                } else if (kotlin.jvm.internal.j.a((Object) h, (Object) MaaDropoffActivity.this.b().getF12154d())) {
                    MaaDropoffActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(MaaDropoffActivity.this, MaaCreateOrderActivity.class));
                } else if (kotlin.jvm.internal.j.a((Object) h, (Object) MaaDropoffActivity.this.b().getE())) {
                    Intent intentB = id.anteraja.maa.common.utils.w.b(MaaDropoffActivity.this, MaaCreateOrderActivity.class);
                    intentB.putExtra("MAA_MAA", true);
                    MaaDropoffActivity.this.startActivity(intentB);
                }
            }
        }
    }

    private final void f() {
        MaaDropoffActivityViewModel maaDropoffActivityViewModel = this.f13481b;
        if (maaDropoffActivityViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffActivityViewModel.h().a(this, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        FirebaseAnalytics firebaseAnalytics;
        if (kotlin.jvm.internal.j.a((Object) str, (Object) "create_order")) {
            Bundle bundle = new Bundle();
            FirebaseAnalytics firebaseAnalytics2 = this.e;
            if (firebaseAnalytics2 != null) {
                firebaseAnalytics2.a("create_order", bundle);
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.j.a((Object) str, (Object) "cari_order_click") || (firebaseAnalytics = this.e) == null) {
            return;
        }
        firebaseAnalytics.a("cari_order_click", new Bundle());
    }
}
