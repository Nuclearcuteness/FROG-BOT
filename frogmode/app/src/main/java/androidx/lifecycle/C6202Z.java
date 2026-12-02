package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import p071I1.C1678P;
import p100L4.C2792A;
import p106M1.C2998c;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: androidx.lifecycle.Z */
/* loaded from: classes.dex */
public final class C6202Z extends C1678P {

    /* renamed from: d */
    public static C6202Z f24852d;

    /* renamed from: e */
    public static final C2792A f24853e = new C2792A(21);

    /* renamed from: c */
    public final Application f24854c;

    public C6202Z(Application application) {
        super(2);
        this.f24854c = application;
    }

    @Override // p071I1.C1678P, androidx.lifecycle.InterfaceC6204a0
    /* renamed from: a */
    public final AbstractC6201Y mo3666a(Class cls) {
        Application application = this.f24854c;
        if (application != null) {
            return m10592d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // p071I1.C1678P, androidx.lifecycle.InterfaceC6204a0
    /* renamed from: c */
    public final AbstractC6201Y mo3668c(Class cls, C2998c c2998c) {
        if (this.f24854c != null) {
            return mo3666a(cls);
        }
        Application application = (Application) ((LinkedHashMap) c2998c.f10826a).get(f24853e);
        if (application != null) {
            return m10592d(cls, application);
        }
        if (AbstractC6203a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return AbstractC12295c.m19539p(cls);
    }

    /* renamed from: d */
    public final AbstractC6201Y m10592d(Class cls, Application application) {
        if (!AbstractC6203a.class.isAssignableFrom(cls)) {
            return AbstractC12295c.m19539p(cls);
        }
        try {
            AbstractC6201Y abstractC6201Y = (AbstractC6201Y) cls.getConstructor(Application.class).newInstance(application);
            AbstractC5444k.m9027g(abstractC6201Y, "{\n                try {\n…          }\n            }");
            return abstractC6201Y;
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (InstantiationException e8) {
            throw new RuntimeException("Cannot create an instance of " + cls, e8);
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        } catch (InvocationTargetException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        }
    }
}
