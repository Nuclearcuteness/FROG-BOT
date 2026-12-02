package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import p304j$.util.concurrent.ConcurrentHashMap;
import p349o.AbstractC10303E;

/* renamed from: androidx.datastore.preferences.protobuf.x */
/* loaded from: classes.dex */
public abstract class AbstractC6174x extends AbstractC6128a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC6174x> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C6143h0 unknownFields;

    public AbstractC6174x() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C6143h0.f24695f;
    }

    /* renamed from: d */
    public static AbstractC6174x m10548d(Class cls) {
        AbstractC6174x abstractC6174x = defaultInstanceMap.get(cls);
        if (abstractC6174x == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC6174x = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e3) {
                throw new IllegalStateException("Class initialization cannot fail.", e3);
            }
        }
        if (abstractC6174x != null) {
            return abstractC6174x;
        }
        AbstractC6174x abstractC6174x2 = (AbstractC6174x) ((AbstractC6174x) AbstractC6157o0.m10530d(cls)).mo778c(6);
        if (abstractC6174x2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC6174x2);
        return abstractC6174x2;
    }

    /* renamed from: e */
    public static Object m10549e(Method method, AbstractC6128a abstractC6128a, Object... objArr) {
        try {
            return method.invoke(abstractC6128a, objArr);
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

    /* renamed from: f */
    public static final boolean m10550f(AbstractC6174x abstractC6174x, boolean z8) {
        byte byteValue = ((Byte) abstractC6174x.mo778c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C6125X c6125x = C6125X.f24658c;
        c6125x.getClass();
        boolean mo10354f = c6125x.m10372a(abstractC6174x.getClass()).mo10354f(abstractC6174x);
        if (z8) {
            abstractC6174x.mo778c(2);
        }
        return mo10354f;
    }

    /* renamed from: j */
    public static void m10551j(Class cls, AbstractC6174x abstractC6174x) {
        abstractC6174x.m10553h();
        defaultInstanceMap.put(cls, abstractC6174x);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6128a
    /* renamed from: a */
    public final int mo10377a(InterfaceC6129a0 interfaceC6129a0) {
        int mo10356h;
        int mo10356h2;
        if (m10552g()) {
            if (interfaceC6129a0 == null) {
                C6125X c6125x = C6125X.f24658c;
                c6125x.getClass();
                mo10356h2 = c6125x.m10372a(getClass()).mo10356h(this);
            } else {
                mo10356h2 = interfaceC6129a0.mo10356h(this);
            }
            if (mo10356h2 >= 0) {
                return mo10356h2;
            }
            throw new IllegalStateException(AbstractC10303E.m16467u(mo10356h2, "serialized size must be non-negative, was "));
        }
        int i8 = this.memoizedSerializedSize;
        if ((i8 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i8 & Integer.MAX_VALUE;
        }
        if (interfaceC6129a0 == null) {
            C6125X c6125x2 = C6125X.f24658c;
            c6125x2.getClass();
            mo10356h = c6125x2.m10372a(getClass()).mo10356h(this);
        } else {
            mo10356h = interfaceC6129a0.mo10356h(this);
        }
        m10555k(mo10356h);
        return mo10356h;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6128a
    /* renamed from: b */
    public final void mo10378b(C6150l c6150l) {
        C6125X c6125x = C6125X.f24658c;
        c6125x.getClass();
        InterfaceC6129a0 m10372a = c6125x.m10372a(getClass());
        C6112J c6112j = c6150l.f24720l;
        if (c6112j == null) {
            c6112j = new C6112J(c6150l);
        }
        m10372a.mo10350b(this, c6112j);
    }

    /* renamed from: c */
    public abstract Object mo778c(int i8);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6125X c6125x = C6125X.f24658c;
        c6125x.getClass();
        return c6125x.m10372a(getClass()).mo10355g(this, (AbstractC6174x) obj);
    }

    /* renamed from: g */
    public final boolean m10552g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* renamed from: h */
    public final void m10553h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (m10552g()) {
            C6125X c6125x = C6125X.f24658c;
            c6125x.getClass();
            return c6125x.m10372a(getClass()).mo10351c(this);
        }
        if (this.memoizedHashCode == 0) {
            C6125X c6125x2 = C6125X.f24658c;
            c6125x2.getClass();
            this.memoizedHashCode = c6125x2.m10372a(getClass()).mo10351c(this);
        }
        return this.memoizedHashCode;
    }

    /* renamed from: i */
    public final AbstractC6174x m10554i() {
        return (AbstractC6174x) mo778c(4);
    }

    /* renamed from: k */
    public final void m10555k(int i8) {
        if (i8 < 0) {
            throw new IllegalStateException(AbstractC10303E.m16467u(i8, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i8 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        return AbstractC6118P.m10330d(this, super.toString());
    }
}
