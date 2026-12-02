package p432y;

import p001A0.InterfaceC0019a;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p244c1.C6462q;

/* renamed from: y.t0 */
/* loaded from: classes.dex */
public final class C12041t0 implements InterfaceC0019a {

    /* renamed from: m */
    public final C11959K0 f50804m;

    /* renamed from: n */
    public boolean f50805n;

    public C12041t0(C11959K0 c11959k0, boolean z8) {
        this.f50804m = c11959k0;
        this.f50805n = z8;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: L */
    public final long mo10L(int i8, long j8, long j9) {
        if (!this.f50805n) {
            return 0L;
        }
        C11959K0 c11959k0 = this.f50804m;
        if (c11959k0.f50526a.mo960b()) {
            return 0L;
        }
        return c11959k0.m19196g(c11959k0.m19192c(c11959k0.f50526a.mo963e(c11959k0.m19192c(c11959k0.m19195f(j9)))));
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: d0 */
    public final /* synthetic */ long mo11d0(int i8, long j8) {
        return 0L;
    }

    @Override // p001A0.InterfaceC0019a
    /* renamed from: h0 */
    public final Object mo12h0(long j8, InterfaceC2717d interfaceC2717d) {
        return C6462q.m11157a(0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // p001A0.InterfaceC0019a
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo13x(long j8, long j9, InterfaceC2717d interfaceC2717d) {
        C12039s0 c12039s0;
        int i8;
        long j10;
        if (interfaceC2717d instanceof C12039s0) {
            c12039s0 = (C12039s0) interfaceC2717d;
            int i9 = c12039s0.f50802s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12039s0.f50802s = i9 - Integer.MIN_VALUE;
                Object obj = c12039s0.f50800q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12039s0.f50802s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (!this.f50805n) {
                        j10 = 0;
                        return C6462q.m11157a(j10);
                    }
                    c12039s0.f50799p = j9;
                    c12039s0.f50802s = 1;
                    obj = this.f50804m.m19191b(j9, c12039s0);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j9 = c12039s0.f50799p;
                    AbstractC4759u.m7881Y(obj);
                }
                j10 = C6462q.m11162f(j9, ((C6462q) obj).m11166j());
                return C6462q.m11157a(j10);
            }
        }
        c12039s0 = new C12039s0(this, (AbstractC3097c) interfaceC2717d);
        Object obj2 = c12039s0.f50800q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12039s0.f50802s;
        if (i8 != 0) {
        }
        j10 = C6462q.m11162f(j9, ((C6462q) obj2).m11166j());
        return C6462q.m11157a(j10);
    }
}
