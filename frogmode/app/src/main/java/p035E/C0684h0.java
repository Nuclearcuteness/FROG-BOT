package p035E;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p293h7.AbstractC7635F;
import p349o.AbstractC10303E;

/* renamed from: E.h0 */
/* loaded from: classes.dex */
public final class C0684h0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f2398n;

    /* renamed from: o */
    public final /* synthetic */ C0688j0 f2399o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0684h0(C0688j0 c0688j0, int i8) {
        super(1);
        this.f2398n = i8;
        this.f2399o = c0688j0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f2398n) {
            case 0:
                InterfaceC0658O interfaceC0658O = (InterfaceC0658O) this.f2399o.f2423z.mo15a();
                int mo990a = interfaceC0658O.mo990a();
                int i8 = 0;
                while (true) {
                    if (i8 >= mo990a) {
                        i8 = -1;
                    } else if (!interfaceC0658O.mo992c(i8).equals(obj)) {
                        i8++;
                    }
                }
                return Integer.valueOf(i8);
            default:
                int intValue = ((Number) obj).intValue();
                C0688j0 c0688j0 = this.f2399o;
                InterfaceC0658O interfaceC0658O2 = (InterfaceC0658O) c0688j0.f2423z.mo15a();
                if (intValue >= 0 && intValue < interfaceC0658O2.mo990a()) {
                    AbstractC7635F.m13243x(c0688j0.m13357m0(), null, null, new C0686i0(c0688j0, intValue, null), 3);
                    return Boolean.TRUE;
                }
                StringBuilder m16470x = AbstractC10303E.m16470x("Can't scroll to index ", intValue, ", it is out of bounds [0, ");
                m16470x.append(interfaceC0658O2.mo990a());
                m16470x.append(')');
                throw new IllegalArgumentException(m16470x.toString().toString());
        }
    }
}
