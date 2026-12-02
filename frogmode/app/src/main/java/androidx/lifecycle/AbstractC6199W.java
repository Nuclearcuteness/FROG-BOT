package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1148q;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.W */
/* loaded from: classes.dex */
public abstract class AbstractC6199W {

    /* renamed from: a */
    public static final List f24846a = AbstractC1148q.m2345h0(Application.class, C6193P.class);

    /* renamed from: b */
    public static final List f24847b = AbstractC4759u.m7871M(C6193P.class);

    /* renamed from: a */
    public static final Constructor m10587a(Class cls, List list) {
        AbstractC5444k.m9028h(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        AbstractC5444k.m9027g(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            AbstractC5444k.m9027g(parameterTypes, "constructor.parameterTypes");
            List m2288v0 = AbstractC1145n.m2288v0(parameterTypes);
            if (list.equals(m2288v0)) {
                return constructor;
            }
            if (list.size() == m2288v0.size() && m2288v0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final AbstractC6201Y m10588b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (AbstractC6201Y) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Failed to access " + cls, e3);
        } catch (InstantiationException e8) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e8);
        } catch (InvocationTargetException e9) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e9.getCause());
        }
    }
}
