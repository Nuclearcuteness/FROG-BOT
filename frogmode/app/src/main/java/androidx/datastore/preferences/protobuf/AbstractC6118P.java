package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p140Q3.AbstractC3656a;

/* renamed from: androidx.datastore.preferences.protobuf.P */
/* loaded from: classes3.dex */
public abstract class AbstractC6118P {

    /* renamed from: a */
    public static final char[] f24637a;

    static {
        char[] cArr = new char[80];
        f24637a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* renamed from: a */
    public static void m10327a(int i8, StringBuilder sb) {
        while (i8 > 0) {
            int i9 = 80;
            if (i8 <= 80) {
                i9 = i8;
            }
            sb.append(f24637a, 0, i9);
            i8 -= i9;
        }
    }

    /* renamed from: b */
    public static void m10328b(StringBuilder sb, int i8, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m10328b(sb, i8, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m10328b(sb, i8, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m10327a(i8, sb);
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
            C6140g c6140g = C6140g.f24691o;
            sb.append(AbstractC3656a.m6815v(new C6140g(((String) obj).getBytes(AbstractC6103A.f24613a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof C6140g) {
            sb.append(": \"");
            sb.append(AbstractC3656a.m6815v((C6140g) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC6174x) {
            sb.append(" {");
            m10329c((AbstractC6174x) obj, sb, i8 + 2);
            sb.append("\n");
            m10327a(i8, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i10 = i8 + 2;
        m10328b(sb, i10, "key", entry.getKey());
        m10328b(sb, i10, "value", entry.getValue());
        sb.append("\n");
        m10327a(i8, sb);
        sb.append("}");
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0199, code lost:
    
        if (((java.lang.Integer) r7).intValue() == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019b, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ae, code lost:
    
        if (java.lang.Float.floatToRawIntBits(((java.lang.Float) r7).floatValue()) == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01c4, code lost:
    
        if (java.lang.Double.doubleToRawLongBits(((java.lang.Double) r7).doubleValue()) == 0) goto L75;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m10329c(AbstractC6174x abstractC6174x, StringBuilder sb, int i8) {
        int i9;
        boolean booleanValue;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = abstractC6174x.getClass().getDeclaredMethods();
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
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List") && (method2 = (Method) entry.getValue()) != null) {
                if (method2.getReturnType().equals(List.class)) {
                    m10328b(sb, i8, substring.substring(0, substring.length() - 4), AbstractC6174x.m10549e(method2, abstractC6174x, new Object[0]));
                    i9 = 3;
                }
            }
            if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m10328b(sb, i8, substring.substring(0, substring.length() - 3), AbstractC6174x.m10549e(method, abstractC6174x, new Object[0]));
            } else if (hashSet.contains("set".concat(substring))) {
                if (substring.endsWith("Bytes")) {
                    if (treeMap.containsKey("get" + substring.substring(0, substring.length() - 5))) {
                    }
                }
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object m10549e = AbstractC6174x.m10549e(method4, abstractC6174x, new Object[0]);
                    if (method5 == null) {
                        booleanValue = true;
                        if (m10549e instanceof Boolean) {
                            equals = !((Boolean) m10549e).booleanValue();
                        } else if (!(m10549e instanceof Integer)) {
                            if (!(m10549e instanceof Float)) {
                                if (!(m10549e instanceof Double)) {
                                    equals = m10549e instanceof String ? m10549e.equals("") : m10549e instanceof C6140g ? m10549e.equals(C6140g.f24691o) : !(m10549e instanceof AbstractC6128a) ? false : false;
                                }
                            }
                        }
                        if (equals) {
                            booleanValue = false;
                        }
                    } else {
                        booleanValue = ((Boolean) AbstractC6174x.m10549e(method5, abstractC6174x, new Object[0])).booleanValue();
                    }
                    if (booleanValue) {
                        m10328b(sb, i8, substring, m10549e);
                    }
                }
            }
            i9 = 3;
        }
        C6143h0 c6143h0 = abstractC6174x.unknownFields;
        if (c6143h0 != null) {
            for (int i11 = 0; i11 < c6143h0.f24696a; i11++) {
                m10328b(sb, i8, String.valueOf(c6143h0.f24697b[i11] >>> 3), c6143h0.f24698c[i11]);
            }
        }
    }

    /* renamed from: d */
    public static String m10330d(AbstractC6174x abstractC6174x, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        m10329c(abstractC6174x, sb, 0);
        return sb.toString();
    }
}
