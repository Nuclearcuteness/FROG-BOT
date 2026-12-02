package p125O4;

import android.os.SystemClock;
import com.anilili.playback.EpisodeExportWorker;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.C4511l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5456w;
import p195W6.C5457x;

/* renamed from: O4.e1 */
/* loaded from: classes3.dex */
public final class C3375e1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f12187q;

    /* renamed from: r */
    public /* synthetic */ Object f12188r;

    /* renamed from: s */
    public final /* synthetic */ C5457x f12189s;

    /* renamed from: t */
    public final /* synthetic */ C5456w f12190t;

    /* renamed from: u */
    public final /* synthetic */ EpisodeExportWorker f12191u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3375e1(C5457x c5457x, C5456w c5456w, EpisodeExportWorker episodeExportWorker, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12189s = c5457x;
        this.f12190t = c5456w;
        this.f12191u = episodeExportWorker;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3375e1) mo4m((InterfaceC2717d) obj2, (Integer) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3375e1 c3375e1 = new C3375e1(this.f12189s, this.f12190t, this.f12191u, interfaceC2717d);
        c3375e1.f12188r = obj;
        return c3375e1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12187q;
        try {
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Integer num = (Integer) this.f12188r;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            C5457x c5457x = this.f12189s;
            if (!AbstractC5444k.m9023c(num, c5457x.f22113m)) {
                C5456w c5456w = this.f12190t;
                if (elapsedRealtime - c5456w.f22112m >= 3000) {
                    c5457x.f22113m = num;
                    c5456w.f22112m = elapsedRealtime;
                    EpisodeExportWorker episodeExportWorker = this.f12191u;
                    C4511l m11587g = episodeExportWorker.m11587g(num);
                    this.f12187q = 1;
                    if (episodeExportWorker.m10808f(m11587g, this) == enumC2975a) {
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
        return C0900B.f3255a;
    }
}
