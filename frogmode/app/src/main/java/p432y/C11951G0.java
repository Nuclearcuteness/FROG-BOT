package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5456w;
import p244c1.C6462q;

/* renamed from: y.G0 */
/* loaded from: classes3.dex */
public final class C11951G0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C11959K0 f50488q;

    /* renamed from: r */
    public C5456w f50489r;

    /* renamed from: s */
    public long f50490s;

    /* renamed from: t */
    public int f50491t;

    /* renamed from: u */
    public /* synthetic */ Object f50492u;

    /* renamed from: v */
    public final /* synthetic */ C11959K0 f50493v;

    /* renamed from: w */
    public final /* synthetic */ C5456w f50494w;

    /* renamed from: x */
    public final /* synthetic */ long f50495x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11951G0(C11959K0 c11959k0, C5456w c5456w, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50493v = c11959k0;
        this.f50494w = c5456w;
        this.f50495x = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11951G0) mo4m((InterfaceC2717d) obj2, (C11953H0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11951G0 c11951g0 = new C11951G0(this.f50493v, this.f50494w, this.f50495x, interfaceC2717d);
        c11951g0.f50492u = obj;
        return c11951g0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11959K0 c11959k0;
        C5456w c5456w;
        long j8;
        C11959K0 c11959k02;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50491t;
        EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11953H0 c11953h0 = (C11953H0) this.f50492u;
            c11959k0 = this.f50493v;
            C11949F0 c11949f0 = new C11949F0(c11959k0, c11953h0);
            InterfaceC11990a0 interfaceC11990a0 = c11959k0.f50528c;
            c5456w = this.f50494w;
            long j9 = c5456w.f22112m;
            EnumC11999d0 enumC11999d02 = c11959k0.f50529d;
            long j10 = this.f50495x;
            float m19192c = c11959k0.m19192c(enumC11999d02 == enumC11999d0 ? C6462q.m11160d(j10) : C6462q.m11161e(j10));
            this.f50492u = c11959k0;
            this.f50488q = c11959k0;
            this.f50489r = c5456w;
            this.f50490s = j9;
            this.f50491t = 1;
            obj = interfaceC11990a0.mo2061a(c11949f0, m19192c, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            j8 = j9;
            c11959k02 = c11959k0;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j8 = this.f50490s;
            c5456w = this.f50489r;
            c11959k0 = this.f50488q;
            c11959k02 = (C11959K0) this.f50492u;
            AbstractC4759u.m7881Y(obj);
        }
        float m19192c2 = c11959k02.m19192c(((Number) obj).floatValue());
        c5456w.f22112m = c11959k0.f50529d == enumC11999d0 ? C6462q.m11158b(j8, m19192c2, 0.0f, 2) : C6462q.m11158b(j8, 0.0f, m19192c2, 1);
        return C0900B.f3255a;
    }
}
