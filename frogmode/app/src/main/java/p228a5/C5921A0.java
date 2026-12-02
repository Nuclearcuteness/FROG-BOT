package p228a5;

import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.C7628B0;
import p293h7.InterfaceC7631D;
import p446z4.EnumC12436d;

/* renamed from: a5.A0 */
/* loaded from: classes3.dex */
public final class C5921A0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f23376q;

    /* renamed from: r */
    public final /* synthetic */ C5949O0 f23377r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f23378s;

    /* renamed from: t */
    public final /* synthetic */ EnumC12436d f23379t;

    /* renamed from: u */
    public final /* synthetic */ Context f23380u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f23381v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5921A0(C5949O0 c5949o0, InterfaceC5040a interfaceC5040a, EnumC12436d enumC12436d, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23377r = c5949o0;
        this.f23378s = interfaceC5040a;
        this.f23379t = enumC12436d;
        this.f23380u = context;
        this.f23381v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5921A0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5921A0(this.f23377r, this.f23378s, this.f23379t, this.f23380u, this.f23381v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f23376q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C7628B0 c7628b0 = C7628B0.f31440n;
            C6023z0 c6023z0 = new C6023z0(this.f23377r, this.f23378s, this.f23379t, this.f23380u, null);
            this.f23376q = 1;
            if (AbstractC7635F.m13216H(c7628b0, c6023z0, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        InterfaceC5122Z interfaceC5122Z = this.f23381v;
        List list = AbstractC5927D0.f23408a;
        interfaceC5122Z.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
