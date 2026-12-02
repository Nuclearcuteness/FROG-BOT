package p432y;

import p009B0.C0281L;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5445l;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p300i5.C8214r3;
import p350o0.C10333c;

/* renamed from: y.S0 */
/* loaded from: classes3.dex */
public final class C11974S0 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f50586o;

    /* renamed from: p */
    public /* synthetic */ Object f50587p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7631D f50588q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC3103i f50589r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC5445l f50590s;

    /* renamed from: t */
    public final /* synthetic */ C12008g0 f50591t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11974S0(InterfaceC7631D interfaceC7631D, InterfaceC5045f interfaceC5045f, InterfaceC5042c interfaceC5042c, C12008g0 c12008g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50588q = interfaceC7631D;
        this.f50589r = (AbstractC3103i) interfaceC5045f;
        this.f50590s = (AbstractC5445l) interfaceC5042c;
        this.f50591t = c12008g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11974S0) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [M6.i, V6.f] */
    /* JADX WARN: Type inference failed for: r3v0, types: [V6.c, W6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        ?? r3 = this.f50590s;
        C12008g0 c12008g0 = this.f50591t;
        C11974S0 c11974s0 = new C11974S0(this.f50588q, this.f50589r, r3, c12008g0, interfaceC2717d);
        c11974s0.f50587p = obj;
        return c11974s0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r10 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r10 == r0) goto L18;
     */
    /* JADX WARN: Type inference failed for: r0v2, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r8v0, types: [M6.i, V6.f] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50586o;
        C12008g0 c12008g0 = this.f50591t;
        InterfaceC7631D interfaceC7631D = this.f50588q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f50587p;
            AbstractC7635F.m13243x(interfaceC7631D, null, null, new C11967O0(c12008g0, null), 3);
            this.f50587p = c0281l;
            this.f50586o = 1;
            obj = AbstractC12018j1.m19206b(c0281l, (r3 & 1) != 0, EnumC0294k.f958n, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                C0305v c0305v = (C0305v) obj;
                if (c0305v == null) {
                    AbstractC7635F.m13243x(interfaceC7631D, null, null, new C11971Q0(c12008g0, null), 3);
                } else {
                    c0305v.m695a();
                    AbstractC7635F.m13243x(interfaceC7631D, null, null, new C11972R0(c12008g0, null), 3);
                    this.f50590s.mo350c(new C10333c(c0305v.f975c));
                }
                return C0900B.f3255a;
            }
            c0281l = (C0281L) this.f50587p;
            AbstractC4759u.m7881Y(obj);
        }
        C0305v c0305v2 = (C0305v) obj;
        c0305v2.m695a();
        C8214r3 c8214r3 = AbstractC12018j1.f50733a;
        ?? r8 = this.f50589r;
        if (r8 != c8214r3) {
            AbstractC7635F.m13243x(interfaceC7631D, null, null, new C11969P0(r8, c12008g0, c0305v2, null), 3);
        }
        this.f50587p = null;
        this.f50586o = 2;
        obj = AbstractC12018j1.m19211g(c0281l, EnumC0294k.f958n, this);
    }
}
