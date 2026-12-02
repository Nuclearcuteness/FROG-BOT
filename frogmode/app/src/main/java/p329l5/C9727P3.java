package p329l5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: l5.P3 */
/* loaded from: classes3.dex */
public final class C9727P3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41100q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC3103i f41101r;

    /* renamed from: s */
    public final /* synthetic */ String f41102s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f41103t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f41104u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f41105v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9727P3(InterfaceC5042c interfaceC5042c, String str, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41101r = (AbstractC3103i) interfaceC5042c;
        this.f41102s = str;
        this.f41103t = interfaceC5122Z;
        this.f41104u = interfaceC5122Z2;
        this.f41105v = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9727P3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.c] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9727P3(this.f41101r, this.f41102s, this.f41103t, this.f41104u, this.f41105v, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r6v6, types: [M6.i, V6.c] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41100q;
        InterfaceC5122Z interfaceC5122Z = this.f41103t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC5122Z.setValue(null);
                ?? r62 = this.f41101r;
                this.f41100q = 1;
                if (r62.mo350c(this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            this.f41104u.setValue(null);
            this.f41105v.setValue(null);
            interfaceC5122Z.setValue(this.f41102s);
        }
        return C0900B.f3255a;
    }
}
