package kotlinx.coroutines.scheduling;

import kotlin.Metadata;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[CoroutineScheduler.c.values().length];
        $EnumSwitchMapping$0 = iArr;
        iArr[CoroutineScheduler.c.PARKING.ordinal()] = 1;
        iArr[CoroutineScheduler.c.BLOCKING.ordinal()] = 2;
        iArr[CoroutineScheduler.c.CPU_ACQUIRED.ordinal()] = 3;
        iArr[CoroutineScheduler.c.DORMANT.ordinal()] = 4;
        iArr[CoroutineScheduler.c.TERMINATED.ordinal()] = 5;
    }
}
