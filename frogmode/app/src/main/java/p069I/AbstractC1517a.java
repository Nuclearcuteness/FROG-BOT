package p069I;

import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p350o0.C10336f;
import p359p0.AbstractC10510S;
import p359p0.InterfaceC10521b0;

/* renamed from: I.a */
/* loaded from: classes.dex */
public abstract class AbstractC1517a implements InterfaceC10521b0 {

    /* renamed from: m */
    public final InterfaceC1518b f5353m;

    /* renamed from: n */
    public final InterfaceC1518b f5354n;

    /* renamed from: o */
    public final InterfaceC1518b f5355o;

    /* renamed from: p */
    public final InterfaceC1518b f5356p;

    public AbstractC1517a(InterfaceC1518b interfaceC1518b, InterfaceC1518b interfaceC1518b2, InterfaceC1518b interfaceC1518b3, InterfaceC1518b interfaceC1518b4) {
        this.f5353m = interfaceC1518b;
        this.f5354n = interfaceC1518b2;
        this.f5355o = interfaceC1518b3;
        this.f5356p = interfaceC1518b4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [I.b] */
    /* JADX WARN: Type inference failed for: r3v2, types: [I.b] */
    /* renamed from: a */
    public static AbstractC1517a m3262a(C1522f c1522f, C1520d c1520d, C1520d c1520d2, C1520d c1520d3, int i8) {
        C1520d c1520d4 = c1520d;
        if ((i8 & 1) != 0) {
            c1520d4 = c1522f.f5353m;
        }
        InterfaceC1518b interfaceC1518b = c1522f.f5354n;
        C1520d c1520d5 = c1520d2;
        if ((i8 & 4) != 0) {
            c1520d5 = c1522f.f5355o;
        }
        c1522f.getClass();
        return new C1522f(c1520d4, interfaceC1518b, c1520d5, c1520d3);
    }

    /* renamed from: b */
    public abstract AbstractC10510S mo3263b(long j8, float f8, float f9, float f10, float f11, EnumC6458m enumC6458m);

    @Override // p359p0.InterfaceC10521b0
    /* renamed from: x */
    public final AbstractC10510S mo1084x(long j8, EnumC6458m enumC6458m, InterfaceC6447b interfaceC6447b) {
        float mo3264a = this.f5353m.mo3264a(j8, interfaceC6447b);
        float mo3264a2 = this.f5354n.mo3264a(j8, interfaceC6447b);
        float mo3264a3 = this.f5355o.mo3264a(j8, interfaceC6447b);
        float mo3264a4 = this.f5356p.mo3264a(j8, interfaceC6447b);
        float m16554d = C10336f.m16554d(j8);
        float f8 = mo3264a + mo3264a4;
        if (f8 > m16554d) {
            float f9 = m16554d / f8;
            mo3264a *= f9;
            mo3264a4 *= f9;
        }
        float f10 = mo3264a2 + mo3264a3;
        if (f10 > m16554d) {
            float f11 = m16554d / f10;
            mo3264a2 *= f11;
            mo3264a3 *= f11;
        }
        if (mo3264a >= 0.0f && mo3264a2 >= 0.0f && mo3264a3 >= 0.0f && mo3264a4 >= 0.0f) {
            return mo3263b(j8, mo3264a, mo3264a2, mo3264a3, mo3264a4, enumC6458m);
        }
        throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + mo3264a + ", topEnd = " + mo3264a2 + ", bottomEnd = " + mo3264a3 + ", bottomStart = " + mo3264a4 + ")!").toString());
    }
}
