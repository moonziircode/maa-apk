package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class o extends ft {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f8168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AccountManager f8170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f8171d;
    private long e;

    o(ey eyVar) {
        super(eyVar);
    }

    public final long A_() {
        m();
        return this.f8168a;
    }

    public final String B_() {
        m();
        return this.f8169b;
    }

    final boolean C_() {
        Account[] result;
        u_();
        long jA = this.s.c().a();
        if (jA - this.e > 86400000) {
            this.f8171d = null;
        }
        Boolean bool = this.f8171d;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (androidx.core.content.a.b(this.s.O_(), "android.permission.GET_ACCOUNTS") != 0) {
            this.s.y_().k().a("Permission error checking for dasher/unicorn accounts");
            this.e = jA;
            this.f8171d = false;
            return false;
        }
        if (this.f8170c == null) {
            this.f8170c = AccountManager.get(this.s.O_());
        }
        try {
            result = this.f8170c.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
        } catch (AuthenticatorException | OperationCanceledException | IOException e) {
            this.s.y_().L_().a("Exception checking account types", e);
        }
        if (result != null && result.length > 0) {
            this.f8171d = true;
            this.e = jA;
            return true;
        }
        Account[] result2 = this.f8170c.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
        if (result2 != null && result2.length > 0) {
            this.f8171d = true;
            this.e = jA;
            return true;
        }
        this.e = jA;
        this.f8171d = false;
        return false;
    }

    final long a() {
        u_();
        return this.e;
    }

    final void d() {
        u_();
        this.f8171d = null;
        this.e = 0L;
    }

    @Override // com.google.android.gms.measurement.internal.ft
    protected final boolean f() {
        Calendar calendar = Calendar.getInstance();
        this.f8168a = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String lowerCase = locale.getLanguage().toLowerCase(Locale.ENGLISH);
        String lowerCase2 = locale.getCountry().toLowerCase(Locale.ENGLISH);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.f8169b = sb.toString();
        return false;
    }
}
