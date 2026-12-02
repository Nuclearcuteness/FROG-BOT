package p399u;

import p041E6.C0907f;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p407v.InterfaceC11390p0;

/* renamed from: u.F */
/* loaded from: classes3.dex */
public final class C11152F extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f47469n;

    /* renamed from: o */
    public final /* synthetic */ C11160N f47470o;

    /* renamed from: p */
    public final /* synthetic */ C11161O f47471p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11152F(C11160N c11160n, C11161O c11161o, int i8) {
        super(1);
        this.f47469n = i8;
        this.f47470o = c11160n;
        this.f47471p = c11161o;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f47469n) {
            case 0:
                InterfaceC11390p0 interfaceC11390p0 = (InterfaceC11390p0) obj;
                EnumC11149C enumC11149C = EnumC11149C.f47456m;
                EnumC11149C enumC11149C2 = EnumC11149C.f47457n;
                if (interfaceC11390p0.mo18413b(enumC11149C, enumC11149C2)) {
                    C11167V c11167v = this.f47470o.f47501a.f47571d;
                    return c11167v != null ? c11167v.f47514c : AbstractC11155I.f47476b;
                }
                if (!interfaceC11390p0.mo18413b(enumC11149C2, EnumC11149C.f47458o)) {
                    return AbstractC11155I.f47476b;
                }
                C11167V c11167v2 = this.f47471p.f47504a.f47571d;
                return c11167v2 != null ? c11167v2.f47514c : AbstractC11155I.f47476b;
            default:
                int ordinal = ((EnumC11149C) obj).ordinal();
                float f8 = 1.0f;
                if (ordinal == 0) {
                    C11167V c11167v3 = this.f47470o.f47501a.f47571d;
                    if (c11167v3 != null) {
                        f8 = c11167v3.f47512a;
                    }
                } else if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new C0907f();
                    }
                    C11167V c11167v4 = this.f47471p.f47504a.f47571d;
                    if (c11167v4 != null) {
                        f8 = c11167v4.f47512a;
                    }
                }
                return Float.valueOf(f8);
        }
    }
}
