package p437y4;

import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: y4.m */
/* loaded from: classes3.dex */
public final class C12222m extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f51604q;

    /* renamed from: r */
    public int f51605r;

    /* renamed from: s */
    public final /* synthetic */ C12234q f51606s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12222m(C12234q c12234q, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51606s = c12234q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12222m) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12222m(this.f51606s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51605r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            long currentTimeMillis = System.currentTimeMillis();
            Set set = C12234q.f51674g;
            InterfaceC7641I interfaceC7641I = (InterfaceC7641I) this.f51606s.f51678d.getValue();
            this.f51604q = currentTimeMillis;
            this.f51605r = 1;
            obj = interfaceC7641I.mo13253A(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            j8 = currentTimeMillis;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j8 = this.f51604q;
            AbstractC4759u.m7881Y(obj);
        }
        C12167R1 c12167r1 = new C12167R1((List) obj);
        C3057n0.f11008a.m5415e("TitleSpeller built in " + (System.currentTimeMillis() - j8) + "ms");
        return c12167r1;
    }
}
