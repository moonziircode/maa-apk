package id.anteraja.maa.agent.view.ui.titipdelivery;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import com.a.a.a.k;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.bk;
import id.anteraja.maa.agent.model.MitraInfo;
import id.anteraja.maa.agent.utils.CryptoUtil;
import id.anteraja.maa.agent.viewmodel.DeliveryQrCodeViewModel;
import java.util.Arrays;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0018H\u0014J\b\u0010\u001f\u001a\u00020\u0018H\u0002J\b\u0010 \u001a\u00020\u0018H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lid/anteraja/maa/agent/view/ui/titipdelivery/DeliveryQrCodeActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "aesKey", BuildConfig.FLAVOR, "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaGenerateQrBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaGenerateQrBinding;", "binding$delegate", "Lkotlin/Lazy;", "countDownTimer", "Landroid/os/CountDownTimer;", "qrImage", "Landroid/widget/ImageView;", "refreshTextView", "Landroid/widget/TextView;", "timerText", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryQrCodeViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryQrCodeViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "disableRefreshButton", "enableRefreshButton", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "startCountdown", "updateQRCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryQrCodeActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16305a = {t.a(new r(t.b(DeliveryQrCodeActivity.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/ActivityMaaGenerateQrBinding;")), t.a(new r(t.b(DeliveryQrCodeActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryQrCodeViewModel;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f16308d;
    private TextView e;
    private TextView f;
    private CountDownTimer h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f16306b = i.a(new e());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f16307c = new ViewModelLazy(t.b(DeliveryQrCodeViewModel.class), new b(this), new a(this));
    private final String g = "12345678901234567890123456789012";

    private final bk a() {
        Lazy lazy = this.f16306b;
        KProperty kProperty = f16305a[0];
        return (bk) lazy.b();
    }

    private final DeliveryQrCodeViewModel b() {
        Lazy lazy = this.f16307c;
        KProperty kProperty = f16305a[1];
        return (DeliveryQrCodeViewModel) lazy.b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/ActivityMaaGenerateQrBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class e extends Lambda implements Function0<bk> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final bk a() {
            return bk.a(DeliveryQrCodeActivity.this.getLayoutInflater());
        }
    }

    public DeliveryQrCodeActivity() {
    }

    public static final /* synthetic */ TextView a(DeliveryQrCodeActivity deliveryQrCodeActivity) {
        TextView textView = deliveryQrCodeActivity.f;
        if (textView == null) {
            j.b("refreshTextView");
        }
        return textView;
    }

    public static final /* synthetic */ TextView d(DeliveryQrCodeActivity deliveryQrCodeActivity) {
        TextView textView = deliveryQrCodeActivity.e;
        if (textView == null) {
            j.b("timerText");
        }
        return textView;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bk bkVarA = a();
        j.a((Object) bkVarA, "binding");
        setContentView(bkVarA.a());
        View viewFindViewById = findViewById(b.f.lw);
        j.a((Object) viewFindViewById, "findViewById(R.id.qrImage)");
        this.f16308d = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(b.f.nD);
        j.a((Object) viewFindViewById2, "findViewById(R.id.timerText)");
        this.e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(b.f.lG);
        j.a((Object) viewFindViewById3, "findViewById(R.id.refreshText)");
        this.f = (TextView) viewFindViewById3;
        c();
        e();
        d();
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f16309a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f16309a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f16309a.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DeliveryQrCodeActivity.this.onBackPressed();
        }
    }

    private final void c() {
        a().f11272a.setOnClickListener(new c());
        a().f.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f16310a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f16310a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = this.f16310a.getViewModelStore();
            j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (DeliveryQrCodeActivity.a(DeliveryQrCodeActivity.this).isEnabled()) {
                DeliveryQrCodeActivity.this.d();
                DeliveryQrCodeActivity.this.e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        CountDownTimer countDownTimer = this.h;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        f();
        this.h = new f(120000L, 1000L).start();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/titipdelivery/DeliveryQrCodeActivity$startCountdown$1", "Landroid/os/CountDownTimer;", "onFinish", BuildConfig.FLAVOR, "onTick", "millisUntilFinished", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f extends CountDownTimer {
        f(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            long j = millisUntilFinished / ((long) k.DEFAULT_IMAGE_TIMEOUT_MS);
            long j2 = 60;
            long j3 = j / j2;
            long j4 = j % j2;
            TextView textViewD = DeliveryQrCodeActivity.d(DeliveryQrCodeActivity.this);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f17404a;
            String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4)}, 2));
            j.b(str, "java.lang.String.format(format, *args)");
            textViewD.setText(str);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            DeliveryQrCodeActivity.d(DeliveryQrCodeActivity.this).setText("00:00");
            DeliveryQrCodeActivity.this.g();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.h;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String strA = new com.google.gson.f().a(new MitraInfo(b().getF12609b(), b().getF12610c(), String.valueOf(jCurrentTimeMillis), String.valueOf(((long) 120000) + jCurrentTimeMillis)));
            CryptoUtil cryptoUtil = CryptoUtil.f12701a;
            j.a((Object) strA, "plain");
            Bitmap bitmapA = CryptoUtil.a(CryptoUtil.f12701a, cryptoUtil.a(strA, this.g), 0, 2, null);
            ImageView imageView = this.f16308d;
            if (imageView == null) {
                j.b("qrImage");
            }
            imageView.setImageBitmap(bitmapA);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private final void f() {
        TextView textView = this.f;
        if (textView == null) {
            j.b("refreshTextView");
        }
        textView.setEnabled(false);
        TextView textView2 = this.f;
        if (textView2 == null) {
            j.b("refreshTextView");
        }
        textView2.setTextColor(-3355444);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        TextView textView = this.f;
        if (textView == null) {
            j.b("refreshTextView");
        }
        textView.setEnabled(true);
        TextView textView2 = this.f;
        if (textView2 == null) {
            j.b("refreshTextView");
        }
        textView2.setTextColor(Color.parseColor("#EC0B78"));
    }
}
