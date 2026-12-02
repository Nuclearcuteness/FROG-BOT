package p329l5;

import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9326j8;
import p320k5.C9117N5;
import p320k5.C9276e8;

/* renamed from: l5.y2 */
/* loaded from: classes3.dex */
public final class C10044y2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43102q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f43103r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f43104s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f43105t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10044y2(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43103r = interfaceC5122Z;
        this.f43104s = interfaceC5122Z2;
        this.f43105t = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10044y2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10044y2(this.f43103r, this.f43104s, this.f43105t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43102q;
        InterfaceC5122Z interfaceC5122Z = this.f43105t;
        InterfaceC5122Z interfaceC5122Z2 = this.f43104s;
        InterfaceC5122Z interfaceC5122Z3 = this.f43103r;
        try {
            try {
                try {
                    if (i8 == 0) {
                        AbstractC4759u.m7881Y(obj);
                        List list = AbstractC9761T2.f41287a;
                        interfaceC5122Z3.setValue(Boolean.TRUE);
                        interfaceC5122Z2.setValue(null);
                        String str = (String) interfaceC5122Z.getValue();
                        this.f43102q = 1;
                        obj = AbstractC9326j8.m15536a(str, this);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    String m15265a = C9117N5.f38291a.m15265a((C9276e8) obj);
                    String str2 = m15265a == null ? "Add-on added to Frog-Source." : m15265a;
                    List list2 = AbstractC9761T2.f41287a;
                    interfaceC5122Z2.setValue(str2);
                    if (m15265a == null) {
                        interfaceC5122Z.setValue("");
                    }
                } catch (CancellationException e3) {
                    throw e3;
                }
            } catch (IllegalArgumentException e8) {
                String message = e8.getMessage();
                if (message == null) {
                    message = "Could not use this add-on.";
                }
                List list3 = AbstractC9761T2.f41287a;
                interfaceC5122Z2.setValue(message);
            } catch (Exception unused) {
                List list4 = AbstractC9761T2.f41287a;
                interfaceC5122Z2.setValue("Could not check this add-on. Check its link and try again.");
            }
            interfaceC5122Z3.setValue(Boolean.FALSE);
            return C0900B.f3255a;
        } catch (Throwable th) {
            List list5 = AbstractC9761T2.f41287a;
            interfaceC5122Z3.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
