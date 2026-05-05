package id.anteraja.maa.agent.view.ui.createordernew;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.c;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.LocationCache;
import id.anteraja.maa.agent.utils.LocationHelper;
import id.anteraja.maa.agent.viewmodel.CreateOrderViewModel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\u0018\u0000 '2\u00020\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0015H\u0014J-\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0015H\u0014J\b\u0010#\u001a\u00020\u0015H\u0002J\b\u0010$\u001a\u00020\u0015H\u0002J\b\u0010%\u001a\u00020\u0015H\u0002J\b\u0010&\u001a\u00020\u0015H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/CreateOrderActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityCreateOrderBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityCreateOrderBinding;", "binding$delegate", "Lkotlin/Lazy;", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "locationCallback", "Lcom/google/android/gms/location/LocationCallback;", "locationRequest", "Lcom/google/android/gms/location/LocationRequest;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "viewModel$delegate", "onCreate", BuildConfig.FLAVOR, "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "openAppSettings", "requestPermissions", "startLocationUpdates", "stopLocationUpdates", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CreateOrderActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15257a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(CreateOrderActivity.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/ActivityCreateOrderBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(CreateOrderActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f15258b = new c(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15259c = kotlin.i.a(new d());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15260d = new ViewModelLazy(kotlin.jvm.internal.t.b(CreateOrderViewModel.class), new b(this), new a(this));
    private com.google.android.gms.location.b e;
    private LocationRequest f;
    private com.google.android.gms.location.d g;

    private final id.anteraja.maa.agent.b.k a() {
        Lazy lazy = this.f15259c;
        KProperty kProperty = f15257a[0];
        return (id.anteraja.maa.agent.b.k) lazy.b();
    }

    private final CreateOrderViewModel b() {
        Lazy lazy = this.f15260d;
        KProperty kProperty = f15257a[1];
        return (CreateOrderViewModel) lazy.b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/ActivityCreateOrderBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<id.anteraja.maa.agent.b.k> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final id.anteraja.maa.agent.b.k a() {
            return id.anteraja.maa.agent.b.k.a(CreateOrderActivity.this.getLayoutInflater());
        }
    }

    public CreateOrderActivity() {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/CreateOrderActivity$Companion;", BuildConfig.FLAVOR, "()V", "LOCATION_PERMISSION_REQUEST_CODE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        id.anteraja.maa.agent.b.k kVarA = a();
        kotlin.jvm.internal.j.a((Object) kVarA, "binding");
        setContentView(kVarA.a());
        b().p();
        b().a(getIntent().getBooleanExtra("isAddressEnabled", false));
        com.google.android.gms.location.b bVarA = com.google.android.gms.location.f.a((Activity) this);
        kotlin.jvm.internal.j.a((Object) bVarA, "LocationServices.getFuse…ationProviderClient(this)");
        this.e = bVarA;
        LocationRequest locationRequestA = LocationRequest.a();
        locationRequestA.a(600000L);
        locationRequestA.b(300000L);
        locationRequestA.a(100);
        kotlin.jvm.internal.j.a((Object) locationRequestA, "LocationRequest.create()…Y_HIGH_ACCURACY\n        }");
        this.f = locationRequestA;
        this.g = new e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f15261a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f15261a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f15261a.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f15262a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f15262a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = this.f15262a.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/CreateOrderActivity$onCreate$2", "Lcom/google/android/gms/location/LocationCallback;", "onLocationResult", BuildConfig.FLAVOR, "locationResult", "Lcom/google/android/gms/location/LocationResult;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e extends com.google.android.gms.location.d {
        e() {
        }

        @Override // com.google.android.gms.location.d
        public void onLocationResult(LocationResult locationResult) {
            kotlin.jvm.internal.j.c(locationResult, "locationResult");
            for (Location location : locationResult.b()) {
                LocationCache locationCache = LocationCache.INSTANCE;
                kotlin.jvm.internal.j.a((Object) location, "location");
                locationCache.setLatitude(Double.valueOf(location.getLatitude()));
                LocationCache.INSTANCE.setLongitude(Double.valueOf(location.getLongitude()));
                Log.i("LOCATION_CREATE_ORDER", "Lat: " + LocationCache.INSTANCE.getLatitude() + ", Lng: " + LocationCache.INSTANCE.getLongitude());
            }
        }
    }

    private final void c() {
        if (androidx.core.app.a.b(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            return;
        }
        com.google.android.gms.location.b bVar = this.e;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("fusedLocationClient");
        }
        LocationRequest locationRequest = this.f;
        if (locationRequest == null) {
            kotlin.jvm.internal.j.b("locationRequest");
        }
        com.google.android.gms.location.d dVar = this.g;
        if (dVar == null) {
            kotlin.jvm.internal.j.b("locationCallback");
        }
        bVar.a(locationRequest, dVar, getMainLooper());
    }

    private final void d() {
        com.google.android.gms.location.b bVar = this.e;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("fusedLocationClient");
        }
        com.google.android.gms.location.d dVar = this.g;
        if (dVar == null) {
            kotlin.jvm.internal.j.b("locationCallback");
        }
        bVar.a(dVar);
    }

    private final void e() {
        CreateOrderActivity createOrderActivity = this;
        if (androidx.core.app.a.a((Activity) createOrderActivity, "android.permission.ACCESS_FINE_LOCATION")) {
            LocationHelper.f12702a.d(createOrderActivity, this);
        } else {
            androidx.core.app.a.a(createOrderActivity, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 100);
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                c();
                return;
            }
            if (!androidx.core.app.a.a((Activity) this, "android.permission.ACCESS_FINE_LOCATION")) {
                new c.a(this).a("Izin Diperlukan").b("Izin lokasi ditolak secara permanen. Silakan aktifkan secara manual di pengaturan aplikasi.").a("Buka Pengaturan", new f()).b("Batal", new g()).c();
                return;
            }
            CreateOrderActivity createOrderActivity = this;
            Toast.makeText(createOrderActivity, "Izin lokasi ditolak.", 0).show();
            Toast.makeText(createOrderActivity, "Aplikasi membutuhkan izin lokasi untuk membuat order.", 0).show();
            finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements DialogInterface.OnClickListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            CreateOrderActivity.this.f();
            CreateOrderActivity.this.finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements DialogInterface.OnClickListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Toast.makeText(CreateOrderActivity.this, "Aplikasi membutuhkan izin lokasi untuk membuat order.", 0).show();
            CreateOrderActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + getPackageName()));
        intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        try {
            startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
            Toast.makeText(this, "Gagal membuka pengaturan aplikasi.", 0).show();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        super.onPause();
        d();
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        CreateOrderActivity createOrderActivity = this;
        if (LocationHelper.f12702a.b(createOrderActivity)) {
            if (LocationHelper.f12702a.a(createOrderActivity)) {
                c();
                return;
            } else {
                e();
                return;
            }
        }
        LocationHelper.f12702a.b(this, createOrderActivity);
    }
}
