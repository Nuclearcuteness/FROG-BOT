package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.d */
/* loaded from: classes3.dex */
public final class C6209d {

    /* renamed from: c */
    public static final C6209d f24861c = new C6209d();

    /* renamed from: a */
    public final HashMap f24862a = new HashMap();

    /* renamed from: b */
    public final HashMap f24863b = new HashMap();

    /* renamed from: c */
    public static void m10595c(HashMap hashMap, C6207c c6207c, EnumC6222o enumC6222o, Class cls) {
        EnumC6222o enumC6222o2 = (EnumC6222o) hashMap.get(c6207c);
        if (enumC6222o2 == null || enumC6222o == enumC6222o2) {
            if (enumC6222o2 == null) {
                hashMap.put(c6207c, enumC6222o);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c6207c.f24859b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC6222o2 + ", new value " + enumC6222o);
    }

    /* renamed from: a */
    public final C6205b m10596a(Class cls, Method[] methodArr) {
        int i8;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f24862a;
        if (superclass != null) {
            C6205b c6205b = (C6205b) hashMap2.get(superclass);
            if (c6205b == null) {
                c6205b = m10596a(superclass, null);
            }
            hashMap.putAll(c6205b.f24857b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C6205b c6205b2 = (C6205b) hashMap2.get(cls2);
            if (c6205b2 == null) {
                c6205b2 = m10596a(cls2, null);
            }
            for (Map.Entry entry : c6205b2.f24857b.entrySet()) {
                m10595c(hashMap, (C6207c) entry.getKey(), (EnumC6222o) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e3) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e3);
            }
        }
        boolean z8 = false;
        for (Method method : methodArr) {
            InterfaceC6181D interfaceC6181D = (InterfaceC6181D) method.getAnnotation(InterfaceC6181D.class);
            if (interfaceC6181D != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i8 = 0;
                } else {
                    if (!InterfaceC6230w.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i8 = 1;
                }
                EnumC6222o value = interfaceC6181D.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC6222o.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != EnumC6222o.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i8 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m10595c(hashMap, new C6207c(i8, method), value, cls);
                z8 = true;
            }
        }
        C6205b c6205b3 = new C6205b(hashMap);
        hashMap2.put(cls, c6205b3);
        this.f24863b.put(cls, Boolean.valueOf(z8));
        return c6205b3;
    }

    /* renamed from: b */
    public final boolean m10597b(Class cls) {
        HashMap hashMap = this.f24863b;
        Boolean bool = (Boolean) hashMap.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Method[] declaredMethods = cls.getDeclaredMethods();
            for (Method method : declaredMethods) {
                if (((InterfaceC6181D) method.getAnnotation(InterfaceC6181D.class)) != null) {
                    m10596a(cls, declaredMethods);
                    return true;
                }
            }
            hashMap.put(cls, Boolean.FALSE);
            return false;
        } catch (NoClassDefFoundError e3) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e3);
        }
    }
}
