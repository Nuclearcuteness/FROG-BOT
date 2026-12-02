package p432y;

import p001A0.C0023e;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p244c1.C6462q;

/* renamed from: y.I0 */
/* loaded from: classes3.dex */
public final class C11955I0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f50508q;

    /* renamed from: r */
    public int f50509r;

    /* renamed from: s */
    public /* synthetic */ long f50510s;

    /* renamed from: t */
    public final /* synthetic */ C11959K0 f50511t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11955I0(C11959K0 c11959k0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50511t = c11959k0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        long j8 = ((C6462q) obj).f26007a;
        C11955I0 c11955i0 = new C11955I0(this.f50511t, (InterfaceC2717d) obj2);
        c11955i0.f50510s = j8;
        return c11955i0.mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11955I0 c11955i0 = new C11955I0(this.f50511t, interfaceC2717d);
        c11955i0.f50510s = ((C6462q) obj).f26007a;
        return c11955i0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003e, code lost:
    
        if (r15 == r0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        long j8;
        long j9;
        long j10;
        long j11;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50509r;
        C11959K0 c11959k0 = this.f50511t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            j8 = this.f50510s;
            C0023e c0023e = c11959k0.f50531f;
            this.f50510s = j8;
            this.f50509r = 1;
            obj = c0023e.m17b(j8, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j11 = this.f50508q;
                    j10 = this.f50510s;
                    AbstractC4759u.m7881Y(obj);
                    return new C6462q(C6462q.m11162f(j10, C6462q.m11162f(j11, ((C6462q) obj).f26007a)));
                }
                j9 = this.f50508q;
                j8 = this.f50510s;
                AbstractC4759u.m7881Y(obj);
                long j12 = ((C6462q) obj).f26007a;
                C0023e c0023e2 = c11959k0.f50531f;
                long m11162f = C6462q.m11162f(j9, j12);
                this.f50510s = j8;
                this.f50508q = j12;
                this.f50509r = 3;
                obj = c0023e2.m16a(m11162f, j12, this);
                if (obj != enumC2975a) {
                    j10 = j8;
                    j11 = j12;
                    return new C6462q(C6462q.m11162f(j10, C6462q.m11162f(j11, ((C6462q) obj).f26007a)));
                }
                return enumC2975a;
            }
            j8 = this.f50510s;
            AbstractC4759u.m7881Y(obj);
        }
        long m11162f2 = C6462q.m11162f(j8, ((C6462q) obj).f26007a);
        this.f50510s = j8;
        this.f50508q = m11162f2;
        this.f50509r = 2;
        obj = c11959k0.m19191b(m11162f2, this);
        if (obj != enumC2975a) {
            j9 = m11162f2;
            long j122 = ((C6462q) obj).f26007a;
            C0023e c0023e22 = c11959k0.f50531f;
            long m11162f3 = C6462q.m11162f(j9, j122);
            this.f50510s = j8;
            this.f50508q = j122;
            this.f50509r = 3;
            obj = c0023e22.m16a(m11162f3, j122, this);
            if (obj != enumC2975a) {
            }
        }
        return enumC2975a;
    }
}
