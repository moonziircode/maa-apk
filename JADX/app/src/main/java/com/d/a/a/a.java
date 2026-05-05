package com.d.a.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f4429a;

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str, int i) {
        f4429a = context.getSharedPreferences(str, i);
    }

    public static SharedPreferences a() {
        SharedPreferences sharedPreferences = f4429a;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        throw new RuntimeException("Prefs class not correctly instantiated please call Builder.setContext().build(); in the Application class onCreate.");
    }

    public static int a(String str, int i) {
        return a().getInt(str, i);
    }

    public static boolean a(String str, boolean z) {
        return a().getBoolean(str, z);
    }

    public static String a(String str, String str2) {
        return a().getString(str, str2);
    }

    public static void b(String str, int i) {
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putInt(str, i);
        if (Build.VERSION.SDK_INT < 9) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static void b(String str, boolean z) {
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putBoolean(str, z);
        if (Build.VERSION.SDK_INT < 9) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static void b(String str, String str2) {
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putString(str, str2);
        if (Build.VERSION.SDK_INT < 9) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static void a(String str) {
        SharedPreferences sharedPreferencesA = a();
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        if (sharedPreferencesA.contains(str + "#LENGTH")) {
            int i = sharedPreferencesA.getInt(str + "#LENGTH", -1);
            if (i >= 0) {
                editorEdit.remove(str + "#LENGTH");
                for (int i2 = 0; i2 < i; i2++) {
                    editorEdit.remove(str + "[" + i2 + "]");
                }
            }
        }
        editorEdit.remove(str);
        if (Build.VERSION.SDK_INT < 9) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    /* JADX INFO: renamed from: com.d.a.a.a$a, reason: collision with other inner class name */
    public static final class C0110a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f4431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4432c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f4433d = false;

        public C0110a a(String str) {
            this.f4430a = str;
            return this;
        }

        public C0110a a(Context context) {
            this.f4431b = context;
            return this;
        }

        public C0110a a(int i) {
            if (i == 0 || i == 1 || i == 2 || i == 4) {
                this.f4432c = i;
                return this;
            }
            throw new RuntimeException("The mode in the sharedpreference can only be set too ContextWrapper.MODE_PRIVATE, ContextWrapper.MODE_WORLD_READABLE, ContextWrapper.MODE_WORLD_WRITEABLE or ContextWrapper.MODE_MULTI_PROCESS");
        }

        public C0110a a(boolean z) {
            this.f4433d = z;
            return this;
        }

        public void a() {
            if (this.f4431b == null) {
                throw new RuntimeException("Context not set, please set context before building the Prefs instance.");
            }
            if (TextUtils.isEmpty(this.f4430a)) {
                this.f4430a = this.f4431b.getPackageName();
            }
            if (this.f4433d) {
                this.f4430a += "_preferences";
            }
            if (this.f4432c == -1) {
                this.f4432c = 0;
            }
            a.b(this.f4431b, this.f4430a, this.f4432c);
        }
    }
}
