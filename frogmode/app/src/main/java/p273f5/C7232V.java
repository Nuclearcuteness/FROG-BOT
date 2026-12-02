package p273f5;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5136g0;
import p293h7.InterfaceC7631D;
import p446z4.C12460x;

/* renamed from: f5.V */
/* loaded from: classes3.dex */
public final class C7232V extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29380q;

    /* renamed from: r */
    public /* synthetic */ Object f29381r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f29382s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f29383t;

    /* renamed from: u */
    public final /* synthetic */ String f29384u;

    /* renamed from: v */
    public final /* synthetic */ String f29385v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f29386w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f29387x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7232V(C5136g0 c5136g0, C5136g0 c5136g02, String str, String str2, C5136g0 c5136g03, C5136g0 c5136g04, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29382s = c5136g0;
        this.f29383t = c5136g02;
        this.f29384u = str;
        this.f29385v = str2;
        this.f29386w = c5136g03;
        this.f29387x = c5136g04;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7232V) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7232V c7232v = new C7232V(this.f29382s, this.f29383t, this.f29384u, this.f29385v, this.f29386w, this.f29387x, interfaceC2717d);
        c7232v.f29381r = obj;
        return c7232v;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29380q;
        C0900B c0900b = C0900B.f3255a;
        String str = this.f29384u;
        C5136g0 c5136g0 = this.f29383t;
        C5136g0 c5136g02 = this.f29382s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                List list = AbstractC7277l1.f29576a;
                c5136g02.setValue(Boolean.TRUE);
                c5136g0.setValue(null);
                String str2 = this.f29385v;
                C12460x c12460x = C12460x.f52493a;
                this.f29380q = 1;
                if (c12460x.m19697d(str, str2, this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = c0900b;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            String m8427F = AbstractC5147m.m8427F("OpenSubtitles connected as ", str);
            List list2 = AbstractC7277l1.f29576a;
            this.f29386w.setValue(m8427F);
            this.f29387x.setValue(Boolean.FALSE);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            String message = m1988a.getMessage();
            if (message == null) {
                message = "OpenSubtitles sign-in failed.";
            }
            List list3 = AbstractC7277l1.f29576a;
            c5136g0.setValue(message);
        }
        List list4 = AbstractC7277l1.f29576a;
        c5136g02.setValue(Boolean.FALSE);
        return c0900b;
    }
}
