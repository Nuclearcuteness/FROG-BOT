package p091K4;

import android.os.SystemClock;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p070I0.C1554K;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;
import p437y4.C12263z1;

/* renamed from: K4.c3 */
/* loaded from: classes3.dex */
public final class C2381c3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5042c f8596A;

    /* renamed from: q */
    public Media f8597q;

    /* renamed from: r */
    public List f8598r;

    /* renamed from: s */
    public int f8599s;

    /* renamed from: t */
    public int f8600t;

    /* renamed from: u */
    public final /* synthetic */ long f8601u;

    /* renamed from: v */
    public final /* synthetic */ Media f8602v;

    /* renamed from: w */
    public final /* synthetic */ C2382c4 f8603w;

    /* renamed from: x */
    public final /* synthetic */ int f8604x;

    /* renamed from: y */
    public final /* synthetic */ List f8605y;

    /* renamed from: z */
    public final /* synthetic */ boolean f8606z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2381c3(long j8, Media media, C2382c4 c2382c4, int i8, List list, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8601u = j8;
        this.f8602v = media;
        this.f8603w = c2382c4;
        this.f8604x = i8;
        this.f8605y = list;
        this.f8606z = z8;
        this.f8596A = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2381c3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2381c3(this.f8601u, this.f8602v, this.f8603w, this.f8604x, this.f8605y, this.f8606z, this.f8596A, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
    
        if (r11.intValue() > 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x005b, code lost:
    
        if (r2 == r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x012e A[RETURN] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m4554I;
        Integer num;
        Object m4543f;
        int i8;
        List list;
        Media media;
        Integer episode;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f8600t;
        C2382c4 c2382c4 = this.f8603w;
        int i10 = this.f8604x;
        int i11 = 1;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f8601u <= 0) {
                throw new IllegalArgumentException("providerTimeoutMs must be positive");
            }
            Media media2 = this.f8602v;
            if (media2 != null) {
                c2382c4.f8626j.put(new Integer(i10), media2);
            }
            this.f8600t = 1;
            Set set = C2382c4.f8607J;
            m4554I = c2382c4.m4554I(i10, this);
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                int i12 = this.f8599s;
                List list2 = this.f8598r;
                Media media3 = this.f8597q;
                AbstractC4759u.m7881Y(obj);
                i8 = i12;
                media = media3;
                list = list2;
                m4543f = obj;
                C2576q2 c2576q2 = (C2576q2) m4543f;
                Map map = c2576q2.f9270a;
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                C2367b3 c2367b3 = new C2367b3(AbstractC1147p.m2324j1(list, new C1554K(7, c2576q2)), list, Collections.newSetFromMap(new ConcurrentHashMap()), c2382c4, this.f8604x, media, concurrentHashMap, new ConcurrentHashMap(), map, this.f8606z, concurrentHashMap2, SystemClock.elapsedRealtime(), this.f8601u, this.f8596A, i8, null);
                this.f8597q = null;
                this.f8598r = null;
                this.f8600t = 3;
                Object m13230k = AbstractC7635F.m13230k(c2367b3, this);
                return m13230k != enumC2975a ? enumC2975a : m13230k;
            }
            AbstractC4759u.m7881Y(obj);
            m4554I = obj;
        }
        Media media4 = (Media) m4554I;
        C12263z1 c12263z1 = C12263z1.f51811a;
        List m19479g = C12263z1.m19479g(media4.getCountryOfOrigin(), this.f8605y);
        NextAiringEpisode nextAiringEpisode = media4.getNextAiringEpisode();
        if (nextAiringEpisode != null && (episode = nextAiringEpisode.getEpisode()) != null) {
            num = new Integer(episode.intValue() - 1);
        }
        num = null;
        if (AbstractC5444k.m9023c(media4.getStatus(), "RELEASING") && num != null) {
            i11 = num.intValue();
        } else if (media4.getEpisodes() == null || media4.getEpisodes().intValue() <= 0) {
            AbstractC5444k.m9023c(media4.getFormat(), "MOVIE");
        } else {
            i11 = media4.getEpisodes().intValue();
        }
        this.f8597q = media4;
        this.f8598r = m19479g;
        this.f8599s = i11;
        this.f8600t = 2;
        m4543f = C2382c4.m4543f(c2382c4, i10, this);
        if (m4543f != enumC2975a) {
            i8 = i11;
            list = m19479g;
            media = media4;
            C2576q2 c2576q22 = (C2576q2) m4543f;
            Map map2 = c2576q22.f9270a;
            ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
            ConcurrentHashMap concurrentHashMap22 = new ConcurrentHashMap();
            C2367b3 c2367b32 = new C2367b3(AbstractC1147p.m2324j1(list, new C1554K(7, c2576q22)), list, Collections.newSetFromMap(new ConcurrentHashMap()), c2382c4, this.f8604x, media, concurrentHashMap3, new ConcurrentHashMap(), map2, this.f8606z, concurrentHashMap22, SystemClock.elapsedRealtime(), this.f8601u, this.f8596A, i8, null);
            this.f8597q = null;
            this.f8598r = null;
            this.f8600t = 3;
            Object m13230k2 = AbstractC7635F.m13230k(c2367b32, this);
            if (m13230k2 != enumC2975a) {
            }
        }
    }
}
