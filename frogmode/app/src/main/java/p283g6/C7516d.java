package p283g6;

import p026D.C0478A;
import p112N.C3113J;
import p134P5.AbstractC3556s;

/* renamed from: g6.d */
/* loaded from: classes3.dex */
public final class C7516d {

    /* renamed from: a */
    public final C0478A f30983a = new C0478A();

    /* renamed from: a */
    public final void m13035a(Exception exc) {
        this.f30983a.m1215g(exc);
    }

    /* renamed from: b */
    public final void m13036b(Object obj) {
        C0478A c0478a = this.f30983a;
        synchronized (c0478a.f1698a) {
            c0478a.m1216h();
            c0478a.f1699b = true;
            c0478a.f1701d = obj;
        }
        ((C3113J) c0478a.f1700c).m5489f(c0478a);
    }

    /* renamed from: c */
    public final void m13037c(Exception exc) {
        C0478A c0478a = this.f30983a;
        c0478a.getClass();
        AbstractC3556s.m6545f(exc, "Exception must not be null");
        synchronized (c0478a.f1698a) {
            try {
                if (c0478a.f1699b) {
                    return;
                }
                c0478a.f1699b = true;
                c0478a.f1702e = exc;
                ((C3113J) c0478a.f1700c).m5489f(c0478a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
