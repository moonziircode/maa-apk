package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.cv;
import id.anteraja.maa.agent.model.MaaPromoCode;
import id.anteraja.maa.agent.view.adapter.MaaPromoCodeItemAdapter;
import id.anteraja.maa.agent.viewmodel.MaaPromoCodeListViewModel;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0003\n\u0015\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\b\u0010#\u001a\u00020!H\u0002J\u0012\u0010$\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020!H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006("}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPromoCodeListActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaPromoCodeListBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaPromoCodeListBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaPromoCodeListBinding;)V", "inputPromoWatcher", "id/anteraja/maa/agent/view/ui/MaaPromoCodeListActivity$inputPromoWatcher$1", "Lid/anteraja/maa/agent/view/ui/MaaPromoCodeListActivity$inputPromoWatcher$1;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter;", "listener", "id/anteraja/maa/agent/view/ui/MaaPromoCodeListActivity$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaPromoCodeListActivity$listener$1;", "scrollListener", "id/anteraja/maa/agent/view/ui/MaaPromoCodeListActivity$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPromoCodeListActivity$scrollListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPromoCodeListViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaPromoCodeListViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaPromoCodeListViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPromoCodeListActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public cv f13793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaPromoCodeListViewModel f13794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayoutManager f13795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaPromoCodeItemAdapter f13796d;
    private final f e = new f();
    private final g f = new g();
    private final h g = new h();

    public static final /* synthetic */ MaaPromoCodeItemAdapter a(MaaPromoCodeListActivity maaPromoCodeListActivity) {
        MaaPromoCodeItemAdapter maaPromoCodeItemAdapter = maaPromoCodeListActivity.f13796d;
        if (maaPromoCodeItemAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return maaPromoCodeItemAdapter;
    }

    public final cv a() {
        cv cvVar = this.f13793a;
        if (cvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return cvVar;
    }

    public final MaaPromoCodeListViewModel b() {
        MaaPromoCodeListViewModel maaPromoCodeListViewModel = this.f13794b;
        if (maaPromoCodeListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaPromoCodeListViewModel;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaPromoCodeListViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…istViewModel::class.java)");
        this.f13794b = (MaaPromoCodeListViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.ae);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…vity_maa_promo_code_list)");
        cv cvVar = (cv) viewDataBindingA;
        this.f13793a = cvVar;
        if (cvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaPromoCodeListViewModel maaPromoCodeListViewModel = this.f13794b;
        if (maaPromoCodeListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        cvVar.a(maaPromoCodeListViewModel);
        cv cvVar2 = this.f13793a;
        if (cvVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cvVar2.a((androidx.lifecycle.p) this);
        e();
        c();
        d();
    }

    private final void e() {
        this.f13796d = new MaaPromoCodeItemAdapter(this.f);
        this.f13795c = new LinearLayoutManager(this);
        cv cvVar = this.f13793a;
        if (cvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = cvVar.j;
        LinearLayoutManager linearLayoutManager = this.f13795c;
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        MaaPromoCodeItemAdapter maaPromoCodeItemAdapter = this.f13796d;
        if (maaPromoCodeItemAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(maaPromoCodeItemAdapter);
        recyclerView.a(this.g);
    }

    public final void c() {
        MaaPromoCodeListViewModel maaPromoCodeListViewModel = this.f13794b;
        if (maaPromoCodeListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPromoCodeListViewModel.b().a(this, new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPromoCode;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<ArrayList<MaaPromoCode>> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaPromoCode> arrayList) {
            MaaPromoCodeItemAdapter maaPromoCodeItemAdapterA = MaaPromoCodeListActivity.a(MaaPromoCodeListActivity.this);
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            maaPromoCodeItemAdapterA.a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPromoCodeListViewModel maaPromoCodeListViewModelB = MaaPromoCodeListActivity.this.b();
            EditText editText = MaaPromoCodeListActivity.this.a().i;
            kotlin.jvm.internal.j.a((Object) editText, "binding.promoInput");
            maaPromoCodeListViewModelB.c(editText.getText().toString());
        }
    }

    public final void d() {
        cv cvVar = this.f13793a;
        if (cvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cvVar.e.setOnClickListener(new a());
        cv cvVar2 = this.f13793a;
        if (cvVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cvVar2.f11316c.setOnClickListener(new b());
        cv cvVar3 = this.f13793a;
        if (cvVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cvVar3.k.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(this, b.c.f11192c));
        cv cvVar4 = this.f13793a;
        if (cvVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cvVar4.k.setColorSchemeColors(-1);
        cv cvVar5 = this.f13793a;
        if (cvVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cvVar5.k.setOnRefreshListener(new c());
        cv cvVar6 = this.f13793a;
        if (cvVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cvVar6.f11317d.setOnClickListener(new d());
        cv cvVar7 = this.f13793a;
        if (cvVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cvVar7.i.addTextChangedListener(this.e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPromoCodeListActivity.this.finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class c implements SwipeRefreshLayout.b {
        c() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaPromoCodeListActivity.this.b().k();
            SwipeRefreshLayout swipeRefreshLayout = MaaPromoCodeListActivity.this.a().k;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlPromoCode");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EditText editText = MaaPromoCodeListActivity.this.a().i;
            kotlin.jvm.internal.j.a((Object) editText, "binding.promoInput");
            editText.getText().clear();
            MaaPromoCodeListActivity.this.b().k();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPromoCodeListActivity$inputPromoWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        f() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            MaaPromoCodeListActivity.this.b().a(s == null || kotlin.text.n.a(s) ? 8 : 0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPromoCodeListActivity$listener$1", "Lid/anteraja/maa/agent/view/adapter/MaaPromoCodeItemAdapter$ListListener;", "onClickedListener", BuildConfig.FLAVOR, "promoCode", "Lid/anteraja/maa/agent/model/MaaPromoCode;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements MaaPromoCodeItemAdapter.a {
        g() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaPromoCodeItemAdapter.a
        public void a(MaaPromoCode maaPromoCode) {
            kotlin.jvm.internal.j.c(maaPromoCode, "promoCode");
            MaaPromoCodeListActivity.this.getIntent().putExtra("selectedPromo", maaPromoCode);
            MaaPromoCodeListActivity maaPromoCodeListActivity = MaaPromoCodeListActivity.this;
            maaPromoCodeListActivity.setResult(-1, maaPromoCodeListActivity.getIntent());
            MaaPromoCodeListActivity.this.finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPromoCodeListActivity$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h extends RecyclerView.n {
        h() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || MaaPromoCodeListActivity.this.b().i()) {
                return;
            }
            EditText editText = MaaPromoCodeListActivity.this.a().i;
            kotlin.jvm.internal.j.a((Object) editText, "binding.promoInput");
            editText.getText().clear();
            MaaPromoCodeListActivity.this.b().k();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaPromoCodeListViewModel maaPromoCodeListViewModel = this.f13794b;
        if (maaPromoCodeListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaPromoCodeListViewModel.k();
    }
}
