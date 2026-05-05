package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.b.a.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fk;
import id.anteraja.maa.agent.model.SearchTasklist;
import id.anteraja.maa.agent.view.adapter.SearchTasklistAdapter;
import id.anteraja.maa.agent.viewmodel.TasklistViewModel;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u001b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020)H\u0002J\b\u0010+\u001a\u00020)H\u0002J\u0012\u0010,\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\u0010\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020\nH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\b\u001a\u0004\b%\u0010&¨\u00061"}, d2 = {"Lid/anteraja/maa/agent/view/ui/SearchTasklistActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivitySearchTasklistBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivitySearchTasklistBinding;", "binding$delegate", "Lkotlin/Lazy;", "isDelay", BuildConfig.FLAVOR, "()Z", "setDelay", "(Z)V", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/SearchTasklistAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/SearchTasklistAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/SearchTasklistAdapter;)V", "listener", "id/anteraja/maa/agent/view/ui/SearchTasklistActivity$listener$1", "Lid/anteraja/maa/agent/view/ui/SearchTasklistActivity$listener$1;", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonRecyclerView", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonRecyclerView", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initSkeletonRecyclerView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "showLoading", "isLoading", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SearchTasklistActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14159a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(SearchTasklistActivity.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/ActivitySearchTasklistBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(SearchTasklistActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SearchTasklistAdapter f14160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.b.a.f f14161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14162d = kotlin.i.a(new h());
    private final Lazy e = new ViewModelLazy(kotlin.jvm.internal.t.b(TasklistViewModel.class), new b(this), new a(this));
    private final i f = new i();

    /* JADX INFO: Access modifiers changed from: private */
    public final fk c() {
        Lazy lazy = this.f14162d;
        KProperty kProperty = f14159a[0];
        return (fk) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TasklistViewModel d() {
        Lazy lazy = this.e;
        KProperty kProperty = f14159a[1];
        return (TasklistViewModel) lazy.b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/ActivitySearchTasklistBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class h extends Lambda implements Function0<fk> {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final fk a() {
            return fk.a(SearchTasklistActivity.this.getLayoutInflater());
        }
    }

    public SearchTasklistActivity() {
    }

    public final SearchTasklistAdapter a() {
        SearchTasklistAdapter searchTasklistAdapter = this.f14160b;
        if (searchTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return searchTasklistAdapter;
    }

    public final com.b.a.f b() {
        com.b.a.f fVar = this.f14161c;
        if (fVar == null) {
            kotlin.jvm.internal.j.b("skeletonRecyclerView");
        }
        return fVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        fk fkVarC = c();
        kotlin.jvm.internal.j.a((Object) fkVarC, "binding");
        setContentView(fkVarC.a());
        e();
        f();
        this.f14160b = new SearchTasklistAdapter(this.f);
        RecyclerView recyclerView = c().g;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        SearchTasklistAdapter searchTasklistAdapter = this.f14160b;
        if (searchTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(searchTasklistAdapter);
        g();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f14163a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f14163a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f14163a.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f14164a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f14164a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = this.f14164a.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    private final void e() {
        SearchTasklistActivity searchTasklistActivity = this;
        d().b().a(searchTasklistActivity, new e());
        d().e().a(searchTasklistActivity, new f());
        d().c().a(searchTasklistActivity, new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<String> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                SearchTasklistActivity searchTasklistActivity = SearchTasklistActivity.this;
                SearchTasklistActivity searchTasklistActivity2 = searchTasklistActivity;
                CoordinatorLayout coordinatorLayout = searchTasklistActivity.c().f11416c;
                kotlin.jvm.internal.j.a((Object) coordinatorLayout, "binding.clToast");
                CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                if (str == null) {
                    str = BuildConfig.FLAVOR;
                }
                uiHelper.b(searchTasklistActivity2, coordinatorLayout2, str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                if (!bool.booleanValue() || SearchTasklistActivity.this.b() == null) {
                    SearchTasklistActivity.this.a(false);
                } else {
                    SearchTasklistActivity.this.a(true);
                }
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/SearchTasklist;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<ArrayList<SearchTasklist>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<SearchTasklist> arrayList) {
            if (arrayList != null) {
                if (!arrayList.isEmpty()) {
                    RecyclerView recyclerView = SearchTasklistActivity.this.c().g;
                    kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvTaskList");
                    recyclerView.setVisibility(0);
                    AppCompatImageView appCompatImageView = SearchTasklistActivity.this.c().f11417d;
                    kotlin.jvm.internal.j.a((Object) appCompatImageView, "binding.ivNotFound");
                    appCompatImageView.setVisibility(8);
                    TextView textView = SearchTasklistActivity.this.c().e;
                    kotlin.jvm.internal.j.a((Object) textView, "binding.ivNote1");
                    textView.setVisibility(8);
                    TextView textView2 = SearchTasklistActivity.this.c().f;
                    kotlin.jvm.internal.j.a((Object) textView2, "binding.ivNote2");
                    textView2.setVisibility(8);
                    TextView textView3 = SearchTasklistActivity.this.c().i;
                    kotlin.jvm.internal.j.a((Object) textView3, "binding.tvDate");
                    StringUtils stringUtils = StringUtils.f16651a;
                    ArrayList<SearchTasklist> arrayList2 = arrayList;
                    Long date = ((SearchTasklist) kotlin.collections.j.d((List) arrayList2)).getDate();
                    textView3.setText(stringUtils.a(date != null ? date.longValue() : 0L));
                    SearchTasklistActivity.this.a().a(((SearchTasklist) kotlin.collections.j.d((List) arrayList2)).getTasks());
                    return;
                }
                TextView textView4 = SearchTasklistActivity.this.c().i;
                kotlin.jvm.internal.j.a((Object) textView4, "binding.tvDate");
                textView4.setText((CharSequence) null);
                TextView textView5 = SearchTasklistActivity.this.c().i;
                kotlin.jvm.internal.j.a((Object) textView5, "binding.tvDate");
                textView5.setVisibility(8);
                RecyclerView recyclerView2 = SearchTasklistActivity.this.c().g;
                kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvTaskList");
                recyclerView2.setVisibility(8);
                AppCompatImageView appCompatImageView2 = SearchTasklistActivity.this.c().f11417d;
                kotlin.jvm.internal.j.a((Object) appCompatImageView2, "binding.ivNotFound");
                appCompatImageView2.setVisibility(0);
                TextView textView6 = SearchTasklistActivity.this.c().e;
                kotlin.jvm.internal.j.a((Object) textView6, "binding.ivNote1");
                textView6.setVisibility(0);
                TextView textView7 = SearchTasklistActivity.this.c().f;
                kotlin.jvm.internal.j.a((Object) textView7, "binding.ivNote2");
                textView7.setVisibility(0);
                SearchTasklistActivity.this.a().a(new ArrayList<>());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SearchTasklistActivity.this.finish();
        }
    }

    private final void f() {
        c().f11414a.setOnClickListener(new c());
        c().h.setOnQueryTextListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/SearchTasklistActivity$bindViewEvent$2", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements SearchView.b {
        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            return false;
        }

        d() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            SearchView searchView = SearchTasklistActivity.this.c().h;
            kotlin.jvm.internal.j.a((Object) searchView, "binding.svKey");
            CharSequence query = searchView.getQuery();
            if (!(query == null || query.length() == 0)) {
                TasklistViewModel tasklistViewModelD = SearchTasklistActivity.this.d();
                SearchView searchView2 = SearchTasklistActivity.this.c().h;
                kotlin.jvm.internal.j.a((Object) searchView2, "binding.svKey");
                tasklistViewModelD.a(searchView2.getQuery().toString());
                UiHelper.f16652a.a((Activity) SearchTasklistActivity.this);
            } else {
                UiHelper uiHelper = UiHelper.f16652a;
                fk fkVarC = SearchTasklistActivity.this.c();
                kotlin.jvm.internal.j.a((Object) fkVarC, "binding");
                ConstraintLayout constraintLayoutA = fkVarC.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, "Input masih kosong");
            }
            return true;
        }
    }

    private final void g() {
        b.a aVarA = com.b.a.d.a(c().g);
        SearchTasklistAdapter searchTasklistAdapter = this.f14160b;
        if (searchTasklistAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        com.b.a.b bVarA = aVarA.a(searchTasklistAdapter).a(true).c(15).b(false).b(1200).a(1).d(b.g.eg).a();
        kotlin.jvm.internal.j.a((Object) bVarA, "Skeleton.bind(binding.rv…item)\n            .show()");
        this.f14161c = bVarA;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/SearchTasklistActivity$listener$1", "Lid/anteraja/maa/agent/view/adapter/SearchTasklistAdapter$ItemListener;", "onClickedListener", BuildConfig.FLAVOR, "serah", "Lid/anteraja/maa/agent/model/SearchTask;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements SearchTasklistAdapter.b {
        i() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        try {
            if (!z) {
                new Handler().postDelayed(new j(), 1000L);
                return;
            }
            com.b.a.f fVar = this.f14161c;
            if (fVar == null) {
                kotlin.jvm.internal.j.b("skeletonRecyclerView");
            }
            fVar.a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SearchTasklistActivity.this.b().b();
        }
    }
}
