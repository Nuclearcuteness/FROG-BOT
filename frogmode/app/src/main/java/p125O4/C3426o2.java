package p125O4;

import com.anilili.playback.PlaybackService;
import org.chromium.net.CronetEngine;
import p015B6.C0374l;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p245c2.AbstractC6470g;
import p245c2.C6466c;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p367q.ExecutorC10653a;

/* renamed from: O4.o2 */
/* loaded from: classes3.dex */
public final class C3426o2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f12387q;

    /* renamed from: r */
    public final /* synthetic */ PlaybackService f12388r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3426o2(PlaybackService playbackService, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12388r = playbackService;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3426o2 c3426o2 = (C3426o2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3426o2.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3426o2 c3426o2 = new C3426o2(this.f12388r, interfaceC2717d);
        c3426o2.f12387q = obj;
        return c3426o2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:11|12|(2:17|(2:19|20)(2:21|22))|24|25|20) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        p174U3.AbstractC4759u.m7903z(r9);
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f12387q;
        try {
            m7903z = AbstractC6470g.m11212a(this.f12388r.getApplicationContext());
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        PlaybackService playbackService = this.f12388r;
        if (!(m7903z instanceof C0913l)) {
            CronetEngine cronetEngine = (CronetEngine) m7903z;
            if (cronetEngine == null) {
                C3057n0.f11008a.m5415e("PlaybackService Cronet unavailable; keeping default transport");
            } else {
                synchronized (playbackService.f26588y) {
                    try {
                        if (AbstractC7635F.m13242w(interfaceC7631D) && !playbackService.f26589z) {
                            C3367c3 c3367c3 = playbackService.f26571B;
                            if (c3367c3 == null) {
                                AbstractC5444k.m9032l("httpFactory");
                                throw null;
                            }
                            C6466c c6466c = new C6466c(cronetEngine, new ExecutorC10653a(1));
                            c6466c.mo6016i(c3367c3.f12139n);
                            c3367c3.f12138m = c6466c;
                            playbackService.f26570A = new C0374l(9, cronetEngine);
                            C3057n0.f11008a.m5415e("PlaybackService HTTP transport=Cronet provider=" + cronetEngine.getVersionString());
                        }
                        cronetEngine.shutdown();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("PlaybackService Cronet initialization failed", m1988a);
        }
        return C0900B.f3255a;
    }
}
