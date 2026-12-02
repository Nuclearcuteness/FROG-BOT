package p329l5;

import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9443w5;

/* renamed from: l5.X5 */
/* loaded from: classes3.dex */
public final class C9800X5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f41578q;

    /* renamed from: r */
    public int f41579r;

    /* renamed from: s */
    public final /* synthetic */ boolean f41580s;

    /* renamed from: t */
    public final /* synthetic */ int f41581t;

    /* renamed from: u */
    public final /* synthetic */ C0911j f41582u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f41583v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9800X5(boolean z8, int i8, C0911j c0911j, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41580s = z8;
        this.f41581t = i8;
        this.f41582u = c0911j;
        this.f41583v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9800X5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9800X5(this.f41580s, this.f41581t, this.f41582u, this.f41583v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41579r;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f41580s) {
                InterfaceC5122Z interfaceC5122Z2 = this.f41583v;
                C9443w5 c9443w5 = C9443w5.f39873a;
                int i9 = this.f41581t % 10000000;
                int intValue = ((Number) this.f41582u.f3268m).intValue();
                this.f41578q = interfaceC5122Z2;
                this.f41579r = 1;
                Object m15678j = c9443w5.m15678j(i9, intValue, this);
                if (m15678j == enumC2975a) {
                    return enumC2975a;
                }
                interfaceC5122Z = interfaceC5122Z2;
                obj = m15678j;
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC5122Z = this.f41578q;
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z.setValue((List) obj);
        return C0900B.f3255a;
    }
}
