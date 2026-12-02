package p432y;

import p008B.C0236j;
import p009B0.C0281L;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.C5454u;
import p350o0.C10333c;

/* renamed from: y.G */
/* loaded from: classes3.dex */
public final class C11950G extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public C5454u f50481o;

    /* renamed from: p */
    public int f50482p;

    /* renamed from: q */
    public /* synthetic */ Object f50483q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f50484r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5044e f50485s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f50486t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f50487u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11950G(InterfaceC2717d interfaceC2717d, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5042c interfaceC5042c, InterfaceC5044e interfaceC5044e) {
        super(2, interfaceC2717d);
        this.f50484r = interfaceC5042c;
        this.f50485s = interfaceC5044e;
        this.f50486t = interfaceC5040a;
        this.f50487u = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11950G) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11950G c11950g = new C11950G(interfaceC2717d, this.f50486t, this.f50487u, this.f50484r, this.f50485s);
        c11950g.f50483q = obj;
        return c11950g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0095, code lost:
    
        if (r11 == r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        C5454u c5454u;
        C11950G c11950g;
        C0281L c0281l2;
        C0305v c0305v;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50482p;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f50483q;
            this.f50483q = c0281l;
            this.f50482p = 1;
            obj = AbstractC12018j1.m19206b(c0281l, (r3 & 1) != 0, EnumC0294k.f958n, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    c11950g = this;
                    if (((Boolean) obj).booleanValue()) {
                        c11950g.f50486t.mo15a();
                    } else {
                        c11950g.f50487u.mo15a();
                    }
                    return C0900B.f3255a;
                }
                c5454u = this.f50481o;
                c0281l2 = (C0281L) this.f50483q;
                AbstractC4759u.m7881Y(obj);
                c11950g = this;
                c0305v = (C0305v) obj;
                if (c0305v != null) {
                    c11950g.f50484r.mo350c(new C10333c(c0305v.f975c));
                    Float f8 = new Float(c5454u.f22110m);
                    InterfaceC5044e interfaceC5044e = c11950g.f50485s;
                    interfaceC5044e.mo3i(c0305v, f8);
                    C11944D c11944d = new C11944D(interfaceC5044e, 1);
                    c11950g.f50483q = null;
                    c11950g.f50481o = null;
                    c11950g.f50482p = 3;
                    obj = AbstractC11956J.m19188h(c0281l2, c0305v.f973a, c11944d, this);
                }
                return C0900B.f3255a;
            }
            c0281l = (C0281L) this.f50483q;
            AbstractC4759u.m7881Y(obj);
        }
        C0281L c0281l3 = c0281l;
        C0305v c0305v2 = (C0305v) obj;
        c5454u = new C5454u();
        long j8 = c0305v2.f973a;
        C0236j c0236j = new C0236j(13, c5454u);
        this.f50483q = c0281l3;
        this.f50481o = c5454u;
        this.f50482p = 2;
        c11950g = this;
        obj = AbstractC11956J.m19182b(c0281l3, j8, c0305v2.f981i, c0236j, c11950g);
        if (obj != enumC2975a) {
            c0281l2 = c0281l3;
            c0305v = (C0305v) obj;
            if (c0305v != null) {
            }
            return C0900B.f3255a;
        }
        return enumC2975a;
    }
}
