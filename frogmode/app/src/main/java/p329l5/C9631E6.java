package p329l5;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.chromium.net.UrlRequest;
import p004A3.C0145s;
import p008B.C0199J;
import p009B0.C0305v;
import p018C0.C0430d;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p062H0.C1353I;
import p070I0.AbstractC1652w0;
import p070I0.InterfaceC1614j1;
import p159S4.AbstractC4069E1;
import p162T.C4308U2;
import p162T.C4312V2;
import p169T7.AbstractC4587d;
import p170U.C4632s;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.AbstractC6463r;
import p244c1.C6457l;
import p244c1.C6462q;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p259d7.AbstractC6904o;
import p300i5.C8214r3;
import p313j7.C8947e;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p359p0.AbstractC10543s;
import p359p0.C10507O;
import p359p0.InterfaceC10545u;
import p375q7.C10724b;
import p375q7.C10725c;
import p377r0.C10740b;
import p377r0.InterfaceC10742d;
import p384s.C10846z;
import p385s0.C10849c;
import p399u.C11177c0;
import p399u.C11190m;
import p399u.C11191n;
import p399u.InterfaceC11175b0;
import p407v.AbstractC11365d;
import p407v.C11394r0;
import p407v.C11400u0;
import p407v.InterfaceC11325B;
import p407v.InterfaceC11390p0;
import p415w.InterfaceC11693s0;
import p432y.AbstractC11975T;
import p432y.AbstractC11977U;
import p432y.C11953H0;
import p432y.C11959K0;
import p432y.C11985Y;
import p432y.C12027m1;
import p432y.C12038s;
import p432y.C12042u;
import p432y.EnumC11999d0;
import p442z0.AbstractC12295c;
import p445z3.AbstractC12403y;
import p445z3.C12360A;
import p445z3.C12363D;
import p445z3.C12365F;
import p445z3.C12367H;
import p445z3.C12394p;

