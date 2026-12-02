package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import p159S4.AbstractC4069E1;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;

/* renamed from: androidx.lifecycle.A */
/* loaded from: classes.dex */
public abstract class AbstractC6178A {

    /* renamed from: a */
    public static final HashMap f24768a = new HashMap();

    /* renamed from: b */
    public static final HashMap f24769b = new HashMap();

    /* renamed from: a */
    public static void m10557a(Constructor constructor, InterfaceC6229v interfaceC6229v) {
        try {
            Object newInstance = constructor.newInstance(interfaceC6229v);
            AbstractC5444k.m9027g(newInstance, "{\n            constructo…tance(`object`)\n        }");
            AbstractC4069E1.m7234t(newInstance);
            throw null;
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (InstantiationException e8) {
            throw new RuntimeException(e8);
        } catch (InvocationTargetException e9) {
            throw new RuntimeException(e9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static int m10558b(Class cls) {
        Constructor constructor;
        int i8 = 0;
        int i9 = 1;
        HashMap hashMap = f24768a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r42 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r42 != null ? r42.getName() : "";
                AbstractC5444k.m9027g(name, "fullPackage");
                if (name.length() != 0) {
                    AbstractC5444k.m9027g(canonicalName, "name");
                    canonicalName = canonicalName.substring(name.length() + 1);
                    AbstractC5444k.m9027g(canonicalName, "this as java.lang.String).substring(startIndex)");
                }
                AbstractC5444k.m9027g(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                String concat = AbstractC7056w.m12388F0(canonicalName, ".", "_", false).concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    concat = name + '.' + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(cls);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException(e3);
            }
            HashMap hashMap2 = f24769b;
            if (constructor != null) {
                hashMap2.put(cls, AbstractC4759u.m7871M(constructor));
            } else if (!C6209d.f24861c.m10597b(cls)) {
                Class superclass = cls.getSuperclass();
                if (superclass != null && InterfaceC6229v.class.isAssignableFrom(superclass)) {
                    AbstractC5444k.m9027g(superclass, "superclass");
                    if (m10558b(superclass) != 1) {
                        Object obj = hashMap2.get(superclass);
                        AbstractC5444k.m9025e(obj);
                        arrayList = new ArrayList((Collection) obj);
                    }
                }
                Class<?>[] interfaces = cls.getInterfaces();
                AbstractC5444k.m9027g(interfaces, "klass.interfaces");
                int length = interfaces.length;
                while (true) {
                    if (i8 < length) {
                        Class<?> cls2 = interfaces[i8];
                        if (cls2 != null && InterfaceC6229v.class.isAssignableFrom(cls2)) {
                            AbstractC5444k.m9027g(cls2, "intrface");
                            if (m10558b(cls2) == 1) {
                                break;
                            }
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            Object obj2 = hashMap2.get(cls2);
                            AbstractC5444k.m9025e(obj2);
                            arrayList.addAll((Collection) obj2);
                        }
                        i8++;
                    } else if (arrayList != null) {
                        hashMap2.put(cls, arrayList);
                    }
                }
            }
            i9 = 2;
        }
        hashMap.put(cls, Integer.valueOf(i9));
        return i9;
    }
}
