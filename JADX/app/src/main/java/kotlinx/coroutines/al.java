package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
public final /* synthetic */ class al {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[CoroutineStart.values().length];
        $EnumSwitchMapping$0 = iArr;
        iArr[CoroutineStart.DEFAULT.ordinal()] = 1;
        iArr[CoroutineStart.ATOMIC.ordinal()] = 2;
        iArr[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
        iArr[CoroutineStart.LAZY.ordinal()] = 4;
        int[] iArr2 = new int[CoroutineStart.values().length];
        $EnumSwitchMapping$1 = iArr2;
        iArr2[CoroutineStart.DEFAULT.ordinal()] = 1;
        iArr2[CoroutineStart.ATOMIC.ordinal()] = 2;
        iArr2[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
        iArr2[CoroutineStart.LAZY.ordinal()] = 4;
    }
}
