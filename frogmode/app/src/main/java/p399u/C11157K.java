package p399u;

import p041E6.C0907f;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.C6454i;
import p244c1.C6457l;
import p244c1.EnumC6458m;
import p295i0.C7730i;
import p295i0.InterfaceC7725d;

/* renamed from: u.K */
/* loaded from: classes3.dex */
public final class C11157K extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f47483n;

    /* renamed from: o */
    public final /* synthetic */ C11159M f47484o;

    /* renamed from: p */
    public final /* synthetic */ long f47485p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11157K(C11159M c11159m, long j8, int i8) {
        super(1);
        this.f47483n = i8;
        this.f47484o = c11159m;
        this.f47485p = j8;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r1v15, types: [V6.c, W6.l] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        long j8;
        int ordinal;
        switch (this.f47483n) {
            case 0:
                C11159M c11159m = this.f47484o;
                c11159m.getClass();
                int ordinal2 = ((EnumC11149C) obj).ordinal();
                long j9 = this.f47485p;
                if (ordinal2 == 0) {
                    C11147A c11147a = c11159m.f47491D.f47501a.f47570c;
                    if (c11147a != null) {
                        j9 = ((C6457l) c11147a.f47450b.mo350c(new C6457l(j9))).f25998a;
                    }
                } else if (ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        throw new C0907f();
                    }
                    C11147A c11147a2 = c11159m.f47492E.f47504a.f47570c;
                    if (c11147a2 != null) {
                        j9 = ((C6457l) c11147a2.f47450b.mo350c(new C6457l(j9))).f25998a;
                    }
                }
                return new C6457l(j9);
            case 1:
                EnumC11149C enumC11149C = (EnumC11149C) obj;
                C11159M c11159m2 = this.f47484o;
                if (c11159m2.f47496I != null && c11159m2.m18404y0() != null && !AbstractC5444k.m9023c(c11159m2.f47496I, c11159m2.m18404y0()) && (ordinal = enumC11149C.ordinal()) != 0 && ordinal != 1) {
                    if (ordinal != 2) {
                        throw new C0907f();
                    }
                    C11147A c11147a3 = c11159m2.f47492E.f47504a.f47570c;
                    if (c11147a3 != null) {
                        long j10 = this.f47485p;
                        long j11 = ((C6457l) c11147a3.f47450b.mo350c(new C6457l(j10))).f25998a;
                        InterfaceC7725d m18404y0 = c11159m2.m18404y0();
                        AbstractC5444k.m9025e(m18404y0);
                        EnumC6458m enumC6458m = EnumC6458m.f25999m;
                        long mo13355a = ((C7730i) m18404y0).mo13355a(j10, j11, enumC6458m);
                        InterfaceC7725d interfaceC7725d = c11159m2.f47496I;
                        AbstractC5444k.m9025e(interfaceC7725d);
                        j8 = C6454i.m11109c(mo13355a, interfaceC7725d.mo13355a(j10, j11, enumC6458m));
                        return new C6454i(j8);
                    }
                }
                j8 = 0;
                return new C6454i(j8);
            default:
                EnumC11149C enumC11149C2 = (EnumC11149C) obj;
                C11159M c11159m3 = this.f47484o;
                C11179d0 c11179d0 = c11159m3.f47491D.f47501a.f47569b;
                long j12 = this.f47485p;
                long j13 = 0;
                long j14 = c11179d0 != null ? ((C6454i) c11179d0.f47555a.mo350c(new C6457l(j12))).f25992a : 0L;
                C11179d0 c11179d02 = c11159m3.f47492E.f47504a.f47569b;
                long j15 = c11179d02 != null ? ((C6454i) c11179d02.f47555a.mo350c(new C6457l(j12))).f25992a : 0L;
                int ordinal3 = enumC11149C2.ordinal();
                if (ordinal3 == 0) {
                    j13 = j14;
                } else if (ordinal3 != 1) {
                    if (ordinal3 != 2) {
                        throw new C0907f();
                    }
                    j13 = j15;
                }
                return new C6454i(j13);
        }
    }
}
