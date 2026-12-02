package p159S4;

import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: S4.r0 */
/* loaded from: classes3.dex */
public final class C4182r0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15631q;

    /* renamed from: r */
    public /* synthetic */ Object f15632r;

    /* renamed from: s */
    public final /* synthetic */ int f15633s;

    /* renamed from: t */
    public final /* synthetic */ C4077H0 f15634t;

    /* renamed from: u */
    public final /* synthetic */ int f15635u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4182r0(int i8, C4077H0 c4077h0, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15633s = i8;
        this.f15634t = c4077h0;
        this.f15635u = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4182r0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4182r0 c4182r0 = new C4182r0(this.f15633s, this.f15634t, this.f15635u, interfaceC2717d);
        c4182r0.f15632r = obj;
        return c4182r0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(1:(1:(6:8|9|10|11|12|(6:17|(1:19)|20|(4:22|(1:30)(1:26)|27|(1:29))|31|32)(1:16))(2:5|6))(1:40))(2:52|(2:54|48))|41|42|43|44|45|46|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0054, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0055, code lost:
    
        r12 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x004e, code lost:
    
        if (r12 == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0057, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0058, code lost:
    
        r9 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C4182r0 c4182r0;
        Object m7903z;
        Throwable m1988a;
        Media media;
        Integer episode;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15631q;
        C4077H0 c4077h0 = this.f15634t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f15632r = (InterfaceC7631D) this.f15632r;
            this.f15631q = 1;
            if (AbstractC7635F.m13231l(300000L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    AbstractC4759u.m7881Y(obj);
                    c4182r0 = this;
                    m7903z = (Media) obj;
                } catch (Throwable th) {
                    Throwable th2 = th;
                    c4182r0 = this;
                    m7903z = AbstractC4759u.m7903z(th2);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a == null) {
                    }
                    media = (Media) (m7903z instanceof C0913l ? null : m7903z);
                    if (media != null) {
                    }
                    return C0900B.f3255a;
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null && (m1988a instanceof CancellationException)) {
                    throw m1988a;
                }
                media = (Media) (m7903z instanceof C0913l ? null : m7903z);
                if (media != null) {
                    NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
                    if (((nextAiringEpisode == null || (episode = nextAiringEpisode.getEpisode()) == null) ? Integer.MAX_VALUE : episode.intValue()) > c4182r0.f15633s) {
                        C4077H0.m7243g(c4077h0, c4182r0.f15635u, new C4179q0(media));
                    }
                }
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        int i9 = this.f15635u;
        C12221l1 c12221l1 = c4077h0.f14936b;
        this.f15632r = null;
        this.f15631q = 2;
        c4182r0 = this;
        obj = C12221l1.m19395f(c12221l1, i9, false, null, c4182r0, 6);
    }
}
