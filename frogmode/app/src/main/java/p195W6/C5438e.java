package p195W6;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5041b;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5043d;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p186V6.InterfaceC5047h;
import p186V6.InterfaceC5048i;
import p249c7.InterfaceC6563b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;

/* renamed from: W6.e */
/* loaded from: classes.dex */
public final class C5438e implements InterfaceC6563b, InterfaceC5437d {

    /* renamed from: b */
    public static final Map f22099b;

    /* renamed from: c */
    public static final HashMap f22100c;

    /* renamed from: d */
    public static final LinkedHashMap f22101d;

    /* renamed from: a */
    public final Class f22102a;

    static {
        int i8 = 0;
        List m2345h0 = AbstractC1148q.m2345h0(InterfaceC5040a.class, InterfaceC5042c.class, InterfaceC5044e.class, InterfaceC5045f.class, InterfaceC5046g.class, InterfaceC5047h.class, InterfaceC5048i.class, C6928a.class, C6928a.class, C6928a.class, C6928a.class, C6928a.class, InterfaceC5041b.class, C6928a.class, C6928a.class, C6928a.class, C6928a.class, C6928a.class, C6928a.class, C6928a.class, C6928a.class, C6928a.class, InterfaceC5043d.class);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
        for (Object obj : m2345h0) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            arrayList.add(new C0911j((Class) obj, Integer.valueOf(i8)));
            i8 = i9;
        }
        f22099b = AbstractC1125G.m2232k0(arrayList);
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        HashMap hashMap3 = new HashMap();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        AbstractC5444k.m9027g(values, "<get-values>(...)");
        for (String str : values) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            AbstractC5444k.m9025e(str);
            sb.append(AbstractC7049p.m12375x1('.', str, str));
            sb.append("CompanionObject");
            hashMap3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f22099b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int intValue = ((Number) entry.getValue()).intValue();
            hashMap3.put(cls.getName(), "kotlin.Function" + intValue);
        }
        f22100c = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            AbstractC5444k.m9025e(str2);
            linkedHashMap.put(key, AbstractC7049p.m12375x1('.', str2, str2));
        }
        f22101d = linkedHashMap;
    }

    public C5438e(Class cls) {
        AbstractC5444k.m9028h(cls, "jClass");
        this.f22102a = cls;
    }

    @Override // p195W6.InterfaceC5437d
    /* renamed from: a */
    public final Class mo9015a() {
        return this.f22102a;
    }

    /* renamed from: b */
    public final String m9016b() {
        String str;
        Class cls = this.f22102a;
        AbstractC5444k.m9028h(cls, "jClass");
        String str2 = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        boolean isArray = cls.isArray();
        HashMap hashMap = f22100c;
        if (!isArray) {
            String str3 = (String) hashMap.get(cls.getName());
            return str3 == null ? cls.getCanonicalName() : str3;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (str = (String) hashMap.get(componentType.getName())) != null) {
            str2 = str.concat("Array");
        }
        return str2 == null ? "kotlin.Array" : str2;
    }

    /* renamed from: c */
    public final String m9017c() {
        String str;
        Class cls = this.f22102a;
        AbstractC5444k.m9028h(cls, "jClass");
        String str2 = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean isArray = cls.isArray();
            LinkedHashMap linkedHashMap = f22101d;
            if (!isArray) {
                String str3 = (String) linkedHashMap.get(cls.getName());
                return str3 == null ? cls.getSimpleName() : str3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                str2 = str.concat("Array");
            }
            return str2 == null ? "Array" : str2;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return AbstractC7049p.m12374w1(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return AbstractC7049p.m12373v1('$', simpleName, simpleName);
        }
        return AbstractC7049p.m12374w1(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    /* renamed from: d */
    public final boolean m9018d(Object obj) {
        Class cls = this.f22102a;
        AbstractC5444k.m9028h(cls, "jClass");
        Map map = f22099b;
        AbstractC5444k.m9026f(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return AbstractC5433A.m9011e(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = AbstractC3489c.m6445Y(AbstractC5458y.m9035a(cls));
        }
        return cls.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5438e) && AbstractC3489c.m6445Y(this).equals(AbstractC3489c.m6445Y((InterfaceC6563b) obj));
    }

    public final int hashCode() {
        return AbstractC3489c.m6445Y(this).hashCode();
    }

    public final String toString() {
        return this.f22102a + " (Kotlin reflection is not available)";
    }
}
