package p091K4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p357o7.ExecutorC10362d;
import p442z0.AbstractC12295c;

/* renamed from: K4.V2 */
/* loaded from: classes3.dex */
public final class C2287V2 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f8268q;

    /* renamed from: r */
    public int f8269r;

    /* renamed from: s */
    public final /* synthetic */ C2382c4 f8270s;

    /* renamed from: t */
    public final /* synthetic */ Media f8271t;

    /* renamed from: u */
    public final /* synthetic */ int f8272u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2287V2(C2382c4 c2382c4, Media media, int i8, InterfaceC2717d interfaceC2717d, int i9) {
        super(1, interfaceC2717d);
        this.f8268q = i9;
        this.f8270s = c2382c4;
        this.f8271t = media;
        this.f8272u = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f8268q) {
            case 0:
                return new C2287V2(this.f8270s, this.f8271t, this.f8272u, (InterfaceC2717d) obj, 0).mo5p(C0900B.f3255a);
            default:
                return new C2287V2(this.f8270s, this.f8271t, this.f8272u, (InterfaceC2717d) obj, 1).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f8268q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f8269r;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                final Media media = this.f8271t;
                final int i9 = this.f8272u;
                final C2382c4 c2382c4 = this.f8270s;
                final int i10 = 0;
                InterfaceC5040a interfaceC5040a = new InterfaceC5040a() { // from class: K4.U2
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Set linkedHashSet;
                        switch (i10) {
                            case 0:
                                return c2382c4.f8637u.m4679c(media, "sub", i9).getSubtitles();
                            default:
                                C2588r0 c2588r0 = c2382c4.f8631o;
                                c2588r0.getClass();
                                Media media2 = media;
                                AbstractC5444k.m9028h(media2, "media");
                                List m4824c = c2588r0.m4824c(c2588r0.m4827g(media2));
                                if (m4824c.isEmpty()) {
                                    throw new IllegalStateException("AniDB App returned no episode catalog");
                                }
                                List<C2532n0> list = m4824c;
                                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(Integer.valueOf(((C2532n0) it.next()).f9133b));
                                }
                                int i11 = i9;
                                int m8889A = AbstractC5427e.m8889A(i11, arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                for (C2532n0 c2532n0 : list) {
                                    int i12 = c2532n0.f9133b - m8889A;
                                    Integer valueOf = Integer.valueOf(i12);
                                    if (i12 < 1 || (i11 > 0 && i12 > i11)) {
                                        valueOf = null;
                                    }
                                    C0911j c0911j = valueOf != null ? new C0911j(c2532n0, Integer.valueOf(valueOf.intValue())) : null;
                                    if (c0911j != null) {
                                        arrayList2.add(c0911j);
                                    }
                                }
                                if (arrayList2.isEmpty()) {
                                    throw new IllegalStateException("AniDB App episode numbering did not match this series");
                                }
                                List m4828h = c2588r0.m4828h((C2532n0) ((C0911j) AbstractC1147p.m2299K0(arrayList2)).f3268m);
                                boolean isEmpty = m4828h.isEmpty();
                                Set set = C1120B.f3914m;
                                int i13 = 0;
                                if (isEmpty || AbstractC5427e.m8903P("sub", m4828h) != null) {
                                    linkedHashSet = new LinkedHashSet();
                                    int size = arrayList2.size();
                                    int i14 = 0;
                                    while (i14 < size) {
                                        Object obj2 = arrayList2.get(i14);
                                        i14++;
                                        linkedHashSet.add(Integer.valueOf(((Number) ((C0911j) obj2).f3269n).intValue()));
                                    }
                                } else {
                                    linkedHashSet = set;
                                }
                                if (AbstractC5427e.m8903P("dub", m4828h) != null) {
                                    if (arrayList2.size() == 1) {
                                        set = AbstractC12295c.m19518M(((C0911j) AbstractC1147p.m2299K0(arrayList2)).f3269n);
                                    } else if (AbstractC5427e.m8903P("dub", c2588r0.m4828h((C2532n0) ((C0911j) AbstractC1147p.m2307S0(arrayList2)).f3268m)) != null) {
                                        set = new LinkedHashSet();
                                        int size2 = arrayList2.size();
                                        while (i13 < size2) {
                                            Object obj3 = arrayList2.get(i13);
                                            i13++;
                                            set.add(Integer.valueOf(((Number) ((C0911j) obj3).f3269n).intValue()));
                                        }
                                    } else {
                                        int m2344g0 = AbstractC1148q.m2344g0(arrayList2);
                                        int i15 = 0;
                                        while (i13 <= m2344g0) {
                                            int i16 = (i13 + m2344g0) >>> 1;
                                            if (AbstractC5427e.m8903P("dub", c2588r0.m4828h((C2532n0) ((C0911j) arrayList2.get(i16)).f3268m)) != null) {
                                                i13 = i16 + 1;
                                                i15 = i16;
                                            } else {
                                                m2344g0 = i16 - 1;
                                            }
                                        }
                                        List m2326l1 = AbstractC1147p.m2326l1(arrayList2, i15 + 1);
                                        set = new LinkedHashSet();
                                        Iterator it2 = m2326l1.iterator();
                                        while (it2.hasNext()) {
                                            set.add(Integer.valueOf(((Number) ((C0911j) it2.next()).f3269n).intValue()));
                                        }
                                    }
                                }
                                return new C2328Y4(linkedHashSet, set);
                        }
                    }
                };
                this.f8269r = 1;
                Object m13210B = AbstractC7635F.m13210B(executorC10362d, interfaceC5040a, this);
                return m13210B == enumC2975a ? enumC2975a : m13210B;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i11 = this.f8269r;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                final C2382c4 c2382c42 = this.f8270s;
                final Media media2 = this.f8271t;
                final int i12 = this.f8272u;
                final int i13 = 1;
                InterfaceC5040a interfaceC5040a2 = new InterfaceC5040a() { // from class: K4.U2
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        Set linkedHashSet;
                        switch (i13) {
                            case 0:
                                return c2382c42.f8637u.m4679c(media2, "sub", i12).getSubtitles();
                            default:
                                C2588r0 c2588r0 = c2382c42.f8631o;
                                c2588r0.getClass();
                                Media media22 = media2;
                                AbstractC5444k.m9028h(media22, "media");
                                List m4824c = c2588r0.m4824c(c2588r0.m4827g(media22));
                                if (m4824c.isEmpty()) {
                                    throw new IllegalStateException("AniDB App returned no episode catalog");
                                }
                                List<C2532n0> list = m4824c;
                                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(Integer.valueOf(((C2532n0) it.next()).f9133b));
                                }
                                int i112 = i12;
                                int m8889A = AbstractC5427e.m8889A(i112, arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                for (C2532n0 c2532n0 : list) {
                                    int i122 = c2532n0.f9133b - m8889A;
                                    Integer valueOf = Integer.valueOf(i122);
                                    if (i122 < 1 || (i112 > 0 && i122 > i112)) {
                                        valueOf = null;
                                    }
                                    C0911j c0911j = valueOf != null ? new C0911j(c2532n0, Integer.valueOf(valueOf.intValue())) : null;
                                    if (c0911j != null) {
                                        arrayList2.add(c0911j);
                                    }
                                }
                                if (arrayList2.isEmpty()) {
                                    throw new IllegalStateException("AniDB App episode numbering did not match this series");
                                }
                                List m4828h = c2588r0.m4828h((C2532n0) ((C0911j) AbstractC1147p.m2299K0(arrayList2)).f3268m);
                                boolean isEmpty = m4828h.isEmpty();
                                Set set = C1120B.f3914m;
                                int i132 = 0;
                                if (isEmpty || AbstractC5427e.m8903P("sub", m4828h) != null) {
                                    linkedHashSet = new LinkedHashSet();
                                    int size = arrayList2.size();
                                    int i14 = 0;
                                    while (i14 < size) {
                                        Object obj2 = arrayList2.get(i14);
                                        i14++;
                                        linkedHashSet.add(Integer.valueOf(((Number) ((C0911j) obj2).f3269n).intValue()));
                                    }
                                } else {
                                    linkedHashSet = set;
                                }
                                if (AbstractC5427e.m8903P("dub", m4828h) != null) {
                                    if (arrayList2.size() == 1) {
                                        set = AbstractC12295c.m19518M(((C0911j) AbstractC1147p.m2299K0(arrayList2)).f3269n);
                                    } else if (AbstractC5427e.m8903P("dub", c2588r0.m4828h((C2532n0) ((C0911j) AbstractC1147p.m2307S0(arrayList2)).f3268m)) != null) {
                                        set = new LinkedHashSet();
                                        int size2 = arrayList2.size();
                                        while (i132 < size2) {
                                            Object obj3 = arrayList2.get(i132);
                                            i132++;
                                            set.add(Integer.valueOf(((Number) ((C0911j) obj3).f3269n).intValue()));
                                        }
                                    } else {
                                        int m2344g0 = AbstractC1148q.m2344g0(arrayList2);
                                        int i15 = 0;
                                        while (i132 <= m2344g0) {
                                            int i16 = (i132 + m2344g0) >>> 1;
                                            if (AbstractC5427e.m8903P("dub", c2588r0.m4828h((C2532n0) ((C0911j) arrayList2.get(i16)).f3268m)) != null) {
                                                i132 = i16 + 1;
                                                i15 = i16;
                                            } else {
                                                m2344g0 = i16 - 1;
                                            }
                                        }
                                        List m2326l1 = AbstractC1147p.m2326l1(arrayList2, i15 + 1);
                                        set = new LinkedHashSet();
                                        Iterator it2 = m2326l1.iterator();
                                        while (it2.hasNext()) {
                                            set.add(Integer.valueOf(((Number) ((C0911j) it2.next()).f3269n).intValue()));
                                        }
                                    }
                                }
                                return new C2328Y4(linkedHashSet, set);
                        }
                    }
                };
                this.f8269r = 1;
                Object m13210B2 = AbstractC7635F.m13210B(executorC10362d2, interfaceC5040a2, this);
                return m13210B2 == enumC2975a2 ? enumC2975a2 : m13210B2;
        }
    }
}
