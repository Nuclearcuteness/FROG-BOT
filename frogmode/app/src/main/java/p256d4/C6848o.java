package p256d4;

import android.content.Context;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.UUID;
import p041E6.C0900B;
import p047F3.ExecutorC1083v;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3489c;
import p159S4.C4066D1;
import p166T3.AbstractC4520u;
import p166T3.C4511l;
import p166T3.C4521v;
import p174U3.AbstractC4738K;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p247c4.C6510s;
import p287h1.C7537k;
import p293h7.InterfaceC7631D;

/* renamed from: d4.o */
/* loaded from: classes3.dex */
public final class C6848o extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f27393q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC4520u f27394r;

    /* renamed from: s */
    public final /* synthetic */ C6510s f27395s;

    /* renamed from: t */
    public final /* synthetic */ C6850q f27396t;

    /* renamed from: u */
    public final /* synthetic */ Context f27397u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6848o(AbstractC4520u abstractC4520u, C6510s c6510s, C6850q c6850q, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27394r = abstractC4520u;
        this.f27395s = c6510s;
        this.f27396t = c6850q;
        this.f27397u = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6848o) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6848o(this.f27394r, this.f27395s, this.f27396t, this.f27397u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002b, code lost:
    
        if (r11 == r0) goto L18;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f27393q;
        AbstractC4520u abstractC4520u = this.f27394r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C7537k mo7572a = abstractC4520u.mo7572a();
            this.f27393q = 1;
            obj = AbstractC4738K.m7829a(mo7572a, abstractC4520u, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return obj;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C4511l c4511l = (C4511l) obj;
        C6510s c6510s = this.f27395s;
        if (c4511l == null) {
            throw new IllegalStateException(AbstractC5147m.m8448s(new StringBuilder("Worker was marked important ("), c6510s.f26276c, ") but did not provide ForegroundInfo"));
        }
        String str = AbstractC6849p.f27398a;
        C4521v.m7575e().m7577a(str, "Updating notification for " + c6510s.f26276c);
        UUID uuid = abstractC4520u.f17473b.f25389a;
        C6850q c6850q = this.f27396t;
        C7537k m6436P = AbstractC3489c.m6436P((ExecutorC1083v) c6850q.f27399a.f26249a, "setForegroundAsync", new C4066D1(c6850q, uuid, c4511l, this.f27397u, 7));
        this.f27393q = 2;
        Object m12088i = AbstractC6773z.m12088i(m6436P, this);
        return m12088i == enumC2975a ? enumC2975a : m12088i;
    }
}
