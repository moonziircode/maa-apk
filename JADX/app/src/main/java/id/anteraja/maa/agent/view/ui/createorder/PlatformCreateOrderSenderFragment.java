package id.anteraja.maa.agent.view.ui.createorder;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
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
import id.anteraja.maa.agent.b.kl;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.view.ui.MaaDistrictActivity;
import id.anteraja.maa.agent.view.ui.MaaMapsActivity;
import id.anteraja.maa.agent.view.ui.MaaPickShipperAddressBookActivity;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.model.District;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006*\u0002\n\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\"\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J&\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020\u001eH\u0016J\u001a\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0016\u00104\u001a\u00020\u001e2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001406H\u0002J\b\u00107\u001a\u00020\u001eH\u0002J\b\u00108\u001a\u00020\u001eH\u0002J\u0010\u00109\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020\u0014H\u0002J\b\u0010;\u001a\u00020\u001eH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderSenderFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentPlatformCreateOrderSenderBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentPlatformCreateOrderSenderBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentPlatformCreateOrderSenderBinding;)V", "exitListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderSenderFragment$exitListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderSenderFragment$exitListener$1;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getMFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setMFirebaseAnalytics", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "postalCodeList", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "saveAddressListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderSenderFragment$saveAddressListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderSenderFragment$saveAddressListener$1;", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "confirmSaveAddress", "createExitDialog", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "populatePostalCodeList", "list", BuildConfig.FLAVOR, "refreshPostalCodeList", "sendEventLog", "sendLogEvent", "event", "setAddressBookVisibility", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PlatformCreateOrderSenderFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kl f15170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayAdapter<String> f15171b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaCreateOrderViewModel f15173d;
    private FirebaseAnalytics e;
    private HashMap h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f15172c = new ArrayList<>();
    private final l f = new l();
    private final o g = new o();

    public void b() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    public static final /* synthetic */ MaaCreateOrderViewModel b(PlatformCreateOrderSenderFragment platformCreateOrderSenderFragment) {
        MaaCreateOrderViewModel maaCreateOrderViewModel = platformCreateOrderSenderFragment.f15173d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaCreateOrderViewModel;
    }

    public static final /* synthetic */ ArrayAdapter d(PlatformCreateOrderSenderFragment platformCreateOrderSenderFragment) {
        ArrayAdapter<String> arrayAdapter = platformCreateOrderSenderFragment.f15171b;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerArrayAdapter");
        }
        return arrayAdapter;
    }

    public final kl a() {
        kl klVar = this.f15170a;
        if (klVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return klVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaCreateOrderViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.f15173d = (MaaCreateOrderViewModel) aeVarA;
        kl klVarA = kl.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) klVarA, "FragmentPlatformCreateOr…flater, container, false)");
        this.f15170a = klVarA;
        if (klVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        klVarA.a((p) this);
        kl klVar = this.f15170a;
        if (klVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15173d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        klVar.a(maaCreateOrderViewModel);
        kl klVar2 = this.f15170a;
        if (klVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return klVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.e = FirebaseAnalytics.getInstance(requireActivity());
        c();
        d();
        e();
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        fVarRequireActivity.getOnBackPressedDispatcher().a(this, new m(true));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderSenderFragment$onViewCreated$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m extends androidx.activity.c {
        m(boolean z) {
            super(z);
        }

        @Override // androidx.activity.c
        public void c() {
            PlatformCreateOrderSenderFragment.this.f();
        }
    }

    private final void c() {
        kl klVar = this.f15170a;
        if (klVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        klVar.B.requestFocus();
        a(new ArrayList());
        j();
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15173d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.bB();
        i();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformCreateOrderSenderFragment.this.requireActivity().onBackPressed();
        }
    }

    private final void d() {
        kl klVar = this.f15170a;
        if (klVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        klVar.f11754c.setOnClickListener(new a());
        kl klVar2 = this.f15170a;
        if (klVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        klVar2.t.setOnClickListener(new b());
        kl klVar3 = this.f15170a;
        if (klVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        klVar3.f11755d.setOnClickListener(new c());
        kl klVar4 = this.f15170a;
        if (klVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        klVar4.l.setOnClickListener(new d());
        kl klVar5 = this.f15170a;
        if (klVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        klVar5.n.setOnClickListener(new e());
        kl klVar6 = this.f15170a;
        if (klVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        klVar6.g.setOnClickListener(new f());
        kl klVar7 = this.f15170a;
        if (klVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        klVar7.B.setEndIconOnClickListener(new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformCreateOrderSenderFragment.this.a("scan_to_claim_biza_click");
            androidx.navigation.o oVarB = id.anteraja.maa.agent.view.ui.createorder.m.b();
            kotlin.jvm.internal.j.a((Object) oVarB, "PlatformCreateOrderSende…tToPlatformScanFragment()");
            v.a(view).a(oVarB);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).bb()) {
                PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).bl();
                if (!kotlin.jvm.internal.j.a((Object) PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).am().a(), (Object) true)) {
                    PlatformCreateOrderSenderFragment.this.h();
                    androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.m.a();
                    kotlin.jvm.internal.j.a((Object) oVarA, "PlatformCreateOrderSende…mentToRecipientFragment()");
                    v.a(view).a(oVarA);
                } else {
                    PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).aU();
                    UiHelper uiHelper = UiHelper.f16652a;
                    androidx.fragment.app.f fVarRequireActivity = PlatformCreateOrderSenderFragment.this.requireActivity();
                    kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                    uiHelper.a((Activity) fVarRequireActivity);
                }
            }
            UiHelper uiHelper2 = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity2 = PlatformCreateOrderSenderFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            uiHelper2.a((Activity) fVarRequireActivity2);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = PlatformCreateOrderSenderFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            PlatformCreateOrderSenderFragment.this.startActivityForResult(w.c(fVarRequireActivity, MaaDistrictActivity.class), 1002);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(PlatformCreateOrderSenderFragment.this.requireContext()).a(PlatformCreateOrderSenderFragment.d(PlatformCreateOrderSenderFragment.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.createorder.PlatformCreateOrderSenderFragment.e.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    PlatformCreateOrderSenderFragment.this.a().n.setText((CharSequence) PlatformCreateOrderSenderFragment.this.f15172c.get(i));
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = PlatformCreateOrderSenderFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentC = w.c(fVarRequireActivity, MaaMapsActivity.class);
            String strBn = PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).bn();
            if (strBn != null) {
                intentC.putExtra("type", "update");
                intentC.putExtra("geoloc", strBn);
            }
            PlatformCreateOrderSenderFragment.this.startActivityForResult(intentC, 1004);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = PlatformCreateOrderSenderFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentC = w.c(fVarRequireActivity, MaaPickShipperAddressBookActivity.class);
            intentC.putExtra("labelTitle", "Pilih Pengirim");
            PlatformCreateOrderSenderFragment.this.startActivityForResult(intentC, 1020);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = PlatformCreateOrderSenderFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).g().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void e() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15173d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.g().a(getViewLifecycleOwner(), new h());
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15173d;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.n().a(getViewLifecycleOwner(), new i());
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f15173d;
        if (maaCreateOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel3.an().a(getViewLifecycleOwner(), new j());
        MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.f15173d;
        if (maaCreateOrderViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel4.al().a(getViewLifecycleOwner(), new k());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "list", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<List<? extends String>> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<String> list) {
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                PlatformCreateOrderSenderFragment.this.a(new ArrayList());
            } else {
                PlatformCreateOrderSenderFragment.this.a(list);
            }
            PlatformCreateOrderSenderFragment.this.j();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            Toast.makeText(PlatformCreateOrderSenderFragment.this.requireActivity(), "Alamat pengirim telah tersimpan", 0).show();
            androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.m.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "PlatformCreateOrderSende…mentToRecipientFragment()");
            v.a(PlatformCreateOrderSenderFragment.this.a().d()).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements x<Boolean> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).al().b(false);
                PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).bl();
                if (kotlin.jvm.internal.j.a((Object) PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).am().a(), (Object) true)) {
                    PlatformCreateOrderSenderFragment.this.g();
                    return;
                }
                PlatformCreateOrderSenderFragment.this.h();
                androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.h.a();
                kotlin.jvm.internal.j.a((Object) oVarA, "MaaCreateOrderSenderFrag…mentToRecipientFragment()");
                v.a(PlatformCreateOrderSenderFragment.this.a().d()).a(oVarA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        SpannableString spannableString = new SpannableString(getString(b.l.bE));
        spannableString.setSpan(new StyleSpan(2), 31, spannableString.length(), 33);
        String string = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_yes)");
        String string2 = getString(b.l.z);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_btn_no)");
        id.anteraja.maa.common.utils.m.b(fVar, true, (32 & 4) != 0 ? (Integer) null : null, spannableString, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : string2, (32 & 64) != 0, this.f);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderSenderFragment$exitListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                PlatformCreateOrderSenderFragment.this.requireActivity().finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        kl klVar = this.f15170a;
        if (klVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        SwitchMaterial switchMaterial = klVar.u;
        kotlin.jvm.internal.j.a((Object) switchMaterial, "binding.smSaveAddress");
        if (switchMaterial.isChecked()) {
            androidx.fragment.app.f fVarRequireActivity = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            id.anteraja.maa.common.utils.m.c(fVarRequireActivity, true, null, "Apakah anda yakin untuk menyimpan alamat?", "Yes", "No", false, this.g);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderSenderFragment$saveAddressListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements CustomDialogListener {
        o() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = id.anteraja.maa.agent.view.ui.createorder.l.$EnumSwitchMapping$0[button.ordinal()];
            if (i == 1) {
                PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).c("SHIPPER");
                PlatformCreateOrderSenderFragment.b(PlatformCreateOrderSenderFragment.this).aS();
            } else {
                if (i != 2) {
                    return;
                }
                androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.h.a();
                kotlin.jvm.internal.j.a((Object) oVarA, "MaaCreateOrderSenderFrag…mentToRecipientFragment()");
                v.a(PlatformCreateOrderSenderFragment.this.a().d()).a(oVarA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        Bundle bundle = new Bundle();
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15173d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("sender_name", maaCreateOrderViewModel.j().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15173d;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("sender_phone_numbers", maaCreateOrderViewModel2.k().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f15173d;
        if (maaCreateOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("sender_address", maaCreateOrderViewModel3.l().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.f15173d;
        if (maaCreateOrderViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("sender_city", maaCreateOrderViewModel4.m().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel5 = this.f15173d;
        if (maaCreateOrderViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("sender_district", maaCreateOrderViewModel5.m().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel6 = this.f15173d;
        if (maaCreateOrderViewModel6 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("sender_province", maaCreateOrderViewModel6.m().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel7 = this.f15173d;
        if (maaCreateOrderViewModel7 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("sender_postal_code", maaCreateOrderViewModel7.o().a());
        FirebaseAnalytics firebaseAnalytics = this.e;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a("confirm_sender_details", bundle);
        }
    }

    private final void i() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15173d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        if (maaCreateOrderViewModel.getAA()) {
            return;
        }
        kl klVar = this.f15170a;
        if (klVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        klVar.B.setEndIconMode(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.f15172c = arrayList;
        arrayList.add(getString(b.l.f11215a));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f15172c.add(list.get(i2));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderSenderFragment$refreshPostalCodeList$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n extends ArrayAdapter<String> {
        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        n(Context context, int i, List list) {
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
        this.f15171b = new n(requireContext(), b.g.dY, this.f15172c);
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
            MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15173d;
            if (maaCreateOrderViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaCreateOrderViewModel.a(district);
            List<String> listB = kotlin.text.n.b((CharSequence) district.getPostalCode(), new String[]{","}, false, 0, 6, (Object) null);
            MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15173d;
            if (maaCreateOrderViewModel2 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaCreateOrderViewModel2.d(district.getFullName());
            kl klVar = this.f15170a;
            if (klVar == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            TextInputEditText textInputEditText = klVar.n;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etKodePos");
            textInputEditText.setText((CharSequence) null);
            MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f15173d;
            if (maaCreateOrderViewModel3 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaCreateOrderViewModel3.a(listB);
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
                MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.f15173d;
                if (maaCreateOrderViewModel4 == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaCreateOrderViewModel4.a(maaAddress);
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
        MaaCreateOrderViewModel maaCreateOrderViewModel5 = this.f15173d;
        if (maaCreateOrderViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel5.e(stringExtra);
        MaaCreateOrderViewModel maaCreateOrderViewModel6 = this.f15173d;
        if (maaCreateOrderViewModel6 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel6.f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        FirebaseAnalytics firebaseAnalytics = this.e;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a(str, new Bundle());
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15173d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.bJ();
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15173d;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.bL();
    }
}
