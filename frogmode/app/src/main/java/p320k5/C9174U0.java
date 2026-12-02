package p320k5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p288h2.C7541b;
import p293h7.InterfaceC7631D;

/* renamed from: k5.U0 */
/* loaded from: classes3.dex */
public final class C9174U0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38588q;

    /* renamed from: r */
    public final /* synthetic */ C9217Y7 f38589r;

    /* renamed from: s */
    public final /* synthetic */ C7541b f38590s;

    /* renamed from: t */
    public final /* synthetic */ String f38591t;

    /* renamed from: u */
    public final /* synthetic */ C9165T0 f38592u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9174U0(C9217Y7 c9217y7, C7541b c7541b, String str, C9165T0 c9165t0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38589r = c9217y7;
        this.f38590s = c7541b;
        this.f38591t = str;
        this.f38592u = c9165t0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9174U0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9174U0(this.f38589r, this.f38590s, this.f38591t, this.f38592u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9190V7 c9190v7;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38588q;
        String str = this.f38591t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C9217Y7 c9217y7 = this.f38589r;
                String str2 = (String) this.f38590s.f31039m;
                Integer num = new Integer(this.f38592u.f38545a);
                this.f38588q = 1;
                obj = c9217y7.mo358l(str2, str, num, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            c9190v7 = (C9190V7) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            c9190v7 = null;
        }
        return new C0911j(str, c9190v7);
    }
}
