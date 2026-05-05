package id.anteraja.maa.agent.view.ui.createorder;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.c;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import androidx.navigation.v;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ib;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody;
import id.anteraja.maa.agent.view.ui.MaaDistrictActivity;
import id.anteraja.maa.agent.view.ui.MaaMapsActivity;
import id.anteraja.maa.agent.view.ui.MaaPickConsigneeAddressBookActivity;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.model.District;
import id.anteraja.maa.db.service.model.MaaPackaging;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004*\u0001\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020\u001dH\u0002J\u0006\u0010!\u001a\u00020\u001dJ\"\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J&\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020\u001dH\u0016J\u001a\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u00020)2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0016\u00103\u001a\u00020\u001d2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001405H\u0002J\b\u00106\u001a\u00020\u001dH\u0002J\b\u00107\u001a\u00020\u001dH\u0002J\b\u00108\u001a\u00020\u001dH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0010j\b\u0012\u0004\u0012\u00020\u0014`\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createorder/MaaCreateOrderRecipientFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaCreateOrderRecipientBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaCreateOrderRecipientBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaCreateOrderRecipientBinding;)V", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getMFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setMFirebaseAnalytics", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "packagingList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/db/service/model/MaaPackaging;", "Lkotlin/collections/ArrayList;", "postalCodeList", BuildConfig.FLAVOR, "saveAddressListener", "id/anteraja/maa/agent/view/ui/createorder/MaaCreateOrderRecipientFragment$saveAddressListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/MaaCreateOrderRecipientFragment$saveAddressListener$1;", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "confirmSaveAddress", "initView", "navigateToItemDetail", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "populatePostalCodeList", "list", BuildConfig.FLAVOR, "refreshPostalCodeList", "sendEventLog", "setAddressBookVisibility", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCreateOrderRecipientFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ib f15094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayAdapter<String> f15095b;
    private MaaCreateOrderViewModel e;
    private FirebaseAnalytics f;
    private HashMap h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f15096c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<MaaPackaging> f15097d = new ArrayList<>();
    private final l g = new l();

    public void c() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    public static final /* synthetic */ MaaCreateOrderViewModel a(MaaCreateOrderRecipientFragment maaCreateOrderRecipientFragment) {
        MaaCreateOrderViewModel maaCreateOrderViewModel = maaCreateOrderRecipientFragment.e;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaCreateOrderViewModel;
    }

    public static final /* synthetic */ ArrayAdapter b(MaaCreateOrderRecipientFragment maaCreateOrderRecipientFragment) {
        ArrayAdapter<String> arrayAdapter = maaCreateOrderRecipientFragment.f15095b;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerArrayAdapter");
        }
        return arrayAdapter;
    }

    public final ib a() {
        ib ibVar = this.f15094a;
        if (ibVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ibVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaCreateOrderViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.e = (MaaCreateOrderViewModel) aeVarA;
        ib ibVarA = ib.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) ibVarA, "FragmentMaaCreateOrderRe…flater, container, false)");
        this.f15094a = ibVarA;
        if (ibVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ibVarA.a((p) this);
        ib ibVar = this.f15094a;
        if (ibVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.e;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ibVar.a(maaCreateOrderViewModel);
        ib ibVar2 = this.f15094a;
        if (ibVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ibVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.f = FirebaseAnalytics.getInstance(requireActivity());
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.e;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.bJ();
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.e;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.bL();
        d();
        e();
        f();
    }

    private final void d() {
        a(new ArrayList());
        j();
        i();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaCreateOrderRecipientFragment.this.requireActivity().onBackPressed();
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = MaaCreateOrderRecipientFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
        }
    }

    private final void e() {
        ib ibVar = this.f15094a;
        if (ibVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ibVar.f11585c.setOnClickListener(new a());
        ib ibVar2 = this.f15094a;
        if (ibVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ibVar2.f.setOnClickListener(new b());
        ib ibVar3 = this.f15094a;
        if (ibVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ibVar3.k.setOnClickListener(new c());
        ib ibVar4 = this.f15094a;
        if (ibVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ibVar4.l.setOnClickListener(new d());
        ib ibVar5 = this.f15094a;
        if (ibVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ibVar5.h.setOnClickListener(new e());
        ib ibVar6 = this.f15094a;
        if (ibVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ibVar6.v.setEndIconOnClickListener(new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaCreateOrderRecipientFragment.a(MaaCreateOrderRecipientFragment.this).bc()) {
                MaaCreateOrderRecipientFragment.a(MaaCreateOrderRecipientFragment.this).aT();
                UiHelper uiHelper = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity = MaaCreateOrderRecipientFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                uiHelper.a((Activity) fVarRequireActivity);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaCreateOrderRecipientFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaCreateOrderRecipientFragment.this.startActivityForResult(w.c(fVarRequireActivity, MaaDistrictActivity.class), 1002);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(MaaCreateOrderRecipientFragment.this.requireContext()).a(MaaCreateOrderRecipientFragment.b(MaaCreateOrderRecipientFragment.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.createorder.MaaCreateOrderRecipientFragment.d.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MaaCreateOrderRecipientFragment.this.a().l.setText((CharSequence) MaaCreateOrderRecipientFragment.this.f15096c.get(i));
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaCreateOrderRecipientFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentC = w.c(fVarRequireActivity, MaaMapsActivity.class);
            String strBq = MaaCreateOrderRecipientFragment.a(MaaCreateOrderRecipientFragment.this).bq();
            if (strBq != null) {
                intentC.putExtra("type", "update");
                intentC.putExtra("geoloc", strBq);
            }
            MaaCreateOrderRecipientFragment.this.startActivityForResult(intentC, 1004);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaCreateOrderRecipientFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentC = w.c(fVarRequireActivity, MaaPickConsigneeAddressBookActivity.class);
            intentC.putExtra("labelTitle", "Pilih Penerima");
            MaaCreateOrderRecipientFragment.this.startActivityForResult(intentC, 1020);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "list", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<List<? extends String>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<String> list) {
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                MaaCreateOrderRecipientFragment.this.a(new ArrayList());
            } else {
                MaaCreateOrderRecipientFragment.this.a(list);
            }
            MaaCreateOrderRecipientFragment.this.j();
        }
    }

    private final void f() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.e;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.z().a(getViewLifecycleOwner(), new g());
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.e;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.al().a(getViewLifecycleOwner(), new h());
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.e;
        if (maaCreateOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel3.g().a(getViewLifecycleOwner(), new i());
        MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.e;
        if (maaCreateOrderViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel4.an().a(getViewLifecycleOwner(), new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaCreateOrderRecipientFragment.a(MaaCreateOrderRecipientFragment.this).al().b(false);
                MaaCreateOrderRecipientFragment.a(MaaCreateOrderRecipientFragment.this).bo();
                MaaCreateOrderRecipientFragment.this.g();
                if (kotlin.jvm.internal.j.a((Object) MaaCreateOrderRecipientFragment.a(MaaCreateOrderRecipientFragment.this).am().a(), (Object) true)) {
                    MaaCreateOrderRecipientFragment.this.h();
                } else {
                    MaaCreateOrderRecipientFragment.this.b();
                }
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<String> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaCreateOrderRecipientFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaCreateOrderRecipientFragment.a(MaaCreateOrderRecipientFragment.this).g().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                Toast.makeText(MaaCreateOrderRecipientFragment.this.requireActivity(), "Alamat penerima telah tersimpan", 0).show();
                if (MaaCreateOrderRecipientFragment.a(MaaCreateOrderRecipientFragment.this).getK() != null) {
                    androidx.navigation.o oVarB = id.anteraja.maa.agent.view.ui.createorder.f.b();
                    kotlin.jvm.internal.j.a((Object) oVarB, "MaaCreateOrderRecipientF…tToPlatformItemFragment()");
                    v.a(MaaCreateOrderRecipientFragment.this.a().f).a(oVarB);
                } else {
                    androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.f.a();
                    kotlin.jvm.internal.j.a((Object) oVarA, "MaaCreateOrderRecipientF…tFragmentToItemFragment()");
                    v.a(MaaCreateOrderRecipientFragment.this.a().f).a(oVarA);
                }
            }
        }
    }

    public final void b() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.e;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        if (maaCreateOrderViewModel.getK() != null) {
            androidx.navigation.o oVarB = id.anteraja.maa.agent.view.ui.createorder.f.b();
            kotlin.jvm.internal.j.a((Object) oVarB, "MaaCreateOrderRecipientF…tToPlatformItemFragment()");
            ib ibVar = this.f15094a;
            if (ibVar == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            v.a(ibVar.f).a(oVarB);
            return;
        }
        androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.f.a();
        kotlin.jvm.internal.j.a((Object) oVarA, "MaaCreateOrderRecipientF…tFragmentToItemFragment()");
        ib ibVar2 = this.f15094a;
        if (ibVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        v.a(ibVar2.f).a(oVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Bundle bundle = new Bundle();
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.e;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("recipient_name", maaCreateOrderViewModel.u().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.e;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("recipient_phone_numbers", maaCreateOrderViewModel2.v().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.e;
        if (maaCreateOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("recipient_address", maaCreateOrderViewModel3.w().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.e;
        if (maaCreateOrderViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("recipient_city", maaCreateOrderViewModel4.y().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel5 = this.e;
        if (maaCreateOrderViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("recipient_district", maaCreateOrderViewModel5.y().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel6 = this.e;
        if (maaCreateOrderViewModel6 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("recipient_province", maaCreateOrderViewModel6.y().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel7 = this.e;
        if (maaCreateOrderViewModel7 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("recipient_postal_code", maaCreateOrderViewModel7.y().a());
        FirebaseAnalytics firebaseAnalytics = this.f;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a("confirm_recipient_details", bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        ib ibVar = this.f15094a;
        if (ibVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        SwitchMaterial switchMaterial = ibVar.r;
        kotlin.jvm.internal.j.a((Object) switchMaterial, "binding.smSaveAddress");
        if (switchMaterial.isChecked()) {
            androidx.fragment.app.f fVarRequireActivity = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            id.anteraja.maa.common.utils.m.c(fVarRequireActivity, true, null, "Apakah anda yakin untuk menyimpan alamat?", "Yes", "No", false, this.g);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/MaaCreateOrderRecipientFragment$saveAddressListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = id.anteraja.maa.agent.view.ui.createorder.e.$EnumSwitchMapping$0[button.ordinal()];
            if (i == 1) {
                MaaCreateOrderRecipientFragment.a(MaaCreateOrderRecipientFragment.this).c("RECEIVER");
                MaaCreateOrderRecipientFragment.a(MaaCreateOrderRecipientFragment.this).aS();
            } else {
                if (i != 2) {
                    return;
                }
                androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.f.a();
                kotlin.jvm.internal.j.a((Object) oVarA, "MaaCreateOrderRecipientF…tFragmentToItemFragment()");
                v.a(MaaCreateOrderRecipientFragment.this.a().f).a(oVarA);
            }
        }
    }

    private final void i() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.e;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        if (maaCreateOrderViewModel.getAA()) {
            return;
        }
        ib ibVar = this.f15094a;
        if (ibVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ibVar.v.setEndIconMode(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.f15096c = arrayList;
        arrayList.add(getString(b.l.f11215a));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f15096c.add(list.get(i2));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/MaaCreateOrderRecipientFragment$refreshPostalCodeList$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        this.f15095b = new k(requireContext(), b.g.dY, this.f15096c);
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        String stringExtra2;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1002) {
            if (data == null) {
                kotlin.jvm.internal.j.a();
            }
            Serializable serializableExtra = data.getSerializableExtra("paramDistrict");
            if (serializableExtra == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.db.service.model.MaaDistrict");
            }
            District district = (District) serializableExtra;
            MaaCreateOrderViewModel maaCreateOrderViewModel = this.e;
            if (maaCreateOrderViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaCreateOrderViewModel.b(district);
            List<String> listB = kotlin.text.n.b((CharSequence) district.getPostalCode(), new String[]{","}, false, 0, 6, (Object) null);
            MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.e;
            if (maaCreateOrderViewModel2 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaCreateOrderViewModel2.h(district.getFullName());
            ib ibVar = this.f15094a;
            if (ibVar == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            TextInputEditText textInputEditText = ibVar.l;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etKodePos");
            textInputEditText.setText((CharSequence) null);
            MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.e;
            if (maaCreateOrderViewModel3 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaCreateOrderViewModel3.b(listB);
            return;
        }
        if (resultCode != -1 || requestCode != 1004) {
            if (resultCode == -1 && requestCode == 1020) {
                if (data == null) {
                    kotlin.jvm.internal.j.a();
                }
                Serializable serializableExtra2 = data.getSerializableExtra("selectedAddress");
                if (serializableExtra2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaAddress");
                }
                MaaAddress maaAddress = (MaaAddress) serializableExtra2;
                MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.e;
                if (maaCreateOrderViewModel4 == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaCreateOrderViewModel4.b(maaAddress);
                return;
            }
            return;
        }
        String str = BuildConfig.FLAVOR;
        if (data == null || (stringExtra = data.getStringExtra("address")) == null) {
            stringExtra = BuildConfig.FLAVOR;
        }
        if (data != null && (stringExtra2 = data.getStringExtra("geoloc")) != null) {
            str = stringExtra2;
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel5 = this.e;
        if (maaCreateOrderViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel5.i(stringExtra);
        MaaCreateOrderViewModel maaCreateOrderViewModel6 = this.e;
        if (maaCreateOrderViewModel6 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel6.j(str);
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.e;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.bJ();
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.e;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.bL();
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.e;
        if (maaCreateOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String strA = maaCreateOrderViewModel3.u().a();
        if (strA == null || kotlin.text.n.a((CharSequence) strA)) {
            MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.e;
            if (maaCreateOrderViewModel4 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            ArrayList<MaaCreateTaskRequestBody> arrayListA = maaCreateOrderViewModel4.e().a();
            if (arrayListA == null || arrayListA.isEmpty()) {
                return;
            }
            MaaCreateOrderViewModel maaCreateOrderViewModel5 = this.e;
            if (maaCreateOrderViewModel5 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaCreateOrderViewModel5.bz();
        }
    }
}
