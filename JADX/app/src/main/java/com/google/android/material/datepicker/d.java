package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface d<S> extends Parcelable {
    View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, a aVar, o<S> oVar);

    S a();

    String a(Context context);

    void a(long j);

    int b(Context context);

    boolean b();

    Collection<Long> c();

    Collection<androidx.core.f.d<Long, Long>> d();
}
