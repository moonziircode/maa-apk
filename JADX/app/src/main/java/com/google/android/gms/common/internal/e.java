package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.view.View;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Account f5157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Scope> f5158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Scope> f5159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<com.google.android.gms.common.api.a<?>, b> f5160d;
    private final int e;
    private final View f;
    private final String g;
    private final String h;
    private final com.google.android.gms.h.a i;
    private final boolean j;
    private Integer k;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<Scope> f5165a;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f5161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.b.b<Scope> f5162b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f5164d;
        private String e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f5163c = 0;
        private com.google.android.gms.h.a f = com.google.android.gms.h.a.f7394b;

        public final a a(Account account) {
            this.f5161a = account;
            return this;
        }

        public final a a(Collection<Scope> collection) {
            if (this.f5162b == null) {
                this.f5162b = new androidx.b.b<>();
            }
            this.f5162b.addAll(collection);
            return this;
        }

        public final a a(String str) {
            this.f5164d = str;
            return this;
        }

        public final a b(String str) {
            this.e = str;
            return this;
        }

        public final e a() {
            return new e(this.f5161a, this.f5162b, null, 0, null, this.f5164d, this.e, this.f, false);
        }
    }

    public e(Account account, Set<Scope> set, Map<com.google.android.gms.common.api.a<?>, b> map, int i, View view, String str, String str2, com.google.android.gms.h.a aVar, boolean z) {
        this.f5157a = account;
        Set<Scope> setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f5158b = setEmptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.f5160d = map;
        this.f = view;
        this.e = i;
        this.g = str;
        this.h = str2;
        this.i = aVar;
        this.j = false;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator<b> it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().f5165a);
        }
        this.f5159c = Collections.unmodifiableSet(hashSet);
    }

    public final Account a() {
        return this.f5157a;
    }

    public final Account b() {
        Account account = this.f5157a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public final Set<Scope> c() {
        return this.f5158b;
    }

    public final Set<Scope> d() {
        return this.f5159c;
    }

    public final String e() {
        return this.g;
    }

    public final String f() {
        return this.h;
    }

    public final com.google.android.gms.h.a g() {
        return this.i;
    }

    public final Integer h() {
        return this.k;
    }

    public final void a(Integer num) {
        this.k = num;
    }
}
