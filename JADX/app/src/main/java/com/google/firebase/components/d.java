package com.google.firebase.components;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f9591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f9592b;

    interface b<T> {
        List<String> a(T t);
    }

    public static d<Context> a(Context context, Class<? extends Service> cls) {
        return new d<>(context, new a(cls));
    }

    d(T t, b<T> bVar) {
        this.f9591a = t;
        this.f9592b = bVar;
    }

    @Deprecated
    public List<f> a() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.f9592b.a(this.f9591a).iterator();
        while (it.hasNext()) {
            try {
                f fVarA = a(it.next());
                if (fVarA != null) {
                    arrayList.add(fVarA);
                }
            } catch (m e) {
                Log.w("ComponentDiscovery", "Invalid component registrar.", e);
            }
        }
        return arrayList;
    }

    public List<com.google.firebase.e.b<f>> b() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f9592b.a(this.f9591a)) {
            arrayList.add(new com.google.firebase.e.b() { // from class: com.google.firebase.components.-$$Lambda$d$rdxgnFEVkFdFUmVLYJEuO308KdI
                @Override // com.google.firebase.e.b
                public final Object get() {
                    return d.a(str);
                }
            });
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (!f.class.isAssignableFrom(cls)) {
                throw new m(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
            }
            return (f) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassNotFoundException unused) {
            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e) {
            throw new m(String.format("Could not instantiate %s.", str), e);
        } catch (InstantiationException e2) {
            throw new m(String.format("Could not instantiate %s.", str), e2);
        } catch (NoSuchMethodException e3) {
            throw new m(String.format("Could not instantiate %s", str), e3);
        } catch (InvocationTargetException e4) {
            throw new m(String.format("Could not instantiate %s", str), e4);
        }
    }

    private static class a implements b<Context> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<? extends Service> f9593a;

        private a(Class<? extends Service> cls) {
            this.f9593a = cls;
        }

        @Override // com.google.firebase.components.d.b
        public List<String> a(Context context) {
            Bundle bundleB = b(context);
            if (bundleB == null) {
                Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleB.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleB.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        private Bundle b(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("ComponentDiscovery", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, this.f9593a), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", this.f9593a + " has no service info.");
                    return null;
                }
                return serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("ComponentDiscovery", "Application info not found.");
                return null;
            }
        }
    }
}
