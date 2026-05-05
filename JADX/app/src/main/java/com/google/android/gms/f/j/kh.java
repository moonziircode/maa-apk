package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
final class kh {
    static String a(kf kfVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        a(kfVar, sb, 0);
        return sb.toString();
    }

    private static final String a(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    private static void a(kf kfVar, StringBuilder sb, int i) {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : kfVar.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String strValueOf = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf2 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 4));
                String strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    a(sb, i, a(strConcat), iw.a(method2, kfVar, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String strValueOf3 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf4 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 3));
                String strConcat2 = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    a(sb, i, a(strConcat2), iw.a(method3, kfVar, new Object[0]));
                }
            }
            String strValueOf5 = String.valueOf(strSubstring);
            if (((Method) map2.get(strValueOf5.length() != 0 ? "set".concat(strValueOf5) : new String("set"))) != null) {
                if (strSubstring.endsWith("Bytes")) {
                    String strValueOf6 = String.valueOf(strSubstring.substring(0, strSubstring.length() - 5));
                    if (!map.containsKey(strValueOf6.length() != 0 ? "get".concat(strValueOf6) : new String("get"))) {
                    }
                }
                String strValueOf7 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf8 = String.valueOf(strSubstring.substring(1));
                String strConcat3 = strValueOf8.length() != 0 ? strValueOf7.concat(strValueOf8) : new String(strValueOf7);
                String strValueOf9 = String.valueOf(strSubstring);
                Method method4 = (Method) map.get(strValueOf9.length() != 0 ? "get".concat(strValueOf9) : new String("get"));
                String strValueOf10 = String.valueOf(strSubstring);
                Method method5 = (Method) map.get(strValueOf10.length() != 0 ? "has".concat(strValueOf10) : new String("has"));
                if (method4 != null) {
                    Object objA = iw.a(method4, kfVar, new Object[0]);
                    if (method5 == null) {
                        if (objA instanceof Boolean) {
                            if (((Boolean) objA).booleanValue()) {
                                a(sb, i, a(strConcat3), objA);
                            }
                        } else if (objA instanceof Integer) {
                            if (((Integer) objA).intValue() != 0) {
                                a(sb, i, a(strConcat3), objA);
                            }
                        } else if (objA instanceof Float) {
                            if (((Float) objA).floatValue() != 0.0f) {
                                a(sb, i, a(strConcat3), objA);
                            }
                        } else if (!(objA instanceof Double)) {
                            if (objA instanceof String) {
                                zEquals = objA.equals(BuildConfig.FLAVOR);
                            } else if (objA instanceof hu) {
                                zEquals = objA.equals(hu.f6015b);
                            } else if (objA instanceof kf) {
                                if (objA != ((kf) objA).n_()) {
                                    a(sb, i, a(strConcat3), objA);
                                }
                            } else if (!(objA instanceof Enum) || ((Enum) objA).ordinal() != 0) {
                                a(sb, i, a(strConcat3), objA);
                            }
                            if (!zEquals) {
                                a(sb, i, a(strConcat3), objA);
                            }
                        } else if (((Double) objA).doubleValue() != 0.0d) {
                            a(sb, i, a(strConcat3), objA);
                        }
                    } else if (((Boolean) iw.a(method5, kfVar, new Object[0])).booleanValue()) {
                        a(sb, i, a(strConcat3), objA);
                    }
                }
            }
        }
        if (kfVar instanceof it) {
            in inVar = ((it) kfVar).zza;
            throw null;
        }
        lj ljVar = ((iw) kfVar).zzc;
        if (ljVar != null) {
            ljVar.a(sb, i);
        }
    }

    static final void a(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(lg.a(hu.a((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof hu) {
            sb.append(": \"");
            sb.append(lg.a((hu) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof iw) {
            sb.append(" {");
            a((iw) obj, sb, i + 2);
            sb.append("\n");
            while (i2 < i) {
                sb.append(' ');
                i2++;
            }
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj.toString());
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i4 = i + 2;
        a(sb, i4, "key", entry.getKey());
        a(sb, i4, "value", entry.getValue());
        sb.append("\n");
        while (i2 < i) {
            sb.append(' ');
            i2++;
        }
        sb.append("}");
    }
}
