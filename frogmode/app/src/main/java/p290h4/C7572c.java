package p290h4;

import java.io.File;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import p009B0.C0307x;
import p041E6.C0900B;
import p050F6.C1157z;
import p062H0.AbstractC1382g;
import p062H0.C1388j;
import p070I0.AbstractC1652w0;
import p186V6.InterfaceC5040a;
import p188W.C5115V0;
import p188W.C5130d0;
import p195W6.AbstractC5445l;
import p244c1.InterfaceC6447b;
import p342n0.AbstractC10245d;
import p407v.C11362b0;
import p407v.C11400u0;
import p407v.C11405x;
import p408v0.C11420J;
import p415w.AbstractC11676k;
import p415w.C11630C;
import p415w.C11645O;
import p432y.C11943C0;
import p443z1.C12313P;
import p445z3.C12363D;
import p445z3.C12364E;
import p445z3.C12400v;

/* renamed from: h4.c */
/* loaded from: classes.dex */
public final class C7572c extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f31288n;

    /* renamed from: o */
    public final /* synthetic */ Object f31289o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7572c(int i8, Object obj) {
        super(0);
        this.f31288n = i8;
        this.f31289o = obj;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [V6.a, W6.l] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f31288n) {
            case 0:
                return ((C1388j) this.f31289o).mo15a();
            case 1:
                C11362b0 c11362b0 = (C11362b0) this.f31289o;
                C11400u0 c11400u0 = c11362b0.f48205e;
                c11362b0.f48206f = c11400u0 != null ? ((Number) c11400u0.f48385l.getValue()).longValue() : 0L;
                return C0900B.f3255a;
            case 2:
                C11420J c11420j = (C11420J) this.f31289o;
                int i8 = c11420j.f48467w;
                C5130d0 c5130d0 = c11420j.f48464t;
                if (i8 == c5130d0.m8389f()) {
                    c5130d0.m8390g(c5130d0.m8389f() + 1);
                }
                return C0900B.f3255a;
            case 3:
                ((AbstractC11676k) this.f31289o).f49431G.mo15a();
                return Boolean.TRUE;
            case 4:
                InterfaceC5040a interfaceC5040a = ((C11630C) this.f31289o).f49295U;
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                }
                return Boolean.TRUE;
            case 5:
                return Boolean.valueOf(AbstractC10245d.m16361g((C11645O) this.f31289o));
            case 6:
                C5115V0 c5115v0 = AbstractC1652w0.f5726f;
                C11943C0 c11943c0 = (C11943C0) this.f31289o;
                c11943c0.f50456N.f50763a = new C11405x(new C0307x((InterfaceC6447b) AbstractC1382g.m3005f(c11943c0, c5115v0)));
                return C0900B.f3255a;
            case 7:
                Object obj = C12313P.f52039d;
                File file = (File) this.f31289o;
                synchronized (obj) {
                    C12313P.f52038c.remove(file.getAbsolutePath());
                }
                return C0900B.f3255a;
            case 8:
                C12363D c12363d = (C12363D) this.f31289o;
                c12363d.getClass();
                return new C12364E(c12363d.f52198a, c12363d.f52219v);
            case 9:
                return new C12400v((String) this.f31289o);
            default:
                try {
                    return (List) ((AbstractC5445l) this.f31289o).mo15a();
                } catch (SSLPeerUnverifiedException unused) {
                    return C1157z.f3959m;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7572c(InterfaceC5040a interfaceC5040a) {
        super(0);
        this.f31288n = 10;
        this.f31289o = (AbstractC5445l) interfaceC5040a;
    }
}
