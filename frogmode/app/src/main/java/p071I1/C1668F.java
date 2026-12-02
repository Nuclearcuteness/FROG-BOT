package p071I1;

import java.lang.reflect.InvocationTargetException;
import p041E6.C0899A;
import p188W.AbstractC5147m;
import p384s.C10817H;

/* renamed from: I1.F */
/* loaded from: classes.dex */
public final class C1668F {

    /* renamed from: b */
    public static final C10817H f5846b = new C10817H(0);

    /* renamed from: a */
    public final /* synthetic */ AbstractC1675M f5847a;

    public C1668F(AbstractC1675M abstractC1675M) {
        this.f5847a = abstractC1675M;
    }

    /* renamed from: b */
    public static Class m3601b(ClassLoader classLoader, String str) {
        C10817H c10817h = f5846b;
        C10817H c10817h2 = (C10817H) c10817h.get(classLoader);
        if (c10817h2 == null) {
            c10817h2 = new C10817H(0);
            c10817h.put(classLoader, c10817h2);
        }
        Class cls = (Class) c10817h2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c10817h2.put(str, cls2);
        return cls2;
    }

    /* renamed from: c */
    public static Class m3602c(ClassLoader classLoader, String str) {
        try {
            return m3601b(classLoader, str);
        } catch (ClassCastException e3) {
            throw new C0899A(AbstractC5147m.m8443n("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e3);
        } catch (ClassNotFoundException e8) {
            throw new C0899A(AbstractC5147m.m8443n("Unable to instantiate fragment ", str, ": make sure class name exists"), e8);
        }
    }

    /* renamed from: a */
    public final AbstractComponentCallbacksC1710u m3603a(String str) {
        try {
            return (AbstractComponentCallbacksC1710u) m3602c(this.f5847a.f5893w.f6093o.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e3) {
            throw new C0899A(AbstractC5147m.m8443n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e3);
        } catch (InstantiationException e8) {
            throw new C0899A(AbstractC5147m.m8443n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e8);
        } catch (NoSuchMethodException e9) {
            throw new C0899A(AbstractC5147m.m8443n("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e9);
        } catch (InvocationTargetException e10) {
            throw new C0899A(AbstractC5147m.m8443n("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e10);
        }
    }
}
