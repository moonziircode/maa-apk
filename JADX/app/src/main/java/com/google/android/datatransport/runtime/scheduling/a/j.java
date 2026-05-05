package com.google.android.datatransport.runtime.scheduling.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.runtime.d.b;
import com.google.android.datatransport.runtime.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class j implements com.google.android.datatransport.runtime.d.b, com.google.android.datatransport.runtime.scheduling.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.datatransport.b f4793a = com.google.android.datatransport.b.a("proto");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f4794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.e.a f4795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.e.a f4796d;
    private final d e;

    interface a<T, U> {
        U apply(T t);
    }

    interface c<T> {
        T produce();
    }

    j(com.google.android.datatransport.runtime.e.a aVar, com.google.android.datatransport.runtime.e.a aVar2, d dVar, l lVar) {
        this.f4794b = lVar;
        this.f4795c = aVar;
        this.f4796d = aVar2;
        this.e = dVar;
    }

    SQLiteDatabase c() {
        final l lVar = this.f4794b;
        Objects.requireNonNull(lVar);
        return (SQLiteDatabase) a(new c() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$ADenRd679kb1_6nmFpCp2HmBeDk
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.c
            public final Object produce() {
                return lVar.getWritableDatabase();
            }
        }, new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$vGgE0tdU4s45kG2_5HsA5Wi09pA
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return j.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SQLiteDatabase b(Throwable th) {
        throw new com.google.android.datatransport.runtime.d.a("Timed out while trying to open db.", th);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.c
    public i a(final com.google.android.datatransport.runtime.m mVar, final com.google.android.datatransport.runtime.h hVar) {
        com.google.android.datatransport.runtime.b.a.a("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", mVar.c(), hVar.a(), mVar.a());
        long jLongValue = ((Long) a(new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$eQqmqSFz8tgKplnKKDCtSvVrZ6Y
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return this.f$0.a(mVar, hVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return i.a(jLongValue, mVar, hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long a(com.google.android.datatransport.runtime.m mVar, com.google.android.datatransport.runtime.h hVar, SQLiteDatabase sQLiteDatabase) {
        if (d()) {
            return -1L;
        }
        long jA = a(sQLiteDatabase, mVar);
        int iE = this.e.e();
        byte[] bArrB = hVar.c().b();
        boolean z = bArrB.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jA));
        contentValues.put("transport_name", hVar.a());
        contentValues.put("timestamp_ms", Long.valueOf(hVar.d()));
        contentValues.put("uptime_ms", Long.valueOf(hVar.e()));
        contentValues.put("payload_encoding", hVar.c().a().a());
        contentValues.put("code", hVar.b());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put("payload", z ? bArrB : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            int iCeil = (int) Math.ceil(((double) bArrB.length) / ((double) iE));
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrB, (i - 1) * iE, Math.min(i * iE, bArrB.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : hVar.g().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    private long a(SQLiteDatabase sQLiteDatabase, com.google.android.datatransport.runtime.m mVar) {
        Long lB = b(sQLiteDatabase, mVar);
        if (lB != null) {
            return lB.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", mVar.a());
        contentValues.put("priority", Integer.valueOf(com.google.android.datatransport.runtime.f.a.a(mVar.c())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (mVar.b() != null) {
            contentValues.put("extras", Base64.encodeToString(mVar.b(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private Long b(SQLiteDatabase sQLiteDatabase, com.google.android.datatransport.runtime.m mVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(mVar.a(), String.valueOf(com.google.android.datatransport.runtime.f.a.a(mVar.c()))));
        if (mVar.b() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(mVar.b(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) a(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$da1WPxWELy7JXiLppXKPuZrLoOU
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return j.d((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long d(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.c
    public void a(Iterable<i> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + c(iterable);
            a(new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$_fvm3tATDj0RdajCejcQGQ-c-sg
                @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
                public final Object apply(Object obj) {
                    return j.a(str, (SQLiteDatabase) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(String str, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.c
    public void b(Iterable<i> iterable) {
        if (iterable.iterator().hasNext()) {
            c().compileStatement("DELETE FROM events WHERE _id in " + c(iterable)).execute();
        }
    }

    private static String c(Iterable<i> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<i> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().a());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.c
    public long a(com.google.android.datatransport.runtime.m mVar) {
        return ((Long) a(c().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{mVar.a(), String.valueOf(com.google.android.datatransport.runtime.f.a.a(mVar.c()))}), new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$kXjpK2EkqPDRPevnjx052cBRZLE
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return j.c((Cursor) obj);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long c(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.c
    public boolean b(final com.google.android.datatransport.runtime.m mVar) {
        return ((Boolean) a(new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$szJ4_Bjo5cQ0opXkcvGQ7CZIt0E
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return this.f$0.b(mVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean b(com.google.android.datatransport.runtime.m mVar, SQLiteDatabase sQLiteDatabase) {
        Long lB = b(sQLiteDatabase, mVar);
        if (lB == null) {
            return false;
        }
        return (Boolean) a(c().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB.toString()}), new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$yVwWXQHPrYyE8C5V4or216KEZlc
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.c
    public void a(final com.google.android.datatransport.runtime.m mVar, final long j) {
        a(new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$yspYF_IP3z1w9yBsKlMUYzws-0s
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return j.a(j, mVar, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(long j, com.google.android.datatransport.runtime.m mVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{mVar.a(), String.valueOf(com.google.android.datatransport.runtime.f.a.a(mVar.c()))}) < 1) {
            contentValues.put("backend_name", mVar.a());
            contentValues.put("priority", Integer.valueOf(com.google.android.datatransport.runtime.f.a.a(mVar.c())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.c
    public Iterable<i> c(final com.google.android.datatransport.runtime.m mVar) {
        return (Iterable) a(new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$ZKMd5tiDKdM4Dp5ZP2IyEhWOmTY
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return this.f$0.a(mVar, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List a(com.google.android.datatransport.runtime.m mVar, SQLiteDatabase sQLiteDatabase) {
        List<i> listC = c(sQLiteDatabase, mVar);
        return a(listC, a(sQLiteDatabase, listC));
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.c
    public Iterable<com.google.android.datatransport.runtime.m> a() {
        return (Iterable) a(new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$ewIIEUqEhz_JVerPDZ2L2VOVTlQ
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return j.c((SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List c(SQLiteDatabase sQLiteDatabase) {
        return (List) a(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$w1dDJSJ_VX6UNXpmlAonDiJl_Uk
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return j.b((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List b(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(com.google.android.datatransport.runtime.m.d().a(cursor.getString(1)).a(com.google.android.datatransport.runtime.f.a.a(cursor.getInt(2))).a(a(cursor.getString(3))).a());
        }
        return arrayList;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.c
    public int b() {
        final long jA = this.f4795c.a() - this.e.d();
        return ((Integer) a(new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$sQlnyrWkLNiZJdlstyZsAOuxehE
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return j.a(jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer a(long j, SQLiteDatabase sQLiteDatabase) {
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", new String[]{String.valueOf(j)}));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4794b.close();
    }

    private static byte[] a(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private List<i> c(SQLiteDatabase sQLiteDatabase, final com.google.android.datatransport.runtime.m mVar) {
        final ArrayList arrayList = new ArrayList();
        Long lB = b(sQLiteDatabase, mVar);
        if (lB == null) {
            return arrayList;
        }
        a(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lB.toString()}, null, null, null, String.valueOf(this.e.b())), new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$ZLz792Sh74_8tEzKFWqphGTBW4I
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return this.f$0.a(arrayList, mVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(List list, com.google.android.datatransport.runtime.m mVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            h.a aVarB = com.google.android.datatransport.runtime.h.i().a(cursor.getString(1)).a(cursor.getLong(2)).b(cursor.getLong(3));
            if (z) {
                aVarB.a(new com.google.android.datatransport.runtime.g(b(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarB.a(new com.google.android.datatransport.runtime.g(b(cursor.getString(4)), a(j)));
            }
            if (!cursor.isNull(6)) {
                aVarB.a(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(i.a(j, mVar, aVarB.b()));
        }
        return null;
    }

    private byte[] a(long j) {
        return (byte[]) a(c().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$CMJpIIF9BvkrloBcd74XSRrDh5A
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return j.a((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] a(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    private static com.google.android.datatransport.b b(String str) {
        if (str == null) {
            return f4793a;
        }
        return com.google.android.datatransport.b.a(str);
    }

    private Map<Long, Set<b>> a(SQLiteDatabase sQLiteDatabase, List<i> list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).a());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        a(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$FWF-WXbWyekOtKrob4FDbdCTuWg
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return j.a(map, (Cursor) obj);
            }
        });
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new b(cursor.getString(1), cursor.getString(2)));
        }
    }

    private List<i> a(List<i> list, Map<Long, Set<b>> map) {
        ListIterator<i> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            i next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.a()))) {
                h.a aVarH = next.c().h();
                for (b bVar : map.get(Long.valueOf(next.a()))) {
                    aVarH.a(bVar.f4797a, bVar.f4798b);
                }
                listIterator.set(i.a(next.a(), next.b(), aVarH.b()));
            }
        }
        return list;
    }

    private <T> T a(c<T> cVar, a<Throwable, T> aVar) {
        long jA = this.f4796d.a();
        while (true) {
            try {
                return cVar.produce();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.f4796d.a() >= ((long) this.e.c()) + jA) {
                    return aVar.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private void a(final SQLiteDatabase sQLiteDatabase) {
        a(new c() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$Roms3szxCmXyLXRd3wIcRJL3c1w
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.c
            public final Object produce() {
                return j.b(sQLiteDatabase);
            }
        }, new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$j$Y8cIkF5eFkoaSYXryTjXEWqOOmA
            @Override // com.google.android.datatransport.runtime.scheduling.a.j.a
            public final Object apply(Object obj) {
                return j.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(Throwable th) {
        throw new com.google.android.datatransport.runtime.d.a("Timed out while trying to acquire the lock.", th);
    }

    @Override // com.google.android.datatransport.runtime.d.b
    public <T> T a(b.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseC = c();
        a(sQLiteDatabaseC);
        try {
            T tExecute = aVar.execute();
            sQLiteDatabaseC.setTransactionSuccessful();
            return tExecute;
        } finally {
            sQLiteDatabaseC.endTransaction();
        }
    }

    <T> T a(a<SQLiteDatabase, T> aVar) {
        SQLiteDatabase sQLiteDatabaseC = c();
        sQLiteDatabaseC.beginTransaction();
        try {
            T tApply = aVar.apply(sQLiteDatabaseC);
            sQLiteDatabaseC.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseC.endTransaction();
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f4797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f4798b;

        private b(String str, String str2) {
            this.f4797a = str;
            this.f4798b = str2;
        }
    }

    private boolean d() {
        return f() * e() >= this.e.a();
    }

    private long e() {
        return c().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private long f() {
        return c().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    static <T> T a(Cursor cursor, a<Cursor, T> aVar) {
        try {
            return aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }
}
