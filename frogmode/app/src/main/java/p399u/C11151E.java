package p399u;

import p041E6.C0907f;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p407v.InterfaceC11325B;
import p407v.InterfaceC11390p0;

/* renamed from: u.E */
/* loaded from: classes.dex */
public final class C11151E extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f47466n;

    /* renamed from: o */
    public final /* synthetic */ C11160N f47467o;

    /* renamed from: p */
    public final /* synthetic */ C11161O f47468p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11151E(C11160N c11160n, C11161O c11161o, int i8) {
        super(1);
        this.f47466n = i8;
        this.f47467o = c11160n;
        this.f47468p = c11161o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r3.f47468p.f47504a.f47568a != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        if (r3.f47467o.f47501a.f47568a != null) goto L18;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        InterfaceC11325B interfaceC11325B;
        InterfaceC11325B interfaceC11325B2;
        switch (this.f47466n) {
            case 0:
                InterfaceC11390p0 interfaceC11390p0 = (InterfaceC11390p0) obj;
                EnumC11149C enumC11149C = EnumC11149C.f47456m;
                EnumC11149C enumC11149C2 = EnumC11149C.f47457n;
                if (interfaceC11390p0.mo18413b(enumC11149C, enumC11149C2)) {
                    C11162P c11162p = this.f47467o.f47501a.f47568a;
                    return (c11162p == null || (interfaceC11325B2 = c11162p.f47505a) == null) ? AbstractC11155I.f47476b : interfaceC11325B2;
                }
                if (!interfaceC11390p0.mo18413b(enumC11149C2, EnumC11149C.f47458o)) {
                    return AbstractC11155I.f47476b;
                }
                C11162P c11162p2 = this.f47468p.f47504a.f47568a;
                return (c11162p2 == null || (interfaceC11325B = c11162p2.f47505a) == null) ? AbstractC11155I.f47476b : interfaceC11325B;
            default:
                int ordinal = ((EnumC11149C) obj).ordinal();
                float f8 = 0.0f;
                if (ordinal == 0) {
                    break;
                } else {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            throw new C0907f();
                        }
                        break;
                    }
                    f8 = 1.0f;
                }
                return Float.valueOf(f8);
        }
    }
}
