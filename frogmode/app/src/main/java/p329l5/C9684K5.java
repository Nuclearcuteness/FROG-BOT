package p329l5;

import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9326j8;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;

/* renamed from: l5.K5 */
/* loaded from: classes3.dex */
public final class C9684K5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f40905q;

    /* renamed from: r */
    public int f40906r;

    /* renamed from: s */
    public final /* synthetic */ C9181U7 f40907s;

    /* renamed from: t */
    public final /* synthetic */ int f40908t;

    /* renamed from: u */
    public final /* synthetic */ int f40909u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f40910v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9684K5(C9181U7 c9181u7, int i8, int i9, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40907s = c9181u7;
        this.f40908t = i8;
        this.f40909u = i9;
        this.f40910v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9684K5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9684K5(this.f40907s, this.f40908t, this.f40909u, this.f40910v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40906r;
        InterfaceC5122Z interfaceC5122Z2 = this.f40910v;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                EnumC9062H4 enumC9062H4 = this.f40907s.f38639a;
                int i9 = this.f40908t;
                int i10 = this.f40909u;
                this.f40905q = interfaceC5122Z2;
                this.f40906r = 1;
                obj = AbstractC9326j8.m15537b(enumC9062H4, i9, i10, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                interfaceC5122Z = interfaceC5122Z2;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC5122Z = this.f40905q;
                AbstractC4759u.m7881Y(obj);
            }
            interfaceC5122Z.setValue((List) obj);
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            interfaceC5122Z2.setValue(C1157z.f3959m);
        }
        return C0900B.f3255a;
    }
}
