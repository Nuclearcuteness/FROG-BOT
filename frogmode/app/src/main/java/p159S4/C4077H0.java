package p159S4;

import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.AbstractC6201Y;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p039E4.C0800C;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p133P4.C3530u;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p437y4.C12193c0;
import p437y4.C12221l1;

/* renamed from: S4.H0 */
/* loaded from: classes.dex */
public final class C4077H0 extends AbstractC6201Y {

    /* renamed from: b */
    public final C12221l1 f14936b;

    /* renamed from: c */
    public final LinkedHashMap f14937c;

    /* renamed from: d */
    public final C10725c f14938d;

    /* renamed from: e */
    public final C9528m0 f14939e;

    /* renamed from: f */
    public final C9497U f14940f;

    /* renamed from: g */
    public final C9528m0 f14941g;

    /* renamed from: h */
    public final C9497U f14942h;

    /* renamed from: i */
    public Integer f14943i;

    /* renamed from: j */
    public C7636F0 f14944j;

    public C4077H0() {
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        if (c12221l1 == null) {
            AbstractC5444k.m9032l("repository");
            throw null;
        }
        this.f14936b = c12221l1;
        this.f14937c = new LinkedHashMap();
        this.f14938d = new C10725c();
        C9528m0 m15748b = AbstractC9502Z.m15748b(C3530u.f12819a);
        this.f14939e = m15748b;
        this.f14940f = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(Boolean.FALSE);
        this.f14941g = m15748b2;
        this.f14942h = new C9497U(m15748b2);
    }

