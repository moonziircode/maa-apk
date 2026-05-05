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
import id.anteraja.maa.agent.b.dr;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003*\u0001\u0019\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020 H\u0002J\b\u0010$\u001a\u00020 H\u0002J\"\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\u0012\u0010+\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\u0010\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020\u0013H\u0016J\u0016\u00100\u001a\u00020 2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001602H\u0002J\b\u00103\u001a\u00020 H\u0002J\b\u00104\u001a\u00020 H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaShipperAddressFormActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/google/android/gms/maps/OnMapReadyCallback;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaShipperAddressFormBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaShipperAddressFormBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaShipperAddressFormBinding;)V", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getMFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setMFirebaseAnalytics", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "mMap", "Lcom/google/android/gms/maps/GoogleMap;", "postalCodeList", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "saveAddressListener", "id/anteraja/maa/agent/view/ui/MaaShipperAddressFormActivity$saveAddressListener$1", "Lid/anteraja/maa/agent/view/ui/MaaShipperAddressFormActivity$saveAddressListener$1;", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaAddAddressBookViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "confirmSaveAddress", "initMap", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onMapReady", "googleMap", "populatePostalCodeList", "list", BuildConfig.FLAVOR, "refreshPostalCodeList", "setMarker", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaShipperAddressFormActivity extends androidx.appcompat.app.d implements com.google.android.gms.maps.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dr f13964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayAdapter<String> f13965b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaAddAddressBookViewModel f13967d;
    private com.google.android.gms.location.b e;
    private com.google.android.gms.maps.c f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f13966c = new ArrayList<>();
    private final l g = new l();

    public static final /* synthetic */ MaaAddAddressBookViewModel a(MaaShipperAddressFormActivity maaShipperAddressFormActivity) {
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = maaShipperAddressFormActivity.f13967d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaAddAddressBookViewModel;
    }

    public static final /* synthetic */ ArrayAdapter b(MaaShipperAddressFormActivity maaShipperAddressFormActivity) {
        ArrayAdapter<String> arrayAdapter = maaShipperAddressFormActivity.f13965b;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerArrayAdapter");
        }
        return arrayAdapter;
    }

    public final dr a() {
        dr drVar = this.f13964a;
        if (drVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return drVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaAddAddressBookViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ookViewModel::class.java)");
        this.f13967d = (MaaAddAddressBookViewModel) aeVarA;
        MaaShipperAddressFormActivity maaShipperAddressFormActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaShipperAddressFormActivity, b.g.ap);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…maa_shipper_address_form)");
        dr drVar = (dr) viewDataBindingA;
        this.f13964a = drVar;
        if (drVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        drVar.a((androidx.lifecycle.p) this);
        dr drVar2 = this.f13964a;
        if (drVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13967d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        drVar2.a(maaAddAddressBookViewModel);
        com.google.android.gms.location.b bVarA = com.google.android.gms.location.f.a((Activity) maaShipperAddressFormActivity);
        kotlin.jvm.internal.j.a((Object) bVarA, "LocationServices.getFuse…ationProviderClient(this)");
        this.e = bVarA;
        b();
        c();
        d();
    }

    private final void b() {
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13967d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String stringExtra = getIntent().getStringExtra("labelTitle");
        kotlin.jvm.internal.j.a((Object) stringExtra, "intent.getStringExtra(\"labelTitle\")");
        maaAddAddressBookViewModel.a(stringExtra);
        a(new ArrayList());
        f();
        MaaAddAddressBookViewModel maaAddAddressBookViewModel2 = this.f13967d;
        if (maaAddAddressBookViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel2.ac();
        h();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaShipperAddressFormActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaShipperAddressFormActivity.this);
        }
    }

    private final void c() {
        dr drVar = this.f13964a;
        if (drVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        drVar.f11350c.setOnClickListener(new a());
        dr drVar2 = this.f13964a;
        if (drVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        drVar2.f11351d.setOnClickListener(new b());
        dr drVar3 = this.f13964a;
        if (drVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        drVar3.i.setOnClickListener(new c());
        dr drVar4 = this.f13964a;
        if (drVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        drVar4.j.setOnClickListener(new d());
        dr drVar5 = this.f13964a;
        if (drVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        drVar5.f.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaShipperAddressFormActivity.a(MaaShipperAddressFormActivity.this).U()) {
                MaaShipperAddressFormActivity.a(MaaShipperAddressFormActivity.this).T();
                UiHelper.f16652a.a((Activity) MaaShipperAddressFormActivity.this);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaShipperAddressFormActivity.this.startActivityForResult(id.anteraja.maa.common.utils.w.c(MaaShipperAddressFormActivity.this, MaaDistrictActivity.class), 1002);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(MaaShipperAddressFormActivity.this).a(MaaShipperAddressFormActivity.b(MaaShipperAddressFormActivity.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.MaaShipperAddressFormActivity.d.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MaaShipperAddressFormActivity.this.a().j.setText((CharSequence) MaaShipperAddressFormActivity.this.f13966c.get(i));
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
            Intent intentC = id.anteraja.maa.common.utils.w.c(MaaShipperAddressFormActivity.this, MaaMapsActivity.class);
            String strZ = MaaShipperAddressFormActivity.a(MaaShipperAddressFormActivity.this).Z();
            if (strZ != null) {
                intentC.putExtra("type", "update");
                intentC.putExtra("geoloc", strZ);
            }
            MaaShipperAddressFormActivity.this.startActivityForResult(intentC, 1004);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaShipperAddressFormActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaShipperAddressFormActivity.a(MaaShipperAddressFormActivity.this).f().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void d() {
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13967d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaShipperAddressFormActivity maaShipperAddressFormActivity = this;
        maaAddAddressBookViewModel.f().a(maaShipperAddressFormActivity, new f());
        MaaAddAddressBookViewModel maaAddAddressBookViewModel2 = this.f13967d;
        if (maaAddAddressBookViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel2.k().a(maaShipperAddressFormActivity, new g());
        MaaAddAddressBookViewModel maaAddAddressBookViewModel3 = this.f13967d;
        if (maaAddAddressBookViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel3.n().a(maaShipperAddressFormActivity, new h());
        MaaAddAddressBookViewModel maaAddAddressBookViewModel4 = this.f13967d;
        if (maaAddAddressBookViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel4.C().a(maaShipperAddressFormActivity, new i());
        MaaAddAddressBookViewModel maaAddAddressBookViewModel5 = this.f13967d;
        if (maaAddAddressBookViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel5.A().a(maaShipperAddressFormActivity, new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "list", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<List<? extends String>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<String> list) {
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                MaaShipperAddressFormActivity.this.a(new ArrayList());
            } else {
                MaaShipperAddressFormActivity.this.a(list);
            }
            MaaShipperAddressFormActivity.this.f();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaShipperAddressFormActivity.this.g();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null && bool.booleanValue() && kotlin.jvm.internal.j.a((Object) MaaShipperAddressFormActivity.a(MaaShipperAddressFormActivity.this).getAs(), (Object) "SHIPPER")) {
                MaaShipperAddressFormActivity.this.setResult(-1, new Intent());
                MaaShipperAddressFormActivity.this.finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaShipperAddressFormActivity.a(MaaShipperAddressFormActivity.this).A().b(false);
                MaaShipperAddressFormActivity.a(MaaShipperAddressFormActivity.this).W();
                MaaShipperAddressFormActivity.this.e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        id.anteraja.maa.common.utils.m.c(this, true, null, "Apakah anda yakin untuk menyimpan alamat?", "Yes", "No", false, this.g);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperAddressFormActivity$saveAddressListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = ar.$EnumSwitchMapping$0[button.ordinal()];
            if (i == 1) {
                MaaShipperAddressFormActivity.a(MaaShipperAddressFormActivity.this).c("SHIPPER");
                MaaShipperAddressFormActivity.a(MaaShipperAddressFormActivity.this).Q();
            } else {
                if (i != 2) {
                    return;
                }
                MaaShipperAddressFormActivity.this.setResult(-1, new Intent());
                MaaShipperAddressFormActivity.this.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.f13966c = arrayList;
        arrayList.add(getString(b.l.f11215a));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f13966c.add(list.get(i2));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperAddressFormActivity$refreshPostalCodeList$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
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
    public final void f() {
        this.f13965b = new k(this, b.g.dY, this.f13966c);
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
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13967d;
                if (maaAddAddressBookViewModel == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaAddAddressBookViewModel.e(stringExtra);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel2 = this.f13967d;
                if (maaAddAddressBookViewModel2 == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaAddAddressBookViewModel2.f(str);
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
        MaaAddAddressBookViewModel maaAddAddressBookViewModel3 = this.f13967d;
        if (maaAddAddressBookViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel3.a(district);
        List<String> listB = kotlin.text.n.b((CharSequence) district.getPostalCode(), new String[]{","}, false, 0, 6, (Object) null);
        MaaAddAddressBookViewModel maaAddAddressBookViewModel4 = this.f13967d;
        if (maaAddAddressBookViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel4.d(district.getFullName());
        dr drVar = this.f13964a;
        if (drVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TextInputEditText textInputEditText = drVar.j;
        kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etKodePos");
        textInputEditText.setText((CharSequence) null);
        MaaAddAddressBookViewModel maaAddAddressBookViewModel5 = this.f13967d;
        if (maaAddAddressBookViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaAddAddressBookViewModel5.a(listB);
    }

    @Override // com.google.android.gms.maps.e
    public void a(com.google.android.gms.maps.c cVar) {
        kotlin.jvm.internal.j.c(cVar, "googleMap");
        this.f = cVar;
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Double dB;
        Double dB2;
        MaaAddAddressBookViewModel maaAddAddressBookViewModel = this.f13967d;
        if (maaAddAddressBookViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String strA = maaAddAddressBookViewModel.o().a();
        double dDoubleValue = (strA == null || (dB2 = kotlin.text.n.b(strA)) == null) ? -6.2d : dB2.doubleValue();
        MaaAddAddressBookViewModel maaAddAddressBookViewModel2 = this.f13967d;
        if (maaAddAddressBookViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String strA2 = maaAddAddressBookViewModel2.p().a();
        LatLng latLng = new LatLng(dDoubleValue, (strA2 == null || (dB = kotlin.text.n.b(strA2)) == null) ? 106.816666d : dB.doubleValue());
        com.google.android.gms.maps.c cVar = this.f;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("mMap");
        }
        cVar.a(new com.google.android.gms.maps.model.d().a(latLng).a("Marker in Sydney"));
        com.google.android.gms.maps.c cVar2 = this.f;
        if (cVar2 == null) {
            kotlin.jvm.internal.j.b("mMap");
        }
        cVar2.a(com.google.android.gms.maps.b.a(latLng, 15.0f), 2000, null);
    }

    private final void h() {
        androidx.fragment.app.e eVarC = getSupportFragmentManager().c(b.f.jK);
        if (!(eVarC instanceof SupportMapFragment)) {
            eVarC = null;
        }
        SupportMapFragment supportMapFragment = (SupportMapFragment) eVarC;
        if (supportMapFragment != null) {
            supportMapFragment.a(this);
        }
    }
}
