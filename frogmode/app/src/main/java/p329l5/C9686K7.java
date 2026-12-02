package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.time.format.DateTimeFormatter;
import p320k5.AbstractC9053G4;
import p320k5.C9181U7;

/* renamed from: l5.K7 */
/* loaded from: classes3.dex */
public final class C9686K7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40920q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f40921r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f40922s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9686K7(C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40921r = c9181u7;
        this.f40922s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9686K7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9686K7(this.f40921r, this.f40922s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40920q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f40920q = 1;
            if (AbstractC7635F.m13231l(300L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        DateTimeFormatter dateTimeFormatter = AbstractC9802X7.f41586a;
        InterfaceC5122Z interfaceC5122Z = this.f40922s;
        String str = AbstractC9053G4.m15184o((String) interfaceC5122Z.getValue()) ? "" : (String) interfaceC5122Z.getValue();
        C9181U7 c9181u7 = this.f40921r;
        if (!AbstractC5444k.m9023c(c9181u7.m15314k(), str)) {
            c9181u7.m15326w(str);
        }
        return C0900B.f3255a;
    }
}
