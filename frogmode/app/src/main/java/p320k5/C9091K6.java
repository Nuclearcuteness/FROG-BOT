package p320k5;

import android.content.Context;
import android.os.Looper;
import org.chromium.net.UrlRequest;
import p003A2.C0061c;
import p029D2.C0571l;
import p029D2.C0572m;
import p029D2.C0580u;
import p029D2.InterfaceC0556B;
import p029D2.InterfaceC0557C;
import p129P.AbstractC3489c;
import p172U1.InterfaceC4680c0;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p279g2.C7446l;
import p292h6.InterfaceC7618d;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p304j$.util.Objects;
import p335m2.C10132m;
import p335m2.InterfaceC10134o;
import p335m2.RunnableC10124e;
import p344n2.C10287q;
import p395t2.C10983f;
import p396t3.C11008B0;
import p396t3.C11046V;
import p396t3.C11100o1;
import p396t3.C11114t0;
import p396t3.C11118u1;
import p396t3.C11122w;
import p396t3.InterfaceC11005A0;
import p396t3.InterfaceC11072f0;
import p396t3.InterfaceC11079h1;
import p396t3.InterfaceC11111s0;

/* renamed from: k5.K6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9091K6 implements InterfaceC0556B, InterfaceC5627j, InterfaceC10134o, InterfaceC7618d, InterfaceC0557C, InterfaceC5634q, InterfaceC11072f0, InterfaceC11005A0, InterfaceC11079h1 {

    /* renamed from: m */
    public final /* synthetic */ int f38147m;

    public /* synthetic */ C9091K6(int i8) {
        this.f38147m = i8;
    }

    @Override // p335m2.InterfaceC10134o
    /* renamed from: a */
    public void mo15226a() {
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        switch (this.f38147m) {
            case 1:
                ((C10132m) obj).m16248a();
                break;
            case 21:
                ((C11100o1) obj).mo5716j();
                break;
            case 22:
                ((C11100o1) obj).mo5659G();
                break;
            case 23:
                ((C11100o1) obj).mo5743w0();
                break;
            case 24:
                ((C11100o1) obj).mo5660G0();
                break;
            case 25:
                ((C11100o1) obj).mo5668K0();
                break;
            case 26:
                ((C11100o1) obj).mo5687U();
                break;
            case 28:
                ((C11100o1) obj).mo5654D0();
                break;
            default:
                ((C11100o1) obj).mo5652C0();
                break;
        }
    }

    @Override // p292h6.InterfaceC7618d
    public Object apply(Object obj) {
        C10287q c10287q = (C10287q) obj;
        c10287q.m16413c();
        return AbstractC8318Q.m13922p(AbstractC8367u.m13974F(new C0061c(3), c10287q.f43894U.f59b));
    }

    @Override // p029D2.InterfaceC0556B
    /* renamed from: b */
    public C0580u mo1372b(Context context) {
        C0580u c0580u = new C0580u(context);
        C0572m mo1374a = c0580u.mo1374a();
        mo1374a.getClass();
        C0571l c0571l = new C0571l(mo1374a);
        c0571l.mo1399l(new String[]{"en"});
        c0571l.f18593C = true;
        c0580u.mo1380i(new C0572m(c0571l));
        return c0580u;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        ((InterfaceC4680c0) obj).mo6197K(1);
    }

    @Override // p029D2.InterfaceC0557C
    /* renamed from: d */
    public void mo1373d() {
        C0572m c0572m = C10983f.f46656p;
    }

    @Override // p396t3.InterfaceC11005A0
    /* renamed from: e */
    public void mo255e(InterfaceC11111s0 interfaceC11111s0, int i8) {
        switch (this.f38147m) {
            case 16:
                interfaceC11111s0.getClass();
                break;
            case 17:
                interfaceC11111s0.mo15117m(i8);
                break;
            default:
                interfaceC11111s0.getClass();
                break;
        }
    }

    @Override // p396t3.InterfaceC11079h1
    /* renamed from: f */
    public Object mo319f(C11008B0 c11008b0, C11114t0 c11114t0, int i8) {
        switch (this.f38147m) {
            case 19:
                c11008b0.getClass();
                throw new ClassCastException();
            case 20:
                c11008b0.getClass();
                throw new ClassCastException();
            default:
                c11008b0.getClass();
                throw new ClassCastException();
        }
    }

    @Override // p396t3.InterfaceC11072f0
    /* renamed from: j */
    public void mo259j(C11046V c11046v) {
        switch (this.f38147m) {
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                if (c11046v.mo18156v()) {
                    C11122w c11122w = c11046v.f46945a;
                    c11122w.getClass();
                    AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                    c11122w.f47354p.getClass();
                    return;
                }
                return;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                c11046v.f46953i.m9387f(26, new C7446l(3));
                return;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C11122w c11122w2 = c11046v.f46945a;
                Objects.requireNonNull(c11122w2);
                c11122w2.m18388Z0(new RunnableC10124e(7, c11122w2));
                return;
            default:
                throw new ClassCastException();
        }
    }

    public /* synthetic */ C9091K6(int i8, Object obj) {
        this.f38147m = i8;
    }

    public /* synthetic */ C9091K6(int i8, C11118u1 c11118u1) {
        this.f38147m = 12;
    }
}
