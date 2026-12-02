package p195W6;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p041E6.InterfaceC0906e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p186V6.InterfaceC5047h;
import p186V6.InterfaceC5048i;
import p188W.AbstractC5147m;
import p204X6.InterfaceC5668a;
import p204X6.InterfaceC5669b;
import p204X6.InterfaceC5670c;
import p204X6.InterfaceC5672e;
import p261e0.C6928a;

/* renamed from: W6.A */
/* loaded from: classes.dex */
public abstract class AbstractC5433A {
    /* renamed from: a */
    public static Collection m9007a(LinkedHashSet linkedHashSet) {
        if (!(linkedHashSet instanceof InterfaceC5668a) || (linkedHashSet instanceof InterfaceC5669b)) {
            return linkedHashSet;
        }
        m9012f(linkedHashSet, "kotlin.collections.MutableCollection");
        throw null;
    }

    /* renamed from: b */
    public static List m9008b(Object obj) {
        if ((obj instanceof InterfaceC5668a) && !(obj instanceof InterfaceC5670c)) {
            m9012f(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e3) {
            AbstractC5444k.m9031k(e3, AbstractC5433A.class.getName());
            throw e3;
        }
    }

    /* renamed from: c */
    public static Map m9009c(Object obj) {
        if ((obj instanceof InterfaceC5668a) && !(obj instanceof InterfaceC5672e)) {
            m9012f(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e3) {
            AbstractC5444k.m9031k(e3, AbstractC5433A.class.getName());
            throw e3;
        }
    }

    /* renamed from: d */
    public static void m9010d(int i8, Object obj) {
        if (obj == null || m9011e(i8, obj)) {
            return;
        }
        m9012f(obj, "kotlin.jvm.functions.Function" + i8);
        throw null;
    }

    /* renamed from: e */
    public static boolean m9011e(int i8, Object obj) {
        int i9;
        if (obj instanceof InterfaceC0906e) {
            if (obj instanceof InterfaceC5441h) {
                i9 = ((InterfaceC5441h) obj).mo5484d();
            } else if (obj instanceof InterfaceC5040a) {
                i9 = 0;
            } else if (obj instanceof InterfaceC5042c) {
                i9 = 1;
            } else if (obj instanceof InterfaceC5044e) {
                i9 = 2;
            } else if (obj instanceof InterfaceC5045f) {
                i9 = 3;
            } else if (obj instanceof InterfaceC5046g) {
                i9 = 4;
            } else if (obj instanceof InterfaceC5047h) {
                i9 = 5;
            } else if (obj instanceof InterfaceC5048i) {
                i9 = 6;
            } else {
                boolean z8 = obj instanceof C6928a;
                i9 = z8 ? 7 : z8 ? 8 : z8 ? 9 : z8 ? 10 : z8 ? 11 : z8 ? 13 : z8 ? 14 : z8 ? 15 : z8 ? 16 : z8 ? 17 : z8 ? 18 : z8 ? 19 : z8 ? 20 : z8 ? 21 : -1;
            }
            if (i9 == i8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static void m9012f(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(AbstractC5147m.m8428G(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        AbstractC5444k.m9031k(classCastException, AbstractC5433A.class.getName());
        throw classCastException;
    }
}
