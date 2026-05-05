package androidx.k.b;

import android.database.Cursor;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, C0063a> f2549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<b> f2550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<d> f2551d;

    public a(String str, Map<String, C0063a> map, Set<b> set, Set<d> set2) {
        this.f2548a = str;
        this.f2549b = Collections.unmodifiableMap(map);
        this.f2550c = Collections.unmodifiableSet(set);
        this.f2551d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public boolean equals(Object obj) {
        Set<d> set;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f2548a;
        if (str == null ? aVar.f2548a != null : !str.equals(aVar.f2548a)) {
            return false;
        }
        Map<String, C0063a> map = this.f2549b;
        if (map == null ? aVar.f2549b != null : !map.equals(aVar.f2549b)) {
            return false;
        }
        Set<b> set2 = this.f2550c;
        if (set2 == null ? aVar.f2550c != null : !set2.equals(aVar.f2550c)) {
            return false;
        }
        Set<d> set3 = this.f2551d;
        if (set3 == null || (set = aVar.f2551d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f2548a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, C0063a> map = this.f2549b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set<b> set = this.f2550c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.f2548a + "', columns=" + this.f2549b + ", foreignKeys=" + this.f2550c + ", indices=" + this.f2551d + '}';
    }

    public static a a(androidx.m.a.b bVar, String str) {
        return new a(str, c(bVar, str), b(bVar, str), d(bVar, str));
    }

    private static Set<b> b(androidx.m.a.b bVar, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorQuery = bVar.query("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorQuery.getColumnIndex("id");
            int columnIndex2 = cursorQuery.getColumnIndex("seq");
            int columnIndex3 = cursorQuery.getColumnIndex("table");
            int columnIndex4 = cursorQuery.getColumnIndex("on_delete");
            int columnIndex5 = cursorQuery.getColumnIndex("on_update");
            List<c> listA = a(cursorQuery);
            int count = cursorQuery.getCount();
            for (int i = 0; i < count; i++) {
                cursorQuery.moveToPosition(i);
                if (cursorQuery.getInt(columnIndex2) == 0) {
                    int i2 = cursorQuery.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar : listA) {
                        if (cVar.f2560a == i2) {
                            arrayList.add(cVar.f2562c);
                            arrayList2.add(cVar.f2563d);
                        }
                    }
                    hashSet.add(new b(cursorQuery.getString(columnIndex3), cursorQuery.getString(columnIndex4), cursorQuery.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            cursorQuery.close();
        }
    }

    private static List<c> a(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static Map<String, C0063a> c(androidx.m.a.b bVar, String str) {
        Cursor cursorQuery = bVar.query("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorQuery.getColumnCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex("name");
                int columnIndex2 = cursorQuery.getColumnIndex("type");
                int columnIndex3 = cursorQuery.getColumnIndex("notnull");
                int columnIndex4 = cursorQuery.getColumnIndex("pk");
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndex);
                    map.put(string, new C0063a(string, cursorQuery.getString(columnIndex2), cursorQuery.getInt(columnIndex3) != 0, cursorQuery.getInt(columnIndex4)));
                }
            }
            return map;
        } finally {
            cursorQuery.close();
        }
    }

    private static Set<d> d(androidx.m.a.b bVar, String str) {
        Cursor cursorQuery = bVar.query("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorQuery.getColumnIndex("name");
            int columnIndex2 = cursorQuery.getColumnIndex("origin");
            int columnIndex3 = cursorQuery.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (cursorQuery.moveToNext()) {
                    if ("c".equals(cursorQuery.getString(columnIndex2))) {
                        String string = cursorQuery.getString(columnIndex);
                        boolean z = true;
                        if (cursorQuery.getInt(columnIndex3) != 1) {
                            z = false;
                        }
                        d dVarA = a(bVar, string, z);
                        if (dVarA == null) {
                            return null;
                        }
                        hashSet.add(dVarA);
                    }
                }
                return hashSet;
            }
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    private static d a(androidx.m.a.b bVar, String str, boolean z) {
        Cursor cursorQuery = bVar.query("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorQuery.getColumnIndex("seqno");
            int columnIndex2 = cursorQuery.getColumnIndex("cid");
            int columnIndex3 = cursorQuery.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(cursorQuery.getInt(columnIndex)), cursorQuery.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new d(str, z, arrayList);
            }
            return null;
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: renamed from: androidx.k.b.a$a, reason: collision with other inner class name */
    public static class C0063a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2555d;
        public final int e;

        public C0063a(String str, String str2, boolean z, int i) {
            this.f2552a = str;
            this.f2553b = str2;
            this.f2555d = z;
            this.e = i;
            this.f2554c = a(str2);
        }

        private static int a(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                return 2;
            }
            if (upperCase.contains("BLOB")) {
                return 5;
            }
            return (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0063a c0063a = (C0063a) obj;
            if (Build.VERSION.SDK_INT >= 20) {
                if (this.e != c0063a.e) {
                    return false;
                }
            } else if (a() != c0063a.a()) {
                return false;
            }
            return this.f2552a.equals(c0063a.f2552a) && this.f2555d == c0063a.f2555d && this.f2554c == c0063a.f2554c;
        }

        public boolean a() {
            return this.e > 0;
        }

        public int hashCode() {
            return (((((this.f2552a.hashCode() * 31) + this.f2554c) * 31) + (this.f2555d ? 1231 : 1237)) * 31) + this.e;
        }

        public String toString() {
            return "Column{name='" + this.f2552a + "', type='" + this.f2553b + "', affinity='" + this.f2554c + "', notNull=" + this.f2555d + ", primaryKeyPosition=" + this.e + '}';
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f2558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<String> f2559d;
        public final List<String> e;

        public b(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.f2556a = str;
            this.f2557b = str2;
            this.f2558c = str3;
            this.f2559d = Collections.unmodifiableList(list);
            this.e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f2556a.equals(bVar.f2556a) && this.f2557b.equals(bVar.f2557b) && this.f2558c.equals(bVar.f2558c) && this.f2559d.equals(bVar.f2559d)) {
                return this.e.equals(bVar.e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f2556a.hashCode() * 31) + this.f2557b.hashCode()) * 31) + this.f2558c.hashCode()) * 31) + this.f2559d.hashCode()) * 31) + this.e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f2556a + "', onDelete='" + this.f2557b + "', onUpdate='" + this.f2558c + "', columnNames=" + this.f2559d + ", referenceColumnNames=" + this.e + '}';
        }
    }

    static class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f2560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f2561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f2562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final String f2563d;

        c(int i, int i2, String str, String str2) {
            this.f2560a = i;
            this.f2561b = i2;
            this.f2562c = str;
            this.f2563d = str2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i = this.f2560a - cVar.f2560a;
            return i == 0 ? this.f2561b - cVar.f2561b : i;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<String> f2566c;

        public d(String str, boolean z, List<String> list) {
            this.f2564a = str;
            this.f2565b = z;
            this.f2566c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f2565b != dVar.f2565b || !this.f2566c.equals(dVar.f2566c)) {
                return false;
            }
            if (this.f2564a.startsWith("index_")) {
                return dVar.f2564a.startsWith("index_");
            }
            return this.f2564a.equals(dVar.f2564a);
        }

        public int hashCode() {
            return ((((this.f2564a.startsWith("index_") ? -1184239155 : this.f2564a.hashCode()) * 31) + (this.f2565b ? 1 : 0)) * 31) + this.f2566c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f2564a + "', unique=" + this.f2565b + ", columns=" + this.f2566c + '}';
        }
    }
}
