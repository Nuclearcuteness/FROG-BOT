package p066H4;

import android.content.Context;
import java.io.InputStream;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p095L.C2770w;
import p100L4.C2877c;
import p100L4.C2889f;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p162T.C4308U2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p432y.C11979V;

/* renamed from: H4.t */
/* loaded from: classes3.dex */
public final class C1467t extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public final /* synthetic */ int f5119q;

    /* renamed from: r */
    public int f5120r;

    /* renamed from: s */
    public /* synthetic */ Object f5121s;

    /* renamed from: t */
    public /* synthetic */ Object f5122t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1467t(int i8, InterfaceC2717d interfaceC2717d, int i9) {
        super(i8, interfaceC2717d);
        this.f5119q = i9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f5119q) {
            case 0:
                C1467t c1467t = new C1467t(3, (InterfaceC2717d) obj3, 0);
                c1467t.f5121s = (Context) obj;
                c1467t.f5122t = (InputStream) obj2;
                return c1467t.mo5p(C0900B.f3255a);
            case 1:
                C1467t c1467t2 = new C1467t(3, (InterfaceC2717d) obj3, 1);
                c1467t2.f5121s = (Context) obj;
                c1467t2.f5122t = (InputStream) obj2;
                return c1467t2.mo5p(C0900B.f3255a);
            default:
                C11979V c11979v = (C11979V) this.f5122t;
                return new C1467t((C2770w) this.f5121s, c11979v, (InterfaceC2717d) obj3).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f5119q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f5120r;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                Context context = (Context) this.f5121s;
                InputStream inputStream = (InputStream) this.f5122t;
                this.f5121s = null;
                this.f5120r = 1;
                Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C1440B(context, inputStream, null), this);
                return m13216H == enumC2975a ? enumC2975a : m13216H;
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f5120r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                Context context2 = (Context) this.f5121s;
                InputStream inputStream2 = (InputStream) this.f5122t;
                C2889f c2889f = C2889f.f10383a;
                this.f5121s = null;
                this.f5120r = 1;
                Object m13216H2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2877c(context2, inputStream2, 4194304L, null), this);
                return m13216H2 == enumC2975a2 ? enumC2975a2 : m13216H2;
            default:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                int i10 = this.f5120r;
                if (i10 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C4308U2 c4308u2 = (C4308U2) ((C2770w) this.f5121s).f9798n;
                    this.f5120r = 1;
                    if (((C11979V) this.f5122t).mo3i(c4308u2, this) == enumC2975a3) {
                        return enumC2975a3;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1467t(C2770w c2770w, C11979V c11979v, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f5119q = 2;
        this.f5121s = c2770w;
        this.f5122t = c11979v;
    }
}
