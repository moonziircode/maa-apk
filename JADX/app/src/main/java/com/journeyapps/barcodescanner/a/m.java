package com.journeyapps.barcodescanner.a;

import android.graphics.Rect;
import android.util.Log;
import com.journeyapps.barcodescanner.o;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f11012a = "m";

    protected float a(o oVar, o oVar2) {
        return 0.5f;
    }

    public abstract Rect b(o oVar, o oVar2);

    public o a(List<o> list, o oVar) {
        List<o> listB = b(list, oVar);
        String str = f11012a;
        Log.i(str, "Viewfinder size: " + oVar);
        Log.i(str, "Preview in order of preference: " + listB);
        return listB.get(0);
    }

    public List<o> b(List<o> list, final o oVar) {
        if (oVar == null) {
            return list;
        }
        Collections.sort(list, new Comparator<o>() { // from class: com.journeyapps.barcodescanner.a.m.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(o oVar2, o oVar3) {
                return Float.compare(m.this.a(oVar3, oVar), m.this.a(oVar2, oVar));
            }
        });
        return list;
    }
}
