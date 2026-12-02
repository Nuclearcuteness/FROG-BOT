package p432y;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5445l;
import p293h7.InterfaceC7631D;

/* renamed from: y.T0 */
/* loaded from: classes3.dex */
public final class C11976T0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50600q;

    /* renamed from: r */
    public /* synthetic */ Object f50601r;

    /* renamed from: s */
    public final /* synthetic */ C0283N f50602s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC3103i f50603t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC5445l f50604u;

    /* renamed from: v */
    public final /* synthetic */ C12008g0 f50605v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11976T0(C0283N c0283n, InterfaceC5045f interfaceC5045f, InterfaceC5042c interfaceC5042c, C12008g0 c12008g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50602s = c0283n;
        this.f50603t = (AbstractC3103i) interfaceC5045f;
        this.f50604u = (AbstractC5445l) interfaceC5042c;
        this.f50605v = c12008g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11976T0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [M6.i, V6.f] */
    /* JADX WARN: Type inference failed for: r3v0, types: [V6.c, W6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        ?? r3 = this.f50604u;
        C12008g0 c12008g0 = this.f50605v;
        C11976T0 c11976t0 = new C11976T0(this.f50602s, this.f50603t, r3, c12008g0, interfaceC2717d);
        c11976t0.f50601r = obj;
        return c11976t0;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [M6.i, V6.f] */
    /* JADX WARN: Type inference failed for: r6v0, types: [V6.c, W6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50600q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11974S0 c11974s0 = new C11974S0((InterfaceC7631D) this.f50601r, this.f50603t, this.f50604u, this.f50605v, null);
            this.f50600q = 1;
            if (AbstractC6581D.m11788m(this.f50602s, c11974s0, this) == enumC2975a) {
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
