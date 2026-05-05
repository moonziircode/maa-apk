package androidx.core.c;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a;\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"bundleOf", "Landroid/os/Bundle;", "pairs", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "([Lkotlin/Pair;)Landroid/os/Bundle;", "core-ktx_release"}, k = 2, mv = {1, 1, 16})
public final class a {
    public static final Bundle a(Pair<String, ? extends Object>... pairArr) {
        kotlin.jvm.internal.j.c(pairArr, "pairs");
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair<String, ? extends Object> pair : pairArr) {
            String strC = pair.c();
            Object objD = pair.d();
            if (objD == null) {
                bundle.putString(strC, null);
            } else if (objD instanceof Boolean) {
                bundle.putBoolean(strC, ((Boolean) objD).booleanValue());
            } else if (objD instanceof Byte) {
                bundle.putByte(strC, ((Number) objD).byteValue());
            } else if (objD instanceof Character) {
                bundle.putChar(strC, ((Character) objD).charValue());
            } else if (objD instanceof Double) {
                bundle.putDouble(strC, ((Number) objD).doubleValue());
            } else if (objD instanceof Float) {
                bundle.putFloat(strC, ((Number) objD).floatValue());
            } else if (objD instanceof Integer) {
                bundle.putInt(strC, ((Number) objD).intValue());
            } else if (objD instanceof Long) {
                bundle.putLong(strC, ((Number) objD).longValue());
            } else if (objD instanceof Short) {
                bundle.putShort(strC, ((Number) objD).shortValue());
            } else if (objD instanceof Bundle) {
                bundle.putBundle(strC, (Bundle) objD);
            } else if (objD instanceof CharSequence) {
                bundle.putCharSequence(strC, (CharSequence) objD);
            } else if (objD instanceof Parcelable) {
                bundle.putParcelable(strC, (Parcelable) objD);
            } else if (objD instanceof boolean[]) {
                bundle.putBooleanArray(strC, (boolean[]) objD);
            } else if (objD instanceof byte[]) {
                bundle.putByteArray(strC, (byte[]) objD);
            } else if (objD instanceof char[]) {
                bundle.putCharArray(strC, (char[]) objD);
            } else if (objD instanceof double[]) {
                bundle.putDoubleArray(strC, (double[]) objD);
            } else if (objD instanceof float[]) {
                bundle.putFloatArray(strC, (float[]) objD);
            } else if (objD instanceof int[]) {
                bundle.putIntArray(strC, (int[]) objD);
            } else if (objD instanceof long[]) {
                bundle.putLongArray(strC, (long[]) objD);
            } else if (objD instanceof short[]) {
                bundle.putShortArray(strC, (short[]) objD);
            } else if (objD instanceof Object[]) {
                Class<?> componentType = objD.getClass().getComponentType();
                if (componentType == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) componentType, "value::class.java.componentType!!");
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    if (objD == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    }
                    bundle.putParcelableArray(strC, (Parcelable[]) objD);
                } else if (String.class.isAssignableFrom(componentType)) {
                    if (objD == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    }
                    bundle.putStringArray(strC, (String[]) objD);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    if (objD == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    }
                    bundle.putCharSequenceArray(strC, (CharSequence[]) objD);
                } else if (Serializable.class.isAssignableFrom(componentType)) {
                    bundle.putSerializable(strC, (Serializable) objD);
                } else {
                    throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + strC + '\"');
                }
            } else if (objD instanceof Serializable) {
                bundle.putSerializable(strC, (Serializable) objD);
            } else if (Build.VERSION.SDK_INT >= 18 && (objD instanceof IBinder)) {
                bundle.putBinder(strC, (IBinder) objD);
            } else if (Build.VERSION.SDK_INT >= 21 && (objD instanceof Size)) {
                bundle.putSize(strC, (Size) objD);
            } else if (Build.VERSION.SDK_INT >= 21 && (objD instanceof SizeF)) {
                bundle.putSizeF(strC, (SizeF) objD);
            } else {
                throw new IllegalArgumentException("Illegal value type " + objD.getClass().getCanonicalName() + " for key \"" + strC + '\"');
            }
        }
        return bundle;
    }
}
