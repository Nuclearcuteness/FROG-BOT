package p170U;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p195W6.AbstractC5445l;
import p195W6.C5457x;
import p210Y3.C5755l;
import p293h7.InterfaceC7631D;

/* renamed from: U.l */
/* loaded from: classes3.dex */
public final class C4625l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17926q;

    /* renamed from: r */
    public /* synthetic */ Object f17927r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC5445l f17928s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC3103i f17929t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4625l(InterfaceC5040a interfaceC5040a, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17928s = (AbstractC5445l) interfaceC5040a;
        this.f17929t = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4625l) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r2v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4625l c4625l = new C4625l(this.f17928s, this.f17929t, interfaceC2717d);
        c4625l.f17927r = obj;
        return c4625l;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r5v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17926q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f17927r;
            C5457x c5457x = new C5457x();
            C5755l m8581e0 = AbstractC5157r.m8581e0(this.f17928s);
            C4624k c4624k = new C4624k(c5457x, interfaceC7631D, this.f17929t);
            this.f17926q = 1;
            if (m8581e0.mo5838b(c4624k, this) == enumC2975a) {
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
