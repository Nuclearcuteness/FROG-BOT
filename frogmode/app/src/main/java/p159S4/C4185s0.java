package p159S4;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5439f;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;

/* renamed from: S4.s0 */
/* loaded from: classes3.dex */
public final class C4185s0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15650q;

    /* renamed from: r */
    public /* synthetic */ Object f15651r;

    /* renamed from: s */
    public final /* synthetic */ long f15652s;

    /* renamed from: t */
    public final /* synthetic */ C4077H0 f15653t;

    /* renamed from: u */
    public final /* synthetic */ int f15654u;

    /* renamed from: v */
    public final /* synthetic */ int f15655v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4185s0(long j8, C4077H0 c4077h0, int i8, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15652s = j8;
        this.f15653t = c4077h0;
        this.f15654u = i8;
        this.f15655v = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4185s0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4185s0 c4185s0 = new C4185s0(this.f15652s, this.f15653t, this.f15654u, this.f15655v, interfaceC2717d);
        c4185s0.f15651r = obj;
        return c4185s0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00be, code lost:
    
        if (r2.mo13201F(r19) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00c0, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a9, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r5 + r3, r19) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r5, r19) == r1) goto L27;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        long j8;
        InterfaceC7692l0 m13243x;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15650q;
        final int i9 = this.f15655v;
        C4077H0 c4077h0 = this.f15653t;
        final long j9 = this.f15652s;
        final int i10 = this.f15654u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f15651r;
            j8 = 0;
            long j10 = 1000;
            long currentTimeMillis = (j9 - (System.currentTimeMillis() / j10)) * j10;
            long j11 = currentTimeMillis < 0 ? 0L : currentTimeMillis;
            this.f15651r = interfaceC7631D;
            this.f15650q = 1;
        } else if (i8 == 1) {
            interfaceC7631D = (InterfaceC7631D) this.f15651r;
            AbstractC4759u.m7881Y(obj);
            j8 = 0;
        } else {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                c4077h0.m7244h(i10);
                return C0900B.f3255a;
            }
            m13243x = (InterfaceC7692l0) this.f15651r;
            AbstractC4759u.m7881Y(obj);
            C4077H0.m7243g(c4077h0, i10, new InterfaceC5044e() { // from class: S4.p0
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    Long airingAt;
                    Media media = (Media) obj3;
                    List<EpisodeItem> list = ((C4148g) obj2).f15381b;
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                    for (EpisodeItem episodeItem : list) {
                        if (episodeItem.getNumber() == i9 && (airingAt = episodeItem.getAiringAt()) != null && airingAt.longValue() == j9) {
                            episodeItem = EpisodeItem.copy$default(episodeItem, null, 0.0d, null, null, false, null, null, null, null, false, null, 1023, null);
                        }
                        arrayList.add(episodeItem);
                    }
                    return new C0911j(media, arrayList);
                }
            });
            this.f15651r = null;
            this.f15650q = 3;
        }
        C4077H0.m7243g(c4077h0, i10, new InterfaceC5044e() { // from class: S4.o0
            @Override // p186V6.InterfaceC5044e
            /* renamed from: i */
            public final Object mo3i(Object obj2, Object obj3) {
                Integer episode;
                ArrayList arrayList;
                C4148g c4148g = (C4148g) obj2;
                Media media = (Media) obj3;
                NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
                if (nextAiringEpisode == null || (episode = nextAiringEpisode.getEpisode()) == null) {
                    return null;
                }
                int intValue = episode.intValue();
                int i11 = i9;
                if (intValue != i11) {
                    return null;
                }
                List list = c4148g.f15381b;
                List<EpisodeItem> list2 = list;
                boolean z8 = list2 instanceof Collection;
                long j12 = j9;
                if (!z8 || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        double d8 = i11;
                        if (((EpisodeItem) it.next()).getNumber() == d8) {
                            arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                            for (EpisodeItem episodeItem : list2) {
                                if (episodeItem.getNumber() == d8) {
                                    episodeItem = EpisodeItem.copy$default(episodeItem, null, 0.0d, null, null, false, null, null, null, null, false, Long.valueOf(j12), 1023, null);
                                }
                                arrayList.add(episodeItem);
                            }
                            return new C0911j(Media.copy$default(media, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, new NextAiringEpisode(Integer.valueOf(i11 + 1), (Long) null, (Long) null, 6, (AbstractC5439f) null), null, null, null, null, null, 132120575, null), arrayList);
                        }
                    }
                }
                double d9 = i11;
                arrayList = AbstractC1147p.m2318d1(list, new EpisodeItem(AbstractC4092M0.m7264c(d9, i10), d9, (String) null, (String) null, false, (String) null, (String) null, (Integer) null, (Double) null, false, Long.valueOf(j12), 992, (AbstractC5439f) null));
                return new C0911j(Media.copy$default(media, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, new NextAiringEpisode(Integer.valueOf(i11 + 1), (Long) null, (Long) null, 6, (AbstractC5439f) null), null, null, null, null, null, 132120575, null), arrayList);
            }
        });
        C3057n0.f11008a.m5415e("Detail episode aired anilistId=" + i10 + " episode=" + i9);
        m13243x = AbstractC7635F.m13243x(interfaceC7631D, null, null, new C4182r0(i9, c4077h0, i10, null), 3);
        long j12 = (long) 1000;
        long currentTimeMillis2 = ((EpisodeMetadataKt.EPISODE_WATCHABLE_AFTER_SEC + j9) - (System.currentTimeMillis() / j12)) * j12;
        if (currentTimeMillis2 < j8) {
            currentTimeMillis2 = j8;
        }
        this.f15651r = m13243x;
        this.f15650q = 2;
    }
}
