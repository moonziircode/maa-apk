package com.a.a;

import com.a.a.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
class w implements n.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f3665b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f3667d;
    private final BlockingQueue<n<?>> e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, List<n<?>>> f3664a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f3666c = null;

    w(c cVar, BlockingQueue<n<?>> blockingQueue, q qVar) {
        this.f3665b = qVar;
        this.f3667d = cVar;
        this.e = blockingQueue;
    }

    @Override // com.a.a.n.a
    public void a(n<?> nVar, p<?> pVar) {
        List<n<?>> listRemove;
        if (pVar.f3650b == null || pVar.f3650b.a()) {
            a(nVar);
            return;
        }
        String cacheKey = nVar.getCacheKey();
        synchronized (this) {
            listRemove = this.f3664a.remove(cacheKey);
        }
        if (listRemove != null) {
            if (v.f3656b) {
                v.a("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(listRemove.size()), cacheKey);
            }
            Iterator<n<?>> it = listRemove.iterator();
            while (it.hasNext()) {
                this.f3665b.a(it.next(), pVar);
            }
        }
    }

    @Override // com.a.a.n.a
    public synchronized void a(n<?> nVar) {
        BlockingQueue<n<?>> blockingQueue;
        String cacheKey = nVar.getCacheKey();
        List<n<?>> listRemove = this.f3664a.remove(cacheKey);
        if (listRemove != null && !listRemove.isEmpty()) {
            if (v.f3656b) {
                v.a("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(listRemove.size()), cacheKey);
            }
            n<?> nVarRemove = listRemove.remove(0);
            this.f3664a.put(cacheKey, listRemove);
            nVarRemove.setNetworkRequestCompleteListener(this);
            o oVar = this.f3666c;
            if (oVar != null) {
                oVar.d(nVarRemove);
            } else if (this.f3667d != null && (blockingQueue = this.e) != null) {
                try {
                    blockingQueue.put(nVarRemove);
                } catch (InterruptedException e) {
                    v.c("Couldn't add request to queue. %s", e.toString());
                    Thread.currentThread().interrupt();
                    this.f3667d.a();
                }
            }
        }
    }

    synchronized boolean b(n<?> nVar) {
        String cacheKey = nVar.getCacheKey();
        if (this.f3664a.containsKey(cacheKey)) {
            List<n<?>> arrayList = this.f3664a.get(cacheKey);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            nVar.addMarker("waiting-for-response");
            arrayList.add(nVar);
            this.f3664a.put(cacheKey, arrayList);
            if (v.f3656b) {
                v.b("Request for cacheKey=%s is in flight, putting on hold.", cacheKey);
            }
            return true;
        }
        this.f3664a.put(cacheKey, null);
        nVar.setNetworkRequestCompleteListener(this);
        if (v.f3656b) {
            v.b("new request, sending to network %s", cacheKey);
        }
        return false;
    }
}
