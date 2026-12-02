package p273f5;

import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3006C;
import p109M4.C3024U;
import p109M4.C3069t0;
import p109M4.EnumC3025V;
import p109M4.InterfaceC3009E;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p194W5.AbstractC5427e;
import p293h7.InterfaceC7631D;

/* renamed from: f5.X */
/* loaded from: classes3.dex */
public final class C7236X extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29402q;

    /* renamed from: r */
    public final /* synthetic */ Context f29403r;

    /* renamed from: s */
    public final /* synthetic */ C3024U f29404s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f29405t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f29406u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f29407v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f29408w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7236X(Context context, C3024U c3024u, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29403r = context;
        this.f29404s = c3024u;
        this.f29405t = c5136g0;
        this.f29406u = c5136g02;
        this.f29407v = c5136g03;
        this.f29408w = c5136g04;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7236X) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7236X(this.f29403r, this.f29404s, this.f29405t, this.f29406u, this.f29407v, this.f29408w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29402q;
        C5136g0 c5136g0 = this.f29408w;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C3069t0 c3069t0 = C3069t0.f11055a;
                Context context = this.f29403r;
                EnumC3025V enumC3025V = EnumC3025V.f10903n;
                C3024U c3024u = this.f29404s;
                this.f29402q = 1;
                obj = c3069t0.m5427c(context, enumC3025V, c3024u, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            InterfaceC3009E interfaceC3009E = (InterfaceC3009E) obj;
            boolean z8 = interfaceC3009E instanceof C3006C;
            C5136g0 c5136g02 = this.f29406u;
            if (z8) {
                C5136g0 c5136g03 = this.f29405t;
                C3006C c3006c = (C3006C) interfaceC3009E;
                c3006c.getClass();
                String m8910W = AbstractC5427e.m8910W(c3006c);
                List list = AbstractC7277l1.f29576a;
                c5136g03.setValue(m8910W);
                c5136g02.setValue(null);
            } else {
                String mo5297a = interfaceC3009E.mo5297a();
                List list2 = AbstractC7277l1.f29576a;
                c5136g02.setValue(mo5297a);
                this.f29407v.setValue(Boolean.FALSE);
            }
            c5136g0.setValue(Boolean.FALSE);
            return C0900B.f3255a;
        } catch (Throwable th) {
            List list3 = AbstractC7277l1.f29576a;
            c5136g0.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
