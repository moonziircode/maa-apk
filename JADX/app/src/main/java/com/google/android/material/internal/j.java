package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.o.s;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j extends androidx.o.m {
    @Override // androidx.o.m
    public void a(s sVar) {
        d(sVar);
    }

    @Override // androidx.o.m
    public void b(s sVar) {
        d(sVar);
    }

    private void d(s sVar) {
        if (sVar.f2975b instanceof TextView) {
            sVar.f2974a.put("android:textscale:scale", Float.valueOf(((TextView) sVar.f2975b).getScaleX()));
        }
    }

    @Override // androidx.o.m
    public Animator a(ViewGroup viewGroup, s sVar, s sVar2) {
        if (sVar == null || sVar2 == null || !(sVar.f2975b instanceof TextView) || !(sVar2.f2975b instanceof TextView)) {
            return null;
        }
        final TextView textView = (TextView) sVar2.f2975b;
        Map<String, Object> map = sVar.f2974a;
        Map<String, Object> map2 = sVar2.f2974a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.internal.j.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                textView.setScaleX(fFloatValue3);
                textView.setScaleY(fFloatValue3);
            }
        });
        return valueAnimatorOfFloat;
    }
}
