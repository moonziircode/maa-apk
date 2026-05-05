package com.google.firebase.crashlytics.a.c;

import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.firebase.crashlytics.a.e.aa;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f9648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.a.g.a f9649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.crashlytics.a.h.a f9650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.crashlytics.a.d.b f9651d;
    private final ac e;

    public static aa a(Context context, t tVar, com.google.firebase.crashlytics.a.g.b bVar, a aVar, com.google.firebase.crashlytics.a.d.b bVar2, ac acVar, com.google.firebase.crashlytics.a.j.d dVar, com.google.firebase.crashlytics.a.i.e eVar) {
        return new aa(new l(context, tVar, aVar, dVar), new com.google.firebase.crashlytics.a.g.a(new File(bVar.b()), eVar), com.google.firebase.crashlytics.a.h.a.a(context), bVar2, acVar);
    }

    aa(l lVar, com.google.firebase.crashlytics.a.g.a aVar, com.google.firebase.crashlytics.a.h.a aVar2, com.google.firebase.crashlytics.a.d.b bVar, ac acVar) {
        this.f9648a = lVar;
        this.f9649b = aVar;
        this.f9650c = aVar2;
        this.f9651d = bVar;
        this.e = acVar;
    }

    public void a(String str, long j) {
        this.f9649b.a(this.f9648a.a(str, j));
    }

    public void a(Throwable th, Thread thread, String str, long j) {
        com.google.firebase.crashlytics.a.c.a().b("Persisting fatal event for session " + str);
        a(th, thread, str, "crash", j, true);
    }

    public void b(Throwable th, Thread thread, String str, long j) {
        com.google.firebase.crashlytics.a.c.a().b("Persisting non-fatal event for session " + str);
        a(th, thread, str, "error", j, false);
    }

    public void a(String str, ApplicationExitInfo applicationExitInfo, com.google.firebase.crashlytics.a.d.b bVar, ac acVar) {
        if (applicationExitInfo.getTimestamp() >= this.f9649b.a(str) && applicationExitInfo.getReason() == 6) {
            aa.e.d dVarA = this.f9648a.a(a(applicationExitInfo));
            com.google.firebase.crashlytics.a.c.a().a("Persisting anr for session " + str);
            this.f9649b.a(a(dVarA, bVar, acVar), str, true);
        }
    }

    public void a(String str, List<y> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<y> it = list.iterator();
        while (it.hasNext()) {
            aa.d.b bVarC = it.next().c();
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        this.f9649b.a(str, aa.d.c().a(com.google.firebase.crashlytics.a.e.ab.a(arrayList)).a());
    }

    public void a(long j, String str) {
        this.f9649b.a(str, j);
    }

    public List<String> a() {
        return this.f9649b.a();
    }

    public boolean b() {
        return this.f9649b.b();
    }

    public void c() {
        this.f9649b.c();
    }

    public com.google.android.gms.j.l<Void> a(Executor executor) {
        List<m> listD = this.f9649b.d();
        ArrayList arrayList = new ArrayList();
        Iterator<m> it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f9650c.a(it.next()).a(executor, new com.google.android.gms.j.c() { // from class: com.google.firebase.crashlytics.a.c.-$$Lambda$aa$FAgBrYgmk9R8YmJuILloVR0Rt-8
                @Override // com.google.android.gms.j.c
                public final Object then(com.google.android.gms.j.l lVar) {
                    return Boolean.valueOf(this.f$0.a((com.google.android.gms.j.l<m>) lVar));
                }
            }));
        }
        return com.google.android.gms.j.o.a((Collection<? extends com.google.android.gms.j.l<?>>) arrayList);
    }

    private aa.e.d a(aa.e.d dVar) {
        return a(dVar, this.f9651d, this.e);
    }

    private aa.e.d a(aa.e.d dVar, com.google.firebase.crashlytics.a.d.b bVar, ac acVar) {
        aa.e.d.b bVarF = dVar.f();
        String strB = bVar.b();
        if (strB != null) {
            bVarF.a(aa.e.d.AbstractC0218d.b().a(strB).a());
        } else {
            com.google.firebase.crashlytics.a.c.a().b("No log data to include with this event.");
        }
        List<aa.c> listA = a(acVar.a());
        List<aa.c> listA2 = a(acVar.b());
        if (!listA.isEmpty()) {
            bVarF.a(dVar.c().f().a(com.google.firebase.crashlytics.a.e.ab.a(listA)).b(com.google.firebase.crashlytics.a.e.ab.a(listA2)).a());
        }
        return bVarF.a();
    }

    private void a(Throwable th, Thread thread, String str, String str2, long j, boolean z) {
        this.f9649b.a(a(this.f9648a.a(th, thread, str2, j, 4, 8, z)), str, str2.equals("crash"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(com.google.android.gms.j.l<m> lVar) {
        if (lVar.b()) {
            m mVarD = lVar.d();
            com.google.firebase.crashlytics.a.c.a().a("Crashlytics report successfully enqueued to DataTransport: " + mVarD.b());
            this.f9649b.b(mVarD.b());
            return true;
        }
        com.google.firebase.crashlytics.a.c.a().d("Crashlytics report could not be enqueued to DataTransport", lVar.e());
        return false;
    }

    private static List<aa.c> a(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(aa.c.c().a(entry.getKey()).b(entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.google.firebase.crashlytics.a.c.-$$Lambda$aa$pbSdj4o6WtgQ7lNtUlDpQ-t-elM
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return aa.a((aa.c) obj, (aa.c) obj2);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(aa.c cVar, aa.c cVar2) {
        return cVar.a().compareTo(cVar2.a());
    }

    private static aa.a a(ApplicationExitInfo applicationExitInfo) {
        String strA;
        try {
            strA = a(applicationExitInfo.getTraceInputStream());
        } catch (IOException | NullPointerException e) {
            com.google.firebase.crashlytics.a.c.a().d("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e);
            strA = null;
        }
        return aa.a.i().c(applicationExitInfo.getImportance()).a(applicationExitInfo.getProcessName()).b(applicationExitInfo.getReason()).c(applicationExitInfo.getTimestamp()).a(applicationExitInfo.getPid()).a(applicationExitInfo.getPss()).b(applicationExitInfo.getRss()).b(strA).a();
    }

    public static String a(InputStream inputStream) throws IOException, NullPointerException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName(StandardCharsets.UTF_8.name())));
        while (true) {
            try {
                int i = bufferedReader.read();
                if (i != -1) {
                    sb.append((char) i);
                } else {
                    String string = sb.toString();
                    bufferedReader.close();
                    return string;
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }
}
