package p140Q3;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p384s.C10825e;

/* renamed from: Q3.b */
/* loaded from: classes3.dex */
public abstract class AbstractC3657b {

    /* renamed from: a */
    public final C10825e f13271a;

    /* renamed from: b */
    public final C10825e f13272b;

    /* renamed from: c */
    public final C10825e f13273c;

    public AbstractC3657b(C10825e c10825e, C10825e c10825e2, C10825e c10825e3) {
        this.f13271a = c10825e;
        this.f13272b = c10825e2;
        this.f13273c = c10825e3;
    }

    /* renamed from: a */
    public abstract C3658c mo6820a();

    /* renamed from: b */
    public final Class m6821b(Class cls) {
        String name = cls.getName();
        C10825e c10825e = this.f13273c;
        Class cls2 = (Class) c10825e.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c10825e.put(cls.getName(), cls3);
        return cls3;
    }

    /* renamed from: c */
    public final Method m6822c(String str) {
        C10825e c10825e = this.f13271a;
        Method method = (Method) c10825e.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC3657b.class.getClassLoader()).getDeclaredMethod("read", AbstractC3657b.class);
        c10825e.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final Method m6823d(Class cls) {
        String name = cls.getName();
        C10825e c10825e = this.f13272b;
        Method method = (Method) c10825e.get(name);
        if (method != null) {
            return method;
        }
        Class m6821b = m6821b(cls);
        System.currentTimeMillis();
        Method declaredMethod = m6821b.getDeclaredMethod("write", cls, AbstractC3657b.class);
        c10825e.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: e */
    public abstract boolean mo6824e(int i8);

    /* renamed from: f */
    public final int m6825f(int i8, int i9) {
        return !mo6824e(i9) ? i8 : ((C3658c) this).f13275e.readInt();
    }

    /* renamed from: g */
    public final Parcelable m6826g(Parcelable parcelable, int i8) {
        if (!mo6824e(i8)) {
            return parcelable;
        }
        return ((C3658c) this).f13275e.readParcelable(C3658c.class.getClassLoader());
    }

    /* renamed from: h */
    public final InterfaceC3659d m6827h() {
        String readString = ((C3658c) this).f13275e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (InterfaceC3659d) m6822c(readString).invoke(null, mo6820a());
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e3);
        } catch (IllegalAccessException e8) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e8);
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e9);
        } catch (InvocationTargetException e10) {
            if (e10.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e10.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e10);
        }
    }

    /* renamed from: i */
    public abstract void mo6828i(int i8);

    /* renamed from: j */
    public final void m6829j(int i8, int i9) {
        mo6828i(i9);
        ((C3658c) this).f13275e.writeInt(i8);
    }

    /* renamed from: k */
    public final void m6830k(Parcelable parcelable, int i8) {
        mo6828i(i8);
        ((C3658c) this).f13275e.writeParcelable(parcelable, 0);
    }

    /* renamed from: l */
    public final void m6831l(InterfaceC3659d interfaceC3659d) {
        if (interfaceC3659d == null) {
            ((C3658c) this).f13275e.writeString(null);
            return;
        }
        try {
            ((C3658c) this).f13275e.writeString(m6821b(interfaceC3659d.getClass()).getName());
            C3658c mo6820a = mo6820a();
            try {
                m6823d(interfaceC3659d.getClass()).invoke(null, interfaceC3659d, mo6820a);
                int i8 = mo6820a.f13279i;
                if (i8 >= 0) {
                    int i9 = mo6820a.f13274d.get(i8);
                    Parcel parcel = mo6820a.f13275e;
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i9);
                    parcel.writeInt(dataPosition - i9);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e3) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e3);
            } catch (IllegalAccessException e8) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e8);
            } catch (NoSuchMethodException e9) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e9);
            } catch (InvocationTargetException e10) {
                if (!(e10.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e10);
                }
                throw ((RuntimeException) e10.getCause());
            }
        } catch (ClassNotFoundException e11) {
            throw new RuntimeException(interfaceC3659d.getClass().getSimpleName().concat(" does not have a Parcelizer"), e11);
        }
    }
}
