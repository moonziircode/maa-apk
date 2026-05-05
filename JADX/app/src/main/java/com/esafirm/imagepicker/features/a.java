package com.esafirm.imagepicker.features;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.esafirm.imagepicker.model.Image;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f4500a;

    public abstract void a(int i);

    /* JADX INFO: renamed from: com.esafirm.imagepicker.features.a$a, reason: collision with other inner class name */
    public static class C0113a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Activity f4501a;

        public C0113a(Activity activity) {
            this.f4501a = activity;
            a((Context) activity);
        }

        @Override // com.esafirm.imagepicker.features.a
        public void a(int i) {
            Activity activity = this.f4501a;
            activity.startActivityForResult(b(activity), i);
        }
    }

    public static class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.fragment.app.e f4502a;

        public b(androidx.fragment.app.e eVar) {
            this.f4502a = eVar;
            a(eVar.requireContext());
        }

        @Override // com.esafirm.imagepicker.features.a
        public void a(int i) {
            androidx.fragment.app.e eVar = this.f4502a;
            eVar.startActivityForResult(b(eVar.getActivity()), i);
        }
    }

    public void a(Context context) {
        this.f4500a = d.a();
    }

    public static C0113a a(Activity activity) {
        return new C0113a(activity);
    }

    public static b a(androidx.fragment.app.e eVar) {
        return new b(eVar);
    }

    public a a() {
        this.f4500a.a(1);
        return this;
    }

    public a b(int i) {
        this.f4500a.c(i);
        return this;
    }

    public c b() {
        com.esafirm.imagepicker.helper.f.a(this.f4500a.o());
        return com.esafirm.imagepicker.helper.a.a(this.f4500a);
    }

    public Intent b(Context context) {
        c cVarB = b();
        Intent intent = new Intent(context, (Class<?>) ImagePickerActivity.class);
        intent.putExtra(c.class.getSimpleName(), cVarB);
        return intent;
    }

    public static List<Image> a(Intent intent) {
        if (intent == null) {
            return null;
        }
        return intent.getParcelableArrayListExtra("selectedImages");
    }

    public static Image b(Intent intent) {
        List<Image> listA = a(intent);
        if (listA == null || listA.isEmpty()) {
            return null;
        }
        return listA.get(0);
    }
}
