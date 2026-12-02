package p437y4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: y4.M */
/* loaded from: classes3.dex */
public final class C12151M extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f51256q;

    /* renamed from: r */
    public int f51257r;

    /* renamed from: s */
    public /* synthetic */ Object f51258s;

    /* renamed from: t */
    public final /* synthetic */ C12221l1 f51259t;

    /* renamed from: u */
    public final /* synthetic */ int f51260u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12151M(C12221l1 c12221l1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51259t = c12221l1;
        this.f51260u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12151M) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12151M c12151m = new C12151M(this.f51259t, this.f51260u, interfaceC2717d);
        c12151m.f51258s = obj;
        return c12151m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0059, code lost:
    
        if (r15 == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00e4 A[LOOP:0: B:8:0x00de->B:10:0x00e4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0116 A[LOOP:1: B:13:0x0110->B:15:0x0116, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1 A[LOOP:3: B:33:0x009b->B:35:0x00a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /* JADX WARN: Type inference failed for: r2v13, types: [h7.I] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        C12151M c12151m;
        Media media;
        C7643J c7643j;
        Collection collection;
        int size;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51257r;
        int i9 = 0;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f51258s;
            this.f51258s = interfaceC7631D;
            this.f51257r = 1;
            c12151m = this;
            obj = C12221l1.m19395f(this.f51259t, this.f51260u, false, null, c12151m, 6);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    collection = (Collection) this.f51256q;
                    media = (Media) this.f51258s;
                    AbstractC4759u.m7881Y(obj);
                    Iterable<String> iterable = (Iterable) obj;
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                    for (String str : iterable) {
                        arrayList.add(new C12186a(str, str, "TheTVDB"));
                    }
                    ArrayList m2317c1 = AbstractC1147p.m2317c1(collection, arrayList);
                    List<String> m2347j0 = AbstractC1148q.m2347j0(media.getBannerImage());
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2347j0, 10));
                    for (String str2 : m2347j0) {
                        arrayList2.add(new C12186a(str2, str2, "AniList banner"));
                    }
                    ArrayList m2317c12 = AbstractC1147p.m2317c1(m2317c1, arrayList2);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    size = m2317c12.size();
                    while (i9 < size) {
                        Object obj2 = m2317c12.get(i9);
                        i9++;
                        if (hashSet.add(((C12186a) obj2).f51427a)) {
                            arrayList3.add(obj2);
                        }
                    }
                    return arrayList3;
                }
                ?? r22 = (InterfaceC7641I) this.f51256q;
                Media media2 = (Media) this.f51258s;
                AbstractC4759u.m7881Y(obj);
                c7643j = r22;
                media = media2;
                c12151m = this;
                Iterable<String> iterable2 = (Iterable) obj;
                ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(iterable2, 10));
                for (String str3 : iterable2) {
                    C7047n c7047n = AbstractC12248u1.f51752a;
                    AbstractC5444k.m9028h(str3, "url");
                    arrayList4.add(new C12186a(str3, AbstractC7056w.m12388F0(str3, "/t/p/w1280/", "/t/p/w300/", false), "TMDB"));
                }
                c12151m.f51258s = media;
                c12151m.f51256q = arrayList4;
                c12151m.f51257r = 3;
                obj = c7643j.mo13253A(this);
                if (obj != enumC2975a) {
                    collection = arrayList4;
                    Iterable<String> iterable3 = (Iterable) obj;
                    ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(iterable3, 10));
                    while (r15.hasNext()) {
                    }
                    ArrayList m2317c13 = AbstractC1147p.m2317c1(collection, arrayList5);
                    List<String> m2347j02 = AbstractC1148q.m2347j0(media.getBannerImage());
                    ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(m2347j02, 10));
                    while (r1.hasNext()) {
                    }
                    ArrayList m2317c122 = AbstractC1147p.m2317c1(m2317c13, arrayList22);
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList32 = new ArrayList();
                    size = m2317c122.size();
                    while (i9 < size) {
                    }
                    return arrayList32;
                }
                return enumC2975a;
            }
            interfaceC7631D = (InterfaceC7631D) this.f51258s;
            AbstractC4759u.m7881Y(obj);
            c12151m = this;
        }
        Media media3 = (Media) obj;
        if (media3 == null) {
            return C1157z.f3959m;
        }
        C12221l1 c12221l1 = c12151m.f51259t;
        int i10 = c12151m.f51260u;
        C7643J m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C12145K(i10, null, media3, c12221l1), 3);
        C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C12148L(c12221l1, i10, null), 3);
        c12151m.f51258s = media3;
        c12151m.f51256q = m13224e2;
        c12151m.f51257r = 2;
        Object m13329C = m13224e.m13329C(this);
        if (m13329C != enumC2975a) {
            media = media3;
            obj = m13329C;
            c7643j = m13224e2;
            Iterable<String> iterable22 = (Iterable) obj;
            ArrayList arrayList42 = new ArrayList(AbstractC1149r.m2354q0(iterable22, 10));
            while (r15.hasNext()) {
            }
            c12151m.f51258s = media;
            c12151m.f51256q = arrayList42;
            c12151m.f51257r = 3;
            obj = c7643j.mo13253A(this);
            if (obj != enumC2975a) {
            }
        }
        return enumC2975a;
    }
}
