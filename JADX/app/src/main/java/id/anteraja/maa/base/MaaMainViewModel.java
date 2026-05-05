package id.anteraja.maa.base;

import androidx.lifecycle.ae;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.di.MaaMainComponent;
import id.anteraja.maa.di.MaaMainModule;
import id.anteraja.maa.di.a;
import id.anteraja.maa.viewmodel.MaaHomeViewModel;
import id.anteraja.maa.viewmodel.MaaMainHomeViewModel;
import id.anteraja.maa.viewmodel.MaaNotificationViewModel;
import id.anteraja.maa.viewmodel.MaaSplashViewModel;
import id.anteraja.maa.viewmodel.NonFirebaseNotifViewModel;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/base/MaaMainViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "component", "Lid/anteraja/maa/di/MaaMainComponent;", "inject", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 1, 15})
public abstract class MaaMainViewModel extends ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaaMainComponent f11175a = a.a().b(MaaMainModule.f16448a).a();

    public MaaMainViewModel() {
        b();
    }

    private final void b() {
        if (this instanceof MaaSplashViewModel) {
            this.f11175a.a((MaaSplashViewModel) this);
            return;
        }
        if (this instanceof MaaMainHomeViewModel) {
            this.f11175a.a((MaaMainHomeViewModel) this);
            return;
        }
        if (this instanceof MaaNotificationViewModel) {
            this.f11175a.a((MaaNotificationViewModel) this);
        } else if (this instanceof NonFirebaseNotifViewModel) {
            this.f11175a.a((NonFirebaseNotifViewModel) this);
        } else if (this instanceof MaaHomeViewModel) {
            this.f11175a.a((MaaHomeViewModel) this);
        }
    }
}
