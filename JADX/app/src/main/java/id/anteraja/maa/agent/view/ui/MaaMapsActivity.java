package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.app.c;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.widget.Autocomplete;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.bv;
import id.anteraja.maa.agent.view.listener.MapStateListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u000f\u0018\u0000 92\u00020\u00012\u00020\u0002:\u00019B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\"\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\u0012\u0010&\u001a\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\u0010\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u0012H\u0016J\b\u0010+\u001a\u00020\u0019H\u0014J-\u0010,\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u000e\u0010-\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0.2\u0006\u0010/\u001a\u000200H\u0016¢\u0006\u0002\u00101J\b\u00102\u001a\u00020\u0019H\u0014J\b\u00103\u001a\u00020\u0019H\u0002J\b\u00104\u001a\u00020\u0019H\u0002J\b\u00105\u001a\u00020\u0019H\u0002J\u0012\u00106\u001a\u00020\u00192\b\u00107\u001a\u0004\u0018\u000108H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaMapsActivity;", "Landroidx/fragment/app/FragmentActivity;", "Lcom/google/android/gms/maps/OnMapReadyCallback;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaMapsBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaMapsBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaMapsBinding;)V", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "geoloc", BuildConfig.FLAVOR, "mLocationCallback", "id/anteraja/maa/agent/view/ui/MaaMapsActivity$mLocationCallback$1", "Lid/anteraja/maa/agent/view/ui/MaaMapsActivity$mLocationCallback$1;", "mMap", "Lcom/google/android/gms/maps/GoogleMap;", "mapFragment", "Lid/anteraja/maa/agent/view/ui/TouchableMapFragment;", "pickAddress", "pickCoordinate", "Lcom/google/android/gms/maps/model/LatLng;", "getLocation", BuildConfig.FLAVOR, "gpsAction", "initLocationTracking", "initView", "initViewEvent", "isGPSEnabled", BuildConfig.FLAVOR, "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onMapReady", "googleMap", "onPause", "onRequestPermissionsResult", "permissions", BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "requestNewData", "showGPSDisabledAlertToUser", "startAutocompleteActivity", "updateMapLocation", "location", "Landroid/location/Location;", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaMapsActivity extends androidx.fragment.app.f implements com.google.android.gms.maps.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13641b = new a(null);
    private static String j;
    private static boolean k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bv f13642a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.gms.maps.c f13643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TouchableMapFragment f13644d;
    private com.google.android.gms.location.b e;
    private LatLng h;
    private String f = BuildConfig.FLAVOR;
    private String g = BuildConfig.FLAVOR;
    private final h i = new h();

    public static final /* synthetic */ com.google.android.gms.maps.c f(MaaMapsActivity maaMapsActivity) {
        com.google.android.gms.maps.c cVar = maaMapsActivity.f13643c;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("mMap");
        }
        return cVar;
    }

    public final bv a() {
        bv bvVar = this.f13642a;
        if (bvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return bvVar;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaMapsActivity$Companion;", BuildConfig.FLAVOR, "()V", "mGetCurrent", BuildConfig.FLAVOR, "type", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra("type");
        if (stringExtra == null) {
            stringExtra = "create";
        }
        j = stringExtra;
        if (stringExtra == null) {
            kotlin.jvm.internal.j.b("type");
        }
        if (kotlin.jvm.internal.j.a((Object) stringExtra, (Object) "update")) {
            String stringExtra2 = getIntent().getStringExtra("geoloc");
            if (stringExtra2 == null) {
                stringExtra2 = BuildConfig.FLAVOR;
            }
            this.f = stringExtra2;
        }
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.R);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…layout.activity_maa_maps)");
        this.f13642a = (bv) viewDataBindingA;
        b();
        c();
    }

    private final void b() {
        MaaMapsActivity maaMapsActivity = this;
        com.google.android.gms.maps.d.a(maaMapsActivity);
        androidx.fragment.app.e eVarC = getSupportFragmentManager().c(b.f.lf);
        if (eVarC == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.view.ui.TouchableMapFragment");
        }
        TouchableMapFragment touchableMapFragment = (TouchableMapFragment) eVarC;
        this.f13644d = touchableMapFragment;
        if (touchableMapFragment == null) {
            kotlin.jvm.internal.j.b("mapFragment");
        }
        touchableMapFragment.a(this);
        com.google.android.gms.location.b bVarA = com.google.android.gms.location.f.a((Activity) this);
        kotlin.jvm.internal.j.a((Object) bVarA, "LocationServices.getFuse…ationProviderClient(this)");
        this.e = bVarA;
        Context applicationContext = getApplicationContext();
        String strA = id.anteraja.maa.common.utils.p.a(maaMapsActivity, "com.google.android.geo.API_KEY");
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        Places.initialize(applicationContext, strA);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaMapsActivity.this.g();
        }
    }

    private final void c() {
        bv bvVar = this.f13642a;
        if (bvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bvVar.h.setOnClickListener(new d());
        bv bvVar2 = this.f13642a;
        if (bvVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bvVar2.f11289d.setOnClickListener(new e());
        bv bvVar3 = this.f13642a;
        if (bvVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bvVar3.f11288c.setOnClickListener(new f());
        bv bvVar4 = this.f13642a;
        if (bvVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bvVar4.e.setOnClickListener(new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ProgressBar progressBar = MaaMapsActivity.this.a().k;
            kotlin.jvm.internal.j.a((Object) progressBar, "binding.progressLocation");
            progressBar.setVisibility(0);
            AppCompatButton appCompatButton = MaaMapsActivity.this.a().e;
            kotlin.jvm.internal.j.a((Object) appCompatButton, "binding.btnPinLocation");
            appCompatButton.setVisibility(8);
            MaaMapsActivity.k = true;
            MaaMapsActivity.this.i();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaMapsActivity.this.onBackPressed();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intent intentPutExtra = new Intent().putExtra("geoloc", MaaMapsActivity.this.f).putExtra("address", MaaMapsActivity.this.g);
            kotlin.jvm.internal.j.a((Object) intentPutExtra, "Intent()\n               …a(\"address\", pickAddress)");
            MaaMapsActivity.this.setResult(-1, intentPutExtra);
            MaaMapsActivity.this.finish();
        }
    }

    private final boolean d() {
        Object systemService = getSystemService("location");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.location.LocationManager");
        }
        return ((LocationManager) systemService).isProviderEnabled("gps");
    }

    private final void e() {
        if (d()) {
            if (androidx.core.content.a.b(this, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                bv bvVar = this.f13642a;
                if (bvVar == null) {
                    kotlin.jvm.internal.j.b("binding");
                }
                FontButton fontButton = bvVar.f11289d;
                kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnCurrentLocation");
                fontButton.setVisibility(0);
                k = false;
                i();
                return;
            }
            androidx.core.app.a.a(this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 1004);
            return;
        }
        bv bvVar2 = this.f13642a;
        if (bvVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontButton fontButton2 = bvVar2.f11289d;
        kotlin.jvm.internal.j.a((Object) fontButton2, "binding.btnCurrentLocation");
        fontButton2.setVisibility(8);
        f();
    }

    private final void f() {
        c.a aVar = new c.a(this);
        aVar.b(getString(b.l.bY)).a(false).a(getString(b.l.bZ), new i()).b(getString(b.l.f11218d), new j());
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "alertDialogBuilder.create()");
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements DialogInterface.OnClickListener {
        i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            MaaMapsActivity.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class j implements DialogInterface.OnClickListener {
        j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            MaaMapsActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Intent intentBuild = new Autocomplete.IntentBuilder(AutocompleteActivityMode.OVERLAY, kotlin.collections.j.b(Place.Field.ID, Place.Field.NAME, Place.Field.LAT_LNG)).setCountry("ID").build(this);
        kotlin.jvm.internal.j.a((Object) intentBuild, "Autocomplete.IntentBuild…             .build(this)");
        startActivityForResult(intentBuild, 1006);
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            if (resultCode == 2) {
                if (data == null) {
                    kotlin.jvm.internal.j.a();
                }
                Status statusFromIntent = Autocomplete.getStatusFromIntent(data);
                kotlin.jvm.internal.j.a((Object) statusFromIntent, "Autocomplete.getStatusFromIntent(data!!)");
                Log.e(">>>", statusFromIntent.b().toString());
                return;
            }
            return;
        }
        bv bvVar = this.f13642a;
        if (bvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ConstraintLayout constraintLayout = bvVar.f;
        kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clLocationDetail");
        constraintLayout.setVisibility(0);
        if (data == null) {
            kotlin.jvm.internal.j.a();
        }
        Place placeFromIntent = Autocomplete.getPlaceFromIntent(data);
        kotlin.jvm.internal.j.a((Object) placeFromIntent, "Autocomplete.getPlaceFromIntent(data!!)");
        bv bvVar2 = this.f13642a;
        if (bvVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bvVar2.h.setText(placeFromIntent.getName());
        if (placeFromIntent.getLatLng() != null) {
            LatLng latLng = placeFromIntent.getLatLng();
            Geocoder geocoder = new Geocoder(this);
            List<Address> listA = kotlin.collections.j.a();
            if (latLng == null) {
                try {
                    kotlin.jvm.internal.j.a();
                } catch (IOException e2) {
                    Log.e(">>MAPS", String.valueOf(e2.getMessage()));
                } catch (IllegalArgumentException e3) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Latitude = ");
                    sb.append(latLng != null ? Double.valueOf(latLng.f7549a) : null);
                    sb.append(" , ");
                    sb.append("Longitude =  ");
                    sb.append(latLng != null ? Double.valueOf(latLng.f7550b) : null);
                    Log.e(">>MAPS", sb.toString(), e3);
                }
            }
            List<Address> fromLocation = geocoder.getFromLocation(latLng.f7549a, latLng.f7550b, 1);
            kotlin.jvm.internal.j.a((Object) fromLocation, "geocoder.getFromLocation…ude, latLng.longitude, 1)");
            listA = fromLocation;
            if (!listA.isEmpty()) {
                Address address = listA.get(0);
                this.f = String.valueOf(address.getLatitude()) + ", " + String.valueOf(address.getLongitude());
                String addressLine = address.getAddressLine(0);
                kotlin.jvm.internal.j.a((Object) addressLine, "address.getAddressLine(0)");
                this.g = addressLine;
                bv bvVar3 = this.f13642a;
                if (bvVar3 == null) {
                    kotlin.jvm.internal.j.b("binding");
                }
                ConstraintLayout constraintLayout2 = bvVar3.f;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clLocationDetail");
                constraintLayout2.setVisibility(0);
                bv bvVar4 = this.f13642a;
                if (bvVar4 == null) {
                    kotlin.jvm.internal.j.b("binding");
                }
                FontTextView fontTextView = bvVar4.l;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvLocationDetail");
                fontTextView.setText(this.g);
                bv bvVar5 = this.f13642a;
                if (bvVar5 == null) {
                    kotlin.jvm.internal.j.b("binding");
                }
                AppCompatButton appCompatButton = bvVar5.e;
                kotlin.jvm.internal.j.a((Object) appCompatButton, "binding.btnPinLocation");
                appCompatButton.setVisibility(0);
                com.google.android.gms.maps.c cVar = this.f13643c;
                if (cVar == null) {
                    kotlin.jvm.internal.j.b("mMap");
                }
                cVar.a(com.google.android.gms.maps.b.a(latLng, 15.0f), 2000, null);
                return;
            }
            Log.e(">>MAPS_ADDRESSES", listA.toString());
            bv bvVar6 = this.f13642a;
            if (bvVar6 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            ConstraintLayout constraintLayout3 = bvVar6.f;
            kotlin.jvm.internal.j.a((Object) constraintLayout3, "binding.clLocationDetail");
            constraintLayout3.setVisibility(0);
            bv bvVar7 = this.f13642a;
            if (bvVar7 == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            FontTextView fontTextView2 = bvVar7.l;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvLocationDetail");
            fontTextView2.setText(getString(b.l.bO));
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        e();
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        super.onPause();
        com.google.android.gms.location.b bVar = this.e;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("fusedLocationClient");
        }
        bVar.a((com.google.android.gms.location.d) this.i);
    }

    @Override // com.google.android.gms.maps.e
    public void a(com.google.android.gms.maps.c cVar) {
        kotlin.jvm.internal.j.c(cVar, "googleMap");
        this.f13643c = cVar;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("mMap");
        }
        com.google.android.gms.maps.j jVarC = cVar.c();
        kotlin.jvm.internal.j.a((Object) jVarC, "mMap.uiSettings");
        jVarC.a(false);
        h();
    }

    private final void h() {
        if (androidx.core.content.a.b(this, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            com.google.android.gms.maps.c cVar = this.f13643c;
            if (cVar == null) {
                kotlin.jvm.internal.j.b("mMap");
            }
            cVar.b();
            com.google.android.gms.maps.c cVar2 = this.f13643c;
            if (cVar2 == null) {
                kotlin.jvm.internal.j.b("mMap");
            }
            TouchableMapFragment touchableMapFragment = this.f13644d;
            if (touchableMapFragment == null) {
                kotlin.jvm.internal.j.b("mapFragment");
            }
            new b(cVar2, touchableMapFragment, this);
            return;
        }
        androidx.core.app.a.a(this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 1001);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaMapsActivity$getLocation$1", "Lid/anteraja/maa/agent/view/listener/MapStateListener;", "onMapReleased", BuildConfig.FLAVOR, "onMapSettled", "onMapTouched", "onMapUnsettled", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b extends MapStateListener {
        @Override // id.anteraja.maa.agent.view.listener.MapStateListener
        public void d() {
        }

        @Override // id.anteraja.maa.agent.view.listener.MapStateListener
        public void e() {
        }

        b(com.google.android.gms.maps.c cVar, TouchableMapFragment touchableMapFragment, Activity activity) {
            super(cVar, touchableMapFragment, activity);
        }

        @Override // id.anteraja.maa.agent.view.listener.MapStateListener
        public void c() {
            ProgressBar progressBar = MaaMapsActivity.this.a().k;
            kotlin.jvm.internal.j.a((Object) progressBar, "binding.progressLocation");
            progressBar.setVisibility(0);
            AppCompatButton appCompatButton = MaaMapsActivity.this.a().e;
            kotlin.jvm.internal.j.a((Object) appCompatButton, "binding.btnPinLocation");
            appCompatButton.setVisibility(8);
        }

        @Override // id.anteraja.maa.agent.view.listener.MapStateListener
        public void f() {
            MaaMapsActivity maaMapsActivity = MaaMapsActivity.this;
            maaMapsActivity.h = MaaMapsActivity.f(maaMapsActivity).a().f7541a;
            LatLng latLng = MaaMapsActivity.this.h;
            if (latLng != null) {
                double d2 = latLng.f7549a;
                LatLng latLng2 = MaaMapsActivity.this.h;
                if (latLng2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.google.android.gms.maps.model.LatLng");
                }
                double d3 = latLng2.f7550b;
                Geocoder geocoder = new Geocoder(MaaMapsActivity.this);
                List<Address> listA = kotlin.collections.j.a();
                try {
                    List<Address> fromLocation = geocoder.getFromLocation(d2, d3, 1);
                    kotlin.jvm.internal.j.a((Object) fromLocation, "geocoder.getFromLocation(lat, lng, 1)");
                    listA = fromLocation;
                } catch (IOException unused) {
                    ProgressBar progressBar = MaaMapsActivity.this.a().k;
                    kotlin.jvm.internal.j.a((Object) progressBar, "binding.progressLocation");
                    progressBar.setVisibility(8);
                    ConstraintLayout constraintLayout = MaaMapsActivity.this.a().f;
                    kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clLocationDetail");
                    constraintLayout.setVisibility(0);
                    FontTextView fontTextView = MaaMapsActivity.this.a().l;
                    kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvLocationDetail");
                    fontTextView.setText(MaaMapsActivity.this.getString(b.l.cs));
                    AppCompatButton appCompatButton = MaaMapsActivity.this.a().e;
                    kotlin.jvm.internal.j.a((Object) appCompatButton, "binding.btnPinLocation");
                    appCompatButton.setVisibility(8);
                } catch (IllegalArgumentException unused2) {
                    ProgressBar progressBar2 = MaaMapsActivity.this.a().k;
                    kotlin.jvm.internal.j.a((Object) progressBar2, "binding.progressLocation");
                    progressBar2.setVisibility(8);
                    ConstraintLayout constraintLayout2 = MaaMapsActivity.this.a().f;
                    kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clLocationDetail");
                    constraintLayout2.setVisibility(0);
                    FontTextView fontTextView2 = MaaMapsActivity.this.a().l;
                    kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvLocationDetail");
                    fontTextView2.setText(MaaMapsActivity.this.getString(b.l.cs));
                    AppCompatButton appCompatButton2 = MaaMapsActivity.this.a().e;
                    kotlin.jvm.internal.j.a((Object) appCompatButton2, "binding.btnPinLocation");
                    appCompatButton2.setVisibility(8);
                }
                if (!listA.isEmpty()) {
                    MaaMapsActivity.this.f = String.valueOf(listA.get(0).getLatitude()) + ", " + String.valueOf(listA.get(0).getLongitude());
                    MaaMapsActivity maaMapsActivity2 = MaaMapsActivity.this;
                    String addressLine = listA.get(0).getAddressLine(0);
                    kotlin.jvm.internal.j.a((Object) addressLine, "addresses[0].getAddressLine(0)");
                    maaMapsActivity2.g = addressLine;
                    ProgressBar progressBar3 = MaaMapsActivity.this.a().k;
                    kotlin.jvm.internal.j.a((Object) progressBar3, "binding.progressLocation");
                    progressBar3.setVisibility(8);
                    ConstraintLayout constraintLayout3 = MaaMapsActivity.this.a().f;
                    kotlin.jvm.internal.j.a((Object) constraintLayout3, "binding.clLocationDetail");
                    constraintLayout3.setVisibility(0);
                    FontTextView fontTextView3 = MaaMapsActivity.this.a().l;
                    kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvLocationDetail");
                    fontTextView3.setText(MaaMapsActivity.this.g);
                    if (kotlin.jvm.internal.j.a((Object) listA.get(0).getCountryCode(), (Object) "ID")) {
                        if (kotlin.jvm.internal.j.a((Object) "Indonesia", (Object) listA.get(0).getAddressLine(0))) {
                            AppCompatButton appCompatButton3 = MaaMapsActivity.this.a().e;
                            kotlin.jvm.internal.j.a((Object) appCompatButton3, "binding.btnPinLocation");
                            appCompatButton3.setVisibility(8);
                            return;
                        } else {
                            AppCompatButton appCompatButton4 = MaaMapsActivity.this.a().e;
                            kotlin.jvm.internal.j.a((Object) appCompatButton4, "binding.btnPinLocation");
                            appCompatButton4.setVisibility(0);
                            return;
                        }
                    }
                    AppCompatButton appCompatButton5 = MaaMapsActivity.this.a().e;
                    kotlin.jvm.internal.j.a((Object) appCompatButton5, "binding.btnPinLocation");
                    appCompatButton5.setVisibility(8);
                    return;
                }
                ProgressBar progressBar4 = MaaMapsActivity.this.a().k;
                kotlin.jvm.internal.j.a((Object) progressBar4, "binding.progressLocation");
                progressBar4.setVisibility(8);
                ConstraintLayout constraintLayout4 = MaaMapsActivity.this.a().f;
                kotlin.jvm.internal.j.a((Object) constraintLayout4, "binding.clLocationDetail");
                constraintLayout4.setVisibility(0);
                FontTextView fontTextView4 = MaaMapsActivity.this.a().l;
                kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.tvLocationDetail");
                fontTextView4.setText(MaaMapsActivity.this.getString(b.l.cs));
                AppCompatButton appCompatButton6 = MaaMapsActivity.this.a().e;
                kotlin.jvm.internal.j.a((Object) appCompatButton6, "binding.btnPinLocation");
                appCompatButton6.setVisibility(8);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.google.android.gms.maps.model.LatLng");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Location location) {
        LatLng latLng;
        if ((this.f.length() > 0) && !k) {
            List listB = kotlin.text.n.b((CharSequence) this.f, new String[]{","}, false, 0, 6, (Object) null);
            latLng = new LatLng(Double.parseDouble((String) listB.get(0)), Double.parseDouble((String) listB.get(1)));
        } else {
            latLng = new LatLng(location != null ? location.getLatitude() : 0.0d, location != null ? location.getLongitude() : 0.0d);
        }
        com.google.android.gms.maps.c cVar = this.f13643c;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("mMap");
        }
        cVar.a(com.google.android.gms.maps.b.a(latLng, 15.0f), 2000, null);
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        if (requestCode != 1001) {
            return;
        }
        if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
            j();
            return;
        }
        UiHelper uiHelper = UiHelper.f16652a;
        bv bvVar = this.f13642a;
        if (bvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        View viewD = bvVar.d();
        kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
        uiHelper.a(viewD, "Please allow the permission to get Map");
        finish();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaMapsActivity$mLocationCallback$1", "Lcom/google/android/gms/location/LocationCallback;", "onLocationResult", BuildConfig.FLAVOR, "locationResult", "Lcom/google/android/gms/location/LocationResult;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h extends com.google.android.gms.location.d {
        h() {
        }

        @Override // com.google.android.gms.location.d
        public void onLocationResult(LocationResult locationResult) {
            kotlin.jvm.internal.j.c(locationResult, "locationResult");
            MaaMapsActivity.this.a(locationResult.a());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", "Landroid/location/Location;", "kotlin.jvm.PlatformType", "onComplete"}, k = 3, mv = {1, 1, 15})
    static final class c<TResult> implements com.google.android.gms.j.f<Location> {
        c() {
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<Location> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            Location locationD = lVar.d();
            if (locationD != null) {
                MaaMapsActivity.this.a(locationD);
            } else {
                MaaMapsActivity.this.j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        com.google.android.gms.location.b bVar = this.e;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("fusedLocationClient");
        }
        bVar.a().a(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.a(100);
        locationRequest.a(0L);
        locationRequest.b(0L);
        locationRequest.b(1);
        com.google.android.gms.location.b bVarA = com.google.android.gms.location.f.a((Activity) this);
        kotlin.jvm.internal.j.a((Object) bVarA, "LocationServices.getFuse…ationProviderClient(this)");
        this.e = bVarA;
        if (bVarA == null) {
            kotlin.jvm.internal.j.b("fusedLocationClient");
        }
        bVarA.a(locationRequest, this.i, null);
    }
}
