package p091K4;

import com.anilili.data.model.EpisodeMetadata;
import com.anilili.data.model.Media;
import java.util.List;
import p013B4.C0340b;
import p013B4.C0358t;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p414v7.C11588d;

/* renamed from: K4.Bb */
/* loaded from: classes.dex */
public final class C2019Bb extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7310q;

    /* renamed from: r */
    public /* synthetic */ Object f7311r;

    /* renamed from: s */
    public final /* synthetic */ C2075Fb f7312s;

    /* renamed from: t */
    public final /* synthetic */ Media f7313t;

    /* renamed from: u */
    public final /* synthetic */ C2516lc f7314u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2019Bb(C2075Fb c2075Fb, Media media, C2516lc c2516lc, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7312s = c2075Fb;
        this.f7313t = media;
        this.f7314u = c2516lc;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2019Bb) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2019Bb c2019Bb = new C2019Bb(this.f7312s, this.f7313t, this.f7314u, interfaceC2717d);
        c2019Bb.f7311r = obj;
        return c2019Bb;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Media media;
        Object m7903z;
        Throwable m1988a;
        Object m857f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7310q;
        Media media2 = this.f7313t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C2075Fb c2075Fb = this.f7312s;
                C2516lc c2516lc = this.f7314u;
                C0358t c0358t = c2075Fb.f7549c;
                String str = "tmdbeps:v2:" + media2.getId();
                C11588d m16108K = AbstractC10108l.m16108K(EpisodeMetadata.Companion.serializer());
                C2005Ab c2005Ab = new C2005Ab(c2075Fb, media2, c2516lc, null, 0);
                media = media2;
                try {
                    this.f7310q = 1;
                    m857f = c0358t.m857f(str, m16108K, 21600000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c2005Ab, this);
                    if (m857f == enumC2975a) {
                        return enumC2975a;
                    }
                } catch (Throwable th) {
                    th = th;
                    m7903z = AbstractC4759u.m7903z(th);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    if (!(m7903z instanceof C0913l)) {
                    }
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m857f = obj;
                media = media2;
            }
            m7903z = (List) m857f;
        } catch (Throwable th2) {
            th = th2;
            media = media2;
        }
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC10303E.m16440D("TMDB episodes failed id=", media.getId(), C3057n0.f11008a, m1988a);
        }
        return !(m7903z instanceof C0913l) ? C1157z.f3959m : m7903z;
    }
}
