package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.c;
import androidx.databinding.ViewDataBinding;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.model.MaaRecipient;
import id.anteraja.maa.agent.viewmodel.MaaAddAddressBookViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.District;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004*\u0001\u0019\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\"\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\u0012\u0010)\u001a\u00020\u001e2\b\u0010*\u001a\u0004\u0018\u00010+H\u0014J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u0011H\u0016J\u0016\u0010.\u001a\u00020\u001e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001400H\u0002J\b\u00101\u001a\u00020\u001eH\u0002J\b\u00102\u001a\u00020\u001eH\u0002J\b\u00103\u001a\u00020\u001eH\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaConsigneeAddressEditFormActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/google/android/gms/maps/OnMapReadyCallback;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaConsigneeAddressFormBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaConsigneeAddressFormBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaConsigneeAddressFormBinding;)V", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getMFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setMFirebaseAnalytics", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "mMap", "Lcom/google/android/gms/maps/GoogleMap;", "postalCodeList", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "updateAddressListener", "id/anteraja/maa/agent/view/ui/MaaConsigneeAddressEditFormActivity$updateAddressListener$1", "Lid/anteraja/maa/agent/view/ui/MaaConsigneeAddressEditFormActivity$updateAddressListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaAddAddressBookViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "confirmUpdateAddress", "initMap", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onMapReady", "googleMap", "populatePostalCodeList", "list", BuildConfig.FLAVOR, "refreshPostalCodeList", "sendEventLog", "setMarker", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaConsigneeAddressEditFormActivity extends androidx.appcompat.app.d implements com.google.android.gms.maps.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.ac f13386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayAdapter<String> f13387b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaAddAddressBookViewModel f13389d;
    private com.google.android.gms.maps.c e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f13388c = new ArrayList<>();
    private final j f = new j();

    public static final /* synthetic */ MaaAddAddressBookViewModel a(MaaConsigneeAddressEditFormActivity maaConsigneeAddressEditFormActivity) {
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = maaConsigneeAddressEditFormActivity.f13389d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaAddAddressBookViewModel;
    }

    public static final /* synthetic */ ArrayAdapter c(MaaConsigneeAddressEditFormActivity maaConsigneeAddressEditFormActivity) {
        ArrayAdapter<String> arrayAdapter = maaConsigneeAddressEditFormActivity.f13387b;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerArrayAdapter");
        }
        return arrayAdapter;
    }

    public final id.anteraja.maa.agent.b.ac a() {
        id.anteraja.maa.agent.b.ac acVar = this.f13386a;
        if (acVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return acVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaAddAddressBookViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ookViewModel::class.java)");
        this.f13389d = (MaaAddAddressBookViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.s);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…a_consignee_address_form)");
        id.anteraja.maa.agent.b.ac acVar = (id.anteraja.maa.agent.b.ac) viewDataBindingA;
        this.f13386a = acVar;
        if (acVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        acVar.a((androidx.lifecycle.p) this);
        id.anteraja.maa.agent.b.ac acVar2 = this.f13386a;
        if (acVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13389d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        acVar2.a(maaAddAddressBookViewModel);
        Serializable serializableExtra = getIntent().getSerializableExtra("address");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaAddress");
        }
        MaaAddress maaAddress = (MaaAddress) serializableExtra;
        MaaAddAddressBookViewModel maaAddAddressBookViewModel2 = this.f13389d;
        if (maaAddAddressBookViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel2.b(maaAddress);
        MaaAddAddressBookViewModel maaAddAddressBookViewModel3 = this.f13389d;
        if (maaAddAddressBookViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel3.e().b(maaAddress);
        MaaAddAddressBookViewModel maaAddAddressBookViewModel4 = this.f13389d;
        if (maaAddAddressBookViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel4.c("RECEIVER");
        b();
        c();
        d();
    }

    private final void b() {
        a(new ArrayList());
        e();
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13389d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel.ac();
        g();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaConsigneeAddressEditFormActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaConsigneeAddressEditFormActivity.this);
        }
    }

    private final void c() {
        id.anteraja.maa.agent.b.ac acVar = this.f13386a;
        if (acVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        acVar.f11227c.setOnClickListener(new a());
        id.anteraja.maa.agent.b.ac acVar2 = this.f13386a;
        if (acVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        acVar2.f11228d.setOnClickListener(new b());
        id.anteraja.maa.agent.b.ac acVar3 = this.f13386a;
        if (acVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        acVar3.i.setOnClickListener(new c());
        id.anteraja.maa.agent.b.ac acVar4 = this.f13386a;
        if (acVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        acVar4.j.setOnClickListener(new d());
        id.anteraja.maa.agent.b.ac acVar5 = this.f13386a;
        if (acVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        acVar5.f.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaConsigneeAddressEditFormActivity.a(MaaConsigneeAddressEditFormActivity.this).V()) {
                UiHelper.f16652a.a((Activity) MaaConsigneeAddressEditFormActivity.this);
                MaaConsigneeAddressEditFormActivity.this.h();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaConsigneeAddressEditFormActivity.this.startActivityForResult(id.anteraja.maa.common.utils.w.c(MaaConsigneeAddressEditFormActivity.this, MaaDistrictActivity.class), 1002);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(MaaConsigneeAddressEditFormActivity.this).a(MaaConsigneeAddressEditFormActivity.c(MaaConsigneeAddressEditFormActivity.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.MaaConsigneeAddressEditFormActivity.d.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MaaConsigneeAddressEditFormActivity.this.a().j.setText((CharSequence) MaaConsigneeAddressEditFormActivity.this.f13388c.get(i));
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
            Intent intentC = id.anteraja.maa.common.utils.w.c(MaaConsigneeAddressEditFormActivity.this, MaaMapsActivity.class);
            String strAb = MaaConsigneeAddressEditFormActivity.a(MaaConsigneeAddressEditFormActivity.this).ab();
            if (strAb != null) {
                intentC.putExtra("type", "update");
                intentC.putExtra("geoloc", strAb);
            }
            MaaConsigneeAddressEditFormActivity.this.startActivityForResult(intentC, 1004);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "list", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<List<? extends String>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<String> list) {
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                MaaConsigneeAddressEditFormActivity.this.a(new ArrayList());
            } else {
                MaaConsigneeAddressEditFormActivity.this.a(list);
            }
            MaaConsigneeAddressEditFormActivity.this.e();
        }
    }

    private final void d() {
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13389d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaConsigneeAddressEditFormActivity maaConsigneeAddressEditFormActivity = this;
        maaAddAddressBookViewModel.u().a(maaConsigneeAddressEditFormActivity, new f());
        MaaAddAddressBookViewModel maaAddAddressBookViewModel2 = this.f13389d;
        if (maaAddAddressBookViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel2.x().a(maaConsigneeAddressEditFormActivity, new g());
        MaaAddAddressBookViewModel maaAddAddressBookViewModel3 = this.f13389d;
        if (maaAddAddressBookViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel3.E().a(maaConsigneeAddressEditFormActivity, new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaConsigneeAddressEditFormActivity.this.f();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                MaaConsigneeAddressEditFormActivity maaConsigneeAddressEditFormActivity = MaaConsigneeAddressEditFormActivity.this;
                maaConsigneeAddressEditFormActivity.setResult(-1, maaConsigneeAddressEditFormActivity.getIntent());
                MaaConsigneeAddressEditFormActivity.this.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.f13388c = arrayList;
        arrayList.add(getString(b.l.f11215a));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f13388c.add(list.get(i2));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaConsigneeAddressEditFormActivity$refreshPostalCodeList$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i extends ArrayAdapter<String> {
        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        i(Context context, int i, List list) {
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
    public final void e() {
        this.f13387b = new i(this, b.g.dY, this.f13388c);
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        String stringExtra2;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1 || requestCode != 1002) {
            if (resultCode == -1 && requestCode == 1004) {
                String str = BuildConfig.FLAVOR;
                if (data == null || (stringExtra = data.getStringExtra("address")) == null) {
                    stringExtra = BuildConfig.FLAVOR;
                }
                if (data != null && (stringExtra2 = data.getStringExtra("geoloc")) != null) {
                    str = stringExtra2;
                }
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13389d;
                if (maaAddAddressBookViewModel == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaAddAddressBookViewModel.h(stringExtra);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel2 = this.f13389d;
                if (maaAddAddressBookViewModel2 == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaAddAddressBookViewModel2.i(str);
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
        MaaAddAddressBookViewModel maaAddAddressBookViewModel3 = this.f13389d;
        if (maaAddAddressBookViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel3.b(district);
        List<String> listB = kotlin.text.n.b((CharSequence) district.getPostalCode(), new String[]{","}, false, 0, 6, (Object) null);
        MaaAddAddressBookViewModel maaAddAddressBookViewModel4 = this.f13389d;
        if (maaAddAddressBookViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel4.g(district.getFullName());
        id.anteraja.maa.agent.b.ac acVar = this.f13386a;
        if (acVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputEditText textInputEditText = acVar.j;
        kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etKodePos");
        textInputEditText.setText((CharSequence) null);
        MaaAddAddressBookViewModel maaAddAddressBookViewModel5 = this.f13389d;
        if (maaAddAddressBookViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel5.b(listB);
    }

    @Override // com.google.android.gms.maps.e
    public void a(com.google.android.gms.maps.c cVar) {
        kotlin.jvm.internal.j.c(cVar, "googleMap");
        this.e = cVar;
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        Double dB;
        Double dB2;
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13389d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String strA = maaAddAddressBookViewModel.y().a();
        double dDoubleValue = (strA == null || (dB2 = kotlin.text.n.b(strA)) == null) ? -6.2d : dB2.doubleValue();
        MaaAddAddressBookViewModel maaAddAddressBookViewModel2 = this.f13389d;
        if (maaAddAddressBookViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String strA2 = maaAddAddressBookViewModel2.z().a();
        LatLng latLng = new LatLng(dDoubleValue, (strA2 == null || (dB = kotlin.text.n.b(strA2)) == null) ? 106.816666d : dB.doubleValue());
        com.google.android.gms.maps.c cVar = this.e;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("mMap");
        }
        cVar.a(new com.google.android.gms.maps.model.d().a(latLng).a("Marker in Sydney"));
        com.google.android.gms.maps.c cVar2 = this.e;
        if (cVar2 == null) {
            kotlin.jvm.internal.j.b("mMap");
        }
        cVar2.a(com.google.android.gms.maps.b.a(latLng, 15.0f), 2000, null);
    }

    private final void g() {
        androidx.fragment.app.e eVarC = getSupportFragmentManager().c(b.f.jK);
        if (!(eVarC instanceof SupportMapFragment)) {
            eVarC = null;
        }
        SupportMapFragment supportMapFragment = (SupportMapFragment) eVarC;
        if (supportMapFragment != null) {
            supportMapFragment.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        MaaConsigneeAddressEditFormActivity maaConsigneeAddressEditFormActivity = this;
        StringBuilder sb = new StringBuilder();
        sb.append("Apakah anda yakin ingin mengubah alamat \"");
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13389d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaRecipient maaRecipientA = maaAddAddressBookViewModel.c().a();
        sb.append(maaRecipientA != null ? maaRecipientA.getName() : null);
        sb.append("\" ?");
        id.anteraja.maa.common.utils.m.c(maaConsigneeAddressEditFormActivity, true, null, sb.toString(), "Yes", "No", false, this.f);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaConsigneeAddressEditFormActivity$updateAddressListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (r.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            MaaConsigneeAddressEditFormActivity.a(MaaConsigneeAddressEditFormActivity.this).P();
        }
    }
}
