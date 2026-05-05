package id.anteraja.maa.agent.view.ui.cekongkir;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ks;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.view.adapter.ServiceTypeAdapter;
import id.anteraja.maa.agent.view.ui.createordernew.CreateOrderActivity;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.District;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.text.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\u0006\u0010\u001b\u001a\u00020\u0018J\u0012\u0010\u001c\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J&\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lid/anteraja/maa/agent/view/ui/cekongkir/RatesFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentRatesBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentRatesBinding;", "binding$delegate", "Lkotlin/Lazy;", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter;)V", "listener", "id/anteraja/maa/agent/view/ui/cekongkir/RatesFragment$listener$1", "Lid/anteraja/maa/agent/view/ui/cekongkir/RatesFragment$listener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class RatesFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14704a = {t.a(new r(t.b(RatesFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentRatesBinding;")), t.a(new r(t.b(RatesFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ServiceTypeAdapter f14705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14706c = i.a(new f());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f14707d = ae.a(this, t.b(MaaCreateOrderViewModel.class), new a(this), new b(this));
    private final g e = new g();
    private HashMap f;

    private final ks b() {
        Lazy lazy = this.f14706c;
        KProperty kProperty = f14704a[0];
        return (ks) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MaaCreateOrderViewModel c() {
        Lazy lazy = this.f14707d;
        KProperty kProperty = f14704a[1];
        return (MaaCreateOrderViewModel) lazy.b();
    }

    private final void f() {
    }

    public void a() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentRatesBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class f extends Lambda implements Function0<ks> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ks a() {
            return ks.a(RatesFragment.this.getLayoutInflater());
        }
    }

    public RatesFragment() {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        ks ksVarB = b();
        j.a((Object) ksVarB, "binding");
        return ksVarB.a();
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        d();
        e();
        f();
    }

    private final void d() {
        Double dValueOf;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f14705b = new ServiceTypeAdapter(fVarRequireActivity, new ArrayList(), this.e);
        RecyclerView recyclerView = b().q;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        ServiceTypeAdapter serviceTypeAdapter = this.f14705b;
        if (serviceTypeAdapter == null) {
            j.b("listAdapter");
        }
        recyclerView.setAdapter(serviceTypeAdapter);
        ServiceTypeAdapter serviceTypeAdapter2 = this.f14705b;
        if (serviceTypeAdapter2 == null) {
            j.b("listAdapter");
        }
        ArrayList<MaaTariff> arrayListA = c().af().a();
        if (arrayListA == null) {
            j.a();
        }
        j.a((Object) arrayListA, "viewModel.servicesList.value!!");
        serviceTypeAdapter2.a(arrayListA);
        FontTextView fontTextView = b().f;
        j.a((Object) fontTextView, "binding.ftDistrict");
        District districtA = c().x().a();
        fontTextView.setText(districtA != null ? districtA.getFullName() : null);
        FontTextView fontTextView2 = b().l;
        j.a((Object) fontTextView2, "binding.ftWeight");
        int i = b.l.bu;
        Object[] objArr = new Object[1];
        StringCompanionObject stringCompanionObject = StringCompanionObject.f17404a;
        Locale locale = Locale.US;
        j.a((Object) locale, "Locale.US");
        Object[] objArr2 = new Object[1];
        String strA = c().J().a();
        if (strA == null || (dValueOf = n.b(strA)) == null) {
            dValueOf = Double.valueOf(0.0d);
        }
        objArr2[0] = dValueOf;
        String str = String.format(locale, "%.1f", Arrays.copyOf(objArr2, 1));
        j.b(str, "java.lang.String.format(locale, format, *args)");
        objArr[0] = str;
        fontTextView2.setText(getString(i, objArr));
        FontTextView fontTextView3 = b().k;
        j.a((Object) fontTextView3, "binding.ftSize");
        fontTextView3.setText(getString(b.l.aL, c().O().a(), c().M().a(), c().N().a()));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RatesFragment.this.startActivity(new Intent(RatesFragment.this.getActivity(), (Class<?>) CreateOrderActivity.class));
        }
    }

    private final void e() {
        b().f11796b.setOnClickListener(new c());
        b().f11797c.setOnClickListener(new d());
        b().f11795a.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14708a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14708a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14708a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14709a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14709a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14709a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RatesFragment.this.requireActivity().finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RatesFragment.this.c().af().b((ArrayList<MaaTariff>) null);
            androidx.navigation.fragment.b.a(RatesFragment.this).a(b.f.ck, false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/cekongkir/RatesFragment$listener$1", "Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$ServiceListener;", "onSelectDisableDuration", BuildConfig.FLAVOR, "onSelectDuration", "rate", "Lid/anteraja/maa/agent/model/MaaTariff;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements ServiceTypeAdapter.b {
        @Override // id.anteraja.maa.agent.view.adapter.ServiceTypeAdapter.b
        public void a() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.ServiceTypeAdapter.b
        public void a(MaaTariff maaTariff) {
            j.c(maaTariff, "rate");
        }

        g() {
        }
    }
}
