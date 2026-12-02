package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p304j$.time.format.DateTimeFormatter;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;
import p320k5.EnumC9257d;
import p320k5.EnumC9348m0;

/* renamed from: l5.L7 */
/* loaded from: classes3.dex */
public final class C9695L7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40948q;

    /* renamed from: r */
    public final /* synthetic */ String f40949r;

    /* renamed from: s */
    public final /* synthetic */ C9181U7 f40950s;

    /* renamed from: t */
    public final /* synthetic */ String f40951t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f40952u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9695L7(String str, C9181U7 c9181u7, String str2, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40949r = str;
        this.f40950s = c9181u7;
        this.f40951t = str2;
        this.f40952u = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9695L7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9695L7(this.f40949r, this.f40950s, this.f40951t, this.f40952u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40948q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            String obj2 = AbstractC7049p.m12333E1(this.f40949r).toString();
            C9181U7 c9181u7 = this.f40950s;
            EnumC9348m0 m15309f = c9181u7.m15309f();
            EnumC9062H4 enumC9062H4 = EnumC9062H4.f37942w;
            EnumC9062H4 enumC9062H42 = c9181u7.f38639a;
            if (enumC9062H42 != enumC9062H4) {
                m15309f = null;
            }
            EnumC9257d m15308e = c9181u7.m15308e();
            if (enumC9062H42 != enumC9062H4) {
                m15308e = null;
            }
            DateTimeFormatter dateTimeFormatter = AbstractC9802X7.f41586a;
            boolean z8 = this.f40952u.m8389f() > 0;
            this.f40948q = 1;
            if (c9181u7.f38640b.m15354x(obj2, this.f40951t, m15309f, m15308e, z8, this) == enumC2975a) {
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
