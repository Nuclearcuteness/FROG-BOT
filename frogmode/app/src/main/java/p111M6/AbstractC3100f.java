package p111M6;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p005A4.AbstractC0165m;
import p094K7.C2734i;
import p195W6.AbstractC5444k;

/* renamed from: M6.f */
/* loaded from: classes3.dex */
public abstract class AbstractC3100f {

    /* renamed from: a */
    public static final C2734i f11114a = new C2734i(null, null, null);

    /* renamed from: b */
    public static C2734i f11115b;

    /* renamed from: a */
    public static final StackTraceElement m5483a(AbstractC3095a abstractC3095a) {
        int i8;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        AbstractC5444k.m9028h(abstractC3095a, "<this>");
        InterfaceC3099e interfaceC3099e = (InterfaceC3099e) abstractC3095a.getClass().getAnnotation(InterfaceC3099e.class);
        String str2 = null;
        if (interfaceC3099e == null) {
            return null;
        }
        int m5482v = interfaceC3099e.m5482v();
        if (m5482v > 1) {
            throw new IllegalStateException(AbstractC0165m.m414z("Debug metadata version mismatch. Expected: 1, got ", m5482v, ". Please update the Kotlin standard library."));
        }
        try {
            Field declaredField = abstractC3095a.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(abstractC3095a);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i8 = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i8 = -1;
        }
        int i9 = i8 >= 0 ? interfaceC3099e.m5480l()[i8] : -1;
        C2734i c2734i = f11115b;
        C2734i c2734i2 = f11114a;
        if (c2734i == null) {
            try {
                C2734i c2734i3 = new C2734i(Class.class.getDeclaredMethod("getModule", null), abstractC3095a.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), abstractC3095a.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                f11115b = c2734i3;
                c2734i = c2734i3;
            } catch (Exception unused2) {
                f11115b = c2734i2;
                c2734i = c2734i2;
            }
        }
        if (c2734i != c2734i2 && (method = c2734i.f9721a) != null && (invoke = method.invoke(abstractC3095a.getClass(), null)) != null && (method2 = c2734i.f9722b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = c2734i.f9723c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = interfaceC3099e.m5478c();
        } else {
            str = str2 + '/' + interfaceC3099e.m5478c();
        }
        return new StackTraceElement(str, interfaceC3099e.m5481m(), interfaceC3099e.m5479f(), i9);
    }
}
