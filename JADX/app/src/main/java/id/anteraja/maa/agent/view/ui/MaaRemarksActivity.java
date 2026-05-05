package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.cz;
import id.anteraja.maa.agent.model.MaaRemarks;
import id.anteraja.maa.agent.view.adapter.MaaRemarksListAdapter;
import id.anteraja.maa.agent.viewmodel.MaaRemarksViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\u000e\u0013\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u001cH\u0002J\u0012\u0010\u001f\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\u001cH\u0002J\b\u0010#\u001a\u00020\u001cH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006$"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaRemarksActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaRemarksBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaRemarksBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaRemarksBinding;)V", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "remarksAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter;", "remarksListener", "id/anteraja/maa/agent/view/ui/MaaRemarksActivity$remarksListener$1", "Lid/anteraja/maa/agent/view/ui/MaaRemarksActivity$remarksListener$1;", "taskCode", BuildConfig.FLAVOR, "textWatcher", "id/anteraja/maa/agent/view/ui/MaaRemarksActivity$textWatcher$1", "Lid/anteraja/maa/agent/view/ui/MaaRemarksActivity$textWatcher$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateList", "sendLogEvent", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRemarksActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public cz f13821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaRemarksViewModel f13822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaRemarksListAdapter f13823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f13824d;
    private FirebaseAnalytics e;
    private final k f = new k();
    private final l g = new l();

    public static final /* synthetic */ MaaRemarksListAdapter b(MaaRemarksActivity maaRemarksActivity) {
        MaaRemarksListAdapter maaRemarksListAdapter = maaRemarksActivity.f13823c;
        if (maaRemarksListAdapter == null) {
            kotlin.jvm.internal.j.b("remarksAdapter");
        }
        return maaRemarksListAdapter;
    }

    public final cz a() {
        cz czVar = this.f13821a;
        if (czVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return czVar;
    }

    public final MaaRemarksViewModel b() {
        MaaRemarksViewModel maaRemarksViewModel = this.f13822b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaRemarksViewModel;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.ag, (androidx.databinding.d) null);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…tivity_maa_remarks, null)");
        this.f13821a = (cz) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaRemarksViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…rksViewModel::class.java)");
        this.f13822b = (MaaRemarksViewModel) aeVarA;
        cz czVar = this.f13821a;
        if (czVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        czVar.a((androidx.lifecycle.p) this);
        cz czVar2 = this.f13821a;
        if (czVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaRemarksViewModel maaRemarksViewModel = this.f13822b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        czVar2.a(maaRemarksViewModel);
        String stringExtra = getIntent().getStringExtra("taskCode");
        if (stringExtra == null) {
            stringExtra = BuildConfig.FLAVOR;
        }
        this.f13824d = stringExtra;
        MaaRemarksViewModel maaRemarksViewModel2 = this.f13822b;
        if (maaRemarksViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        androidx.lifecycle.w<String> wVarK = maaRemarksViewModel2.k();
        String str = this.f13824d;
        if (str == null) {
            kotlin.jvm.internal.j.b("taskCode");
        }
        wVarK.b(str);
        this.e = FirebaseAnalytics.getInstance(this);
        c();
        d();
        e();
        MaaRemarksViewModel maaRemarksViewModel3 = this.f13822b;
        if (maaRemarksViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel3.p();
    }

    private final void c() {
        f();
        cz czVar = this.f13821a;
        if (czVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = czVar.m;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        MaaRemarksListAdapter maaRemarksListAdapter = this.f13823c;
        if (maaRemarksListAdapter == null) {
            kotlin.jvm.internal.j.b("remarksAdapter");
        }
        recyclerView.setAdapter(maaRemarksListAdapter);
        cz czVar2 = this.f13821a;
        if (czVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        czVar2.o.a();
        cz czVar3 = this.f13821a;
        if (czVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        czVar3.o.setIconifiedByDefault(false);
        cz czVar4 = this.f13821a;
        if (czVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        if (czVar4.o.isFocused()) {
            return;
        }
        cz czVar5 = this.f13821a;
        if (czVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        czVar5.o.clearFocus();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRemarksActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaRemarksActivity.this);
        }
    }

    private final void d() {
        cz czVar = this.f13821a;
        if (czVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        czVar.f11320c.setOnClickListener(new b());
        cz czVar2 = this.f13821a;
        if (czVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        czVar2.o.setOnQueryTextListener(new c());
        cz czVar3 = this.f13821a;
        if (czVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        czVar3.o.a();
        cz czVar4 = this.f13821a;
        if (czVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        czVar4.f11321d.setOnClickListener(new d());
        cz czVar5 = this.f13821a;
        if (czVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        SwipeRefreshLayout swipeRefreshLayout = czVar5.n;
        swipeRefreshLayout.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(this, b.c.f11192c));
        swipeRefreshLayout.setColorSchemeColors(-1);
        swipeRefreshLayout.setOnRefreshListener(new a());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRemarksActivity$bindViewEvent$2", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c implements SearchView.b {
        c() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            UiHelper.f16652a.a((Activity) MaaRemarksActivity.this);
            SearchView searchView = MaaRemarksActivity.this.a().o;
            kotlin.jvm.internal.j.a((Object) searchView, "binding.svRemarkCode");
            CharSequence query = searchView.getQuery();
            if (!(query == null || query.length() == 0)) {
                MaaRemarksViewModel maaRemarksViewModelB = MaaRemarksActivity.this.b();
                SearchView searchView2 = MaaRemarksActivity.this.a().o;
                kotlin.jvm.internal.j.a((Object) searchView2, "binding.svRemarkCode");
                maaRemarksViewModelB.a(searchView2.getQuery().toString());
            } else {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = MaaRemarksActivity.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, "Input masih kosong");
            }
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            if (str == null || str.length() != 0) {
                return false;
            }
            MaaRemarksActivity.this.b().q();
            MaaRemarksActivity.this.a().o.clearFocus();
            return false;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRemarksActivity.this.g();
            UiHelper.f16652a.a((Activity) MaaRemarksActivity.this);
            TextInputEditText textInputEditText = MaaRemarksActivity.this.a().j;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etNotes");
            Editable text = textInputEditText.getText();
            if (!(text == null || text.length() == 0)) {
                TextInputEditText textInputEditText2 = MaaRemarksActivity.this.a().j;
                kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etNotes");
                String.valueOf(textInputEditText2.getText());
            }
            MaaRemarksActivity.this.b().s();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh", "id/anteraja/maa/agent/view/ui/MaaRemarksActivity$bindViewEvent$4$1"}, k = 3, mv = {1, 1, 15})
    static final class a implements SwipeRefreshLayout.b {
        a() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaRemarksActivity.this.a().o.a((CharSequence) BuildConfig.FLAVOR, false);
            MaaRemarksActivity.this.b().p();
            SwipeRefreshLayout swipeRefreshLayout = MaaRemarksActivity.this.a().n;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlRemarks");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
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
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaRemarksActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaRemarksActivity.this.b().n().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void e() {
        MaaRemarksViewModel maaRemarksViewModel = this.f13822b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaRemarksActivity maaRemarksActivity = this;
        maaRemarksViewModel.n().a(maaRemarksActivity, new e());
        MaaRemarksViewModel maaRemarksViewModel2 = this.f13822b;
        if (maaRemarksViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel2.f().a(maaRemarksActivity, new f());
        MaaRemarksViewModel maaRemarksViewModel3 = this.f13822b;
        if (maaRemarksViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel3.b().a(maaRemarksActivity, new g());
        MaaRemarksViewModel maaRemarksViewModel4 = this.f13822b;
        if (maaRemarksViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel4.e().a(maaRemarksActivity, new h());
        MaaRemarksViewModel maaRemarksViewModel5 = this.f13822b;
        if (maaRemarksViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel5.c().a(maaRemarksActivity, new i());
        MaaRemarksViewModel maaRemarksViewModel6 = this.f13822b;
        if (maaRemarksViewModel6 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel6.o().a(maaRemarksActivity, new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaRemarks;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<ArrayList<MaaRemarks>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaRemarks> arrayList) {
            MaaRemarksListAdapter maaRemarksListAdapterB = MaaRemarksActivity.b(MaaRemarksActivity.this);
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            maaRemarksListAdapterB.a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = MaaRemarksActivity.this.a().l;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.progressBar");
                progressBar.setVisibility(0);
            } else {
                ProgressBar progressBar2 = MaaRemarksActivity.this.a().l;
                kotlin.jvm.internal.j.a((Object) progressBar2, "binding.progressBar");
                progressBar2.setVisibility(8);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaRemarks;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<MaaRemarks> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaRemarks maaRemarks) {
            FontButton fontButton = MaaRemarksActivity.this.a().f11321d;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
            fontButton.setEnabled(maaRemarks != null);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaRemarksActivity.this.setResult(-1);
                MaaRemarksActivity.this.finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                RecyclerView recyclerView = MaaRemarksActivity.this.a().m;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvItem");
                recyclerView.setVisibility(8);
                FontTextView fontTextView = MaaRemarksActivity.this.a().q;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(0);
                return;
            }
            RecyclerView recyclerView2 = MaaRemarksActivity.this.a().m;
            kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvItem");
            recyclerView2.setVisibility(0);
            FontTextView fontTextView2 = MaaRemarksActivity.this.a().q;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
            fontTextView2.setVisibility(8);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRemarksActivity$remarksListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter$RemarksListener;", "onRemarkSelected", BuildConfig.FLAVOR, "remark", "Lid/anteraja/maa/agent/model/MaaRemarks;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements MaaRemarksListAdapter.b {
        k() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaRemarksListAdapter.b
        public void a(MaaRemarks maaRemarks) {
            kotlin.jvm.internal.j.c(maaRemarks, "remark");
            MaaRemarksActivity.this.b().a(maaRemarks);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRemarksActivity$textWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        l() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (count == 0) {
                MaaRemarksActivity.this.b().q();
            }
        }
    }

    private final void f() {
        this.f13823c = new MaaRemarksListAdapter(new ArrayList(), this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        MaaRemarksViewModel maaRemarksViewModel = this.f13822b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaRemarks maaRemarksA = maaRemarksViewModel.e().a();
        if (maaRemarksA != null) {
            int remarkCode = maaRemarksA.getRemarkCode();
            Bundle bundle = new Bundle();
            bundle.putString("remarks_code", String.valueOf(remarkCode));
            FirebaseAnalytics firebaseAnalytics = this.e;
            if (firebaseAnalytics != null) {
                firebaseAnalytics.a("remarks_save", bundle);
            }
        }
    }
}
