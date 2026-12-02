package p277g0;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p407v.AbstractC11330D0;
import p407v.C11328C0;
import p407v.C11379k;
import p407v.C11385n;

/* renamed from: g0.m */
/* loaded from: classes.dex */
public final class C7360m extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f30182n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC5445l f30183o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7360m(InterfaceC5042c interfaceC5042c, int i8) {
        super(1);
        this.f30182n = i8;
        switch (i8) {
            case 2:
                this.f30183o = (AbstractC5445l) interfaceC5042c;
                super(1);
                break;
            default:
                this.f30183o = (AbstractC5445l) interfaceC5042c;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r0v6, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r1v3, types: [V6.e, W6.l] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f30182n) {
            case 0:
                AbstractC7354g abstractC7354g = (AbstractC7354g) this.f30183o.mo350c((C7358k) obj);
                synchronized (AbstractC7361n.f30185b) {
                    AbstractC7361n.f30186c = AbstractC7361n.f30186c.m12710l(abstractC7354g.mo12679d());
                }
                return abstractC7354g;
            case 1:
                C11379k c11379k = (C11379k) obj;
                Object value = c11379k.f48287e.getValue();
                C11328C0 c11328c0 = AbstractC11330D0.f48070a;
                this.f30183o.mo3i(value, Float.valueOf(((C11385n) c11379k.f48288f).f48313a));
                return C0900B.f3255a;
            default:
                return this.f30183o.mo350c(Long.valueOf(((Number) obj).longValue()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7360m(InterfaceC5044e interfaceC5044e) {
        super(1);
        this.f30182n = 1;
        C11328C0 c11328c0 = AbstractC11330D0.f48070a;
        this.f30183o = (AbstractC5445l) interfaceC5044e;
    }
}
