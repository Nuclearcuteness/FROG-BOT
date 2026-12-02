package com.google.android.gms.internal.cast;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import p304j$.util.concurrent.ConcurrentHashMap;
import p349o.AbstractC10303E;

/* renamed from: com.google.android.gms.internal.cast.i2 */
/* loaded from: classes3.dex */
public abstract class AbstractC6708i2 extends AbstractC6662X1 {
    private static final Map zzb = new ConcurrentHashMap();
    protected C6624N2 zzc;
    private int zzd;

    public AbstractC6708i2() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = C6624N2.f26862e;
    }

    /* renamed from: b */
    public static InterfaceC6728n2 m12002b(InterfaceC6728n2 interfaceC6728n2) {
        int size = interfaceC6728n2.size();
        return interfaceC6728n2.mo11821r(size == 0 ? 10 : size + size);
    }

    /* renamed from: c */
    public static Object m12003c(Method method, AbstractC6662X1 abstractC6662X1, Object... objArr) {
        try {
            return method.invoke(abstractC6662X1, objArr);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e3);
        } catch (InvocationTargetException e8) {
            Throwable cause = e8.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* renamed from: e */
    public static void m12004e(Class cls, AbstractC6708i2 abstractC6708i2) {
        abstractC6708i2.m12006d();
        zzb.put(cls, abstractC6708i2);
    }

    /* renamed from: k */
    public static AbstractC6708i2 m12005k(Class cls) {
        Map map = zzb;
        AbstractC6708i2 abstractC6708i2 = (AbstractC6708i2) map.get(cls);
        if (abstractC6708i2 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC6708i2 = (AbstractC6708i2) map.get(cls);
            } catch (ClassNotFoundException e3) {
                throw new IllegalStateException("Class initialization cannot fail.", e3);
            }
        }
        if (abstractC6708i2 != null) {
            return abstractC6708i2;
        }
        AbstractC6708i2 abstractC6708i22 = (AbstractC6708i2) ((AbstractC6708i2) AbstractC6659W2.m11892f(cls)).mo11682h(6, null);
        if (abstractC6708i22 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC6708i22);
        return abstractC6708i22;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6662X1
    /* renamed from: a */
    public final int mo11902a(InterfaceC6612K2 interfaceC6612K2) {
        if (m12008g()) {
            int mo11762g = interfaceC6612K2.mo11762g(this);
            if (mo11762g >= 0) {
                return mo11762g;
            }
            throw new IllegalStateException(AbstractC10303E.m16467u(mo11762g, "serialized size must be non-negative, was "));
        }
        int i8 = this.zzd & Integer.MAX_VALUE;
        if (i8 != Integer.MAX_VALUE) {
            return i8;
        }
        int mo11762g2 = interfaceC6612K2.mo11762g(this);
        if (mo11762g2 < 0) {
            throw new IllegalStateException(AbstractC10303E.m16467u(mo11762g2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | mo11762g2;
        return mo11762g2;
    }

    /* renamed from: d */
    public final void m12006d() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C6600H2.f26816c.m11818a(getClass()).mo11757b(this, (AbstractC6708i2) obj);
    }

    /* renamed from: f */
    public final void m12007f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    /* renamed from: g */
    public final boolean m12008g() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: h */
    public abstract Object mo11682h(int i8, AbstractC6708i2 abstractC6708i2);

    public final int hashCode() {
        if (m12008g()) {
            return C6600H2.f26816c.m11818a(getClass()).mo11756a(this);
        }
        int i8 = this.zza;
        if (i8 != 0) {
            return i8;
        }
        int mo11756a = C6600H2.f26816c.m11818a(getClass()).mo11756a(this);
        this.zza = mo11756a;
        return mo11756a;
    }

    /* renamed from: i */
    public final int m12009i() {
        if (m12008g()) {
            int mo11762g = C6600H2.f26816c.m11818a(getClass()).mo11762g(this);
            if (mo11762g >= 0) {
                return mo11762g;
            }
            throw new IllegalStateException(AbstractC10303E.m16467u(mo11762g, "serialized size must be non-negative, was "));
        }
        int i8 = this.zzd & Integer.MAX_VALUE;
        if (i8 != Integer.MAX_VALUE) {
            return i8;
        }
        int mo11762g2 = C6600H2.f26816c.m11818a(getClass()).mo11762g(this);
        if (mo11762g2 < 0) {
            throw new IllegalStateException(AbstractC10303E.m16467u(mo11762g2, "serialized size must be non-negative, was "));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | mo11762g2;
        return mo11762g2;
    }

    /* renamed from: j */
    public final AbstractC6704h2 m12010j() {
        return (AbstractC6704h2) mo11682h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC6576B2.f26745a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC6576B2.m11687c(this, sb, 0);
        return sb.toString();
    }
}
