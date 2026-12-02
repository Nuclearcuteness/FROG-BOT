package p420w4;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalTime;
import p304j$.time.format.DateTimeFormatter;

/* renamed from: w4.L */
/* loaded from: classes3.dex */
public final class C11779L extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49926q;

    /* renamed from: r */
    public final /* synthetic */ DateTimeFormatter f49927r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f49928s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11779L(DateTimeFormatter dateTimeFormatter, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49927r = dateTimeFormatter;
        this.f49928s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C11779L) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11779L(this.f49927r, this.f49928s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49926q;
        if (i8 != 0 && i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        do {
            String format = LocalTime.now().format(this.f49927r);
            List list = AbstractC11802e0.f50029a;
            this.f49928s.setValue(format);
            this.f49926q = 1;
        } while (AbstractC7635F.m13231l(30000L, this) != enumC2975a);
        return enumC2975a;
    }
}
