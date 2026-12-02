package p004A3;

import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p333m0.AbstractC10102f;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11191n;
import p445z3.AbstractC12403y;
import p445z3.C12391m;

/* renamed from: A3.Q */
/* loaded from: classes.dex */
public final class C0125Q extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f495n;

    /* renamed from: o */
    public final /* synthetic */ C0135i f496o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f497p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f498q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f499r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0125Q(C0135i c0135i, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5122Z interfaceC5122Z, int i8) {
        super(1);
        this.f495n = i8;
        this.f496o = c0135i;
        this.f497p = interfaceC5042c;
        this.f498q = interfaceC5042c2;
        this.f499r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC5042c interfaceC5042c = this.f497p;
        InterfaceC5042c interfaceC5042c2 = this.f498q;
        InterfaceC5122Z interfaceC5122Z = this.f499r;
        C0135i c0135i = this.f496o;
        switch (this.f495n) {
            case 0:
                C11191n c11191n = (C11191n) obj;
                AbstractC12403y abstractC12403y = ((C12391m) c11191n.mo18414c()).f52290n;
                AbstractC5444k.m9026f(abstractC12403y, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                C0134h c0134h = (C0134h) abstractC12403y;
                if (((Boolean) c0135i.f510c.getValue()).booleanValue() || AbstractC5779a.m9586d(interfaceC5122Z)) {
                    int i8 = AbstractC12403y.f52354u;
                    for (AbstractC12403y abstractC12403y2 : AbstractC10102f.m16057e0(c0134h)) {
                        if (abstractC12403y2 instanceof C0134h) {
                            ((C0134h) abstractC12403y2).getClass();
                        } else if (abstractC12403y2 instanceof C0132f) {
                            ((C0132f) abstractC12403y2).getClass();
                        }
                    }
                    return (C11160N) interfaceC5042c.mo350c(c11191n);
                }
                int i9 = AbstractC12403y.f52354u;
                for (AbstractC12403y abstractC12403y3 : AbstractC10102f.m16057e0(c0134h)) {
                    if (abstractC12403y3 instanceof C0134h) {
                        ((C0134h) abstractC12403y3).getClass();
                    } else if (abstractC12403y3 instanceof C0132f) {
                        ((C0132f) abstractC12403y3).getClass();
                    }
                }
                return (C11160N) interfaceC5042c2.mo350c(c11191n);
            default:
                C11191n c11191n2 = (C11191n) obj;
                AbstractC12403y abstractC12403y4 = ((C12391m) c11191n2.mo18412a()).f52290n;
                AbstractC5444k.m9026f(abstractC12403y4, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                C0134h c0134h2 = (C0134h) abstractC12403y4;
                if (((Boolean) c0135i.f510c.getValue()).booleanValue() || AbstractC5779a.m9586d(interfaceC5122Z)) {
                    int i10 = AbstractC12403y.f52354u;
                    for (AbstractC12403y abstractC12403y5 : AbstractC10102f.m16057e0(c0134h2)) {
                        if (abstractC12403y5 instanceof C0134h) {
                            ((C0134h) abstractC12403y5).getClass();
                        } else if (abstractC12403y5 instanceof C0132f) {
                            ((C0132f) abstractC12403y5).getClass();
                        }
                    }
                    return (C11161O) interfaceC5042c.mo350c(c11191n2);
                }
                int i11 = AbstractC12403y.f52354u;
                for (AbstractC12403y abstractC12403y6 : AbstractC10102f.m16057e0(c0134h2)) {
                    if (abstractC12403y6 instanceof C0134h) {
                        ((C0134h) abstractC12403y6).getClass();
                    } else if (abstractC12403y6 instanceof C0132f) {
                        ((C0132f) abstractC12403y6).getClass();
                    }
                }
                return (C11161O) interfaceC5042c2.mo350c(c11191n2);
        }
    }
}
