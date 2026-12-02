package p399u;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p407v.C11368e0;
import p407v.InterfaceC11325B;
import p407v.InterfaceC11390p0;

/* renamed from: u.L */
/* loaded from: classes.dex */
public final class C11158L extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f47486n;

    /* renamed from: o */
    public final /* synthetic */ C11159M f47487o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11158L(C11159M c11159m, int i8) {
        super(1);
        this.f47486n = i8;
        this.f47487o = c11159m;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC11325B interfaceC11325B;
        InterfaceC11325B interfaceC11325B2;
        switch (this.f47486n) {
            case 0:
                InterfaceC11390p0 interfaceC11390p0 = (InterfaceC11390p0) obj;
                EnumC11149C enumC11149C = EnumC11149C.f47456m;
                EnumC11149C enumC11149C2 = EnumC11149C.f47457n;
                boolean mo18413b = interfaceC11390p0.mo18413b(enumC11149C, enumC11149C2);
                C11368e0 c11368e0 = null;
                C11159M c11159m = this.f47487o;
                if (mo18413b) {
                    C11147A c11147a = c11159m.f47491D.f47501a.f47570c;
                    if (c11147a != null) {
                        c11368e0 = c11147a.f47451c;
                    }
                } else if (interfaceC11390p0.mo18413b(enumC11149C2, EnumC11149C.f47458o)) {
                    C11147A c11147a2 = c11159m.f47492E.f47504a.f47570c;
                    if (c11147a2 != null) {
                        c11368e0 = c11147a2.f47451c;
                    }
                } else {
                    c11368e0 = AbstractC11155I.f47478d;
                }
                return c11368e0 == null ? AbstractC11155I.f47478d : c11368e0;
            default:
                InterfaceC11390p0 interfaceC11390p02 = (InterfaceC11390p0) obj;
                EnumC11149C enumC11149C3 = EnumC11149C.f47456m;
                EnumC11149C enumC11149C4 = EnumC11149C.f47457n;
                boolean mo18413b2 = interfaceC11390p02.mo18413b(enumC11149C3, enumC11149C4);
                C11159M c11159m2 = this.f47487o;
                if (mo18413b2) {
                    C11179d0 c11179d0 = c11159m2.f47491D.f47501a.f47569b;
                    return (c11179d0 == null || (interfaceC11325B2 = c11179d0.f47556b) == null) ? AbstractC11155I.f47477c : interfaceC11325B2;
                }
                if (!interfaceC11390p02.mo18413b(enumC11149C4, EnumC11149C.f47458o)) {
                    return AbstractC11155I.f47477c;
                }
                C11179d0 c11179d02 = c11159m2.f47492E.f47504a.f47569b;
                return (c11179d02 == null || (interfaceC11325B = c11179d02.f47556b) == null) ? AbstractC11155I.f47477c : interfaceC11325B;
        }
    }
}
