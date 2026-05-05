package id.anteraja.maa;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.c;
import androidx.databinding.d;
import id.anteraja.maa.b.ac;
import id.anteraja.maa.b.af;
import id.anteraja.maa.b.ah;
import id.anteraja.maa.b.b;
import id.anteraja.maa.b.f;
import id.anteraja.maa.b.h;
import id.anteraja.maa.b.j;
import id.anteraja.maa.b.m;
import id.anteraja.maa.b.o;
import id.anteraja.maa.b.q;
import id.anteraja.maa.b.s;
import id.anteraja.maa.b.u;
import id.anteraja.maa.b.w;
import id.anteraja.maa.b.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseIntArray f11174a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(15);
        f11174a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_maa_notification, 1);
        sparseIntArray.put(R.layout.activity_maa_sakuaja_notification_dialog, 2);
        sparseIntArray.put(R.layout.activity_maa_setting, 3);
        sparseIntArray.put(R.layout.activity_maa_splash, 4);
        sparseIntArray.put(R.layout.activity_main_revamp, 5);
        sparseIntArray.put(R.layout.fragment_maa_home, 6);
        sparseIntArray.put(R.layout.fragment_maa_home_new, 7);
        sparseIntArray.put(R.layout.fragment_maa_home_revamp, 8);
        sparseIntArray.put(R.layout.fragment_maa_home_rsa, 9);
        sparseIntArray.put(R.layout.fragment_maa_partner, 10);
        sparseIntArray.put(R.layout.fragment_maa_profile, 11);
        sparseIntArray.put(R.layout.fragment_maa_profile_rsa, 12);
        sparseIntArray.put(R.layout.fragment_outlet_profile, 13);
        sparseIntArray.put(R.layout.maa_notification_list_header, 14);
        sparseIntArray.put(R.layout.maa_notification_list_item, 15);
    }

    @Override // androidx.databinding.c
    public ViewDataBinding a(d dVar, View view, int i) {
        int i2 = f11174a.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i2) {
            case 1:
                if ("layout/activity_maa_notification_0".equals(tag)) {
                    return new b(dVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_maa_notification is invalid. Received: " + tag);
            case 2:
                if ("layout/activity_maa_sakuaja_notification_dialog_0".equals(tag)) {
                    return new id.anteraja.maa.b.d(dVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_maa_sakuaja_notification_dialog is invalid. Received: " + tag);
            case 3:
                if ("layout/activity_maa_setting_0".equals(tag)) {
                    return new f(dVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_maa_setting is invalid. Received: " + tag);
            case 4:
                if ("layout/activity_maa_splash_0".equals(tag)) {
                    return new h(dVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_maa_splash is invalid. Received: " + tag);
            case 5:
                if ("layout/activity_main_revamp_0".equals(tag)) {
                    return new j(dVar, view);
                }
                throw new IllegalArgumentException("The tag for activity_main_revamp is invalid. Received: " + tag);
            case 6:
                if ("layout/fragment_maa_home_0".equals(tag)) {
                    return new m(dVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_maa_home is invalid. Received: " + tag);
            case 7:
                if ("layout/fragment_maa_home_new_0".equals(tag)) {
                    return new o(dVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_maa_home_new is invalid. Received: " + tag);
            case 8:
                if ("layout/fragment_maa_home_revamp_0".equals(tag)) {
                    return new q(dVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_maa_home_revamp is invalid. Received: " + tag);
            case 9:
                if ("layout/fragment_maa_home_rsa_0".equals(tag)) {
                    return new s(dVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_maa_home_rsa is invalid. Received: " + tag);
            case 10:
                if ("layout/fragment_maa_partner_0".equals(tag)) {
                    return new u(dVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_maa_partner is invalid. Received: " + tag);
            case 11:
                if ("layout/fragment_maa_profile_0".equals(tag)) {
                    return new w(dVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_maa_profile is invalid. Received: " + tag);
            case 12:
                if ("layout/fragment_maa_profile_rsa_0".equals(tag)) {
                    return new y(dVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_maa_profile_rsa is invalid. Received: " + tag);
            case 13:
                if ("layout/fragment_outlet_profile_0".equals(tag)) {
                    return new ac(dVar, view);
                }
                throw new IllegalArgumentException("The tag for fragment_outlet_profile is invalid. Received: " + tag);
            case 14:
                if ("layout/maa_notification_list_header_0".equals(tag)) {
                    return new af(dVar, view);
                }
                throw new IllegalArgumentException("The tag for maa_notification_list_header is invalid. Received: " + tag);
            case 15:
                if ("layout/maa_notification_list_item_0".equals(tag)) {
                    return new ah(dVar, view);
                }
                throw new IllegalArgumentException("The tag for maa_notification_list_item is invalid. Received: " + tag);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.c
    public ViewDataBinding a(d dVar, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || f11174a.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.c
    public List<c> a() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new id.anteraja.maa.agent.DataBinderMapperImpl());
        arrayList.add(new id.anteraja.maa.common.DataBinderMapperImpl());
        return arrayList;
    }
}
