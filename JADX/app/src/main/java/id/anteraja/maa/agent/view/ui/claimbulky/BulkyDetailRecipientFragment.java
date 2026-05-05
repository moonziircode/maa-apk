package id.anteraja.maa.agent.view.ui.claimbulky;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.PopupWindow;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.p;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.gl;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.j;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimbulky.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b*\u0002\u000e\u001d\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020%J\u0006\u0010'\u001a\u00020%J&\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u001a\u00100\u001a\u00020%2\u0006\u00101\u001a\u00020)2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0016\u00102\u001a\u00020%2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001204H\u0002J\b\u00105\u001a\u00020%H\u0002J \u00106\u001a\u00020%2\u0016\u00107\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0002J\u0010\u00108\u001a\u00020%2\u0006\u00109\u001a\u00020)H\u0002J\b\u0010:\u001a\u00020%H\u0002J\u0010\u0010;\u001a\u00020%2\u0006\u00109\u001a\u00020)H\u0002R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0004j\b\u0012\u0004\u0012\u00020\u0012`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0004j\b\u0012\u0004\u0012\u00020\u0012`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\f\u001a\u0004\b!\u0010\"¨\u0006<"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimbulky/BulkyDetailRecipientFragment;", "Landroidx/fragment/app/Fragment;", "()V", "availabilityList", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentBulkyRecipientDetailBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentBulkyRecipientDetailBinding;", "binding$delegate", "Lkotlin/Lazy;", "coverageListener", "id/anteraja/maa/agent/view/ui/claimbulky/BulkyDetailRecipientFragment$coverageListener$1", "Lid/anteraja/maa/agent/view/ui/claimbulky/BulkyDetailRecipientFragment$coverageListener$1;", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "popupTotalWeight", "Landroid/widget/PopupWindow;", "postalCodeList", "productDescList", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "spinnerArrayAdapterProduct", "updateRatesTextWatcher", "id/anteraja/maa/agent/view/ui/claimbulky/BulkyDetailRecipientFragment$updateRatesTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/claimbulky/BulkyDetailRecipientFragment$updateRatesTextWatcher$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populatePostalCodeList", "list", BuildConfig.FLAVOR, "refreshPostalCodeList", "refreshProductDescList", "availibilityList", "showActualWeightDialog", "anchorView", "showDialogOutCoverage", "showTotalWeightInfoDialog", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BulkyDetailRecipientFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14821a = {t.a(new r(t.b(BulkyDetailRecipientFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentBulkyRecipientDetailBinding;")), t.a(new r(t.b(BulkyDetailRecipientFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayAdapter<String> f14824d;
    private PopupWindow i;
    private HashMap l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14822b = i.a(new d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14823c = ae.a(this, t.b(ClaimBulkyViewModel.class), new a(this), new b(this));
    private ArrayList<String> e = new ArrayList<>();
    private ArrayList<String> f = new ArrayList<>();
    private ArrayList<Boolean> g = j.d(false);
    private final w<String> h = new w<>();
    private final h j = new h();
    private final e k = new e();

    /* JADX INFO: Access modifiers changed from: private */
    public final gl e() {
        Lazy lazy = this.f14822b;
        KProperty kProperty = f14821a[0];
        return (gl) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClaimBulkyViewModel f() {
        Lazy lazy = this.f14823c;
        KProperty kProperty = f14821a[1];
        return (ClaimBulkyViewModel) lazy.b();
    }

    public final void c() {
    }

    public void d() {
        HashMap map = this.l;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimbulky.a$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentBulkyRecipientDetailBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<gl> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final gl a() {
            return gl.a(BulkyDetailRecipientFragment.this.getLayoutInflater());
        }
    }

    public BulkyDetailRecipientFragment() {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        gl glVarE = e();
        kotlin.jvm.internal.j.a((Object) glVarE, "binding");
        glVarE.a((p) this);
        gl glVarE2 = e();
        kotlin.jvm.internal.j.a((Object) glVarE2, "binding");
        glVarE2.a(f());
        gl glVarE3 = e();
        kotlin.jvm.internal.j.a((Object) glVarE3, "binding");
        return glVarE3.d();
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
    }

    public final void b() {
        e().g.addTextChangedListener(this.j);
        e().j.addTextChangedListener(this.j);
        e().f11477d.addTextChangedListener(this.j);
        e().e.addTextChangedListener(this.j);
        e().n.setOnClickListener(new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimbulky.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BulkyDetailRecipientFragment bulkyDetailRecipientFragment = BulkyDetailRecipientFragment.this;
            kotlin.jvm.internal.j.a((Object) view, "it");
            bulkyDetailRecipientFragment.a(view);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimbulky.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14825a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14825a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14825a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimbulky.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14826a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14826a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14826a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    private final void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.e = arrayList;
        arrayList.add(getString(b.l.f11215a));
        int size = list.size();
        for (int i = 0; i < size; i++) {
            this.e.add(list.get(i));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimbulky.a$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/BulkyDetailRecipientFragment$refreshPostalCodeList$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f extends ArrayAdapter<String> {
        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        f(Context context, int i, List list) {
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
        this.f14824d = new f(requireActivity(), b.g.dY, this.e);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimbulky.a$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/BulkyDetailRecipientFragment$updateRatesTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        h() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTextChanged(java.lang.CharSequence r19, int r20, int r21, int r22) {
            /*
                Method dump skipped, instruction units count: 365
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.claimbulky.BulkyDetailRecipientFragment.h.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view) {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        uiHelper.a((Activity) fVarRequireActivity);
        View viewInflate = getLayoutInflater().inflate(b.g.bb, (ViewGroup) null);
        this.i = new PopupWindow(viewInflate, -2, -2, true);
        viewInflate.setOnTouchListener(new g());
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        PopupWindow popupWindow = this.i;
        if (popupWindow != null) {
            androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            Window window = fVarRequireActivity2.getWindow();
            kotlin.jvm.internal.j.a((Object) window, "requireActivity().window");
            popupWindow.showAtLocation(window.getDecorView(), 8388659, view.getWidth(), iArr[1] + view.getHeight());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimbulky.a$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnTouchListener {
        g() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow = BulkyDetailRecipientFragment.this.i;
            if (popupWindow == null) {
                return true;
            }
            popupWindow.dismiss();
            return true;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimbulky.a$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/claimbulky/BulkyDetailRecipientFragment$coverageListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements CustomDialogListener {
        e() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            Button button2 = Button.YES;
        }
    }
}
