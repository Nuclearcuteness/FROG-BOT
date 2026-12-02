package p407v;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.C8944b;
import p313j7.C8954l;
import p313j7.InterfaceC8951i;

/* renamed from: v.f */
/* loaded from: classes.dex */
public final class C11369f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C8944b f48252q;

    /* renamed from: r */
    public int f48253r;

    /* renamed from: s */
    public /* synthetic */ Object f48254s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC8951i f48255t;

    /* renamed from: u */
    public final /* synthetic */ C11363c f48256u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f48257v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f48258w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11369f(InterfaceC8951i interfaceC8951i, C11363c c11363c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f48255t = interfaceC8951i;
        this.f48256u = c11363c;
        this.f48257v = interfaceC5122Z;
        this.f48258w = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11369f) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11369f c11369f = new C11369f(this.f48255t, this.f48256u, this.f48257v, this.f48258w, interfaceC2717d);
        c11369f.f48254s = obj;
        return c11369f;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:5:0x0036). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C8944b it;
        InterfaceC7631D interfaceC7631D;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f48253r;
        InterfaceC8951i interfaceC8951i = this.f48255t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f48254s;
            it = interfaceC8951i.iterator();
            interfaceC7631D = interfaceC7631D2;
            this.f48254s = interfaceC7631D;
            this.f48252q = it;
            this.f48253r = 1;
            obj = it.m14912b(this);
            if (obj == enumC2975a) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f48252q;
            interfaceC7631D = (InterfaceC7631D) this.f48254s;
            AbstractC4759u.m7881Y(obj);
            if (((Boolean) obj).booleanValue()) {
                Object m14913c = it.m14913c();
                Object m14951a = C8954l.m14951a(interfaceC8951i.mo14940p());
                Object obj2 = m14951a == null ? m14913c : m14951a;
                AbstractC7635F.m13243x(interfaceC7631D, null, null, new C11367e(obj2, this.f48256u, this.f48257v, this.f48258w, null), 3);
                this.f48254s = interfaceC7631D;
                this.f48252q = it;
                this.f48253r = 1;
                obj = it.m14912b(this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                if (((Boolean) obj).booleanValue()) {
                    return C0900B.f3255a;
                }
            }
        }
    }
}
