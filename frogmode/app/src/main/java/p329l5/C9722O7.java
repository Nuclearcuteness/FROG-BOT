package p329l5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p210Y3.C5755l;
import p293h7.InterfaceC7631D;
import p320k5.C9181U7;

/* renamed from: l5.O7 */
/* loaded from: classes3.dex */
public final class C9722O7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41075q;

    /* renamed from: r */
    public final /* synthetic */ boolean f41076r;

    /* renamed from: s */
    public final /* synthetic */ boolean f41077s;

    /* renamed from: t */
    public final /* synthetic */ boolean f41078t;

    /* renamed from: u */
    public final /* synthetic */ String f41079u;

    /* renamed from: v */
    public final /* synthetic */ C9181U7 f41080v;

    /* renamed from: w */
    public final /* synthetic */ List f41081w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9722O7(boolean z8, boolean z9, boolean z10, String str, C9181U7 c9181u7, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41076r = z8;
        this.f41077s = z9;
        this.f41078t = z10;
        this.f41079u = str;
        this.f41080v = c9181u7;
        this.f41081w = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9722O7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9722O7(this.f41076r, this.f41077s, this.f41078t, this.f41079u, this.f41080v, this.f41081w, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if (p322k7.AbstractC9502Z.m15757k(r9, r1, r8) == r0) goto L25;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41075q;
        C0900B c0900b = C0900B.f3255a;
        C9181U7 c9181u7 = this.f41080v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f41076r && this.f41077s && !this.f41078t && this.f41079u == null) {
                C5755l m8581e0 = AbstractC5157r.m8581e0(new C9704M7(0, c9181u7));
                C9713N7 c9713n7 = new C9713N7(this.f41081w, null);
                this.f41075q = 1;
            }
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        this.f41075q = 2;
        return c9181u7.f38640b.m15350r(this) == enumC2975a ? enumC2975a : c0900b;
    }
}
