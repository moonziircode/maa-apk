package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.c;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ij;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.District;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.at, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003*\u0002\n\u0019\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\"J\u0006\u0010$\u001a\u00020\"J\"\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J&\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u001a\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020,2\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u0016\u00105\u001a\u00020\"2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000e07H\u0002J\b\u00108\u001a\u00020\"H\u0002J\b\u00109\u001a\u00020\"H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0012j\b\u0012\u0004\u0012\u00020\u000e`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0012j\b\u0012\u0004\u0012\u00020\u000e`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006:"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaShipperDropoffEditFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaDropoffEditBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaDropoffEditBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaDropoffEditBinding;)V", "coverageListener", "id/anteraja/maa/agent/view/ui/MaaShipperDropoffEditFragment$coverageListener$1", "Lid/anteraja/maa/agent/view/ui/MaaShipperDropoffEditFragment$coverageListener$1;", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "postalCodeList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "productDescList", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "spinnerArrayAdapterProduct", "textWatcher", "id/anteraja/maa/agent/view/ui/MaaShipperDropoffEditFragment$textWatcher$1", "Lid/anteraja/maa/agent/view/ui/MaaShipperDropoffEditFragment$textWatcher$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populatePostalCodeList", "list", BuildConfig.FLAVOR, "refreshPostalCodeList", "refreshProductDescList", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaShipperDropoffEditFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ij f14400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaDropoffViewAndEditViewModel f14401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayAdapter<String> f14402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayAdapter<String> f14403d;
    private ArrayList<String> e = new ArrayList<>();
    private ArrayList<String> f = new ArrayList<>();
    private final androidx.lifecycle.w<String> g = new androidx.lifecycle.w<>();
    private final i h = new i();
    private final g i = new g();
    private HashMap j;

    public void f() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        f();
    }

    public static final /* synthetic */ ArrayAdapter a(MaaShipperDropoffEditFragment maaShipperDropoffEditFragment) {
        ArrayAdapter<String> arrayAdapter = maaShipperDropoffEditFragment.f14402c;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerArrayAdapter");
        }
        return arrayAdapter;
    }

    public static final /* synthetic */ ArrayAdapter c(MaaShipperDropoffEditFragment maaShipperDropoffEditFragment) {
        ArrayAdapter<String> arrayAdapter = maaShipperDropoffEditFragment.f14403d;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerArrayAdapterProduct");
        }
        return arrayAdapter;
    }

    public final ij a() {
        ij ijVar = this.f14400a;
        if (ijVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ijVar;
    }

    public final MaaDropoffViewAndEditViewModel b() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14401b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffViewAndEditViewModel;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(requireActivity()).a(MaaDropoffViewAndEditViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…ditViewModel::class.java)");
        this.f14401b = (MaaDropoffViewAndEditViewModel) aeVarA;
        ij ijVarA = ij.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) ijVarA, "FragmentMaaDropoffEditBi…flater, container, false)");
        this.f14400a = ijVarA;
        if (ijVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ijVarA.a((androidx.lifecycle.p) this);
        ij ijVar = this.f14400a;
        if (ijVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14401b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ijVar.a(maaDropoffViewAndEditViewModel);
        ij ijVar2 = this.f14400a;
        if (ijVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ijVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        c();
        d();
        e();
    }

    public final void c() {
        a(new ArrayList());
        g();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.at$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaShipperDropoffEditFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaShipperDropoffEditFragment.this.startActivityForResult(id.anteraja.maa.common.utils.w.c(fVarRequireActivity, MaaDistrictActivity.class), 1002);
        }
    }

    public final void d() {
        ij ijVar = this.f14400a;
        if (ijVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ijVar.g.setOnClickListener(new a());
        ij ijVar2 = this.f14400a;
        if (ijVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ijVar2.k.setOnClickListener(new b());
        ij ijVar3 = this.f14400a;
        if (ijVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ijVar3.l.setOnClickListener(new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.at$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(MaaShipperDropoffEditFragment.this.requireActivity()).a(MaaShipperDropoffEditFragment.a(MaaShipperDropoffEditFragment.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.at.b.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MaaShipperDropoffEditFragment.this.a().k.setText((CharSequence) MaaShipperDropoffEditFragment.this.e.get(i));
                }
            }).b().show();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.at$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(MaaShipperDropoffEditFragment.this.requireActivity()).a(MaaShipperDropoffEditFragment.c(MaaShipperDropoffEditFragment.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.at.c.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MaaShipperDropoffEditFragment.this.b().a(i - 1);
                }
            }).b().show();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.at$d */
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
            View viewD = MaaShipperDropoffEditFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaShipperDropoffEditFragment.this.b().ag().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    public final void e() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14401b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaShipperDropoffEditFragment maaShipperDropoffEditFragment = this;
        maaDropoffViewAndEditViewModel.ag().a(maaShipperDropoffEditFragment, new d());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f14401b;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel2.ae().a(maaShipperDropoffEditFragment, new e());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel3 = this.f14401b;
        if (maaDropoffViewAndEditViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel3.x().a(maaShipperDropoffEditFragment, new f());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.at$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaShipperDropoffEditFragment.this.requireActivity().finish();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.at$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "list", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<List<? extends String>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<String> list) {
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                MaaShipperDropoffEditFragment.this.a(new ArrayList());
            } else {
                MaaShipperDropoffEditFragment.this.a(list);
            }
            MaaShipperDropoffEditFragment.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.e = arrayList;
        arrayList.add(getString(b.l.f11215a));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.e.add(list.get(i2));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.at$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperDropoffEditFragment$refreshPostalCodeList$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h extends ArrayAdapter<String> {
        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        h(Context context, int i, List list) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        this.f14402c = new h(requireActivity(), b.g.dY, this.e);
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1 || requestCode != 1002) {
            if (resultCode == -1 && requestCode == 1011) {
                UiHelper uiHelper = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity = requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                uiHelper.a((Activity) fVarRequireActivity);
                requireActivity().finish();
                return;
            }
            return;
        }
        if (data == null) {
            kotlin.jvm.internal.j.a();
        }
        Serializable serializableExtra = data.getSerializableExtra("paramDistrict");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.db.service.model.MaaDistrict");
        }
        District district = (District) serializableExtra;
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14401b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.a(district);
        List<String> listB = kotlin.text.n.b((CharSequence) district.getPostalCode(), new String[]{","}, false, 0, 6, (Object) null);
        ij ijVar = this.f14400a;
        if (ijVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputEditText textInputEditText = ijVar.k;
        kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etPostalCode");
        textInputEditText.setText((CharSequence) null);
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f14401b;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel2.a(listB);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.at$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperDropoffEditFragment$textWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        i() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            MaaShipperDropoffEditFragment.this.b().al();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.at$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperDropoffEditFragment$coverageListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements CustomDialogListener {
        g() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            Button button2 = Button.YES;
        }
    }
}
