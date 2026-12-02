package p150R4;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: R4.P2 */
/* loaded from: classes3.dex */
public final class C3817P2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13849q;

    /* renamed from: r */
    public /* synthetic */ Object f13850r;

    /* renamed from: s */
    public final /* synthetic */ C3824R2 f13851s;

    /* renamed from: t */
    public final /* synthetic */ boolean f13852t;

    /* renamed from: u */
    public final /* synthetic */ boolean f13853u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3817P2(C3824R2 c3824r2, boolean z8, boolean z9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13851s = c3824r2;
        this.f13852t = z8;
        this.f13853u = z9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3817P2) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3817P2 c3817p2 = new C3817P2(this.f13851s, this.f13852t, this.f13853u, interfaceC2717d);
        c3817p2.f13850r = obj;
        return c3817p2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13849q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f13850r;
            C3813O2 c3813o2 = new C3813O2(this.f13851s, this.f13852t, this.f13853u, c0283n.mo615b() * 800, null);
            this.f13849q = 1;
            if (AbstractC6581D.m11788m(c0283n, c3813o2, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
