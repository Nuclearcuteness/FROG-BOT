package p091K4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p136P7.InterfaceC3590l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p407v.C11363c;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.F7 */
/* loaded from: classes3.dex */
public final class C2071F7 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f7522q;

    /* renamed from: r */
    public final /* synthetic */ Object f7523r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2071F7(Object obj, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f7522q = i8;
        this.f7523r = obj;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f7522q) {
            case 0:
                return new C2071F7((C2211P7) this.f7523r, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            case 1:
                return new C2071F7((C2211P7) this.f7523r, interfaceC2717d, 1).mo5p(C0900B.f3255a);
            default:
                C2071F7 c2071f7 = new C2071F7((C11363c) this.f7523r, interfaceC2717d, 2);
                C0900B c0900b = C0900B.f3255a;
                c2071f7.mo5p(c0900b);
                return c0900b;
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C12476J m2010f;
        C2369b5 c2369b5;
        C2496k6 c2496k6;
        Object obj2 = this.f7523r;
        switch (this.f7522q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                C12472F c12472f = new C12472F();
                c12472f.m19719i("https://cdn.jsdelivr.net/gh/DATA_OWNER/media-index@main/data/filler-index.json");
                C2211P7 c2211p7 = (C2211P7) obj2;
                m2010f = c2211p7.f8037a.m19710b(c12472f.m19712b()).m2010f();
                int i8 = m2010f.f52603p;
                try {
                    if (i8 == 404) {
                        c2369b5 = new C2369b5();
                    } else {
                        if (!m2010f.m19739e()) {
                            throw new IllegalStateException(("Filler index HTTP " + i8).toString());
                        }
                        AbstractC12477K abstractC12477K = m2010f.f52606s;
                        if (abstractC12477K == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        InterfaceC3590l mo2384l = abstractC12477K.mo2384l();
                        if (mo2384l.mo6574j(2000001L)) {
                            throw new IllegalArgumentException("Filler index too large");
                        }
                        c2369b5 = (C2369b5) c2211p7.f8038b.m19038b(mo2384l.mo6583v(), C2369b5.Companion.serializer());
                    }
                    m2010f.close();
                    return c2369b5;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                C12472F c12472f2 = new C12472F();
                c12472f2.m19719i("https://cdn.jsdelivr.net/gh/DATA_OWNER/media-index@main/data/backdrops.json");
                C2211P7 c2211p72 = (C2211P7) obj2;
                m2010f = c2211p72.f8037a.m19710b(c12472f2.m19712b()).m2010f();
                int i9 = m2010f.f52603p;
                try {
                    if (i9 == 404) {
                        c2496k6 = new C2496k6();
                    } else {
                        if (!m2010f.m19739e()) {
                            throw new IllegalStateException(("Hero backdrops HTTP " + i9).toString());
                        }
                        AbstractC12477K abstractC12477K2 = m2010f.f52606s;
                        if (abstractC12477K2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        InterfaceC3590l mo2384l2 = abstractC12477K2.mo2384l();
                        if (mo2384l2.mo6574j(2000001L)) {
                            throw new IllegalArgumentException("Hero backdrops too large");
                        }
                        c2496k6 = (C2496k6) c2211p72.f8038b.m19038b(mo2384l2.mo6583v(), C2496k6.Companion.serializer());
                    }
                    m2010f.close();
                    return c2496k6;
                } finally {
                }
            default:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                C11363c.m18565b((C11363c) obj2);
                return C0900B.f3255a;
        }
    }
}
