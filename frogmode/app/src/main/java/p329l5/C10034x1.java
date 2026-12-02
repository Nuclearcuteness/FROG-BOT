package p329l5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9321j3;
import p320k5.C9466z1;
import p320k5.C9472z7;

/* renamed from: l5.x1 */
/* loaded from: classes3.dex */
public final class C10034x1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f43049q;

    /* renamed from: r */
    public int f43050r;

    /* renamed from: s */
    public final /* synthetic */ C9321j3 f43051s;

    /* renamed from: t */
    public final /* synthetic */ long f43052t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f43053u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f43054v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10034x1(C9321j3 c9321j3, long j8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43051s = c9321j3;
        this.f43052t = j8;
        this.f43053u = interfaceC5122Z;
        this.f43054v = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10034x1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10034x1(this.f43051s, this.f43052t, this.f43053u, this.f43054v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43050r;
        InterfaceC5122Z interfaceC5122Z2 = this.f43053u;
        InterfaceC5122Z interfaceC5122Z3 = this.f43054v;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    C9321j3 c9321j3 = this.f43051s;
                    long j8 = this.f43052t;
                    this.f43049q = interfaceC5122Z2;
                    this.f43050r = 1;
                    obj = c9466z1.m15715i(c9321j3, j8, this);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    interfaceC5122Z = interfaceC5122Z2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC5122Z = this.f43049q;
                    AbstractC4759u.m7881Y(obj);
                }
                interfaceC5122Z.setValue((C9472z7) obj);
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception unused) {
                interfaceC5122Z2.setValue(null);
            }
            return C0900B.f3255a;
        } finally {
            interfaceC5122Z3.setValue(Boolean.FALSE);
        }
    }
}
