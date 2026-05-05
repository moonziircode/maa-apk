package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ed;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import id.anteraja.maa.agent.view.adapter.MaaTrackingAdapter;
import id.anteraja.maa.agent.viewmodel.MaaTrackingViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.SingleEditextDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002\n\u0015\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u0012\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u001aH\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaTrackingActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaTrackingBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaTrackingBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaTrackingBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaTrackingActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaTrackingActivity$dialogListener$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaTrackingAdapter;", "scrollListener", "id/anteraja/maa/agent/view/ui/MaaTrackingActivity$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/MaaTrackingActivity$scrollListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTrackingViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "getTrackingDetail", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTrackingActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ed f14014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayoutManager f14015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaTrackingViewModel f14016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaTrackingAdapter f14017d;
    private final i e = new i();
    private final h f = new h();
    private HashMap g;

    public View a(int i2) {
        if (this.g == null) {
            this.g = new HashMap();
        }
        View view = (View) this.g.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i2);
        this.g.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    public static final /* synthetic */ MaaTrackingViewModel b(MaaTrackingActivity maaTrackingActivity) {
        MaaTrackingViewModel maaTrackingViewModel = maaTrackingActivity.f14016c;
        if (maaTrackingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaTrackingViewModel;
    }

    public static final /* synthetic */ MaaTrackingAdapter d(MaaTrackingActivity maaTrackingActivity) {
        MaaTrackingAdapter maaTrackingAdapter = maaTrackingActivity.f14017d;
        if (maaTrackingAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return maaTrackingAdapter;
    }

    public final ed a() {
        ed edVar = this.f14014a;
        if (edVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return edVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaTrackingViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ingViewModel::class.java)");
        this.f14016c = (MaaTrackingViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.aw);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ut.activity_maa_tracking)");
        ed edVar = (ed) viewDataBindingA;
        this.f14014a = edVar;
        if (edVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        edVar.a((androidx.lifecycle.p) this);
        ed edVar2 = this.f14014a;
        if (edVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaTrackingViewModel maaTrackingViewModel = this.f14016c;
        if (maaTrackingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        edVar2.a(maaTrackingViewModel);
        MaaTrackingViewModel maaTrackingViewModel2 = this.f14016c;
        if (maaTrackingViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String stringExtra = getIntent().getStringExtra("awb");
        if (stringExtra == null) {
            stringExtra = BuildConfig.FLAVOR;
        }
        maaTrackingViewModel2.c(stringExtra);
        b();
        c();
        d();
    }

    private final void b() {
        UiHelper.f16652a.a((Activity) this);
        this.f14017d = new MaaTrackingAdapter();
        this.f14015b = new LinearLayoutManager(this);
        ed edVar = this.f14014a;
        if (edVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = edVar.q;
        LinearLayoutManager linearLayoutManager = this.f14015b;
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        MaaTrackingAdapter maaTrackingAdapter = this.f14017d;
        if (maaTrackingAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(maaTrackingAdapter);
        recyclerView.a(this.e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTrackingActivity$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i extends RecyclerView.n {
        i() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaTrackingActivity.this);
            MaaTrackingActivity.this.onBackPressed();
        }
    }

    private final void c() {
        ed edVar = this.f14014a;
        if (edVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        edVar.f11370c.setOnClickListener(new a());
        ed edVar2 = this.f14014a;
        if (edVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        edVar2.H.setOnClickListener(new b());
        ed edVar3 = this.f14014a;
        if (edVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        edVar3.k.setOnClickListener(new c());
        ed edVar4 = this.f14014a;
        if (edVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        edVar4.j.setOnQueryTextListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaTrackingActivity maaTrackingActivity = MaaTrackingActivity.this;
            id.anteraja.maa.common.utils.m.a(maaTrackingActivity, true, "Untuk keamanan anda,\nmohon masukkan nomor ponsel penerima", "Konfirmasi", 3, maaTrackingActivity.f);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Object systemService = CommonLib.f16471b.a().getSystemService("clipboard");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.content.ClipboardManager");
            }
            FontTextView fontTextView = MaaTrackingActivity.this.a().s;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvAwb");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("awbCopied", fontTextView.getText()));
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaTrackingActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            Object parent = viewD.getParent();
            if (parent == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.View");
            }
            String string = new CommonLib().a().getString(b.l.bU);
            kotlin.jvm.internal.j.a((Object) string, "CommonLib().getContext()…tring.maa_trc_awb_copied)");
            uiHelper.a((View) parent, string);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTrackingActivity$bindViewEvent$4", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements SearchView.b {
        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            return false;
        }

        d() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            UiHelper.f16652a.a((Activity) MaaTrackingActivity.this);
            androidx.lifecycle.w<String> wVarE = MaaTrackingActivity.b(MaaTrackingActivity.this).e();
            SearchView searchView = (SearchView) MaaTrackingActivity.this.a(b.f.fS);
            kotlin.jvm.internal.j.a((Object) searchView, "etSearch");
            wVarE.b(searchView.getQuery().toString());
            MaaTrackingActivity.this.e();
            return true;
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
            View viewD = MaaTrackingActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaTrackingActivity.b(MaaTrackingActivity.this).c().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void d() {
        MaaTrackingViewModel maaTrackingViewModel = this.f14016c;
        if (maaTrackingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTrackingActivity maaTrackingActivity = this;
        maaTrackingViewModel.c().a(maaTrackingActivity, new e());
        MaaTrackingViewModel maaTrackingViewModel2 = this.f14016c;
        if (maaTrackingViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTrackingViewModel2.b().a(maaTrackingActivity, new f());
        MaaTrackingViewModel maaTrackingViewModel3 = this.f14016c;
        if (maaTrackingViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTrackingViewModel3.c().a(maaTrackingActivity, new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaHistoryTracking;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<ArrayList<MaaHistoryTracking>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaHistoryTracking> arrayList) {
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            if (!arrayList.isEmpty()) {
                RecyclerView recyclerView = MaaTrackingActivity.this.a().q;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvTrackingHistory");
                recyclerView.setVisibility(0);
                MaaTrackingActivity.d(MaaTrackingActivity.this).a(arrayList);
                return;
            }
            RecyclerView recyclerView2 = MaaTrackingActivity.this.a().q;
            kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvTrackingHistory");
            recyclerView2.setVisibility(8);
            MaaTrackingActivity.d(MaaTrackingActivity.this).a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaTrackingActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaTrackingActivity.b(MaaTrackingActivity.this).c().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        MaaTrackingViewModel maaTrackingViewModel = this.f14016c;
        if (maaTrackingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTrackingViewModel.e().a();
        MaaTrackingViewModel maaTrackingViewModel2 = this.f14016c;
        if (maaTrackingViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String strA = maaTrackingViewModel2.e().a();
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (strA.length() == 14) {
            MaaTrackingViewModel maaTrackingViewModel3 = this.f14016c;
            if (maaTrackingViewModel3 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaTrackingViewModel3.t();
            MaaTrackingViewModel maaTrackingViewModel4 = this.f14016c;
            if (maaTrackingViewModel4 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaTrackingViewModel4.s();
            return;
        }
        UiHelper uiHelper = UiHelper.f16652a;
        ed edVar = this.f14014a;
        if (edVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        View viewD = edVar.d();
        kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
        String string = getString(b.l.bR);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_search_by_14_digits_awb)");
        uiHelper.a(viewD, string);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTrackingActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/SingleEditextDialogListener;", "onButtonYesClicked", BuildConfig.FLAVOR, "phoneNumber", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements SingleEditextDialogListener {
        h() {
        }

        @Override // id.anteraja.maa.common.utils.SingleEditextDialogListener
        public void a(String str) {
            kotlin.jvm.internal.j.c(str, "phoneNumber");
            MaaTrackingActivity.b(MaaTrackingActivity.this).a(str);
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
