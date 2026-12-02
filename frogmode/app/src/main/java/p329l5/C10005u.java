package p329l5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9277f;
import p320k5.C9278f0;

/* renamed from: l5.u */
/* loaded from: classes3.dex */
public final class C10005u extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42889q;

    /* renamed from: r */
    public final /* synthetic */ boolean f42890r;

    /* renamed from: s */
    public final /* synthetic */ C9132P2 f42891s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f42892t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42893u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f42894v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10005u(boolean z8, C9132P2 c9132p2, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42890r = z8;
        this.f42891s = c9132p2;
        this.f42892t = c5130d0;
        this.f42893u = interfaceC5122Z;
        this.f42894v = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10005u) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10005u(this.f42890r, this.f42891s, this.f42892t, this.f42893u, this.f42894v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42889q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f42893u;
        InterfaceC5122Z interfaceC5122Z2 = this.f42894v;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            String message = e8.getMessage();
            if (message == null) {
                message = "This post could not be loaded.";
            }
            interfaceC5122Z2.setValue(message);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f42890r) {
                C5130d0 c5130d0 = this.f42892t;
                if (c5130d0.m8389f() != 0 || ((C9277f) interfaceC5122Z.getValue()) == null) {
                    interfaceC5122Z2.setValue(null);
                    C9278f0 c9278f0 = C9278f0.f39110a;
                    C9132P2 c9132p2 = this.f42891s;
                    boolean z8 = c5130d0.m8389f() > 0;
                    this.f42889q = 1;
                    obj = c9278f0.m15438A(c9132p2, z8, this);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        C9277f c9277f = (C9277f) obj;
        interfaceC5122Z.setValue(c9277f);
        if (c9277f.f39106a.isEmpty() && c9277f.f39107b.isEmpty()) {
            interfaceC5122Z2.setValue("This post contains no supported media.");
            return c0900b;
        }
        return c0900b;
    }
}
