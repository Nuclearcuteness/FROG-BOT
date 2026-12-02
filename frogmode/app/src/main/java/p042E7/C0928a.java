package p042E7;

import java.io.IOException;
import p051F7.C1164g;
import p195W6.AbstractC5444k;
import p449z7.C12470D;
import p449z7.C12476J;
import p449z7.InterfaceC12467A;

/* renamed from: E7.a */
/* loaded from: classes.dex */
public final class C0928a implements InterfaceC12467A {

    /* renamed from: a */
    public static final C0928a f3293a = new C0928a();

    @Override // p449z7.InterfaceC12467A
    /* renamed from: a */
    public final C12476J mo1178a(C1164g c1164g) {
        C0937j c0937j = c1164g.f3967a;
        c0937j.getClass();
        synchronized (c0937j) {
            try {
                if (!c0937j.f3330A) {
                    throw new IllegalStateException("released");
                }
                if (c0937j.f3347z) {
                    throw new IllegalStateException("Check failed.");
                }
                if (c0937j.f3346y) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0933f c0933f = c0937j.f3342u;
        AbstractC5444k.m9025e(c0933f);
        C12470D c12470d = c0937j.f3334m;
        AbstractC5444k.m9028h(c12470d, "client");
        try {
            C0932e c0932e = new C0932e(c0937j, c0937j.f3338q, c0933f, c0933f.m2001a(c1164g.f3972f, c1164g.f3973g, c1164g.f3974h, c12470d.f52562r, !AbstractC5444k.m9023c((String) c1164g.f3971e.f5256d, "GET")).m2026k(c12470d, c1164g));
            c0937j.f3345x = c0932e;
            c0937j.f3332C = c0932e;
            synchronized (c0937j) {
                c0937j.f3346y = true;
                c0937j.f3347z = true;
            }
            if (c0937j.f3331B) {
                throw new IOException("Canceled");
            }
            return C1164g.m2380a(c1164g, 0, c0932e, null, 61).m2381b(c1164g.f3971e);
        } catch (C0942o e3) {
            c0933f.m2003c(e3.f3373n);
            throw e3;
        } catch (IOException e8) {
            c0933f.m2003c(e8);
            throw new C0942o(e8);
        }
    }
}
