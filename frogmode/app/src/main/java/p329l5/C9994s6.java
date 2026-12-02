package p329l5;

import android.content.Context;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9037E6;
import p320k5.C9462y6;
import p423w7.C11862s;

/* renamed from: l5.s6 */
/* loaded from: classes3.dex */
public final class C9994s6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42820q;

    /* renamed from: r */
    public final /* synthetic */ Context f42821r;

    /* renamed from: s */
    public final /* synthetic */ C9462y6 f42822s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f42823t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42824u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9994s6(Context context, C9462y6 c9462y6, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42821r = context;
        this.f42822s = c9462y6;
        this.f42823t = interfaceC5122Z;
        this.f42824u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9994s6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9994s6(this.f42821r, this.f42822s, this.f42823t, this.f42824u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42820q;
        InterfaceC5122Z interfaceC5122Z = this.f42824u;
        InterfaceC5122Z interfaceC5122Z2 = this.f42823t;
        try {
            try {
                try {
                    if (i8 == 0) {
                        AbstractC4759u.m7881Y(obj);
                        interfaceC5122Z2.setValue(Boolean.TRUE);
                        interfaceC5122Z.setValue(null);
                        C11862s c11862s = AbstractC9037E6.f37813a;
                        Context context = this.f42821r;
                        C9462y6 c9462y6 = this.f42822s;
                        this.f42820q = 1;
                        if (AbstractC9037E6.m15134c(context, c9462y6, this) == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                } catch (Exception unused) {
                    interfaceC5122Z.setValue("Could not queue this download.");
                }
                return C0900B.f3255a;
            } catch (CancellationException e3) {
                throw e3;
            }
        } finally {
            interfaceC5122Z2.setValue(Boolean.FALSE);
        }
    }
}
