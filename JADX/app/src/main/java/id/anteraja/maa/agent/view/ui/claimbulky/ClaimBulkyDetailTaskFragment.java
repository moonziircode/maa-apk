package id.anteraja.maa.agent.view.ui.claimbulky;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.fragment.app.ae;
import androidx.fragment.app.n;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.gq;
import id.anteraja.maa.agent.view.adapter.MaaViewPagerAdapter;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.m;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007*\u0002\f\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dJ\u0006\u0010\u001f\u001a\u00020\u001dJ&\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0016\u0010*\u001a\u00020\u001d2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130,H\u0002J\b\u0010-\u001a\u00020\u001dH\u0002J\b\u0010.\u001a\u00020\u001dH\u0002J\u0018\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0013H\u0002J\b\u00102\u001a\u00020\u001dH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u0019\u0010\u001a¨\u00063"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyDetailTaskFragment;", "Landroidx/fragment/app/Fragment;", "()V", "adapterViewPager", "Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyDetailBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyDetailBinding;", "binding$delegate", "Lkotlin/Lazy;", "dialogListener", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyDetailTaskFragment$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyDetailTaskFragment$dialogListener$1;", "infoListener", "id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyDetailTaskFragment$infoListener$1", "Lid/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyDetailTaskFragment$infoListener$1;", "postalCodeList", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populatePostalCodeList", "list", BuildConfig.FLAVOR, "refreshPostalCodeList", "selectTab", "showDialogInfo", "msg", "action", "showSuccessDialog", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ClaimBulkyDetailTaskFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14742a = {t.a(new r(t.b(ClaimBulkyDetailTaskFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyDetailBinding;")), t.a(new r(t.b(ClaimBulkyDetailTaskFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayAdapter<String> f14745d;
    private MaaViewPagerAdapter e;
    private HashMap i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14743b = kotlin.i.a(new h());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14744c = ae.a(this, t.b(ClaimBulkyViewModel.class), new a(this), new b(this));
    private ArrayList<String> f = new ArrayList<>();
    private final j g = new j();
    private final i h = new i();

    private final gq e() {
        Lazy lazy = this.f14743b;
        KProperty kProperty = f14742a[0];
        return (gq) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClaimBulkyViewModel f() {
        Lazy lazy = this.f14744c;
        KProperty kProperty = f14742a[1];
        return (ClaimBulkyViewModel) lazy.b();
    }

    public void d() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentClaimBulkyDetailBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class h extends Lambda implements Function0<gq> {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final gq a() {
            return gq.a(ClaimBulkyDetailTaskFragment.this.getLayoutInflater());
        }
    }

    public ClaimBulkyDetailTaskFragment() {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        gq gqVarE = e();
        kotlin.jvm.internal.j.a((Object) gqVarE, "binding");
        gqVarE.a(f());
        gq gqVarE2 = e();
        kotlin.jvm.internal.j.a((Object) gqVarE2, "binding");
        gqVarE2.a((p) this);
        gq gqVarE3 = e();
        kotlin.jvm.internal.j.a((Object) gqVarE3, "binding");
        return gqVarE3.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        a();
        b();
        c();
    }

    public final void a() {
        a(new ArrayList());
        g();
        BulkyDetailShipperFragment bulkyDetailShipperFragment = new BulkyDetailShipperFragment();
        BulkyDetailRecipientFragment bulkyDetailRecipientFragment = new BulkyDetailRecipientFragment();
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        n supportFragmentManager = fVarRequireActivity.getSupportFragmentManager();
        kotlin.jvm.internal.j.a((Object) supportFragmentManager, "requireActivity().supportFragmentManager");
        MaaViewPagerAdapter maaViewPagerAdapter = new MaaViewPagerAdapter(supportFragmentManager);
        this.e = maaViewPagerAdapter;
        if (maaViewPagerAdapter == null) {
            kotlin.jvm.internal.j.b("adapterViewPager");
        }
        maaViewPagerAdapter.a(bulkyDetailShipperFragment, "Pengirim");
        MaaViewPagerAdapter maaViewPagerAdapter2 = this.e;
        if (maaViewPagerAdapter2 == null) {
            kotlin.jvm.internal.j.b("adapterViewPager");
        }
        maaViewPagerAdapter2.a(bulkyDetailRecipientFragment, "Penerima");
        ViewPager viewPager = e().m;
        viewPager.setOffscreenPageLimit(2);
        MaaViewPagerAdapter maaViewPagerAdapter3 = this.e;
        if (maaViewPagerAdapter3 == null) {
            kotlin.jvm.internal.j.b("adapterViewPager");
        }
        viewPager.setAdapter(maaViewPagerAdapter3);
        e().h.setupWithViewPager(e().m);
        i();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ClaimBulkyDetailTaskFragment.this.requireActivity().onBackPressed();
        }
    }

    public final void b() {
        e().f11490c.setOnClickListener(new c());
        e().f11491d.setOnClickListener(new d());
        e().e.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (ClaimBulkyDetailTaskFragment.this.f().y() && ClaimBulkyDetailTaskFragment.this.f().A()) {
                ClaimBulkyDetailTaskFragment.this.f().x();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14746a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14746a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14746a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14747a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14747a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14747a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (ClaimBulkyDetailTaskFragment.this.f().y() && ClaimBulkyDetailTaskFragment.this.f().A()) {
                ClaimBulkyDetailTaskFragment.this.f().w();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                ClaimBulkyDetailTaskFragment.this.h();
            }
        }
    }

    public final void c() {
        f().u().a(getViewLifecycleOwner(), new f());
        f().o().a(getViewLifecycleOwner(), new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            ClaimBulkyDetailTaskFragment.this.a(str, "OK");
        }
    }

    private final void a(List<String> list) {
        this.f.add(getString(b.l.f11215a));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f.add(list.get(i2));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyDetailTaskFragment$refreshPostalCodeList$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k extends ArrayAdapter<String> {
        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        k(Context context, int i, List list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            kotlin.jvm.internal.j.c(parent, "parent");
            View view = super.getView(position, convertView, parent);
            kotlin.jvm.internal.j.a((Object) view, "super.getView(position, convertView, parent)");
            if (view != null) {
                FontTextView fontTextView = (FontTextView) view;
                if (position == 0) {
                    fontTextView.setTextColor(-7829368);
                } else {
                    fontTextView.setTextColor(-16777216);
                }
                return view;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.common.utils.ui.FontTextView");
        }
    }

    private final void g() {
        this.f14745d = new k(requireActivity(), b.g.dY, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        m.b(fVarRequireActivity, false, Integer.valueOf(b.e.v), "Update Berhasil", "OK", BuildConfig.FLAVOR, false, this.h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        m.a((Activity) fVarRequireActivity, false, (CharSequence) BuildConfig.FLAVOR, (CharSequence) str, str2, BuildConfig.FLAVOR, false, (CustomNoIconDialogListener) this.g);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyDetailTaskFragment$infoListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomNoIconDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            ClaimBulkyDetailTaskFragment.this.f().B();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/ClaimBulkyDetailTaskFragment$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements CustomDialogListener {
        i() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            ClaimBulkyDetailTaskFragment.this.f().u().b(false);
            ClaimBulkyDetailTaskFragment.this.requireActivity().onBackPressed();
        }
    }

    private final void i() {
        TabLayout.f fVarA = e().h.a(0);
        TabLayout tabLayout = e().h;
        kotlin.jvm.internal.j.a((Object) tabLayout, "binding.tlInfo");
        tabLayout.setTabGravity(0);
        if (fVarA == null) {
            kotlin.jvm.internal.j.a();
        }
        fVarA.f();
    }
}
