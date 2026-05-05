package com.google.android.gms.e;

import android.os.IBinder;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.e.b;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class d<T> extends b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f5325a;

    private d(T t) {
        this.f5325a = t;
    }

    public static <T> b a(T t) {
        return new d(t);
    }

    public static <T> T a(b bVar) {
        if (bVar instanceof d) {
            return ((d) bVar).f5325a;
        }
        IBinder iBinderAsBinder = bVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i == 1) {
            if (!((Field) q.a(field)).isAccessible()) {
                field.setAccessible(true);
                try {
                    return (T) field.get(iBinderAsBinder);
                } catch (IllegalAccessException e) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
                } catch (NullPointerException e2) {
                    throw new IllegalArgumentException("Binder object is null.", e2);
                }
            }
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        int length = declaredFields.length;
        StringBuilder sb = new StringBuilder(64);
        sb.append("Unexpected number of IObjectWrapper declared fields: ");
        sb.append(length);
        throw new IllegalArgumentException(sb.toString());
    }
}