    /* renamed from: e */
    public static final void m7241e(C4077H0 c4077h0, int i8, Map map) {
        C4148g c4148g;
        C9528m0 c9528m0 = c4077h0.f14939e;
        Object value = c9528m0.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        if (c3531v == null || (c4148g = (C4148g) c3531v.f12820a) == null || c4148g.f15387h != i8) {
            return;
        }
        List<EpisodeItem> list = c4148g.f15381b;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        for (EpisodeItem episodeItem : list) {
            Long l8 = (Long) map.get(Integer.valueOf((int) episodeItem.getNumber()));
            if (l8 == null || episodeItem.getNumber() % 1.0d != 0.0d) {
                l8 = null;
            }
            if (!AbstractC5444k.m9023c(episodeItem.getAiringAt(), l8)) {
                episodeItem = EpisodeItem.copy$default(episodeItem, null, 0.0d, null, null, false, null, null, null, null, false, l8, 1023, null);
            }
            arrayList.add(episodeItem);
        }
        c9528m0.m15773k(null, new C3531v(C4148g.m7332a(c4148g, null, arrayList, null, null, 0, false, null, null, 2045)));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0080 -> B:10:0x0083). Please report as a decompilation issue!!! */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m7242f(C4077H0 c4077h0, int i8, AbstractC3097c abstractC3097c) {
        C4074G0 c4074g0;
        int i9;
        C4148g c4148g;
        Iterator c6897h;
        c4077h0.getClass();
        if (abstractC3097c instanceof C4074G0) {
            c4074g0 = (C4074G0) abstractC3097c;
            int i10 = c4074g0.f14930s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4074g0.f14930s = i10 - Integer.MIN_VALUE;
                Object obj = c4074g0.f14928q;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c4074g0.f14930s;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Object value = c4077h0.f14939e.getValue();
                    C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                    if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null) {
                        c6897h = new C6897h(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(c4148g.m7334c()), new C0800C(i8, 5)));
                        if (c6897h.hasNext()) {
                        }
                    }
                    return null;
                }
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6897h = c4074g0.f14927p;
                AbstractC4759u.m7881Y(obj);
                String str = (String) obj;
                if (str != null) {
                    return str;
                }
                if (c6897h.hasNext()) {
                    int id = ((Media) c6897h.next()).getId();
                    c4074g0.f14927p = c6897h;
                    c4074g0.f14930s = 1;
                    obj = c4077h0.f14936b.m19417V(id, c4074g0);
                    if (obj == obj2) {
                        return obj2;
                    }
                    String str2 = (String) obj;
                    if (str2 != null) {
                    }
                    if (c6897h.hasNext()) {
                    }
                }
                return null;
            }
        }
        c4074g0 = new C4074G0(c4077h0, abstractC3097c);
        Object obj3 = c4074g0.f14928q;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c4074g0.f14930s;
        if (i9 != 0) {
        }
    }

    /* renamed from: g */
    public static final void m7243g(C4077H0 c4077h0, int i8, InterfaceC5044e interfaceC5044e) {
        C4148g c4148g;
        C0911j c0911j;
        C9528m0 c9528m0 = c4077h0.f14939e;
        Object value = c9528m0.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        if (c3531v == null || (c4148g = (C4148g) c3531v.f12820a) == null || c4148g.f15387h != i8 || (c0911j = (C0911j) interfaceC5044e.mo3i(c4148g, c4148g.m7335d())) == null) {
            return;
        }
        Media media = (Media) c0911j.f3268m;
        List list = (List) c0911j.f3269n;
        Media media2 = c4148g.f15380a;
        Media media3 = media2.getId() == i8 ? media : media2;
        List<Media> list2 = c4148g.f15383d;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        for (Media media4 : list2) {
            if (media4.getId() == i8) {
                media4 = media;
            }
            arrayList.add(media4);
        }
        c9528m0.m15773k(null, new C3531v(C4148g.m7332a(c4148g, media3, list, arrayList, null, 0, false, null, null, 2036)));
    }

    /* renamed from: h */
    public final void m7244h(int i8) {
        C4148g c4148g;
        NextAiringEpisode nextAiringEpisode;
        Integer episode;
        C7636F0 c7636f0 = this.f14944j;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        Object value = this.f14939e.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null) {
            Media m7335d = c4148g.m7335d();
            if (m7335d.getId() == i8 && (nextAiringEpisode = m7335d.getNextAiringEpisode()) != null && (episode = nextAiringEpisode.getEpisode()) != null) {
                int intValue = episode.intValue();
                Long airingAt = m7335d.getNextAiringEpisode().getAiringAt();
                if (airingAt != null) {
                    this.f14944j = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4185s0(airingAt.longValue(), this, i8, intValue, null), 3);
                }
            }
        }
    }

    /* renamed from: i */
    public final void m7245i(int i8, Integer num) {
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4203y0(this, i8, null), 3);
        m7244h(i8);
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4197w0(i8, null, this, num), 3);
    }

    /* renamed from: j */
    public final void m7246j(int i8) {
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4200x0(this, i8, null), 3);
    }

    /* renamed from: k */
    public final void m7247k(Media media) {
        if (AbstractC4092M0.m7265d(media)) {
            AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4059B0(media.getId(), null, this, media), 3);
        }
    }

    /* renamed from: l */
    public final void m7248l(int i8, boolean z8) {
        Integer num;
        if (z8 || (num = this.f14943i) == null || num.intValue() != i8 || !(this.f14939e.getValue() instanceof C3531v)) {
            this.f14943i = Integer.valueOf(i8);
            AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4065D0(z8, this, i8, null), 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0053, code lost:
    
        if (r9.m17199d(r0) == r1) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063 A[Catch: all -> 0x0089, TRY_LEAVE, TryCatch #1 {all -> 0x0089, blocks: (B:26:0x0056, B:28:0x0063), top: B:25:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r2v3, types: [q7.a] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7249m(int i8, InterfaceC2717d interfaceC2717d) {
        C4068E0 c4068e0;
        int i9;
        C10725c c10725c;
        InterfaceC10723a interfaceC10723a;
        Object obj;
        LinkedHashMap linkedHashMap;
        Integer num;
        try {
            if (interfaceC2717d instanceof C4068E0) {
                c4068e0 = (C4068E0) interfaceC2717d;
                int i10 = c4068e0.f14913v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c4068e0.f14913v = i10 - Integer.MIN_VALUE;
                    Object obj2 = c4068e0.f14911t;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i9 = c4068e0.f14913v;
                    if (i9 != 0) {
                        AbstractC4759u.m7881Y(obj2);
                        c10725c = this.f14938d;
                        c4068e0.f14908q = c10725c;
                        c4068e0.f14907p = i8;
                        c4068e0.f14913v = 1;
                    } else {
                        if (i9 != 1) {
                            if (i9 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            num = c4068e0.f14910s;
                            linkedHashMap = c4068e0.f14909r;
                            interfaceC10723a = c4068e0.f14908q;
                            try {
                                AbstractC4759u.m7881Y(obj2);
                                obj = (EpisodesResult) obj2;
                                linkedHashMap.put(num, obj);
                                EpisodesResult episodesResult = (EpisodesResult) obj;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                return episodesResult;
                            } catch (Throwable th) {
                                th = th;
                                ((C10725c) interfaceC10723a).m17201f(null);
                                throw th;
                            }
                        }
                        i8 = c4068e0.f14907p;
                        ?? r22 = c4068e0.f14908q;
                        AbstractC4759u.m7881Y(obj2);
                        c10725c = r22;
                    }
                    LinkedHashMap linkedHashMap2 = this.f14937c;
                    Integer num2 = new Integer(i8);
                    obj = linkedHashMap2.get(num2);
                    if (obj == null) {
                        interfaceC10723a = c10725c;
                        EpisodesResult episodesResult2 = (EpisodesResult) obj;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return episodesResult2;
                    }
                    C12221l1 c12221l1 = this.f14936b;
                    c4068e0.f14908q = c10725c;
                    c4068e0.f14909r = linkedHashMap2;
                    c4068e0.f14910s = num2;
                    c4068e0.f14913v = 2;
                    c12221l1.getClass();
                    Object m13230k = AbstractC7635F.m13230k(new C12193c0(c12221l1, i8, null), c4068e0);
                    if (m13230k != enumC2975a) {
                        interfaceC10723a = c10725c;
                        linkedHashMap = linkedHashMap2;
                        obj2 = m13230k;
                        num = num2;
                        obj = (EpisodesResult) obj2;
                        linkedHashMap.put(num, obj);
                        EpisodesResult episodesResult22 = (EpisodesResult) obj;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return episodesResult22;
                    }
                    return enumC2975a;
                }
            }
            LinkedHashMap linkedHashMap22 = this.f14937c;
            Integer num22 = new Integer(i8);
            obj = linkedHashMap22.get(num22);
            if (obj == null) {
            }
        } catch (Throwable th2) {
            th = th2;
            interfaceC10723a = c10725c;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
        c4068e0 = new C4068E0(this, interfaceC2717d);
        Object obj22 = c4068e0.f14911t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c4068e0.f14913v;
        if (i9 != 0) {
        }
    }

    /* renamed from: n */
    public final void m7250n(int i8) {
        C4148g c4148g;
        C9528m0 c9528m0 = this.f14939e;
        Object value = c9528m0.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        if (c3531v == null || (c4148g = (C4148g) c3531v.f12820a) == null || c4148g.f15387h == i8) {
            return;
        }
        Media media = c4148g.f15380a;
        if (i8 != media.getId()) {
            C3531v c3531v2 = new C3531v(C4148g.m7332a(c4148g, null, C1157z.f3959m, null, null, i8, true, null, null, 1149));
            c9528m0.getClass();
            c9528m0.m15773k(null, c3531v2);
            AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C4071F0(c4148g, this, i8, null), 3);
            return;
        }
        C3531v c3531v3 = new C3531v(C4148g.m7332a(c4148g, null, AbstractC4092M0.m7263b(media), null, null, i8, AbstractC4092M0.m7265d(media), null, null, 1149));
        c9528m0.getClass();
        c9528m0.m15773k(null, c3531v3);
        m7245i(i8, media.getIdMal());
        m7247k(media);
        m7246j(i8);
    }
}
