package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fl;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import id.anteraja.maa.agent.view.adapter.TrackingAdapter;
import id.anteraja.maa.agent.viewmodel.MaaTrackingViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u0012\u0010\u001b\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/ui/TrackingActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityTrackingBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityTrackingBinding;", "binding$delegate", "Lkotlin/Lazy;", "lManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/TrackingAdapter;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTrackingViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaTrackingViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "getTrackingDetail", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TrackingActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14175a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TrackingActivity.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/ActivityTrackingBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(TrackingActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/MaaTrackingViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayoutManager f14176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14177c = kotlin.i.a(new g());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14178d = new ViewModelLazy(kotlin.jvm.internal.t.b(MaaTrackingViewModel.class), new b(this), new a(this));
    private TrackingAdapter e;
    private HashMap f;

    /* JADX INFO: Access modifiers changed from: private */
    public final fl a() {
        Lazy lazy = this.f14177c;
        KProperty kProperty = f14175a[0];
        return (fl) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MaaTrackingViewModel b() {
        Lazy lazy = this.f14178d;
        KProperty kProperty = f14175a[1];
        return (MaaTrackingViewModel) lazy.b();
    }

    public View a(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) this.f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.f.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/ActivityTrackingBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class g extends Lambda implements Function0<fl> {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final fl a() {
            return fl.a(TrackingActivity.this.getLayoutInflater());
        }
    }

    public TrackingActivity() {
    }

    public static final /* synthetic */ TrackingAdapter d(TrackingActivity trackingActivity) {
        TrackingAdapter trackingAdapter = trackingActivity.e;
        if (trackingAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return trackingAdapter;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        fl flVarA = a();
        kotlin.jvm.internal.j.a((Object) flVarA, "binding");
        setContentView(flVarA.a());
        c();
        d();
        e();
    }

    private final void c() {
        this.e = new TrackingAdapter();
        this.f14176b = new LinearLayoutManager(this);
        RecyclerView recyclerView = a().h;
        LinearLayoutManager linearLayoutManager = this.f14176b;
        if (linearLayoutManager == null) {
            kotlin.jvm.internal.j.b("lManager");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        TrackingAdapter trackingAdapter = this.e;
        if (trackingAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(trackingAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f14179a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f14179a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f14179a.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f14180a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f14180a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = this.f14180a.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TrackingActivity.this.finish();
        }
    }

    private final void d() {
        a().f11418a.setOnClickListener(new c());
        a().f11421d.setOnQueryTextListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/TrackingActivity$bindViewEvent$2", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements SearchView.b {
        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            return false;
        }

        d() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            UiHelper.f16652a.a((Activity) TrackingActivity.this);
            androidx.lifecycle.w<String> wVarE = TrackingActivity.this.b().e();
            SearchView searchView = (SearchView) TrackingActivity.this.a(b.f.fS);
            kotlin.jvm.internal.j.a((Object) searchView, "etSearch");
            wVarE.b(searchView.getQuery().toString());
            TrackingActivity.this.f();
            return true;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                if (bool.booleanValue()) {
                    AppCompatImageView appCompatImageView = TrackingActivity.this.a().g;
                    kotlin.jvm.internal.j.a((Object) appCompatImageView, "binding.icBoxNotFound");
                    appCompatImageView.setVisibility(8);
                    FontTextView fontTextView = TrackingActivity.this.a().e;
                    kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftTextNotFound");
                    fontTextView.setVisibility(8);
                    FontTextView fontTextView2 = TrackingActivity.this.a().f;
                    kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.ftTextNote");
                    fontTextView2.setVisibility(8);
                    return;
                }
                AppCompatImageView appCompatImageView2 = TrackingActivity.this.a().g;
                kotlin.jvm.internal.j.a((Object) appCompatImageView2, "binding.icBoxNotFound");
                appCompatImageView2.setVisibility(0);
                FontTextView fontTextView3 = TrackingActivity.this.a().e;
                kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.ftTextNotFound");
                fontTextView3.setVisibility(0);
                FontTextView fontTextView4 = TrackingActivity.this.a().f;
                kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.ftTextNote");
                fontTextView4.setVisibility(0);
                ConstraintLayout constraintLayout = TrackingActivity.this.a().f11419b;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clContent");
                constraintLayout.setVisibility(8);
                FontTextView fontTextView5 = TrackingActivity.this.a().k;
                kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.tvTrackLabel");
                fontTextView5.setVisibility(8);
            }
        }
    }

    private final void e() {
        TrackingActivity trackingActivity = this;
        b().q().a(trackingActivity, new e());
        b().b().a(trackingActivity, new f());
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
                FontTextView fontTextView = TrackingActivity.this.a().k;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvTrackLabel");
                fontTextView.setVisibility(0);
                ConstraintLayout constraintLayout = TrackingActivity.this.a().f11419b;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clContent");
                constraintLayout.setVisibility(0);
                FontTextView fontTextView2 = TrackingActivity.this.a().k;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvTrackLabel");
                fontTextView2.setText(TrackingActivity.this.getString(b.l.ch, new Object[]{TrackingActivity.this.b().e().a()}));
                TrackingActivity.d(TrackingActivity.this).a(arrayList);
                return;
            }
            FontTextView fontTextView3 = TrackingActivity.this.a().k;
            kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvTrackLabel");
            fontTextView3.setVisibility(8);
            ConstraintLayout constraintLayout2 = TrackingActivity.this.a().f11419b;
            kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clContent");
            constraintLayout2.setVisibility(8);
            TrackingActivity.d(TrackingActivity.this).a(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        b().e().a();
        String strA = b().e().a();
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (strA.length() == 14) {
            b().t();
            b().s();
            return;
        }
        UiHelper uiHelper = UiHelper.f16652a;
        fl flVarA = a();
        kotlin.jvm.internal.j.a((Object) flVarA, "binding");
        ConstraintLayout constraintLayoutA = flVarA.a();
        kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
        String string = getString(b.l.bR);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_search_by_14_digits_awb)");
        uiHelper.a(constraintLayoutA, string);
    }
}
