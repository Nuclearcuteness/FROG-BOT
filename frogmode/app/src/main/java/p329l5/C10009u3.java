package p329l5;

import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;

/* renamed from: l5.u3 */
/* loaded from: classes3.dex */
public final class C10009u3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42905q;

    /* renamed from: r */
    public final /* synthetic */ List f42906r;

    /* renamed from: s */
    public final /* synthetic */ C0396I f42907s;

    /* renamed from: t */
    public final /* synthetic */ int f42908t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42909u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10009u3(List list, C0396I c0396i, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42906r = list;
        this.f42907s = c0396i;
        this.f42908t = i8;
        this.f42909u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10009u3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10009u3(this.f42906r, this.f42907s, this.f42908t, this.f42909u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42905q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f42906r.size() > 1 && AbstractC7049p.m12354c1((String) this.f42909u.getValue())) {
                int i9 = this.f42908t - 1;
                if (i9 < 0) {
                    i9 = 0;
                }
                this.f42905q = 1;
                if (C0396I.m958j(i9, this.f42907s, this) == enumC2975a) {
                    return enumC2975a;
                }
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
