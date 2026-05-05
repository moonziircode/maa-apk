package androidx.camera.camera2.b.a.b;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.camera.a.a.as;

/* JADX INFO: loaded from: classes.dex */
public class a implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Range<Integer> f1414a;

    public a(androidx.camera.camera2.b.a.e eVar) {
        this.f1414a = a((Range<Integer>[]) eVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
    }

    static boolean a(androidx.camera.camera2.b.a.e eVar) {
        Integer num = (Integer) eVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    public Range<Integer> a() {
        return this.f1414a;
    }

    private Range<Integer> a(Range<Integer>[] rangeArr) {
        Range<Integer> range = null;
        if (rangeArr != null && rangeArr.length != 0) {
            for (Range<Integer> range2 : rangeArr) {
                Range<Integer> rangeA = a(range2);
                if (((Integer) rangeA.getUpper()).intValue() == 30 && (range == null || ((Integer) rangeA.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = rangeA;
                }
            }
        }
        return range;
    }

    private Range<Integer> a(Range<Integer> range) {
        int iIntValue = ((Integer) range.getUpper()).intValue();
        int iIntValue2 = ((Integer) range.getLower()).intValue();
        if (((Integer) range.getUpper()).intValue() >= 1000) {
            iIntValue = ((Integer) range.getUpper()).intValue() / com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS;
        }
        if (((Integer) range.getLower()).intValue() >= 1000) {
            iIntValue2 = ((Integer) range.getLower()).intValue() / com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS;
        }
        return new Range<>(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
    }
}
