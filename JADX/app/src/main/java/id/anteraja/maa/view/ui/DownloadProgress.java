package id.anteraja.maa.view.ui;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.view.ui.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lid/anteraja/maa/view/ui/DownloadProgress;", BuildConfig.FLAVOR, "percentage", BuildConfig.FLAVOR, "totalByte", BuildConfig.FLAVOR, "remainingByte", "(IJJ)V", "getPercentage", "()I", "getRemainingByte", "()J", "getTotalByte", "app_release"}, k = 1, mv = {1, 1, 15})
public final class DownloadProgress {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16961c;

    public DownloadProgress(int i, long j, long j2) {
        this.f16959a = i;
        this.f16960b = j;
        this.f16961c = j2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF16959a() {
        return this.f16959a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getF16960b() {
        return this.f16960b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getF16961c() {
        return this.f16961c;
    }
}
