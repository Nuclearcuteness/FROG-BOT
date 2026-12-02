package p145R;

import p001A0.InterfaceC0019a;
import p070I0.C1636r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p244c1.AbstractC6463r;
import p244c1.C6462q;
import p333m0.AbstractC10102f;
import p350o0.C10333c;

/* renamed from: R.d */
/* loaded from: classes.dex */
public final class C3716d implements InterfaceC0019a {

    /* renamed from: m */
    public final C1636r f13481m;

    /* renamed from: n */
    public final C3714b f13482n;

    public C3716d(C1636r c1636r, C3714b c3714b) {
        this.f13481m = c1636r;
        this.f13482n = c3714b;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: L */
    public final long mo10L(int i8, long j8, long j9) {
        if (i8 != 1 || C10333c.m16534g(j9) <= 0.0f) {
            return 0L;
        }
        return AbstractC10102f.m16042I(0.0f, ((Number) this.f13481m.mo350c(Float.valueOf(C10333c.m16534g(j9)))).floatValue());
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: d0 */
    public final long mo11d0(int i8, long j8) {
        if (i8 != 1 || C10333c.m16534g(j8) >= 0.0f) {
            return 0L;
        }
        return AbstractC10102f.m16042I(0.0f, ((Number) this.f13481m.mo350c(Float.valueOf(C10333c.m16534g(j8)))).floatValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // p001A0.InterfaceC0019a
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo12h0(long j8, InterfaceC2717d interfaceC2717d) {
        C3715c c3715c;
        int i8;
        if (interfaceC2717d instanceof C3715c) {
            c3715c = (C3715c) interfaceC2717d;
            int i9 = c3715c.f13480r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3715c.f13480r = i9 - Integer.MIN_VALUE;
                Object obj = c3715c.f13478p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3715c.f13480r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Float f8 = new Float(C6462q.m11161e(j8));
                    c3715c.f13480r = 1;
                    obj = this.f13482n.mo3i(f8, c3715c);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return C6462q.m11157a(AbstractC6463r.m11197q(0.0f, ((Number) obj).floatValue()));
            }
        }
        c3715c = new C3715c(this, (AbstractC3097c) interfaceC2717d);
        Object obj2 = c3715c.f13478p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3715c.f13480r;
        if (i8 != 0) {
        }
        return C6462q.m11157a(AbstractC6463r.m11197q(0.0f, ((Number) obj2).floatValue()));
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: x */
    public final Object mo13x(long j8, long j9, InterfaceC2717d interfaceC2717d) {
        return C6462q.m11157a(0L);
    }
}
