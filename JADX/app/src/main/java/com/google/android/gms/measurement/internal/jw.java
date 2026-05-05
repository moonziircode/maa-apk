package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.f.j.mb;
import com.google.android.gms.f.j.ns;
import com.google.android.gms.f.j.oo;
import com.google.android.gms.f.j.pa;
import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class jw implements fu {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile jw f8107b;
    private long A;
    private final Map<String, h> B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f8108a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ep f8109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dt f8110d;
    private k e;
    private dv f;
    private jk g;
    private ku h;
    private final jy i;
    private hi j;
    private is k;
    private final jn l;
    private eg m;
    private final ey n;
    private boolean p;
    private List<Runnable> q;
    private int r;
    private int s;
    private boolean t;
    private boolean u;
    private boolean v;
    private FileLock w;
    private FileChannel x;
    private List<Long> y;
    private List<Long> z;
    private boolean o = false;
    private final kc C = new jt(this);

    jw(jx jxVar, ey eyVar) {
        com.google.android.gms.common.internal.q.a(jxVar);
        this.n = ey.a(jxVar.f8111a, null, null);
        this.A = -1L;
        this.l = new jn(this);
        jy jyVar = new jy(this);
        jyVar.w();
        this.i = jyVar;
        dt dtVar = new dt(this);
        dtVar.w();
        this.f8110d = dtVar;
        ep epVar = new ep(this);
        epVar.w();
        this.f8109c = epVar;
        this.B = new HashMap();
        z_().b(new jo(this, jxVar));
    }

    private final void A() {
        long jMax;
        long jMax2;
        z_().u_();
        t();
        if (this.f8108a > 0) {
            long jAbs = 3600000 - Math.abs(c().b() - this.f8108a);
            if (jAbs > 0) {
                y_().h().a("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                j().b();
                jk jkVar = this.g;
                a(jkVar);
                jkVar.d();
                return;
            }
            this.f8108a = 0L;
        }
        if (!this.n.G() || !B()) {
            y_().h().a("Nothing to upload or uploading impossible");
            j().b();
            jk jkVar2 = this.g;
            a(jkVar2);
            jkVar2.d();
            return;
        }
        long jA = c().a();
        f();
        long jMax3 = Math.max(0L, da.z.a(null).longValue());
        k kVar = this.e;
        a(kVar);
        boolean z = true;
        if (!kVar.k()) {
            k kVar2 = this.e;
            a(kVar2);
            if (!kVar2.j()) {
                z = false;
            }
        }
        if (z) {
            String strD = f().d();
            if (TextUtils.isEmpty(strD) || ".none.".equals(strD)) {
                f();
                jMax = Math.max(0L, da.t.a(null).longValue());
            } else {
                f();
                jMax = Math.max(0L, da.u.a(null).longValue());
            }
        } else {
            f();
            jMax = Math.max(0L, da.s.a(null).longValue());
        }
        long jA2 = this.k.f8049c.a();
        long jA3 = this.k.f8050d.a();
        k kVar3 = this.e;
        a(kVar3);
        boolean z2 = z;
        long jA4 = kVar3.a();
        k kVar4 = this.e;
        a(kVar4);
        long jMax4 = Math.max(jA4, kVar4.v_());
        if (jMax4 == 0) {
            jMax2 = 0;
        } else {
            long jAbs2 = jA - Math.abs(jMax4 - jA);
            long jAbs3 = Math.abs(jA2 - jA);
            long jAbs4 = jA - Math.abs(jA3 - jA);
            long jMax5 = Math.max(jA - jAbs3, jAbs4);
            jMax2 = jAbs2 + jMax3;
            if (z2 && jMax5 > 0) {
                jMax2 = Math.min(jAbs2, jMax5) + jMax;
            }
            jy jyVar = this.i;
            a(jyVar);
            if (!jyVar.a(jMax5, jMax)) {
                jMax2 = jMax5 + jMax;
            }
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i = 0;
                while (true) {
                    f();
                    if (i >= Math.min(20, Math.max(0, da.B.a(null).intValue()))) {
                        break;
                    }
                    f();
                    jMax2 += Math.max(0L, da.A.a(null).longValue()) * (1 << i);
                    if (jMax2 > jAbs4) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        if (jMax2 == 0) {
            y_().h().a("Next upload time is 0");
            j().b();
            jk jkVar3 = this.g;
            a(jkVar3);
            jkVar3.d();
            return;
        }
        dt dtVar = this.f8110d;
        a(dtVar);
        if (!dtVar.M_()) {
            y_().h().a("No network");
            j().a();
            jk jkVar4 = this.g;
            a(jkVar4);
            jkVar4.d();
            return;
        }
        long jA5 = this.k.f8048b.a();
        f();
        long jMax6 = Math.max(0L, da.q.a(null).longValue());
        jy jyVar2 = this.i;
        a(jyVar2);
        if (!jyVar2.a(jA5, jMax6)) {
            jMax2 = Math.max(jMax2, jA5 + jMax6);
        }
        j().b();
        long jA6 = jMax2 - c().a();
        if (jA6 <= 0) {
            f();
            jA6 = Math.max(0L, da.v.a(null).longValue());
            this.k.f8049c.a(c().a());
        }
        y_().h().a("Upload scheduled in approximately ms", Long.valueOf(jA6));
        jk jkVar5 = this.g;
        a(jkVar5);
        jkVar5.a(jA6);
    }

    private final boolean B() {
        z_().u_();
        t();
        k kVar = this.e;
        a(kVar);
        if (kVar.i()) {
            return true;
        }
        k kVar2 = this.e;
        a(kVar2);
        return !TextUtils.isEmpty(kVar2.d());
    }

    private static final jm a(jm jmVar) {
        if (jmVar == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (jmVar.x()) {
            return jmVar;
        }
        String strValueOf = String.valueOf(jmVar.getClass());
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 27);
        sb.append("Component not initialized: ");
        sb.append(strValueOf);
        throw new IllegalStateException(sb.toString());
    }

    public static jw a(Context context) {
        com.google.android.gms.common.internal.q.a(context);
        com.google.android.gms.common.internal.q.a(context.getApplicationContext());
        if (f8107b == null) {
            synchronized (jw.class) {
                if (f8107b == null) {
                    f8107b = new jw((jx) com.google.android.gms.common.internal.q.a(new jx(context)), null);
                }
            }
        }
        return f8107b;
    }

    static final void a(com.google.android.gms.f.j.eg egVar, int i, String str) {
        List<com.google.android.gms.f.j.el> listF = egVar.f();
        for (int i2 = 0; i2 < listF.size(); i2++) {
            if ("_err".equals(listF.get(i2).g())) {
                return;
            }
        }
        com.google.android.gms.f.j.ek ekVarE = com.google.android.gms.f.j.el.e();
        ekVarE.a("_err");
        ekVarE.a(Long.valueOf(i).longValue());
        com.google.android.gms.f.j.el elVarV = ekVarE.v();
        com.google.android.gms.f.j.ek ekVarE2 = com.google.android.gms.f.j.el.e();
        ekVarE2.a("_ev");
        ekVarE2.b(str);
        com.google.android.gms.f.j.el elVarV2 = ekVarE2.v();
        egVar.a(elVarV);
        egVar.a(elVarV2);
    }

    private final void a(com.google.android.gms.f.j.eg egVar, com.google.android.gms.f.j.eg egVar2) {
        com.google.android.gms.common.internal.q.b("_e".equals(egVar.e()));
        a(this.i);
        com.google.android.gms.f.j.el elVarA = jy.a(egVar.v(), "_et");
        if (elVarA == null || !elVarA.l() || elVarA.d() <= 0) {
            return;
        }
        long jD = elVarA.d();
        a(this.i);
        com.google.android.gms.f.j.el elVarA2 = jy.a(egVar2.v(), "_et");
        if (elVarA2 != null && elVarA2.d() > 0) {
            jD += elVarA2.d();
        }
        a(this.i);
        jy.a(egVar2, "_et", Long.valueOf(jD));
        a(this.i);
        jy.a(egVar, "_fr", (Object) 1L);
    }

    static final void a(com.google.android.gms.f.j.eg egVar, String str) {
        List<com.google.android.gms.f.j.el> listF = egVar.f();
        for (int i = 0; i < listF.size(); i++) {
            if (str.equals(listF.get(i).g())) {
                egVar.a(i);
                return;
            }
        }
    }

    private final void a(com.google.android.gms.f.j.eq eqVar, long j, boolean z) {
        String str = true != z ? "_lte" : "_se";
        k kVar = this.e;
        a(kVar);
        kb kbVarE = kVar.e(eqVar.o(), str);
        kb kbVar = (kbVarE == null || kbVarE.e == null) ? new kb(eqVar.o(), "auto", str, c().a(), Long.valueOf(j)) : new kb(eqVar.o(), "auto", str, c().a(), Long.valueOf(((Long) kbVarE.e).longValue() + j));
        com.google.android.gms.f.j.fa faVarD = com.google.android.gms.f.j.fb.d();
        faVarD.a(str);
        faVarD.b(c().a());
        faVarD.a(((Long) kbVar.e).longValue());
        com.google.android.gms.f.j.fb fbVarV = faVarD.v();
        int iA = jy.a(eqVar, str);
        if (iA >= 0) {
            eqVar.a(iA, fbVarV);
        } else {
            eqVar.a(fbVarV);
        }
        if (j > 0) {
            k kVar2 = this.e;
            a(kVar2);
            kVar2.a(kbVar);
            y_().h().a("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", kbVar.e);
        }
    }

    static /* synthetic */ void a(jw jwVar, jx jxVar) {
        jwVar.z_().u_();
        jwVar.m = new eg(jwVar);
        k kVar = new k(jwVar);
        kVar.w();
        jwVar.e = kVar;
        jwVar.f().a((f) com.google.android.gms.common.internal.q.a(jwVar.f8109c));
        is isVar = new is(jwVar);
        isVar.w();
        jwVar.k = isVar;
        ku kuVar = new ku(jwVar);
        kuVar.w();
        jwVar.h = kuVar;
        hi hiVar = new hi(jwVar);
        hiVar.w();
        jwVar.j = hiVar;
        jk jkVar = new jk(jwVar);
        jkVar.w();
        jwVar.g = jkVar;
        jwVar.f = new dv(jwVar);
        if (jwVar.r != jwVar.s) {
            jwVar.y_().K_().a("Not all upload components initialized", Integer.valueOf(jwVar.r), Integer.valueOf(jwVar.s));
        }
        jwVar.o = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x038c A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a4 A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03bd A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0481 A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04d8 A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0620 A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0638 A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x06be A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x096e A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x09a2 A[Catch: all -> 0x0d49, EDGE_INSN: B:481:0x09a2->B:320:0x09a2 BREAK  A[LOOP:11: B:311:0x0976->B:319:0x099f], TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x09b7 A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x09da A[Catch: all -> 0x0d49, TryCatch #2 {all -> 0x0d49, blocks: (B:3:0x0012, B:5:0x002a, B:8:0x0032, B:9:0x005a, B:12:0x006e, B:15:0x0095, B:17:0x00cb, B:20:0x00dd, B:22:0x00e7, B:209:0x067d, B:24:0x0113, B:26:0x0121, B:29:0x0141, B:31:0x0147, B:33:0x0159, B:35:0x0167, B:37:0x0177, B:38:0x0184, B:39:0x0189, B:42:0x01a2, B:111:0x03bd, B:112:0x03c9, B:115:0x03d3, B:121:0x03f6, B:118:0x03e5, B:143:0x0475, B:145:0x0481, B:148:0x0494, B:150:0x04a5, B:152:0x04b1, B:199:0x0610, B:201:0x061a, B:203:0x0620, B:204:0x0638, B:206:0x064b, B:207:0x0663, B:208:0x066b, B:158:0x04d8, B:160:0x04e6, B:163:0x04fb, B:165:0x050c, B:167:0x0518, B:173:0x0538, B:175:0x054e, B:177:0x055a, B:180:0x056d, B:182:0x0580, B:184:0x05c9, B:186:0x05d0, B:188:0x05d6, B:190:0x05e0, B:192:0x05e7, B:194:0x05ed, B:196:0x05f7, B:197:0x0609, B:125:0x03fe, B:127:0x040a, B:129:0x0416, B:141:0x045b, B:133:0x0433, B:136:0x0445, B:138:0x044b, B:140:0x0455, B:68:0x0200, B:71:0x020a, B:73:0x0218, B:77:0x0259, B:74:0x0232, B:76:0x0240, B:80:0x0262, B:83:0x0293, B:84:0x02bd, B:86:0x02f4, B:88:0x02fa, B:91:0x0306, B:93:0x033c, B:94:0x0357, B:96:0x035d, B:98:0x036b, B:102:0x037e, B:99:0x0373, B:105:0x0385, B:108:0x038c, B:109:0x03a4, B:214:0x069d, B:216:0x06ab, B:218:0x06b6, B:229:0x06ea, B:219:0x06be, B:221:0x06c9, B:223:0x06cf, B:226:0x06db, B:228:0x06e5, B:232:0x06f1, B:233:0x06fd, B:236:0x0705, B:238:0x0717, B:239:0x0723, B:241:0x072b, B:245:0x0750, B:247:0x0775, B:249:0x0786, B:251:0x078c, B:253:0x0798, B:254:0x07c9, B:256:0x07cf, B:258:0x07dd, B:259:0x07e1, B:260:0x07e4, B:261:0x07e7, B:262:0x07f5, B:264:0x07fb, B:266:0x080b, B:267:0x0812, B:269:0x081e, B:270:0x0825, B:271:0x0828, B:273:0x0866, B:274:0x0879, B:276:0x087f, B:279:0x0897, B:281:0x08b2, B:283:0x08c9, B:285:0x08ce, B:287:0x08d2, B:289:0x08d6, B:291:0x08e0, B:292:0x08ea, B:294:0x08ee, B:296:0x08f4, B:297:0x0904, B:298:0x090d, B:367:0x0b61, B:300:0x0919, B:302:0x0930, B:308:0x094c, B:310:0x096e, B:311:0x0976, B:313:0x097c, B:315:0x098e, B:322:0x09b7, B:323:0x09da, B:325:0x09e6, B:327:0x09fb, B:329:0x0a3c, B:333:0x0a54, B:335:0x0a5b, B:337:0x0a6a, B:339:0x0a6e, B:341:0x0a72, B:343:0x0a76, B:344:0x0a82, B:345:0x0a87, B:347:0x0a8d, B:349:0x0aa9, B:350:0x0aae, B:366:0x0b5e, B:351:0x0ac8, B:353:0x0ad0, B:357:0x0af9, B:359:0x0b25, B:361:0x0b34, B:362:0x0b44, B:364:0x0b4e, B:354:0x0adf, B:320:0x09a2, B:306:0x0937, B:368:0x0b6a, B:370:0x0b77, B:371:0x0b7d, B:372:0x0b85, B:374:0x0b8b, B:377:0x0ba5, B:379:0x0bb6, B:399:0x0c2a, B:401:0x0c30, B:403:0x0c46, B:406:0x0c4d, B:411:0x0c7e, B:407:0x0c55, B:409:0x0c61, B:410:0x0c67, B:412:0x0c8e, B:413:0x0ca6, B:416:0x0cae, B:417:0x0cb3, B:418:0x0cc3, B:420:0x0cdd, B:421:0x0cf8, B:423:0x0d02, B:428:0x0d25, B:427:0x0d12, B:380:0x0bce, B:382:0x0bd4, B:384:0x0bde, B:386:0x0be5, B:392:0x0bf5, B:394:0x0bfc, B:396:0x0c1b, B:398:0x0c22, B:397:0x0c1f, B:393:0x0bf9, B:385:0x0be2, B:242:0x0730, B:244:0x0736, B:431:0x0d37), top: B:441:0x0012, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0a3a A[PHI: r11
      0x0a3a: PHI (r11v16 com.google.android.gms.measurement.internal.q) = (r11v15 com.google.android.gms.measurement.internal.q), (r11v29 com.google.android.gms.measurement.internal.q) binds: [B:324:0x09e4, B:326:0x09f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean a(java.lang.String r43, long r44) {
        /*
            Method dump skipped, instruction units count: 3412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.jw.a(java.lang.String, long):boolean");
    }

    private final kk b(String str) {
        k kVar = this.e;
        a(kVar);
        fg fgVarC = kVar.c(str);
        if (fgVarC == null || TextUtils.isEmpty(fgVarC.w())) {
            y_().J_().a("No app data available; dropping", str);
            return null;
        }
        Boolean boolB = b(fgVarC);
        if (boolB != null && !boolB.booleanValue()) {
            y_().K_().a("App version does not match; dropping. appId", dn.a(str));
            return null;
        }
        String strZ = fgVarC.z();
        String strW = fgVarC.w();
        long jB = fgVarC.b();
        String strV = fgVarC.v();
        long jM = fgVarC.m();
        long j = fgVarC.j();
        boolean zG = fgVarC.G();
        String strX = fgVarC.x();
        long jA = fgVarC.a();
        boolean zF = fgVarC.F();
        String strR = fgVarC.r();
        Boolean boolQ = fgVarC.q();
        long jK = fgVarC.k();
        List<String> listC = fgVarC.C();
        ns.c();
        return new kk(str, strZ, strW, jB, strV, jM, j, (String) null, zG, false, strX, jA, 0L, 0, zF, false, strR, boolQ, jK, listC, f().e(str, da.ad) ? fgVarC.y() : null, a(str).c());
    }

    private final Boolean b(fg fgVar) {
        try {
            if (fgVar.b() != -2147483648L) {
                if (fgVar.b() == com.google.android.gms.common.c.c.a(this.n.O_()).b(fgVar.t(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = com.google.android.gms.common.c.c.a(this.n.O_()).b(fgVar.t(), 0).versionName;
                String strW = fgVar.w();
                if (strW != null && strW.equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final boolean b(com.google.android.gms.f.j.eg egVar, com.google.android.gms.f.j.eg egVar2) {
        com.google.android.gms.common.internal.q.b("_e".equals(egVar.e()));
        a(this.i);
        com.google.android.gms.f.j.el elVarA = jy.a(egVar.v(), "_sc");
        String strH = elVarA == null ? null : elVarA.h();
        a(this.i);
        com.google.android.gms.f.j.el elVarA2 = jy.a(egVar2.v(), "_pc");
        String strH2 = elVarA2 != null ? elVarA2.h() : null;
        if (strH2 == null || !strH2.equals(strH)) {
            return false;
        }
        a(egVar, egVar2);
        return true;
    }

    private final boolean e(kk kkVar) {
        ns.c();
        return f().e(kkVar.f8140a, da.ad) ? (TextUtils.isEmpty(kkVar.f8141b) && TextUtils.isEmpty(kkVar.u) && TextUtils.isEmpty(kkVar.q)) ? false : true : (TextUtils.isEmpty(kkVar.f8141b) && TextUtils.isEmpty(kkVar.q)) ? false : true;
    }

    private final void z() {
        z_().u_();
        if (this.t || this.u || this.v) {
            y_().h().a("Not stopping services. fetch, network, upload", Boolean.valueOf(this.t), Boolean.valueOf(this.u), Boolean.valueOf(this.v));
            return;
        }
        y_().h().a("Stopping uploading service(s)");
        List<Runnable> list = this.q;
        if (list == null) {
            return;
        }
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        ((List) com.google.android.gms.common.internal.q.a(this.q)).clear();
    }

    @Override // com.google.android.gms.measurement.internal.fu
    public final b D_() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.fu
    public final Context O_() {
        return this.n.O_();
    }

    final long a() {
        long jA = c().a();
        is isVar = this.k;
        isVar.v();
        isVar.u_();
        long jA2 = isVar.e.a();
        if (jA2 == 0) {
            jA2 = ((long) isVar.s.u().h().nextInt(86400000)) + 1;
            isVar.e.a(jA2);
        }
        return ((((jA + jA2) / 1000) / 60) / 60) / 24;
    }

    final fg a(kk kkVar) {
        z_().u_();
        t();
        com.google.android.gms.common.internal.q.a(kkVar);
        com.google.android.gms.common.internal.q.a(kkVar.f8140a);
        k kVar = this.e;
        a(kVar);
        fg fgVarC = kVar.c(kkVar.f8140a);
        h hVarA = a(kkVar.f8140a).a(h.a(kkVar.v));
        String strB = hVarA.d() ? this.k.b(kkVar.f8140a) : BuildConfig.FLAVOR;
        if (fgVarC == null) {
            fgVarC = new fg(this.n, kkVar.f8140a);
            if (hVarA.e()) {
                fgVarC.b(a(hVarA));
            }
            if (hVarA.d()) {
                fgVarC.i(strB);
            }
        } else if (hVarA.d() && strB != null && !strB.equals(fgVarC.B())) {
            fgVarC.i(strB);
            fgVarC.b(a(hVarA));
            mb.c();
            if (f().e(null, da.ay) && !"00000000-0000-0000-0000-000000000000".equals(this.k.a(kkVar.f8140a, hVarA).first)) {
                k kVar2 = this.e;
                a(kVar2);
                if (kVar2.e(kkVar.f8140a, "_id") != null) {
                    k kVar3 = this.e;
                    a(kVar3);
                    if (kVar3.e(kkVar.f8140a, "_lair") == null) {
                        kb kbVar = new kb(kkVar.f8140a, "auto", "_lair", c().a(), 1L);
                        k kVar4 = this.e;
                        a(kVar4);
                        kVar4.a(kbVar);
                    }
                }
            }
        } else if (TextUtils.isEmpty(fgVarC.u()) && hVarA.e()) {
            fgVarC.b(a(hVarA));
        }
        fgVarC.g(kkVar.f8141b);
        fgVarC.a(kkVar.q);
        ns.c();
        if (f().e(fgVarC.t(), da.ad)) {
            fgVarC.f(kkVar.u);
        }
        if (!TextUtils.isEmpty(kkVar.k)) {
            fgVarC.e(kkVar.k);
        }
        long j = kkVar.e;
        if (j != 0) {
            fgVarC.m(j);
        }
        if (!TextUtils.isEmpty(kkVar.f8142c)) {
            fgVarC.d(kkVar.f8142c);
        }
        fgVarC.b(kkVar.j);
        String str = kkVar.f8143d;
        if (str != null) {
            fgVarC.c(str);
        }
        fgVarC.j(kkVar.f);
        fgVarC.b(kkVar.h);
        if (!TextUtils.isEmpty(kkVar.g)) {
            fgVarC.h(kkVar.g);
        }
        if (!f().e(null, da.an)) {
            fgVarC.a(kkVar.l);
        }
        fgVarC.a(kkVar.o);
        fgVarC.a(kkVar.r);
        fgVarC.k(kkVar.s);
        if (fgVarC.H()) {
            k kVar5 = this.e;
            a(kVar5);
            kVar5.a(fgVarC);
        }
        return fgVarC;
    }

    final h a(String str) {
        String string;
        z_().u_();
        t();
        h hVar = this.B.get(str);
        if (hVar != null) {
            return hVar;
        }
        k kVar = this.e;
        a(kVar);
        com.google.android.gms.common.internal.q.a(str);
        kVar.u_();
        kVar.v();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = kVar.w_().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursorRawQuery.moveToFirst()) {
                    string = cursorRawQuery.getString(0);
                } else {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    string = "G1";
                }
                h hVarA = h.a(string);
                a(str, hVarA);
                return hVarA;
            } catch (SQLiteException e) {
                kVar.s.y_().K_().a("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e);
                throw e;
            }
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    final String a(h hVar) {
        if (!hVar.e()) {
            return null;
        }
        byte[] bArr = new byte[16];
        r().h().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x014b A[Catch: all -> 0x016b, TryCatch #2 {all -> 0x016b, blocks: (B:4:0x000d, B:5:0x000f, B:45:0x0123, B:50:0x015a, B:49:0x014b, B:11:0x0026, B:33:0x00c4, B:35:0x00d9, B:37:0x00df, B:39:0x00ea, B:38:0x00e3, B:41:0x00ee, B:42:0x00f6, B:44:0x00f8), top: B:59:0x000d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void a(int r9, java.lang.Throwable r10, byte[] r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.jw.a(int, java.lang.Throwable, byte[], java.lang.String):void");
    }

    final void a(c cVar) {
        kk kkVarB = b((String) com.google.android.gms.common.internal.q.a(cVar.f7643a));
        if (kkVarB != null) {
            a(cVar, kkVarB);
        }
    }

    final void a(c cVar, kk kkVar) {
        com.google.android.gms.common.internal.q.a(cVar);
        com.google.android.gms.common.internal.q.a(cVar.f7643a);
        com.google.android.gms.common.internal.q.a(cVar.f7645c);
        com.google.android.gms.common.internal.q.a(cVar.f7645c.f8113b);
        z_().u_();
        t();
        if (e(kkVar)) {
            if (!kkVar.h) {
                a(kkVar);
                return;
            }
            k kVar = this.e;
            a(kVar);
            kVar.x_();
            try {
                a(kkVar);
                String str = (String) com.google.android.gms.common.internal.q.a(cVar.f7643a);
                k kVar2 = this.e;
                a(kVar2);
                c cVarC = kVar2.c(str, cVar.f7645c.f8113b);
                if (cVarC != null) {
                    y_().J_().a("Removing conditional user property", cVar.f7643a, this.n.j().c(cVar.f7645c.f8113b));
                    k kVar3 = this.e;
                    a(kVar3);
                    kVar3.a(str, cVar.f7645c.f8113b);
                    if (cVarC.e) {
                        k kVar4 = this.e;
                        a(kVar4);
                        kVar4.f(str, cVar.f7645c.f8113b);
                    }
                    u uVar = cVar.k;
                    if (uVar != null) {
                        s sVar = uVar.f8184b;
                        c((u) com.google.android.gms.common.internal.q.a(r().a(str, ((u) com.google.android.gms.common.internal.q.a(cVar.k)).f8183a, sVar != null ? sVar.b() : null, cVarC.f7644b, cVar.k.f8186d, true, true)), kkVar);
                    }
                } else {
                    y_().i().a("Conditional user property doesn't exist", dn.a(cVar.f7643a), this.n.j().c(cVar.f7645c.f8113b));
                }
                k kVar5 = this.e;
                a(kVar5);
                kVar5.h();
            } finally {
                k kVar6 = this.e;
                a(kVar6);
                kVar6.f();
            }
        }
    }

    final void a(fg fgVar) {
        z_().u_();
        ns.c();
        if (f().e(fgVar.t(), da.ad)) {
            if (TextUtils.isEmpty(fgVar.z()) && TextUtils.isEmpty(fgVar.y()) && TextUtils.isEmpty(fgVar.r())) {
                a((String) com.google.android.gms.common.internal.q.a(fgVar.t()), 204, null, null, null);
                return;
            }
        } else if (TextUtils.isEmpty(fgVar.z()) && TextUtils.isEmpty(fgVar.r())) {
            a((String) com.google.android.gms.common.internal.q.a(fgVar.t()), 204, null, null, null);
            return;
        }
        jn jnVar = this.l;
        Uri.Builder builder = new Uri.Builder();
        String strZ = fgVar.z();
        if (TextUtils.isEmpty(strZ)) {
            ns.c();
            if (jnVar.s.f().e(fgVar.t(), da.ad)) {
                strZ = fgVar.y();
                if (TextUtils.isEmpty(strZ)) {
                    strZ = fgVar.r();
                }
            } else {
                strZ = fgVar.r();
            }
        }
        androidx.b.a aVar = null;
        Uri.Builder builderEncodedAuthority = builder.scheme(da.f7679d.a(null)).encodedAuthority(da.e.a(null));
        String strValueOf = String.valueOf(strZ);
        Uri.Builder builderAppendQueryParameter = builderEncodedAuthority.path(strValueOf.length() != 0 ? "config/app/".concat(strValueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", fgVar.u()).appendQueryParameter("platform", "android");
        jnVar.s.f().p_();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(42097L));
        oo.c();
        if (jnVar.s.f().e(fgVar.t(), da.av)) {
            builder.appendQueryParameter("runtime_version", "0");
        }
        String string = builder.build().toString();
        try {
            String str = (String) com.google.android.gms.common.internal.q.a(fgVar.t());
            URL url = new URL(string);
            y_().h().a("Fetching remote configuration", str);
            ep epVar = this.f8109c;
            a(epVar);
            com.google.android.gms.f.j.dv dvVarA = epVar.a(str);
            ep epVar2 = this.f8109c;
            a(epVar2);
            String strB = epVar2.b(str);
            if (dvVarA != null && !TextUtils.isEmpty(strB)) {
                aVar = new androidx.b.a();
                aVar.put("If-Modified-Since", strB);
            }
            this.t = true;
            dt dtVar = this.f8110d;
            a(dtVar);
            jq jqVar = new jq(this);
            dtVar.u_();
            dtVar.v();
            com.google.android.gms.common.internal.q.a(url);
            com.google.android.gms.common.internal.q.a(jqVar);
            dtVar.s.z_().a(new ds(dtVar, str, url, null, aVar, jqVar));
        } catch (MalformedURLException unused) {
            y_().K_().a("Failed to parse config URL. Not fetching. appId", dn.a(fgVar.t()), string);
        }
    }

    final void a(jz jzVar, kk kkVar) {
        z_().u_();
        t();
        if (e(kkVar)) {
            if (!kkVar.h) {
                a(kkVar);
                return;
            }
            if ("_npa".equals(jzVar.f8113b) && kkVar.r != null) {
                y_().J_().a("Falling back to manifest metadata value for ad personalization");
                b(new jz("_npa", c().a(), Long.valueOf(true != kkVar.r.booleanValue() ? 0L : 1L), "auto"), kkVar);
                return;
            }
            y_().J_().a("Removing user property", this.n.j().c(jzVar.f8113b));
            k kVar = this.e;
            a(kVar);
            kVar.x_();
            try {
                a(kkVar);
                k kVar2 = this.e;
                a(kVar2);
                kVar2.f((String) com.google.android.gms.common.internal.q.a(kkVar.f8140a), jzVar.f8113b);
                k kVar3 = this.e;
                a(kVar3);
                kVar3.h();
                y_().J_().a("User property removed", this.n.j().c(jzVar.f8113b));
            } finally {
                k kVar4 = this.e;
                a(kVar4);
                kVar4.f();
            }
        }
    }

    final void a(u uVar, kk kkVar) {
        u uVar2;
        List<c> listA;
        List<c> listA2;
        List<c> listA3;
        com.google.android.gms.common.internal.q.a(kkVar);
        com.google.android.gms.common.internal.q.a(kkVar.f8140a);
        z_().u_();
        t();
        String str = kkVar.f8140a;
        u uVarA = uVar;
        long j = uVarA.f8186d;
        pa.c();
        if (f().e(null, da.aA)) {
            Cdo cdoA = Cdo.a(uVar);
            z_().u_();
            kd.a((hk) null, cdoA.f7706d, false);
            uVarA = cdoA.a();
        }
        a(this.i);
        if (jy.a(uVarA, kkVar)) {
            if (!kkVar.h) {
                a(kkVar);
                return;
            }
            List<String> list = kkVar.t;
            if (list == null) {
                uVar2 = uVarA;
            } else if (!list.contains(uVarA.f8183a)) {
                y_().J_().a("Dropping non-safelisted event. appId, event name, origin", str, uVarA.f8183a, uVarA.f8185c);
                return;
            } else {
                Bundle bundleB = uVarA.f8184b.b();
                bundleB.putLong("ga_safelisted", 1L);
                uVar2 = new u(uVarA.f8183a, new s(bundleB), uVarA.f8185c, uVarA.f8186d);
            }
            k kVar = this.e;
            a(kVar);
            kVar.x_();
            try {
                k kVar2 = this.e;
                a(kVar2);
                com.google.android.gms.common.internal.q.a(str);
                kVar2.u_();
                kVar2.v();
                if (j < 0) {
                    kVar2.s.y_().i().a("Invalid time querying timed out conditional properties", dn.a(str), Long.valueOf(j));
                    listA = Collections.emptyList();
                } else {
                    listA = kVar2.a("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j)});
                }
                for (c cVar : listA) {
                    if (cVar != null) {
                        y_().h().a("User property timed out", cVar.f7643a, this.n.j().c(cVar.f7645c.f8113b), cVar.f7645c.a());
                        u uVar3 = cVar.g;
                        if (uVar3 != null) {
                            c(new u(uVar3, j), kkVar);
                        }
                        k kVar3 = this.e;
                        a(kVar3);
                        kVar3.a(str, cVar.f7645c.f8113b);
                    }
                }
                k kVar4 = this.e;
                a(kVar4);
                com.google.android.gms.common.internal.q.a(str);
                kVar4.u_();
                kVar4.v();
                if (j < 0) {
                    kVar4.s.y_().i().a("Invalid time querying expired conditional properties", dn.a(str), Long.valueOf(j));
                    listA2 = Collections.emptyList();
                } else {
                    listA2 = kVar4.a("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(listA2.size());
                for (c cVar2 : listA2) {
                    if (cVar2 != null) {
                        y_().h().a("User property expired", cVar2.f7643a, this.n.j().c(cVar2.f7645c.f8113b), cVar2.f7645c.a());
                        k kVar5 = this.e;
                        a(kVar5);
                        kVar5.f(str, cVar2.f7645c.f8113b);
                        u uVar4 = cVar2.k;
                        if (uVar4 != null) {
                            arrayList.add(uVar4);
                        }
                        k kVar6 = this.e;
                        a(kVar6);
                        kVar6.a(str, cVar2.f7645c.f8113b);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c(new u((u) it.next(), j), kkVar);
                }
                k kVar7 = this.e;
                a(kVar7);
                String str2 = uVar2.f8183a;
                com.google.android.gms.common.internal.q.a(str);
                com.google.android.gms.common.internal.q.a(str2);
                kVar7.u_();
                kVar7.v();
                if (j < 0) {
                    kVar7.s.y_().i().a("Invalid time querying triggered conditional properties", dn.a(str), kVar7.s.j().a(str2), Long.valueOf(j));
                    listA3 = Collections.emptyList();
                } else {
                    listA3 = kVar7.a("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(listA3.size());
                for (c cVar3 : listA3) {
                    if (cVar3 != null) {
                        jz jzVar = cVar3.f7645c;
                        kb kbVar = new kb((String) com.google.android.gms.common.internal.q.a(cVar3.f7643a), cVar3.f7644b, jzVar.f8113b, j, com.google.android.gms.common.internal.q.a(jzVar.a()));
                        k kVar8 = this.e;
                        a(kVar8);
                        if (kVar8.a(kbVar)) {
                            y_().h().a("User property triggered", cVar3.f7643a, this.n.j().c(kbVar.f8122c), kbVar.e);
                        } else {
                            y_().K_().a("Too many active user properties, ignoring", dn.a(cVar3.f7643a), this.n.j().c(kbVar.f8122c), kbVar.e);
                        }
                        u uVar5 = cVar3.i;
                        if (uVar5 != null) {
                            arrayList2.add(uVar5);
                        }
                        cVar3.f7645c = new jz(kbVar);
                        cVar3.e = true;
                        k kVar9 = this.e;
                        a(kVar9);
                        kVar9.a(cVar3);
                    }
                }
                c(uVar2, kkVar);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    c(new u((u) it2.next(), j), kkVar);
                }
                k kVar10 = this.e;
                a(kVar10);
                kVar10.h();
            } finally {
                k kVar11 = this.e;
                a(kVar11);
                kVar11.f();
            }
        }
    }

    final void a(u uVar, String str) {
        k kVar = this.e;
        a(kVar);
        fg fgVarC = kVar.c(str);
        if (fgVarC == null || TextUtils.isEmpty(fgVarC.w())) {
            y_().J_().a("No app data available; dropping event", str);
            return;
        }
        Boolean boolB = b(fgVarC);
        if (boolB == null) {
            if (!"_ui".equals(uVar.f8183a)) {
                y_().i().a("Could not find package. appId", dn.a(str));
            }
        } else if (!boolB.booleanValue()) {
            y_().K_().a("App version does not match; dropping event. appId", dn.a(str));
            return;
        }
        String strZ = fgVarC.z();
        String strW = fgVarC.w();
        long jB = fgVarC.b();
        String strV = fgVarC.v();
        long jM = fgVarC.m();
        long j = fgVarC.j();
        boolean zG = fgVarC.G();
        String strX = fgVarC.x();
        long jA = fgVarC.a();
        boolean zF = fgVarC.F();
        String strR = fgVarC.r();
        Boolean boolQ = fgVarC.q();
        long jK = fgVarC.k();
        List<String> listC = fgVarC.C();
        ns.c();
        b(uVar, new kk(str, strZ, strW, jB, strV, jM, j, (String) null, zG, false, strX, jA, 0L, 0, zF, false, strR, boolQ, jK, listC, f().e(fgVarC.t(), da.ad) ? fgVarC.y() : null, a(str).c()));
    }

    final void a(Runnable runnable) {
        z_().u_();
        if (this.q == null) {
            this.q = new ArrayList();
        }
        this.q.add(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0127 A[Catch: all -> 0x016c, TryCatch #1 {all -> 0x016c, blocks: (B:6:0x002c, B:16:0x004a, B:61:0x015e, B:21:0x0064, B:26:0x00b6, B:25:0x00a7, B:29:0x00be, B:32:0x00ca, B:34:0x00d0, B:39:0x00dd, B:51:0x0112, B:53:0x0127, B:55:0x0146, B:57:0x0151, B:59:0x0157, B:60:0x015b, B:54:0x0135, B:45:0x00f6, B:47:0x0101), top: B:70:0x002c, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0135 A[Catch: all -> 0x016c, TryCatch #1 {all -> 0x016c, blocks: (B:6:0x002c, B:16:0x004a, B:61:0x015e, B:21:0x0064, B:26:0x00b6, B:25:0x00a7, B:29:0x00be, B:32:0x00ca, B:34:0x00d0, B:39:0x00dd, B:51:0x0112, B:53:0x0127, B:55:0x0146, B:57:0x0151, B:59:0x0157, B:60:0x015b, B:54:0x0135, B:45:0x00f6, B:47:0x0101), top: B:70:0x002c, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015b A[Catch: all -> 0x016c, TryCatch #1 {all -> 0x016c, blocks: (B:6:0x002c, B:16:0x004a, B:61:0x015e, B:21:0x0064, B:26:0x00b6, B:25:0x00a7, B:29:0x00be, B:32:0x00ca, B:34:0x00d0, B:39:0x00dd, B:51:0x0112, B:53:0x0127, B:55:0x0146, B:57:0x0151, B:59:0x0157, B:60:0x015b, B:54:0x0135, B:45:0x00f6, B:47:0x0101), top: B:70:0x002c, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void a(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r11) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.jw.a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    final void a(String str, h hVar) {
        z_().u_();
        t();
        this.B.put(str, hVar);
        k kVar = this.e;
        a(kVar);
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.common.internal.q.a(hVar);
        kVar.u_();
        kVar.v();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", hVar.c());
        try {
            if (kVar.w_().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                kVar.s.y_().K_().a("Failed to insert/update consent setting (got -1). appId", dn.a(str));
            }
        } catch (SQLiteException e) {
            kVar.s.y_().K_().a("Error storing consent setting. appId, error", dn.a(str), e);
        }
    }

    final void a(boolean z) {
        A();
    }

    final String b(kk kkVar) {
        try {
            return (String) z_().a(new jr(this, kkVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            y_().K_().a("Failed to get app instance id. appId", dn.a(kkVar.f8140a), e);
            return null;
        }
    }

    final void b(c cVar) {
        kk kkVarB = b((String) com.google.android.gms.common.internal.q.a(cVar.f7643a));
        if (kkVarB != null) {
            b(cVar, kkVarB);
        }
    }

    final void b(c cVar, kk kkVar) {
        u uVar;
        com.google.android.gms.common.internal.q.a(cVar);
        com.google.android.gms.common.internal.q.a(cVar.f7643a);
        com.google.android.gms.common.internal.q.a(cVar.f7644b);
        com.google.android.gms.common.internal.q.a(cVar.f7645c);
        com.google.android.gms.common.internal.q.a(cVar.f7645c.f8113b);
        z_().u_();
        t();
        if (e(kkVar)) {
            if (!kkVar.h) {
                a(kkVar);
                return;
            }
            c cVar2 = new c(cVar);
            boolean z = false;
            cVar2.e = false;
            k kVar = this.e;
            a(kVar);
            kVar.x_();
            try {
                k kVar2 = this.e;
                a(kVar2);
                c cVarC = kVar2.c((String) com.google.android.gms.common.internal.q.a(cVar2.f7643a), cVar2.f7645c.f8113b);
                if (cVarC != null && !cVarC.f7644b.equals(cVar2.f7644b)) {
                    y_().i().a("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.n.j().c(cVar2.f7645c.f8113b), cVar2.f7644b, cVarC.f7644b);
                }
                if (cVarC != null && cVarC.e) {
                    cVar2.f7644b = cVarC.f7644b;
                    cVar2.f7646d = cVarC.f7646d;
                    cVar2.h = cVarC.h;
                    cVar2.f = cVarC.f;
                    cVar2.i = cVarC.i;
                    cVar2.e = true;
                    jz jzVar = cVar2.f7645c;
                    cVar2.f7645c = new jz(jzVar.f8113b, cVarC.f7645c.f8114c, jzVar.a(), cVarC.f7645c.f);
                } else if (TextUtils.isEmpty(cVar2.f)) {
                    jz jzVar2 = cVar2.f7645c;
                    cVar2.f7645c = new jz(jzVar2.f8113b, cVar2.f7646d, jzVar2.a(), cVar2.f7645c.f);
                    cVar2.e = true;
                    z = true;
                }
                if (cVar2.e) {
                    jz jzVar3 = cVar2.f7645c;
                    kb kbVar = new kb((String) com.google.android.gms.common.internal.q.a(cVar2.f7643a), cVar2.f7644b, jzVar3.f8113b, jzVar3.f8114c, com.google.android.gms.common.internal.q.a(jzVar3.a()));
                    k kVar3 = this.e;
                    a(kVar3);
                    if (kVar3.a(kbVar)) {
                        y_().J_().a("User property updated immediately", cVar2.f7643a, this.n.j().c(kbVar.f8122c), kbVar.e);
                    } else {
                        y_().K_().a("(2)Too many active user properties, ignoring", dn.a(cVar2.f7643a), this.n.j().c(kbVar.f8122c), kbVar.e);
                    }
                    if (z && (uVar = cVar2.i) != null) {
                        c(new u(uVar, cVar2.f7646d), kkVar);
                    }
                }
                k kVar4 = this.e;
                a(kVar4);
                if (kVar4.a(cVar2)) {
                    y_().J_().a("Conditional property added", cVar2.f7643a, this.n.j().c(cVar2.f7645c.f8113b), cVar2.f7645c.a());
                } else {
                    y_().K_().a("Too many conditional properties, ignoring", dn.a(cVar2.f7643a), this.n.j().c(cVar2.f7645c.f8113b), cVar2.f7645c.a());
                }
                k kVar5 = this.e;
                a(kVar5);
                kVar5.h();
            } finally {
                k kVar6 = this.e;
                a(kVar6);
                kVar6.f();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void b(com.google.android.gms.measurement.internal.jz r14, com.google.android.gms.measurement.internal.kk r15) {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.jw.b(com.google.android.gms.measurement.internal.jz, com.google.android.gms.measurement.internal.kk):void");
    }

    final void b(u uVar, kk kkVar) {
        com.google.android.gms.common.internal.q.a(kkVar.f8140a);
        Cdo cdoA = Cdo.a(uVar);
        kd kdVarR = r();
        Bundle bundle = cdoA.f7706d;
        k kVar = this.e;
        a(kVar);
        kdVarR.a(bundle, kVar.b(kkVar.f8140a));
        r().a(cdoA, f().b(kkVar.f8140a));
        u uVarA = cdoA.a();
        if ("_cmp".equals(uVarA.f8183a) && "referrer API v2".equals(uVarA.f8184b.d("_cis"))) {
            String strD = uVarA.f8184b.d("gclid");
            if (!TextUtils.isEmpty(strD)) {
                b(new jz("_lgclid", uVarA.f8186d, strD, "auto"), kkVar);
            }
        }
        a(uVarA, kkVar);
    }

    @Override // com.google.android.gms.measurement.internal.fu
    public final com.google.android.gms.common.util.f c() {
        return ((ey) com.google.android.gms.common.internal.q.a(this.n)).c();
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021b A[Catch: all -> 0x05a2, TryCatch #2 {all -> 0x05a2, blocks: (B:23:0x00a4, B:25:0x00b3, B:43:0x0118, B:45:0x012b, B:47:0x0141, B:48:0x0168, B:50:0x01b8, B:53:0x01cd, B:56:0x01e3, B:58:0x01ee, B:63:0x01ff, B:66:0x020d, B:70:0x0218, B:72:0x021b, B:74:0x023c, B:76:0x0241, B:79:0x0260, B:82:0x0274, B:84:0x029a, B:87:0x02a2, B:89:0x02b1, B:119:0x03a2, B:121:0x03d4, B:122:0x03d7, B:124:0x0400, B:164:0x04dd, B:165:0x04e0, B:170:0x0542, B:172:0x0550, B:176:0x0591, B:127:0x0417, B:132:0x0440, B:134:0x0448, B:136:0x0454, B:140:0x0467, B:144:0x0476, B:148:0x0482, B:151:0x049a, B:156:0x04bf, B:158:0x04c5, B:159:0x04cc, B:161:0x04d2, B:154:0x04ab, B:142:0x046e, B:130:0x042a, B:90:0x02c2, B:92:0x02ef, B:93:0x0300, B:95:0x0307, B:97:0x030d, B:99:0x0317, B:101:0x0321, B:103:0x0327, B:105:0x032d, B:106:0x0332, B:112:0x035a, B:115:0x035f, B:116:0x0373, B:117:0x0383, B:118:0x0393, B:166:0x04f7, B:168:0x052b, B:169:0x052e, B:173:0x0574, B:175:0x0578, B:77:0x0250, B:29:0x00c4, B:31:0x00c8, B:35:0x00d7, B:37:0x00f3, B:39:0x00fd, B:42:0x0108), top: B:187:0x00a4, inners: #0, #1, #3, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void c(com.google.android.gms.measurement.internal.kk r25) {
        /*
            Method dump skipped, instruction units count: 1453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.jw.c(com.google.android.gms.measurement.internal.kk):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x033f A[Catch: all -> 0x0b25, TryCatch #4 {all -> 0x0b25, blocks: (B:39:0x016d, B:41:0x0180, B:43:0x018c, B:44:0x0198, B:47:0x01a6, B:49:0x01b0, B:54:0x01bc, B:114:0x0376, B:123:0x03ac, B:125:0x03ea, B:127:0x03ef, B:128:0x0406, B:132:0x0419, B:134:0x0432, B:136:0x0439, B:137:0x0450, B:142:0x047a, B:146:0x049d, B:147:0x04b4, B:150:0x04c5, B:153:0x04e2, B:154:0x04f6, B:156:0x0500, B:158:0x050d, B:160:0x0513, B:161:0x051c, B:162:0x052a, B:164:0x0542, B:174:0x057a, B:175:0x058f, B:177:0x05b9, B:180:0x05d1, B:183:0x0614, B:185:0x0640, B:187:0x067f, B:188:0x0684, B:190:0x068c, B:191:0x0691, B:193:0x0699, B:194:0x069e, B:196:0x06a7, B:197:0x06ab, B:199:0x06b8, B:200:0x06bd, B:202:0x06eb, B:204:0x06f5, B:206:0x06fd, B:207:0x0702, B:209:0x070c, B:211:0x0716, B:213:0x071e, B:219:0x073b, B:221:0x0743, B:222:0x0746, B:224:0x075e, B:227:0x0766, B:228:0x077f, B:230:0x0785, B:232:0x0799, B:234:0x07a5, B:236:0x07b2, B:240:0x07cc, B:241:0x07dc, B:245:0x07e5, B:246:0x07e8, B:248:0x0804, B:250:0x0816, B:252:0x081a, B:254:0x0825, B:255:0x0830, B:257:0x0873, B:258:0x0878, B:260:0x0880, B:262:0x0889, B:263:0x088c, B:265:0x0899, B:267:0x08b9, B:268:0x08c4, B:270:0x08f9, B:271:0x08fe, B:272:0x090b, B:274:0x0911, B:276:0x091b, B:277:0x0928, B:279:0x0932, B:280:0x093f, B:281:0x094b, B:283:0x0951, B:285:0x0981, B:286:0x09c7, B:287:0x09d1, B:288:0x09dd, B:290:0x09e3, B:299:0x0a30, B:300:0x0a7e, B:302:0x0a8e, B:316:0x0af2, B:305:0x0aa6, B:307:0x0aaa, B:293:0x09ef, B:295:0x0a1b, B:311:0x0ac3, B:312:0x0ada, B:315:0x0add, B:214:0x0724, B:216:0x072e, B:218:0x0736, B:184:0x0632, B:171:0x055f, B:117:0x038c, B:118:0x0393, B:120:0x0399, B:122:0x03a5, B:60:0x01d0, B:63:0x01dc, B:65:0x01f3, B:71:0x0211, B:79:0x0251, B:81:0x0257, B:83:0x0265, B:85:0x0271, B:87:0x027b, B:89:0x0286, B:92:0x028d, B:110:0x0334, B:112:0x033f, B:93:0x02bb, B:94:0x02d8, B:96:0x02df, B:98:0x02f0, B:109:0x0318, B:108:0x0305, B:86:0x0276, B:74:0x021f, B:78:0x0247), top: B:332:0x016d, inners: #3, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x038c A[Catch: all -> 0x0b25, TryCatch #4 {all -> 0x0b25, blocks: (B:39:0x016d, B:41:0x0180, B:43:0x018c, B:44:0x0198, B:47:0x01a6, B:49:0x01b0, B:54:0x01bc, B:114:0x0376, B:123:0x03ac, B:125:0x03ea, B:127:0x03ef, B:128:0x0406, B:132:0x0419, B:134:0x0432, B:136:0x0439, B:137:0x0450, B:142:0x047a, B:146:0x049d, B:147:0x04b4, B:150:0x04c5, B:153:0x04e2, B:154:0x04f6, B:156:0x0500, B:158:0x050d, B:160:0x0513, B:161:0x051c, B:162:0x052a, B:164:0x0542, B:174:0x057a, B:175:0x058f, B:177:0x05b9, B:180:0x05d1, B:183:0x0614, B:185:0x0640, B:187:0x067f, B:188:0x0684, B:190:0x068c, B:191:0x0691, B:193:0x0699, B:194:0x069e, B:196:0x06a7, B:197:0x06ab, B:199:0x06b8, B:200:0x06bd, B:202:0x06eb, B:204:0x06f5, B:206:0x06fd, B:207:0x0702, B:209:0x070c, B:211:0x0716, B:213:0x071e, B:219:0x073b, B:221:0x0743, B:222:0x0746, B:224:0x075e, B:227:0x0766, B:228:0x077f, B:230:0x0785, B:232:0x0799, B:234:0x07a5, B:236:0x07b2, B:240:0x07cc, B:241:0x07dc, B:245:0x07e5, B:246:0x07e8, B:248:0x0804, B:250:0x0816, B:252:0x081a, B:254:0x0825, B:255:0x0830, B:257:0x0873, B:258:0x0878, B:260:0x0880, B:262:0x0889, B:263:0x088c, B:265:0x0899, B:267:0x08b9, B:268:0x08c4, B:270:0x08f9, B:271:0x08fe, B:272:0x090b, B:274:0x0911, B:276:0x091b, B:277:0x0928, B:279:0x0932, B:280:0x093f, B:281:0x094b, B:283:0x0951, B:285:0x0981, B:286:0x09c7, B:287:0x09d1, B:288:0x09dd, B:290:0x09e3, B:299:0x0a30, B:300:0x0a7e, B:302:0x0a8e, B:316:0x0af2, B:305:0x0aa6, B:307:0x0aaa, B:293:0x09ef, B:295:0x0a1b, B:311:0x0ac3, B:312:0x0ada, B:315:0x0add, B:214:0x0724, B:216:0x072e, B:218:0x0736, B:184:0x0632, B:171:0x055f, B:117:0x038c, B:118:0x0393, B:120:0x0399, B:122:0x03a5, B:60:0x01d0, B:63:0x01dc, B:65:0x01f3, B:71:0x0211, B:79:0x0251, B:81:0x0257, B:83:0x0265, B:85:0x0271, B:87:0x027b, B:89:0x0286, B:92:0x028d, B:110:0x0334, B:112:0x033f, B:93:0x02bb, B:94:0x02d8, B:96:0x02df, B:98:0x02f0, B:109:0x0318, B:108:0x0305, B:86:0x0276, B:74:0x021f, B:78:0x0247), top: B:332:0x016d, inners: #3, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03ea A[Catch: all -> 0x0b25, TryCatch #4 {all -> 0x0b25, blocks: (B:39:0x016d, B:41:0x0180, B:43:0x018c, B:44:0x0198, B:47:0x01a6, B:49:0x01b0, B:54:0x01bc, B:114:0x0376, B:123:0x03ac, B:125:0x03ea, B:127:0x03ef, B:128:0x0406, B:132:0x0419, B:134:0x0432, B:136:0x0439, B:137:0x0450, B:142:0x047a, B:146:0x049d, B:147:0x04b4, B:150:0x04c5, B:153:0x04e2, B:154:0x04f6, B:156:0x0500, B:158:0x050d, B:160:0x0513, B:161:0x051c, B:162:0x052a, B:164:0x0542, B:174:0x057a, B:175:0x058f, B:177:0x05b9, B:180:0x05d1, B:183:0x0614, B:185:0x0640, B:187:0x067f, B:188:0x0684, B:190:0x068c, B:191:0x0691, B:193:0x0699, B:194:0x069e, B:196:0x06a7, B:197:0x06ab, B:199:0x06b8, B:200:0x06bd, B:202:0x06eb, B:204:0x06f5, B:206:0x06fd, B:207:0x0702, B:209:0x070c, B:211:0x0716, B:213:0x071e, B:219:0x073b, B:221:0x0743, B:222:0x0746, B:224:0x075e, B:227:0x0766, B:228:0x077f, B:230:0x0785, B:232:0x0799, B:234:0x07a5, B:236:0x07b2, B:240:0x07cc, B:241:0x07dc, B:245:0x07e5, B:246:0x07e8, B:248:0x0804, B:250:0x0816, B:252:0x081a, B:254:0x0825, B:255:0x0830, B:257:0x0873, B:258:0x0878, B:260:0x0880, B:262:0x0889, B:263:0x088c, B:265:0x0899, B:267:0x08b9, B:268:0x08c4, B:270:0x08f9, B:271:0x08fe, B:272:0x090b, B:274:0x0911, B:276:0x091b, B:277:0x0928, B:279:0x0932, B:280:0x093f, B:281:0x094b, B:283:0x0951, B:285:0x0981, B:286:0x09c7, B:287:0x09d1, B:288:0x09dd, B:290:0x09e3, B:299:0x0a30, B:300:0x0a7e, B:302:0x0a8e, B:316:0x0af2, B:305:0x0aa6, B:307:0x0aaa, B:293:0x09ef, B:295:0x0a1b, B:311:0x0ac3, B:312:0x0ada, B:315:0x0add, B:214:0x0724, B:216:0x072e, B:218:0x0736, B:184:0x0632, B:171:0x055f, B:117:0x038c, B:118:0x0393, B:120:0x0399, B:122:0x03a5, B:60:0x01d0, B:63:0x01dc, B:65:0x01f3, B:71:0x0211, B:79:0x0251, B:81:0x0257, B:83:0x0265, B:85:0x0271, B:87:0x027b, B:89:0x0286, B:92:0x028d, B:110:0x0334, B:112:0x033f, B:93:0x02bb, B:94:0x02d8, B:96:0x02df, B:98:0x02f0, B:109:0x0318, B:108:0x0305, B:86:0x0276, B:74:0x021f, B:78:0x0247), top: B:332:0x016d, inners: #3, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01dc A[Catch: all -> 0x0b25, TRY_ENTER, TryCatch #4 {all -> 0x0b25, blocks: (B:39:0x016d, B:41:0x0180, B:43:0x018c, B:44:0x0198, B:47:0x01a6, B:49:0x01b0, B:54:0x01bc, B:114:0x0376, B:123:0x03ac, B:125:0x03ea, B:127:0x03ef, B:128:0x0406, B:132:0x0419, B:134:0x0432, B:136:0x0439, B:137:0x0450, B:142:0x047a, B:146:0x049d, B:147:0x04b4, B:150:0x04c5, B:153:0x04e2, B:154:0x04f6, B:156:0x0500, B:158:0x050d, B:160:0x0513, B:161:0x051c, B:162:0x052a, B:164:0x0542, B:174:0x057a, B:175:0x058f, B:177:0x05b9, B:180:0x05d1, B:183:0x0614, B:185:0x0640, B:187:0x067f, B:188:0x0684, B:190:0x068c, B:191:0x0691, B:193:0x0699, B:194:0x069e, B:196:0x06a7, B:197:0x06ab, B:199:0x06b8, B:200:0x06bd, B:202:0x06eb, B:204:0x06f5, B:206:0x06fd, B:207:0x0702, B:209:0x070c, B:211:0x0716, B:213:0x071e, B:219:0x073b, B:221:0x0743, B:222:0x0746, B:224:0x075e, B:227:0x0766, B:228:0x077f, B:230:0x0785, B:232:0x0799, B:234:0x07a5, B:236:0x07b2, B:240:0x07cc, B:241:0x07dc, B:245:0x07e5, B:246:0x07e8, B:248:0x0804, B:250:0x0816, B:252:0x081a, B:254:0x0825, B:255:0x0830, B:257:0x0873, B:258:0x0878, B:260:0x0880, B:262:0x0889, B:263:0x088c, B:265:0x0899, B:267:0x08b9, B:268:0x08c4, B:270:0x08f9, B:271:0x08fe, B:272:0x090b, B:274:0x0911, B:276:0x091b, B:277:0x0928, B:279:0x0932, B:280:0x093f, B:281:0x094b, B:283:0x0951, B:285:0x0981, B:286:0x09c7, B:287:0x09d1, B:288:0x09dd, B:290:0x09e3, B:299:0x0a30, B:300:0x0a7e, B:302:0x0a8e, B:316:0x0af2, B:305:0x0aa6, B:307:0x0aaa, B:293:0x09ef, B:295:0x0a1b, B:311:0x0ac3, B:312:0x0ada, B:315:0x0add, B:214:0x0724, B:216:0x072e, B:218:0x0736, B:184:0x0632, B:171:0x055f, B:117:0x038c, B:118:0x0393, B:120:0x0399, B:122:0x03a5, B:60:0x01d0, B:63:0x01dc, B:65:0x01f3, B:71:0x0211, B:79:0x0251, B:81:0x0257, B:83:0x0265, B:85:0x0271, B:87:0x027b, B:89:0x0286, B:92:0x028d, B:110:0x0334, B:112:0x033f, B:93:0x02bb, B:94:0x02d8, B:96:0x02df, B:98:0x02f0, B:109:0x0318, B:108:0x0305, B:86:0x0276, B:74:0x021f, B:78:0x0247), top: B:332:0x016d, inners: #3, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0257 A[Catch: all -> 0x0b25, TryCatch #4 {all -> 0x0b25, blocks: (B:39:0x016d, B:41:0x0180, B:43:0x018c, B:44:0x0198, B:47:0x01a6, B:49:0x01b0, B:54:0x01bc, B:114:0x0376, B:123:0x03ac, B:125:0x03ea, B:127:0x03ef, B:128:0x0406, B:132:0x0419, B:134:0x0432, B:136:0x0439, B:137:0x0450, B:142:0x047a, B:146:0x049d, B:147:0x04b4, B:150:0x04c5, B:153:0x04e2, B:154:0x04f6, B:156:0x0500, B:158:0x050d, B:160:0x0513, B:161:0x051c, B:162:0x052a, B:164:0x0542, B:174:0x057a, B:175:0x058f, B:177:0x05b9, B:180:0x05d1, B:183:0x0614, B:185:0x0640, B:187:0x067f, B:188:0x0684, B:190:0x068c, B:191:0x0691, B:193:0x0699, B:194:0x069e, B:196:0x06a7, B:197:0x06ab, B:199:0x06b8, B:200:0x06bd, B:202:0x06eb, B:204:0x06f5, B:206:0x06fd, B:207:0x0702, B:209:0x070c, B:211:0x0716, B:213:0x071e, B:219:0x073b, B:221:0x0743, B:222:0x0746, B:224:0x075e, B:227:0x0766, B:228:0x077f, B:230:0x0785, B:232:0x0799, B:234:0x07a5, B:236:0x07b2, B:240:0x07cc, B:241:0x07dc, B:245:0x07e5, B:246:0x07e8, B:248:0x0804, B:250:0x0816, B:252:0x081a, B:254:0x0825, B:255:0x0830, B:257:0x0873, B:258:0x0878, B:260:0x0880, B:262:0x0889, B:263:0x088c, B:265:0x0899, B:267:0x08b9, B:268:0x08c4, B:270:0x08f9, B:271:0x08fe, B:272:0x090b, B:274:0x0911, B:276:0x091b, B:277:0x0928, B:279:0x0932, B:280:0x093f, B:281:0x094b, B:283:0x0951, B:285:0x0981, B:286:0x09c7, B:287:0x09d1, B:288:0x09dd, B:290:0x09e3, B:299:0x0a30, B:300:0x0a7e, B:302:0x0a8e, B:316:0x0af2, B:305:0x0aa6, B:307:0x0aaa, B:293:0x09ef, B:295:0x0a1b, B:311:0x0ac3, B:312:0x0ada, B:315:0x0add, B:214:0x0724, B:216:0x072e, B:218:0x0736, B:184:0x0632, B:171:0x055f, B:117:0x038c, B:118:0x0393, B:120:0x0399, B:122:0x03a5, B:60:0x01d0, B:63:0x01dc, B:65:0x01f3, B:71:0x0211, B:79:0x0251, B:81:0x0257, B:83:0x0265, B:85:0x0271, B:87:0x027b, B:89:0x0286, B:92:0x028d, B:110:0x0334, B:112:0x033f, B:93:0x02bb, B:94:0x02d8, B:96:0x02df, B:98:0x02f0, B:109:0x0318, B:108:0x0305, B:86:0x0276, B:74:0x021f, B:78:0x0247), top: B:332:0x016d, inners: #3, #7, #9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void c(com.google.android.gms.measurement.internal.u r35, com.google.android.gms.measurement.internal.kk r36) {
        /*
            Method dump skipped, instruction units count: 2868
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.jw.c(com.google.android.gms.measurement.internal.u, com.google.android.gms.measurement.internal.kk):void");
    }

    public final ku d() {
        ku kuVar = this.h;
        a(kuVar);
        return kuVar;
    }

    final void d(kk kkVar) {
        if (this.y != null) {
            ArrayList arrayList = new ArrayList();
            this.z = arrayList;
            arrayList.addAll(this.y);
        }
        k kVar = this.e;
        a(kVar);
        String str = (String) com.google.android.gms.common.internal.q.a(kkVar.f8140a);
        com.google.android.gms.common.internal.q.a(str);
        kVar.u_();
        kVar.v();
        try {
            SQLiteDatabase sQLiteDatabaseW_ = kVar.w_();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseW_.delete("apps", "app_id=?", strArr) + sQLiteDatabaseW_.delete("events", "app_id=?", strArr) + sQLiteDatabaseW_.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseW_.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseW_.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseW_.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseW_.delete("queue", "app_id=?", strArr) + sQLiteDatabaseW_.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseW_.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseW_.delete("default_event_params", "app_id=?", strArr);
            if (iDelete > 0) {
                kVar.s.y_().h().a("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e) {
            kVar.s.y_().K_().a("Error resetting analytics data. appId, error", dn.a(str), e);
        }
        if (kkVar.h) {
            c(kkVar);
        }
    }

    public final g f() {
        return ((ey) com.google.android.gms.common.internal.q.a(this.n)).f();
    }

    public final k g() {
        k kVar = this.e;
        a(kVar);
        return kVar;
    }

    public final di h() {
        return this.n.j();
    }

    public final dt i() {
        dt dtVar = this.f8110d;
        a(dtVar);
        return dtVar;
    }

    public final dv j() {
        dv dvVar = this.f;
        if (dvVar != null) {
            return dvVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final ep l() {
        ep epVar = this.f8109c;
        a(epVar);
        return epVar;
    }

    final ey m() {
        return this.n;
    }

    public final hi o() {
        hi hiVar = this.j;
        a(hiVar);
        return hiVar;
    }

    public final is p() {
        return this.k;
    }

    public final jy q() {
        jy jyVar = this.i;
        a(jyVar);
        return jyVar;
    }

    public final kd r() {
        return ((ey) com.google.android.gms.common.internal.q.a(this.n)).u();
    }

    final void s() {
        z_().u_();
        t();
        if (this.p) {
            return;
        }
        this.p = true;
        if (y()) {
            FileChannel fileChannel = this.x;
            z_().u_();
            int i = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                y_().K_().a("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int i2 = fileChannel.read(byteBufferAllocate);
                    if (i2 == 4) {
                        byteBufferAllocate.flip();
                        i = byteBufferAllocate.getInt();
                    } else if (i2 != -1) {
                        y_().i().a("Unexpected data length. Bytes read", Integer.valueOf(i2));
                    }
                } catch (IOException e) {
                    y_().K_().a("Failed to read from channel", e);
                }
            }
            int iF_ = this.n.h().F_();
            z_().u_();
            if (i > iF_) {
                y_().K_().a("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(iF_));
                return;
            }
            if (i < iF_) {
                FileChannel fileChannel2 = this.x;
                z_().u_();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    y_().K_().a("Bad channel to read from");
                } else {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                    byteBufferAllocate2.putInt(iF_);
                    byteBufferAllocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        if (f().e(null, da.al) && Build.VERSION.SDK_INT <= 19) {
                            fileChannel2.position(0L);
                        }
                        fileChannel2.write(byteBufferAllocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            y_().K_().a("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        y_().h().a("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(iF_));
                        return;
                    } catch (IOException e2) {
                        y_().K_().a("Failed to write to channel", e2);
                    }
                }
                y_().K_().a("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(iF_));
            }
        }
    }

    final void t() {
        if (!this.o) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    final void u() {
        this.s++;
    }

    final void v() {
        this.r++;
    }

    protected final void w() {
        z_().u_();
        k kVar = this.e;
        a(kVar);
        kVar.g();
        if (this.k.f8049c.a() == 0) {
            this.k.f8049c.a(c().a());
        }
        A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0270 A[Catch: all -> 0x0510, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x0510, blocks: (B:3:0x0010, B:5:0x0021, B:9:0x0034, B:11:0x003a, B:13:0x004a, B:15:0x0052, B:17:0x0058, B:19:0x0063, B:21:0x0073, B:23:0x007e, B:25:0x0091, B:27:0x00b0, B:29:0x00b6, B:30:0x00b9, B:32:0x00c5, B:33:0x00dc, B:35:0x00ed, B:37:0x00f3, B:42:0x010a, B:56:0x012d, B:60:0x0134, B:61:0x0137, B:62:0x0138, B:66:0x0160, B:70:0x0168, B:76:0x019e, B:134:0x029f, B:136:0x02a5, B:138:0x02af, B:139:0x02b3, B:141:0x02b9, B:143:0x02cd, B:147:0x02d6, B:149:0x02dc, B:155:0x0301, B:152:0x02f1, B:154:0x02fb, B:156:0x0304, B:158:0x031f, B:162:0x032c, B:164:0x033f, B:166:0x0379, B:168:0x037e, B:170:0x0386, B:171:0x0389, B:173:0x0395, B:174:0x03ab, B:175:0x03b3, B:177:0x03c4, B:179:0x03d5, B:180:0x03f0, B:182:0x0402, B:184:0x0417, B:186:0x0422, B:187:0x042b, B:183:0x0410, B:189:0x046e, B:121:0x0270, B:133:0x029c, B:193:0x0485, B:194:0x0488, B:195:0x0489, B:201:0x04cb, B:216:0x04ef, B:218:0x04f5, B:220:0x0500, B:225:0x050c, B:226:0x050f), top: B:246:0x0010, inners: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a5 A[Catch: all -> 0x0510, TryCatch #13 {all -> 0x0510, blocks: (B:3:0x0010, B:5:0x0021, B:9:0x0034, B:11:0x003a, B:13:0x004a, B:15:0x0052, B:17:0x0058, B:19:0x0063, B:21:0x0073, B:23:0x007e, B:25:0x0091, B:27:0x00b0, B:29:0x00b6, B:30:0x00b9, B:32:0x00c5, B:33:0x00dc, B:35:0x00ed, B:37:0x00f3, B:42:0x010a, B:56:0x012d, B:60:0x0134, B:61:0x0137, B:62:0x0138, B:66:0x0160, B:70:0x0168, B:76:0x019e, B:134:0x029f, B:136:0x02a5, B:138:0x02af, B:139:0x02b3, B:141:0x02b9, B:143:0x02cd, B:147:0x02d6, B:149:0x02dc, B:155:0x0301, B:152:0x02f1, B:154:0x02fb, B:156:0x0304, B:158:0x031f, B:162:0x032c, B:164:0x033f, B:166:0x0379, B:168:0x037e, B:170:0x0386, B:171:0x0389, B:173:0x0395, B:174:0x03ab, B:175:0x03b3, B:177:0x03c4, B:179:0x03d5, B:180:0x03f0, B:182:0x0402, B:184:0x0417, B:186:0x0422, B:187:0x042b, B:183:0x0410, B:189:0x046e, B:121:0x0270, B:133:0x029c, B:193:0x0485, B:194:0x0488, B:195:0x0489, B:201:0x04cb, B:216:0x04ef, B:218:0x04f5, B:220:0x0500, B:225:0x050c, B:226:0x050f), top: B:246:0x0010, inners: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04cb A[Catch: all -> 0x0510, PHI: r3 r9
      0x04cb: PHI (r3v7 ??) = (r3v50 ??), (r3v51 ??), (r3v52 ??) binds: [B:205:0x04d4, B:200:0x04c9, B:214:0x04ec] A[DONT_GENERATE, DONT_INLINE]
      0x04cb: PHI (r9v4 ??) = (r9v49 ??), (r9v31 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), (r9v50 ??) binds: [B:205:0x04d4, B:200:0x04c9, B:214:0x04ec] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x0510, blocks: (B:3:0x0010, B:5:0x0021, B:9:0x0034, B:11:0x003a, B:13:0x004a, B:15:0x0052, B:17:0x0058, B:19:0x0063, B:21:0x0073, B:23:0x007e, B:25:0x0091, B:27:0x00b0, B:29:0x00b6, B:30:0x00b9, B:32:0x00c5, B:33:0x00dc, B:35:0x00ed, B:37:0x00f3, B:42:0x010a, B:56:0x012d, B:60:0x0134, B:61:0x0137, B:62:0x0138, B:66:0x0160, B:70:0x0168, B:76:0x019e, B:134:0x029f, B:136:0x02a5, B:138:0x02af, B:139:0x02b3, B:141:0x02b9, B:143:0x02cd, B:147:0x02d6, B:149:0x02dc, B:155:0x0301, B:152:0x02f1, B:154:0x02fb, B:156:0x0304, B:158:0x031f, B:162:0x032c, B:164:0x033f, B:166:0x0379, B:168:0x037e, B:170:0x0386, B:171:0x0389, B:173:0x0395, B:174:0x03ab, B:175:0x03b3, B:177:0x03c4, B:179:0x03d5, B:180:0x03f0, B:182:0x0402, B:184:0x0417, B:186:0x0422, B:187:0x042b, B:183:0x0410, B:189:0x046e, B:121:0x0270, B:133:0x029c, B:193:0x0485, B:194:0x0488, B:195:0x0489, B:201:0x04cb, B:216:0x04ef, B:218:0x04f5, B:220:0x0500, B:225:0x050c, B:226:0x050f), top: B:246:0x0010, inners: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04f5 A[Catch: all -> 0x0510, TryCatch #13 {all -> 0x0510, blocks: (B:3:0x0010, B:5:0x0021, B:9:0x0034, B:11:0x003a, B:13:0x004a, B:15:0x0052, B:17:0x0058, B:19:0x0063, B:21:0x0073, B:23:0x007e, B:25:0x0091, B:27:0x00b0, B:29:0x00b6, B:30:0x00b9, B:32:0x00c5, B:33:0x00dc, B:35:0x00ed, B:37:0x00f3, B:42:0x010a, B:56:0x012d, B:60:0x0134, B:61:0x0137, B:62:0x0138, B:66:0x0160, B:70:0x0168, B:76:0x019e, B:134:0x029f, B:136:0x02a5, B:138:0x02af, B:139:0x02b3, B:141:0x02b9, B:143:0x02cd, B:147:0x02d6, B:149:0x02dc, B:155:0x0301, B:152:0x02f1, B:154:0x02fb, B:156:0x0304, B:158:0x031f, B:162:0x032c, B:164:0x033f, B:166:0x0379, B:168:0x037e, B:170:0x0386, B:171:0x0389, B:173:0x0395, B:174:0x03ab, B:175:0x03b3, B:177:0x03c4, B:179:0x03d5, B:180:0x03f0, B:182:0x0402, B:184:0x0417, B:186:0x0422, B:187:0x042b, B:183:0x0410, B:189:0x046e, B:121:0x0270, B:133:0x029c, B:193:0x0485, B:194:0x0488, B:195:0x0489, B:201:0x04cb, B:216:0x04ef, B:218:0x04f5, B:220:0x0500, B:225:0x050c, B:226:0x050f), top: B:246:0x0010, inners: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x050c A[Catch: all -> 0x0510, TRY_ENTER, TryCatch #13 {all -> 0x0510, blocks: (B:3:0x0010, B:5:0x0021, B:9:0x0034, B:11:0x003a, B:13:0x004a, B:15:0x0052, B:17:0x0058, B:19:0x0063, B:21:0x0073, B:23:0x007e, B:25:0x0091, B:27:0x00b0, B:29:0x00b6, B:30:0x00b9, B:32:0x00c5, B:33:0x00dc, B:35:0x00ed, B:37:0x00f3, B:42:0x010a, B:56:0x012d, B:60:0x0134, B:61:0x0137, B:62:0x0138, B:66:0x0160, B:70:0x0168, B:76:0x019e, B:134:0x029f, B:136:0x02a5, B:138:0x02af, B:139:0x02b3, B:141:0x02b9, B:143:0x02cd, B:147:0x02d6, B:149:0x02dc, B:155:0x0301, B:152:0x02f1, B:154:0x02fb, B:156:0x0304, B:158:0x031f, B:162:0x032c, B:164:0x033f, B:166:0x0379, B:168:0x037e, B:170:0x0386, B:171:0x0389, B:173:0x0395, B:174:0x03ab, B:175:0x03b3, B:177:0x03c4, B:179:0x03d5, B:180:0x03f0, B:182:0x0402, B:184:0x0417, B:186:0x0422, B:187:0x042b, B:183:0x0410, B:189:0x046e, B:121:0x0270, B:133:0x029c, B:193:0x0485, B:194:0x0488, B:195:0x0489, B:201:0x04cb, B:216:0x04ef, B:218:0x04f5, B:220:0x0500, B:225:0x050c, B:226:0x050f), top: B:246:0x0010, inners: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010a A[Catch: all -> 0x0510, PHI: r7 r11
      0x010a: PHI (r7v16 long) = (r7v0 long), (r7v18 long), (r7v0 long) binds: [B:54:0x012a, B:45:0x0112, B:41:0x0108] A[DONT_GENERATE, DONT_INLINE]
      0x010a: PHI (r11v19 android.database.Cursor) = (r11v17 android.database.Cursor), (r11v21 android.database.Cursor), (r11v21 android.database.Cursor) binds: [B:54:0x012a, B:45:0x0112, B:41:0x0108] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x0510, blocks: (B:3:0x0010, B:5:0x0021, B:9:0x0034, B:11:0x003a, B:13:0x004a, B:15:0x0052, B:17:0x0058, B:19:0x0063, B:21:0x0073, B:23:0x007e, B:25:0x0091, B:27:0x00b0, B:29:0x00b6, B:30:0x00b9, B:32:0x00c5, B:33:0x00dc, B:35:0x00ed, B:37:0x00f3, B:42:0x010a, B:56:0x012d, B:60:0x0134, B:61:0x0137, B:62:0x0138, B:66:0x0160, B:70:0x0168, B:76:0x019e, B:134:0x029f, B:136:0x02a5, B:138:0x02af, B:139:0x02b3, B:141:0x02b9, B:143:0x02cd, B:147:0x02d6, B:149:0x02dc, B:155:0x0301, B:152:0x02f1, B:154:0x02fb, B:156:0x0304, B:158:0x031f, B:162:0x032c, B:164:0x033f, B:166:0x0379, B:168:0x037e, B:170:0x0386, B:171:0x0389, B:173:0x0395, B:174:0x03ab, B:175:0x03b3, B:177:0x03c4, B:179:0x03d5, B:180:0x03f0, B:182:0x0402, B:184:0x0417, B:186:0x0422, B:187:0x042b, B:183:0x0410, B:189:0x046e, B:121:0x0270, B:133:0x029c, B:193:0x0485, B:194:0x0488, B:195:0x0489, B:201:0x04cb, B:216:0x04ef, B:218:0x04f5, B:220:0x0500, B:225:0x050c, B:226:0x050f), top: B:246:0x0010, inners: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0134 A[Catch: all -> 0x0510, TryCatch #13 {all -> 0x0510, blocks: (B:3:0x0010, B:5:0x0021, B:9:0x0034, B:11:0x003a, B:13:0x004a, B:15:0x0052, B:17:0x0058, B:19:0x0063, B:21:0x0073, B:23:0x007e, B:25:0x0091, B:27:0x00b0, B:29:0x00b6, B:30:0x00b9, B:32:0x00c5, B:33:0x00dc, B:35:0x00ed, B:37:0x00f3, B:42:0x010a, B:56:0x012d, B:60:0x0134, B:61:0x0137, B:62:0x0138, B:66:0x0160, B:70:0x0168, B:76:0x019e, B:134:0x029f, B:136:0x02a5, B:138:0x02af, B:139:0x02b3, B:141:0x02b9, B:143:0x02cd, B:147:0x02d6, B:149:0x02dc, B:155:0x0301, B:152:0x02f1, B:154:0x02fb, B:156:0x0304, B:158:0x031f, B:162:0x032c, B:164:0x033f, B:166:0x0379, B:168:0x037e, B:170:0x0386, B:171:0x0389, B:173:0x0395, B:174:0x03ab, B:175:0x03b3, B:177:0x03c4, B:179:0x03d5, B:180:0x03f0, B:182:0x0402, B:184:0x0417, B:186:0x0422, B:187:0x042b, B:183:0x0410, B:189:0x046e, B:121:0x0270, B:133:0x029c, B:193:0x0485, B:194:0x0488, B:195:0x0489, B:201:0x04cb, B:216:0x04ef, B:218:0x04f5, B:220:0x0500, B:225:0x050c, B:226:0x050f), top: B:246:0x0010, inners: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0198 A[Catch: SQLiteException -> 0x0277, all -> 0x0481, TRY_LEAVE, TryCatch #1 {all -> 0x0481, blocks: (B:72:0x0192, B:74:0x0198, B:78:0x01a5, B:79:0x01ab, B:80:0x01af, B:81:0x01ba, B:83:0x01cf, B:85:0x01d5, B:86:0x01df, B:88:0x01e5, B:92:0x01eb, B:94:0x01f6, B:96:0x01fc, B:97:0x0203, B:115:0x025e, B:99:0x0218, B:102:0x022d, B:108:0x0236, B:109:0x0245, B:114:0x024b, B:131:0x0283), top: B:233:0x0168 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a5 A[Catch: SQLiteException -> 0x0277, all -> 0x0481, TRY_ENTER, TryCatch #1 {all -> 0x0481, blocks: (B:72:0x0192, B:74:0x0198, B:78:0x01a5, B:79:0x01ab, B:80:0x01af, B:81:0x01ba, B:83:0x01cf, B:85:0x01d5, B:86:0x01df, B:88:0x01e5, B:92:0x01eb, B:94:0x01f6, B:96:0x01fc, B:97:0x0203, B:115:0x025e, B:99:0x0218, B:102:0x022d, B:108:0x0236, B:109:0x0245, B:114:0x024b, B:131:0x0283), top: B:233:0x0168 }] */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.google.android.gms.measurement.internal.jm, com.google.android.gms.measurement.internal.k] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:217:0x04f3 -> B:221:0x0503). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:219:0x04fe -> B:221:0x0503). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:220:0x0500 -> B:221:0x0503). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void x() {
        /*
            Method dump skipped, instruction units count: 1304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.jw.x():void");
    }

    final boolean y() {
        FileLock fileLock;
        z_().u_();
        if (f().e(null, da.ac) && (fileLock = this.w) != null && fileLock.isValid()) {
            y_().h().a("Storage concurrent access okay");
            return true;
        }
        this.e.s.f();
        try {
            FileChannel channel = new RandomAccessFile(new File(this.n.O_().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.x = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.w = fileLockTryLock;
            if (fileLockTryLock != null) {
                y_().h().a("Storage concurrent access okay");
                return true;
            }
            y_().K_().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            y_().K_().a("Failed to acquire storage lock", e);
            return false;
        } catch (IOException e2) {
            y_().K_().a("Failed to access storage lock file", e2);
            return false;
        } catch (OverlappingFileLockException e3) {
            y_().i().a("Storage lock already acquired", e3);
            return false;
        }
    }

    @Override // com.google.android.gms.measurement.internal.fu
    public final dn y_() {
        return ((ey) com.google.android.gms.common.internal.q.a(this.n)).y_();
    }

    @Override // com.google.android.gms.measurement.internal.fu
    public final ev z_() {
        return ((ey) com.google.android.gms.common.internal.q.a(this.n)).z_();
    }
}
