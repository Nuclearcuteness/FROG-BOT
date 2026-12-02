package p000A;

import java.util.ArrayList;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p322k7.C9501Y;

/* renamed from: A.s */
/* loaded from: classes3.dex */
public final class C0018s extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20q;

    /* renamed from: r */
    public final /* synthetic */ C0013n f21r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f22s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0018s(C0013n c0013n, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21r = c0013n;
        this.f22s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0018s) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0018s(this.f21r, this.f22s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        AbstractC4759u.m7881Y(obj);
        ArrayList arrayList = new ArrayList();
        C9501Y c9501y = this.f21r.f16a;
        C0007h c0007h = new C0007h(arrayList, this.f22s, 1);
        this.f20q = 1;
        c9501y.getClass();
        C9501Y.m15730k(c9501y, c0007h, this);
        return enumC2975a;
    }
}
