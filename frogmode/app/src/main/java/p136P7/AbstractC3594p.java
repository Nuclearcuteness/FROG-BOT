package p136P7;

import java.io.FileNotFoundException;
import java.util.List;
import p100L4.C2792A;
import p144Q7.C3709e;
import p195W6.AbstractC5444k;

/* renamed from: P7.p */
/* loaded from: classes.dex */
public abstract class AbstractC3594p {

    /* renamed from: a */
    public static final C3601w f13007a;

    static {
        C3601w c3601w;
        try {
            Class.forName("java.nio.file.Files");
            c3601w = new C3602x();
        } catch (ClassNotFoundException unused) {
            c3601w = new C3601w();
        }
        f13007a = c3601w;
        String str = C3565A.f12929n;
        String property = System.getProperty("java.io.tmpdir");
        AbstractC5444k.m9027g(property, "getProperty(...)");
        C2792A.m5111q(property);
        ClassLoader classLoader = C3709e.class.getClassLoader();
        AbstractC5444k.m9027g(classLoader, "getClassLoader(...)");
        new C3709e(classLoader);
    }

    /* renamed from: a */
    public abstract void mo6616a(C3565A c3565a);

    /* renamed from: b */
    public final void m6680b(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "path");
        mo6616a(c3565a);
    }

    /* renamed from: c */
    public final boolean m6681c(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "path");
        return mo6618f(c3565a) != null;
    }

    /* renamed from: d */
    public abstract List mo6617d(C3565A c3565a);

    /* renamed from: e */
    public final C3593o m6682e(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "path");
        C3593o mo6618f = mo6618f(c3565a);
        if (mo6618f != null) {
            return mo6618f;
        }
        throw new FileNotFoundException("no such file: " + c3565a);
    }

    /* renamed from: f */
    public abstract C3593o mo6618f(C3565A c3565a);

    /* renamed from: g */
    public abstract C3600v mo6619g(C3565A c3565a);

    /* renamed from: h */
    public abstract InterfaceC3573I mo6620h(C3565A c3565a);

    /* renamed from: i */
    public abstract InterfaceC3575K mo6621i(C3565A c3565a);
}
