package p270f2;

import android.opengl.GLES30;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import p007A7.C0178b;
import p118N5.C3192l;
import p129P.AbstractC3489c;
import p172U1.C4719w;
import p189W0.C5197k;
import p199X1.AbstractC5619b;

/* renamed from: f2.m */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7138m implements InterfaceC7145p0 {

    /* renamed from: a */
    public final /* synthetic */ int f28730a;

    /* renamed from: b */
    public final /* synthetic */ long f28731b;

    /* renamed from: c */
    public final /* synthetic */ Object f28732c;

    public /* synthetic */ C7138m(Object obj, long j8, int i8) {
        this.f28730a = i8;
        this.f28732c = obj;
        this.f28731b = j8;
    }

    @Override // p270f2.InterfaceC7145p0
    public final void run() {
        switch (this.f28730a) {
            case 0:
                C7148r c7148r = (C7148r) this.f28732c;
                long j8 = this.f28731b;
                synchronized (c7148r) {
                    while (((C3192l) c7148r.f28758i).m5582f() < ((C3192l) c7148r.f28758i).f11530c && ((C5197k) c7148r.f28759j).m8678f() <= j8) {
                        try {
                            C3192l c3192l = (C3192l) c7148r.f28758i;
                            ArrayDeque arrayDeque = (ArrayDeque) c3192l.f11528a;
                            AbstractC3489c.m6426F(!arrayDeque.isEmpty());
                            ((ArrayDeque) c3192l.f11531d).add((C4719w) arrayDeque.remove());
                            ((C5197k) c7148r.f28759j).m8681i();
                            GLES30.glDeleteSync(((C5197k) c7148r.f28760k).m8681i());
                            AbstractC5619b.m9331d();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c7148r.m12484c();
                }
                return;
            case 1:
                C7156z c7156z = (C7156z) this.f28732c;
                C7094F c7094f = c7156z.f28806k;
                c7094f.f28540h.m12482h();
                if (c7094f.f28547o != null) {
                    return;
                }
                AbstractC3489c.m6426F(!c7094f.f28548p);
                ConcurrentLinkedQueue concurrentLinkedQueue = c7094f.f28543k;
                if (concurrentLinkedQueue.isEmpty()) {
                    return;
                }
                C7135k0 c7135k0 = (C7135k0) concurrentLinkedQueue.remove();
                c7094f.m12433i(c7156z.f28798c, c7135k0.f28710a, c7135k0.f28711b, this.f28731b);
                if (concurrentLinkedQueue.isEmpty() && c7094f.f28552t) {
                    C0178b c0178b = c7094f.f28555w;
                    c0178b.getClass();
                    c0178b.m450u();
                    c7094f.f28552t = false;
                    return;
                }
                return;
            default:
                C7094F c7094f2 = (C7094F) this.f28732c;
                AbstractC3489c.m6426F(c7094f2.f28547o != null);
                while (true) {
                    C3192l c3192l2 = c7094f2.f28544l;
                    if (c3192l2.m5582f() >= c3192l2.f11530c) {
                        return;
                    }
                    C5197k c5197k = c7094f2.f28545m;
                    if (c5197k.m8678f() > this.f28731b) {
                        return;
                    }
                    ArrayDeque arrayDeque2 = (ArrayDeque) c3192l2.f11528a;
                    AbstractC3489c.m6426F(!arrayDeque2.isEmpty());
                    ((ArrayDeque) c3192l2.f11531d).add((C4719w) arrayDeque2.remove());
                    c5197k.m8681i();
                    GLES30.glDeleteSync(c7094f2.f28546n.m8681i());
                    AbstractC5619b.m9331d();
                    c7094f2.f28553u.mo810R();
                }
        }
    }
}
