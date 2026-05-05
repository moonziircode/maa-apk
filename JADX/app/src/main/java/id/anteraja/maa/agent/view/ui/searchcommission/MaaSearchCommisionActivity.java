package id.anteraja.maa.agent.view.ui.searchcommission;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.dk;
import id.anteraja.maa.agent.model.response.CmsnValueDetails;
import id.anteraja.maa.agent.view.adapter.MaaSearchCommisionListAdapter;
import id.anteraja.maa.agent.viewmodel.CommissionViewModel;
import id.anteraja.maa.common.utils.StringUtils;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/view/ui/searchcommission/MaaSearchCommisionActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaSearchCommisionBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaSearchCommisionBinding;", "binding$delegate", "Lkotlin/Lazy;", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaSearchCommisionListAdapter;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSearchCommisionActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16190a = {t.a(new r(t.b(MaaSearchCommisionActivity.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/ActivityMaaSearchCommisionBinding;")), t.a(new r(t.b(MaaSearchCommisionActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;"))};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaSearchCommisionListAdapter f16192c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f16191b = i.a(new f());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f16193d = new ViewModelLazy(t.b(CommissionViewModel.class), new b(this), new a(this));

    /* JADX INFO: Access modifiers changed from: private */
    public final dk b() {
        Lazy lazy = this.f16191b;
        KProperty kProperty = f16190a[0];
        return (dk) lazy.b();
    }

    public final CommissionViewModel a() {
        Lazy lazy = this.f16193d;
        KProperty kProperty = f16190a[1];
        return (CommissionViewModel) lazy.b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/ActivityMaaSearchCommisionBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function0<dk> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final dk a() {
            return dk.a(MaaSearchCommisionActivity.this.getLayoutInflater());
        }
    }

    public MaaSearchCommisionActivity() {
    }

    public static final /* synthetic */ MaaSearchCommisionListAdapter b(MaaSearchCommisionActivity maaSearchCommisionActivity) {
        MaaSearchCommisionListAdapter maaSearchCommisionListAdapter = maaSearchCommisionActivity.f16192c;
        if (maaSearchCommisionListAdapter == null) {
            j.b("listAdapter");
        }
        return maaSearchCommisionListAdapter;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        dk dkVarB = b();
        j.a((Object) dkVarB, "binding");
        setContentView(dkVarB.a());
        this.f16192c = new MaaSearchCommisionListAdapter();
        RecyclerView recyclerView = b().f;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        MaaSearchCommisionListAdapter maaSearchCommisionListAdapter = this.f16192c;
        if (maaSearchCommisionListAdapter == null) {
            j.b("listAdapter");
        }
        recyclerView.setAdapter(maaSearchCommisionListAdapter);
        c();
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f16194a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f16194a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f16194a.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f16195a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f16195a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = this.f16195a.getViewModelStore();
            j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSearchCommisionActivity.this.onBackPressed();
        }
    }

    private final void c() {
        b().f11337a.setOnClickListener(new c());
        b().g.setOnQueryTextListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/searchcommission/MaaSearchCommisionActivity$bindViewEvent$2", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements SearchView.b {
        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            return false;
        }

        d() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            if (str == null || !StringUtils.f16651a.h(str)) {
                return true;
            }
            MaaSearchCommisionActivity.this.a().d(str);
            return true;
        }
    }

    private final void d() {
        a().l().a(this, new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/CmsnValueDetails;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<ArrayList<CmsnValueDetails>> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<CmsnValueDetails> arrayList) {
            if (arrayList != null) {
                if (!arrayList.isEmpty()) {
                    AppCompatImageView appCompatImageView = MaaSearchCommisionActivity.this.b().f11339c;
                    j.a((Object) appCompatImageView, "binding.ivNotFound");
                    appCompatImageView.setVisibility(8);
                    TextView textView = MaaSearchCommisionActivity.this.b().f11340d;
                    j.a((Object) textView, "binding.ivNote1");
                    textView.setVisibility(8);
                    TextView textView2 = MaaSearchCommisionActivity.this.b().e;
                    j.a((Object) textView2, "binding.ivNote2");
                    textView2.setVisibility(8);
                    MaaSearchCommisionActivity.b(MaaSearchCommisionActivity.this).a(arrayList);
                    return;
                }
                AppCompatImageView appCompatImageView2 = MaaSearchCommisionActivity.this.b().f11339c;
                j.a((Object) appCompatImageView2, "binding.ivNotFound");
                appCompatImageView2.setVisibility(0);
                TextView textView3 = MaaSearchCommisionActivity.this.b().f11340d;
                j.a((Object) textView3, "binding.ivNote1");
                textView3.setVisibility(0);
                TextView textView4 = MaaSearchCommisionActivity.this.b().e;
                j.a((Object) textView4, "binding.ivNote2");
                textView4.setVisibility(0);
            }
        }
    }
}
