package p329l5;

import java.util.Iterator;
import java.util.List;
import p026D.C0488K;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;

/* renamed from: l5.G */
/* loaded from: classes3.dex */
public final class C9642G extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40683q;

    /* renamed from: r */
    public final /* synthetic */ int f40684r;

    /* renamed from: s */
    public final /* synthetic */ C0488K f40685s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f40686t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f40687u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f40688v;

    /* renamed from: w */
    public final /* synthetic */ int f40689w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9642G(int i8, C0488K c0488k, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40684r = i8;
        this.f40685s = c0488k;
        this.f40686t = interfaceC5122Z;
        this.f40687u = interfaceC5122Z2;
        this.f40688v = interfaceC5122Z3;
        this.f40689w = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9642G) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9642G(this.f40684r, this.f40685s, this.f40686t, this.f40687u, this.f40688v, this.f40689w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40683q;
        InterfaceC5122Z interfaceC5122Z = this.f40687u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!((Boolean) this.f40686t.getValue()).booleanValue() && !((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                Iterator it = ((List) this.f40688v.getValue()).iterator();
                int i9 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i9 = -1;
                        break;
                    }
                    if (((C9132P2) it.next()).f38350a == this.f40689w) {
                        break;
                    }
                    i9++;
                }
                if (i9 >= this.f40684r * 2) {
                    this.f40683q = 1;
                    if (C0488K.m1259i(this.f40685s, i9 + 3, this) == enumC2975a) {
                        return enumC2975a;
                    }
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z.setValue(Boolean.TRUE);
        return C0900B.f3255a;
    }
}
