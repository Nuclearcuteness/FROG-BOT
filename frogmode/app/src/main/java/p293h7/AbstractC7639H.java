package p293h7;

import p302i7.C8383e;
import p340m7.AbstractC10217o;
import p340m7.AbstractC10226x;
import p357o7.C10363e;

/* renamed from: h7.H */
/* loaded from: classes.dex */
public abstract class AbstractC7639H {

    /* renamed from: a */
    public static final InterfaceC7645K f31460a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [i7.e] */
    /* JADX WARN: Type inference failed for: r0v7, types: [h7.G] */
    /* JADX WARN: Type inference failed for: r0v8, types: [h7.K] */
    /* JADX WARN: Type inference failed for: r0v9, types: [h7.G] */
    static {
        String str;
        ?? r02;
        int i8 = AbstractC10226x.f43615a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            C10363e c10363e = AbstractC7655P.f31475a;
            r02 = AbstractC10217o.f43607a;
            C8383e c8383e = r02.f36049r;
            if (!(r02 != 0)) {
                r02 = RunnableC7637G.f31458v;
            }
        } else {
            r02 = RunnableC7637G.f31458v;
        }
        f31460a = r02;
    }
}