/* renamed from: l5.E6 */
/* loaded from: classes3.dex */
public final class C9631E6 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f40621n;

    /* renamed from: o */
    public final /* synthetic */ Object f40622o;

    /* renamed from: p */
    public final /* synthetic */ Object f40623p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9631E6(Object obj, int i8, Object obj2) {
        super(1);
        this.f40621n = i8;
        this.f40623p = obj;
        this.f40622o = obj2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f40622o;
        Object obj3 = this.f40623p;
        switch (this.f40621n) {
            case 0:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case 1:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case 2:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case 3:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case 4:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case 5:
                ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
                return "poster";
            case 6:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case 7:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case 8:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case 9:
                ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
                return "panel";
            case 10:
                int intValue = ((Number) obj).intValue();
                return ((C9912j5) obj3).mo3i(Integer.valueOf(intValue), ((List) obj2).get(intValue));
            case 11:
                int intValue2 = ((Number) obj).intValue();
                return ((C9912j5) obj3).mo3i(Integer.valueOf(intValue2), ((List) obj2).get(intValue2));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int intValue3 = ((Number) obj).intValue();
                return ((C9912j5) obj3).mo3i(Integer.valueOf(intValue3), ((List) obj2).get(intValue3));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case AbstractC12295c.f51960e /* 15 */:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case 16:
                return ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
            case 17:
                ((C9894h5) obj3).mo350c(((List) obj2).get(((Number) obj).intValue()));
                return "poster";
            case 18:
                int intValue4 = ((Number) obj).intValue();
                return ((C9912j5) obj3).mo3i(Integer.valueOf(intValue4), ((List) obj2).get(intValue4));
            case 19:
                ((C10724b) obj2).getClass();
                ((C10725c) obj3).m17201f(null);
                return c0900b;
            case 20:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                InterfaceC6447b m11308y = interfaceC10742d.mo2890C().m11308y();
                EnumC6458m m11269A = interfaceC10742d.mo2890C().m11269A();
                InterfaceC10545u m11306w = interfaceC10742d.mo2890C().m11306w();
                long m11270B = interfaceC10742d.mo2890C().m11270B();
                C10849c c10849c = (C10849c) interfaceC10742d.mo2890C().f26215o;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj2;
                C10740b c10740b = (C10740b) obj3;
                C6491A c6491a = c10740b.f45701n;
                InterfaceC6447b m11308y2 = c6491a.m11308y();
                EnumC6458m m11269A2 = c6491a.m11269A();
                InterfaceC10545u m11306w2 = c6491a.m11306w();
                long m11270B2 = c6491a.m11270B();
                C10849c c10849c2 = (C10849c) c6491a.f26215o;
                c6491a.m11285V(m11308y);
                c6491a.m11286W(m11269A);
                c6491a.m11284U(m11306w);
                c6491a.m11287X(m11270B);
                c6491a.f26215o = c10849c;
                m11306w.mo17011m();
                try {
                    interfaceC5042c.mo350c(c10740b);
                    return c0900b;
                } finally {
                    m11306w.mo17009k();
                    c6491a.m11285V(m11308y2);
                    c6491a.m11286W(m11269A2);
                    c6491a.m11284U(m11306w2);
                    c6491a.m11287X(m11270B2);
                    c6491a.f26215o = c10849c2;
                }
            case 21:
                InterfaceC11390p0 interfaceC11390p0 = (InterfaceC11390p0) obj;
                Object mo18412a = interfaceC11390p0.mo18412a();
                C10846z c10846z = ((C11191n) obj3).f47590d;
                InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) c10846z.m17466e(mo18412a);
                long j8 = interfaceC5113U0 != null ? ((C6457l) interfaceC5113U0.getValue()).f25998a : 0L;
                InterfaceC5113U0 interfaceC5113U02 = (InterfaceC5113U0) c10846z.m17466e(interfaceC11390p0.mo18414c());
                long j9 = interfaceC5113U02 != null ? ((C6457l) interfaceC5113U02.getValue()).f25998a : 0L;
                InterfaceC11175b0 interfaceC11175b0 = (InterfaceC11175b0) ((C11190m) obj2).f47585n.getValue();
                if (interfaceC11175b0 != null) {
                    InterfaceC11325B interfaceC11325B = (InterfaceC11325B) ((C11177c0) interfaceC11175b0).f47545a.mo3i(new C6457l(j8), new C6457l(j9));
                    if (interfaceC11325B != null) {
                        return interfaceC11325B;
                    }
                }
                return AbstractC11365d.m18586q(0.0f, 0.0f, 7, null);
            case 22:
                C11400u0 c11400u0 = (C11400u0) obj3;
                C11394r0 c11394r0 = (C11394r0) obj2;
                c11400u0.f48382i.add(c11394r0);
                return new C0145s(c11400u0, 10, c11394r0);
            case 23:
                C1353I c1353i = (C1353I) obj;
                c1353i.m2900a();
                AbstractC10303E.m16455i(c1353i, ((C10507O) obj3).f44622a, (AbstractC10543s) obj2, 0.0f, null, 60);
                return c0900b;
            case 24:
                C0430d c0430d = (C0430d) obj3;
                AbstractC4587d.m7640b(c0430d, (C0305v) obj);
                AbstractC11975T abstractC11975T = (AbstractC11975T) obj2;
                float mo2830a = ((InterfaceC1614j1) AbstractC1382g.m3005f(abstractC11975T, AbstractC1652w0.f5737q)).mo2830a();
                long m1029b = c0430d.m1029b(AbstractC6463r.m11197q(mo2830a, mo2830a));
                c0430d.m1030c();
                C8947e c8947e = abstractC11975T.f50596F;
                if (c8947e != null) {
                    C8214r3 c8214r3 = AbstractC11977U.f50606a;
                    c8947e.mo14943s(new C12042u(AbstractC6463r.m11197q(Float.isNaN(C6462q.m11160d(m1029b)) ? 0.0f : C6462q.m11160d(m1029b), Float.isNaN(C6462q.m11161e(m1029b)) ? 0.0f : C6462q.m11161e(m1029b))));
                }
                return c0900b;
            case 25:
                C11985Y c11985y = (C11985Y) obj2;
                long m16538k = C10333c.m16538k(c11985y.f50634O ? -1.0f : 1.0f, ((C12038s) obj).f50798a);
                EnumC11999d0 enumC11999d0 = c11985y.f50630K;
                C8214r3 c8214r32 = AbstractC11977U.f50606a;
                float m16534g = enumC11999d0 == EnumC11999d0.f50656m ? C10333c.m16534g(m16538k) : C10333c.m16533f(m16538k);
                C4308U2 c4308u2 = (C4308U2) obj3;
                switch (c4308u2.f16333a) {
                    case 0:
                        ((C4312V2) c4308u2.f16334b).m7448a(m16534g);
                        return c0900b;
                    default:
                        C4632s c4632s = (C4632s) c4308u2.f16334b;
                        AbstractC4069E1.m7224j(c4632s.f17962n, c4632s.m7679e(m16534g));
                        return c0900b;
                }
            case 26:
                long j10 = ((C12038s) obj).f50798a;
                long m16528a = ((C11959K0) obj2).f50529d == EnumC11999d0.f50657n ? C10333c.m16528a(0.0f, 1, j10) : C10333c.m16528a(0.0f, 2, j10);
                C11959K0 c11959k0 = ((C11953H0) obj3).f50500a;
                c11959k0.f50532g = 1;
                InterfaceC11693s0 interfaceC11693s0 = c11959k0.f50527b;
                if (interfaceC11693s0 == null || !(c11959k0.f50526a.mo962d() || c11959k0.f50526a.mo959a())) {
                    C11959K0.m19190a(c11959k0, c11959k0.f50533h, m16528a, 1);
                } else {
                    interfaceC11693s0.mo18901e(m16528a, c11959k0.f50532g, c11959k0.f50535j);
                }
                return c0900b;
            case 27:
                ((Number) obj).longValue();
                C12027m1 c12027m1 = (C12027m1) obj3;
                float f8 = c12027m1.f50772e;
                c12027m1.f50772e = 0.0f;
                ((InterfaceC5042c) obj2).mo350c(Float.valueOf(f8));
                return c0900b;
            default:
                C12367H c12367h = (C12367H) obj;
                AbstractC5444k.m9028h(c12367h, "$this$navOptions");
                C12365F c12365f = c12367h.f52238a;
                c12365f.f52228e = 0;
                c12365f.f52229f = 0;
                AbstractC12403y abstractC12403y = (AbstractC12403y) obj3;
                if (abstractC12403y instanceof C12360A) {
                    int i8 = AbstractC12403y.f52354u;
                    Iterator it = AbstractC10102f.m16057e0(abstractC12403y).iterator();
                    while (true) {
                        C12363D c12363d = (C12363D) obj2;
                        if (it.hasNext()) {
                            AbstractC12403y abstractC12403y2 = (AbstractC12403y) it.next();
                            AbstractC12403y m19587h = c12363d.m19587h();
                            if (AbstractC5444k.m9023c(abstractC12403y2, m19587h != null ? m19587h.f52356n : null)) {
                            }
                        } else {
                            int i9 = C12360A.f52185z;
                            Iterator it2 = AbstractC6904o.m12207t0(c12363d.m19588i(), C12394p.f52317s).iterator();
                            if (!it2.hasNext()) {
                                throw new NoSuchElementException("Sequence is empty.");
                            }
                            Object next = it2.next();
                            while (it2.hasNext()) {
                                next = it2.next();
                            }
                            c12367h.f52241d = ((AbstractC12403y) next).f52360r;
                            c12367h.f52243f = false;
                            C0199J c0199j = new C0199J();
                            c0199j.f695b = true;
                            c12367h.f52243f = c0199j.m491a();
                            c12367h.f52244g = c0199j.m492b();
                        }
                    }
                }
                return c0900b;
        }
    }
}
