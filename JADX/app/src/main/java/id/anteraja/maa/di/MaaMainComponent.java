package id.anteraja.maa.di;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.viewmodel.MaaHomeViewModel;
import id.anteraja.maa.viewmodel.MaaMainHomeViewModel;
import id.anteraja.maa.viewmodel.MaaNotificationViewModel;
import id.anteraja.maa.viewmodel.MaaSplashViewModel;
import id.anteraja.maa.viewmodel.NonFirebaseNotifViewModel;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.c.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u000eJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/di/MaaMainComponent;", BuildConfig.FLAVOR, "inject", BuildConfig.FLAVOR, "homeViewModel", "Lid/anteraja/maa/viewmodel/MaaHomeViewModel;", "mainHomeViewModel", "Lid/anteraja/maa/viewmodel/MaaMainHomeViewModel;", "notificationViewModel", "Lid/anteraja/maa/viewmodel/MaaNotificationViewModel;", "splashViewModel", "Lid/anteraja/maa/viewmodel/MaaSplashViewModel;", "nonFirebaseNotifViewModel", "Lid/anteraja/maa/viewmodel/NonFirebaseNotifViewModel;", "Builder", "app_release"}, k = 1, mv = {1, 1, 15})
public interface MaaMainComponent {

    /* JADX INFO: renamed from: id.anteraja.maa.c.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/di/MaaMainComponent$Builder;", BuildConfig.FLAVOR, "build", "Lid/anteraja/maa/di/MaaMainComponent;", "mainModule", "Lid/anteraja/maa/di/MaaMainModule;", "app_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        MaaMainComponent a();

        a b(MaaMainModule maaMainModule);
    }

    void a(MaaHomeViewModel maaHomeViewModel);

    void a(MaaMainHomeViewModel maaMainHomeViewModel);

    void a(MaaNotificationViewModel maaNotificationViewModel);

    void a(MaaSplashViewModel maaSplashViewModel);

    void a(NonFirebaseNotifViewModel nonFirebaseNotifViewModel);
}
