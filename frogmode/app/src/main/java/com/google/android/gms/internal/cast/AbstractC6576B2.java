package com.google.android.gms.internal.cast;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.cast.B2 */
/* loaded from: classes3.dex */
public abstract class AbstractC6576B2 {

    /* renamed from: a */
    public static final char[] f26745a;

    static {
        char[] cArr = new char[80];
        f26745a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* renamed from: a */
    public static void m11685a(StringBuilder sb, int i8, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m11685a(sb, i8, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m11685a(sb, i8, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m11686b(i8, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i9 = 1; i9 < str.length(); i9++) {
                char charAt = str.charAt(i9);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(AbstractC6569A.m11649a0(new C6680b2(((String) obj).getBytes(AbstractC6732o2.f27140a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof C6680b2) {
            sb.append(": \"");
            sb.append(AbstractC6569A.m11649a0((C6680b2) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC6708i2) {
            sb.append(" {");
            m11687c((AbstractC6708i2) obj, sb, i8 + 2);
            sb.append("\n");
            m11686b(i8, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i10 = i8 + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        m11685a(sb, i10, "key", entry.getKey());
        m11685a(sb, i10, "value", entry.getValue());
        sb.append("\n");
        m11686b(i8, sb);
        sb.append("}");
    }

    /* renamed from: b */
    public static void m11686b(int i8, StringBuilder sb) {
        while (i8 > 0) {
            int i9 = 80;
            if (i8 <= 80) {
                i9 = i8;
            }
            sb.append(f26745a, 0, i9);
            i8 -= i9;
        }
    }

    /* renamed from: c */
    public static void m11687c(AbstractC6708i2 abstractC6708i2, StringBuilder sb, int i8) {
        int i9;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC6708i2.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i10 = 0;
        while (true) {
            i9 = 3;
            if (i10 >= length) {
                break;
            }
            Method method3 = declaredMethods[i10];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i10++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i9);
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                m11685a(sb, i8, substring.substring(0, substring.length() - 4), AbstractC6708i2.m12003c(method2, abstractC6708i2, new Object[0]));
            } else if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m11685a(sb, i8, substring.substring(0, substring.length() - 3), AbstractC6708i2.m12003c(method, abstractC6708i2, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object m12003c = AbstractC6708i2.m12003c(method4, abstractC6708i2, new Object[0]);
                    if (method5 != null) {
                        if (!((Boolean) AbstractC6708i2.m12003c(method5, abstractC6708i2, new Object[0])).booleanValue()) {
                        }
                        m11685a(sb, i8, substring, m12003c);
                    } else if (m12003c instanceof Boolean) {
                        if (!((Boolean) m12003c).booleanValue()) {
                        }
                        m11685a(sb, i8, substring, m12003c);
                    } else if (m12003c instanceof Integer) {
                        if (((Integer) m12003c).intValue() == 0) {
                        }
                        m11685a(sb, i8, substring, m12003c);
                    } else if (m12003c instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) m12003c).floatValue()) == 0) {
                        }
                        m11685a(sb, i8, substring, m12003c);
                    } else if (m12003c instanceof Double) {
                        if (Double.doubleToRawLongBits(((Double) m12003c).doubleValue()) == 0) {
                        }
                        m11685a(sb, i8, substring, m12003c);
                    } else {
                        if (m12003c instanceof String) {
                            equals = m12003c.equals("");
                        } else if (m12003c instanceof C6680b2) {
                            equals = m12003c.equals(C6680b2.f26963o);
                        } else if (m12003c instanceof AbstractC6662X1) {
                            if (m12003c == ((AbstractC6708i2) ((AbstractC6708i2) ((AbstractC6662X1) m12003c)).mo11682h(6, null))) {
                            }
                            m11685a(sb, i8, substring, m12003c);
                        } else {
                            if ((m12003c instanceof Enum) && ((Enum) m12003c).ordinal() == 0) {
                            }
                            m11685a(sb, i8, substring, m12003c);
                        }
                        if (equals) {
                        }
                        m11685a(sb, i8, substring, m12003c);
                    }
                }
            }
            i9 = 3;
        }
    }
}
