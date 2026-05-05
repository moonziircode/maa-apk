package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.adapter.MaaCariOrderAdapter;
import id.anteraja.maa.agent.viewmodel.MaaDropoffCariViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0005\n\u0013\u0016\u001b\u001e\u0018\u0000 .2\u00020\u0001:\u0001.B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020#H\u0002J\b\u0010&\u001a\u00020#H\u0002J\u0012\u0010'\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010)H\u0014J\b\u0010*\u001a\u00020#H\u0002J\b\u0010+\u001a\u00020#H\u0002J\b\u0010,\u001a\u00020#H\u0002J\b\u0010-\u001a\u00020#H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffCariOrderBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffCariOrderBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffCariOrderBinding;)V", "coverageListener", "id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$coverageListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$coverageListener$1;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$dialogListener$1;", "listener", "id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$listener$1;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "rejectedListener", "id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$rejectedListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$rejectedListener$1;", "retryListener", "id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$retryListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$retryListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffCariViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "getDataFromIntent", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "sendEventLog", "showDialog", "showDialogInfo", "showDialogRetrySearch", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffCariOrderActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13488c = new a(null);
    private static MaaCariOrderAdapter k;
    private static MaaTask l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.aw f13489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.app.c f13490b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaDropoffCariViewModel f13491d;
    private FirebaseAnalytics e;
    private final k f = new k();
    private final m g = new m();
    private final l h = new l();
    private final i i = new i();
    private final j j = new j();

    public static final /* synthetic */ MaaDropoffCariViewModel a(MaaDropoffCariOrderActivity maaDropoffCariOrderActivity) {
        MaaDropoffCariViewModel maaDropoffCariViewModel = maaDropoffCariOrderActivity.f13491d;
        if (maaDropoffCariViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffCariViewModel;
    }

    public final id.anteraja.maa.agent.b.aw a() {
        id.anteraja.maa.agent.b.aw awVar = this.f13489a;
        if (awVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return awVar;
    }

    public final androidx.appcompat.app.c b() {
        androidx.appcompat.app.c cVar = this.f13490b;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$Companion;", BuildConfig.FLAVOR, "()V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter;", "selectedTask", "Lid/anteraja/maa/agent/model/MaaTask;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MaaDropoffCariOrderActivity maaDropoffCariOrderActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaDropoffCariOrderActivity, b.g.D, (androidx.databinding.d) null);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…dropoff_cari_order, null)");
        this.f13489a = (id.anteraja.maa.agent.b.aw) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDropoffCariViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ariViewModel::class.java)");
        this.f13491d = (MaaDropoffCariViewModel) aeVarA;
        this.e = FirebaseAnalytics.getInstance(this);
        e();
        f();
        g();
        h();
        this.f13490b = UiHelper.f16652a.a(maaDropoffCariOrderActivity, "Mohon Tunggu", "Request Anda sedang diproses");
    }

    private final void e() {
        k = new MaaCariOrderAdapter(new ArrayList(), this.f);
        id.anteraja.maa.agent.b.aw awVar = this.f13489a;
        if (awVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = awVar.g;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        MaaCariOrderAdapter maaCariOrderAdapter = k;
        if (maaCariOrderAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(maaCariOrderAdapter);
        id.anteraja.maa.agent.b.aw awVar2 = this.f13489a;
        if (awVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        awVar2.e.a();
        id.anteraja.maa.agent.b.aw awVar3 = this.f13489a;
        if (awVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        awVar3.e.setIconifiedByDefault(false);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDropoffCariOrderActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaDropoffCariOrderActivity.this);
        }
    }

    private final void f() {
        id.anteraja.maa.agent.b.aw awVar = this.f13489a;
        if (awVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        awVar.f11253c.setOnClickListener(new b());
        id.anteraja.maa.agent.b.aw awVar2 = this.f13489a;
        if (awVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        awVar2.e.setOnQueryTextListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$bindViewEvent$2", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c implements SearchView.b {
        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            return false;
        }

        c() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            SearchView searchView = MaaDropoffCariOrderActivity.this.a().e;
            kotlin.jvm.internal.j.a((Object) searchView, "binding.etPhoneNo");
            CharSequence query = searchView.getQuery();
            if (!(query == null || query.length() == 0)) {
                MaaDropoffCariViewModel maaDropoffCariViewModelA = MaaDropoffCariOrderActivity.a(MaaDropoffCariOrderActivity.this);
                SearchView searchView2 = MaaDropoffCariOrderActivity.this.a().e;
                kotlin.jvm.internal.j.a((Object) searchView2, "binding.etPhoneNo");
                maaDropoffCariViewModelA.a(searchView2.getQuery().toString());
                MaaDropoffCariOrderActivity.a(MaaDropoffCariOrderActivity.this).i();
                UiHelper.f16652a.a((Activity) MaaDropoffCariOrderActivity.this);
            } else {
                UiHelper uiHelper = UiHelper.f16652a;
                ConstraintLayout constraintLayout = MaaDropoffCariOrderActivity.this.a().h;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.toolbar");
                uiHelper.a(constraintLayout, "Input masih kosong");
            }
            return true;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<String> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaDropoffCariOrderActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaDropoffCariOrderActivity.a(MaaDropoffCariOrderActivity.this).f().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void g() {
        MaaDropoffCariViewModel maaDropoffCariViewModel = this.f13491d;
        if (maaDropoffCariViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaDropoffCariOrderActivity maaDropoffCariOrderActivity = this;
        maaDropoffCariViewModel.f().a(maaDropoffCariOrderActivity, new d());
        MaaDropoffCariViewModel maaDropoffCariViewModel2 = this.f13491d;
        if (maaDropoffCariViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffCariViewModel2.g().a(maaDropoffCariOrderActivity, new e());
        MaaDropoffCariViewModel maaDropoffCariViewModel3 = this.f13491d;
        if (maaDropoffCariViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffCariViewModel3.b().a(maaDropoffCariOrderActivity, new f());
        MaaDropoffCariViewModel maaDropoffCariViewModel4 = this.f13491d;
        if (maaDropoffCariViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffCariViewModel4.h().a(maaDropoffCariOrderActivity, new g());
        MaaDropoffCariViewModel maaDropoffCariViewModel5 = this.f13491d;
        if (maaDropoffCariViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffCariViewModel5.c().a(maaDropoffCariOrderActivity, new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<String> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaDropoffCariOrderActivity.this.j();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<ArrayList<MaaTask>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaTask> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                FontTextView fontTextView = MaaDropoffCariOrderActivity.this.a().i;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(8);
                RecyclerView recyclerView = MaaDropoffCariOrderActivity.this.a().g;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvOrderList");
                recyclerView.setVisibility(0);
                MaaCariOrderAdapter maaCariOrderAdapter = MaaDropoffCariOrderActivity.k;
                if (maaCariOrderAdapter == null) {
                    kotlin.jvm.internal.j.b("listAdapter");
                }
                maaCariOrderAdapter.a(arrayList);
                return;
            }
            FontTextView fontTextView2 = MaaDropoffCariOrderActivity.this.a().i;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
            fontTextView2.setVisibility(0);
            RecyclerView recyclerView2 = MaaDropoffCariOrderActivity.this.a().g;
            kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvOrderList");
            recyclerView2.setVisibility(8);
            MaaCariOrderAdapter maaCariOrderAdapter2 = MaaDropoffCariOrderActivity.k;
            if (maaCariOrderAdapter2 == null) {
                kotlin.jvm.internal.j.b("listAdapter");
            }
            maaCariOrderAdapter2.a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                MaaDropoffCariOrderActivity.this.a().e.a((CharSequence) str, false);
                MaaDropoffCariOrderActivity.a(MaaDropoffCariOrderActivity.this).i();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Integer> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            if (num != null && num.intValue() == 1) {
                if (MaaDropoffCariOrderActivity.this.b().isShowing()) {
                    return;
                }
                MaaDropoffCariOrderActivity.this.b().show();
            } else if (num != null && num.intValue() == 0 && kotlin.jvm.internal.j.a((Object) MaaDropoffCariOrderActivity.a(MaaDropoffCariOrderActivity.this).e().a(), (Object) false)) {
                MaaDropoffCariOrderActivity.this.b().dismiss();
                MaaDropoffCariOrderActivity.this.i();
            } else {
                MaaDropoffCariOrderActivity.this.b().dismiss();
            }
        }
    }

    private final void h() {
        String stringExtra = getIntent().getStringExtra("code");
        String str = stringExtra;
        if (str == null || str.length() == 0) {
            return;
        }
        id.anteraja.maa.agent.b.aw awVar = this.f13489a;
        if (awVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        awVar.e.a((CharSequence) str, false);
        MaaDropoffCariViewModel maaDropoffCariViewModel = this.f13491d;
        if (maaDropoffCariViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffCariViewModel.a(stringExtra);
        MaaDropoffCariViewModel maaDropoffCariViewModel2 = this.f13491d;
        if (maaDropoffCariViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffCariViewModel2.i();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$listener$1", "Lid/anteraja/maa/agent/view/adapter/MaaCariOrderAdapter$SearchListListener;", "onClaimClickedListener", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/MaaTask;", "onTaskListClickedListener", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements MaaCariOrderAdapter.b {
        k() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaCariOrderAdapter.b
        public void a(MaaTask maaTask) {
            kotlin.jvm.internal.j.c(maaTask, "task");
            MaaDropoffCariOrderActivity.l = maaTask;
            MaaDropoffCariViewModel maaDropoffCariViewModelA = MaaDropoffCariOrderActivity.a(MaaDropoffCariOrderActivity.this);
            MaaTask maaTask2 = MaaDropoffCariOrderActivity.l;
            if (maaTask2 == null) {
                kotlin.jvm.internal.j.b("selectedTask");
            }
            maaDropoffCariViewModelA.a(maaTask2);
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaCariOrderAdapter.b
        public void a() {
            MaaDropoffCariOrderActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(MaaDropoffCariOrderActivity.this, MaaDropoffTasklistActivity.class));
            MaaDropoffCariOrderActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        id.anteraja.maa.common.utils.m.a((Activity) this, false, (CharSequence) BuildConfig.FLAVOR, (CharSequence) "Maaf\n Request anda tidak ditemukan", "Coba Ulang", BuildConfig.FLAVOR, true, (CustomNoIconDialogListener) this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        MaaDropoffCariOrderActivity maaDropoffCariOrderActivity = this;
        MaaDropoffCariViewModel maaDropoffCariViewModel = this.f13491d;
        if (maaDropoffCariViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        id.anteraja.maa.common.utils.m.a((Activity) maaDropoffCariOrderActivity, false, (CharSequence) str, (CharSequence) String.valueOf(maaDropoffCariViewModel.g().a()), "Tutup", BuildConfig.FLAVOR, true, (CustomNoIconDialogListener) this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$retryListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements CustomNoIconDialogListener {
        m() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaDropoffCariOrderActivity.a(MaaDropoffCariOrderActivity.this).i();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$rejectedListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomNoIconDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaDropoffCariOrderActivity.a(MaaDropoffCariOrderActivity.this).g().b((String) null);
                MaaDropoffCariOrderActivity.a(MaaDropoffCariOrderActivity.this).i();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$coverageListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements CustomDialogListener {
        i() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            Button button2 = Button.YES;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCariOrderActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaDropoffCariViewModel maaDropoffCariViewModelA = MaaDropoffCariOrderActivity.a(MaaDropoffCariOrderActivity.this);
                MaaTask maaTask = MaaDropoffCariOrderActivity.l;
                if (maaTask == null) {
                    kotlin.jvm.internal.j.b("selectedTask");
                }
                maaDropoffCariViewModelA.a(maaTask);
            }
        }
    }
}
