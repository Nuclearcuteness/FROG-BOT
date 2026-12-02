package p137Q0;

import java.util.ArrayList;
import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0907f;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p169T7.AbstractC4587d;
import p180V0.C4871t;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p198X0.C5607a;
import p198X0.C5608b;
import p235b1.C6299a;
import p235b1.C6307i;
import p235b1.C6308j;
import p235b1.C6309k;
import p235b1.C6312n;
import p235b1.C6313o;
import p244c1.C6460o;
import p244c1.C6461p;
import p247c4.C6505n;
import p268f0.C7060b;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.C10519a0;
import p359p0.C10548x;
import p442z0.AbstractC12295c;

/* renamed from: Q0.z */
/* loaded from: classes.dex */
public final class C3645z extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f13233n;

    /* renamed from: o */
    public static final C3645z f13221o = new C3645z(2, 0);

    /* renamed from: p */
    public static final C3645z f13222p = new C3645z(2, 1);

    /* renamed from: q */
    public static final C3645z f13223q = new C3645z(2, 2);

    /* renamed from: r */
    public static final C3645z f13224r = new C3645z(2, 3);

    /* renamed from: s */
    public static final C3645z f13225s = new C3645z(2, 4);

    /* renamed from: t */
    public static final C3645z f13226t = new C3645z(2, 5);

    /* renamed from: u */
    public static final C3645z f13227u = new C3645z(2, 6);

    /* renamed from: v */
    public static final C3645z f13228v = new C3645z(2, 7);

    /* renamed from: w */
    public static final C3645z f13229w = new C3645z(2, 8);

    /* renamed from: x */
    public static final C3645z f13230x = new C3645z(2, 9);

    /* renamed from: y */
    public static final C3645z f13231y = new C3645z(2, 10);

    /* renamed from: z */
    public static final C3645z f13232z = new C3645z(2, 11);

    /* renamed from: A */
    public static final C3645z f13211A = new C3645z(2, 12);

    /* renamed from: B */
    public static final C3645z f13212B = new C3645z(2, 13);

    /* renamed from: C */
    public static final C3645z f13213C = new C3645z(2, 14);

    /* renamed from: D */
    public static final C3645z f13214D = new C3645z(2, 15);

    /* renamed from: E */
    public static final C3645z f13215E = new C3645z(2, 16);

    /* renamed from: F */
    public static final C3645z f13216F = new C3645z(2, 17);

    /* renamed from: G */
    public static final C3645z f13217G = new C3645z(2, 18);

    /* renamed from: H */
    public static final C3645z f13218H = new C3645z(2, 19);

    /* renamed from: I */
    public static final C3645z f13219I = new C3645z(2, 20);

    /* renamed from: J */
    public static final C3645z f13220J = new C3645z(2, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3645z(int i8, int i9) {
        super(i8);
        this.f13233n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f13233n) {
            case 0:
                C7060b c7060b = (C7060b) obj;
                C3625f c3625f = (C3625f) obj2;
                String str = c3625f.f13147m;
                C6505n c6505n = AbstractC3607C.f13052a;
                List m6745b = c3625f.m6745b();
                C6505n c6505n2 = AbstractC3607C.f13052a;
                Object m6691a = AbstractC3607C.m6691a(m6745b, c6505n2, c7060b);
                Object obj3 = c3625f.f13149o;
                if (obj3 == null) {
                    obj3 = C1157z.f3959m;
                }
                return AbstractC1148q.m2341d0(str, m6691a, AbstractC3607C.m6691a(obj3, c6505n2, c7060b), AbstractC3607C.m6691a(c3625f.f13150p, c6505n2, c7060b));
            case 1:
                C7060b c7060b2 = (C7060b) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i8 = 0; i8 < size; i8++) {
                    arrayList.add(AbstractC3607C.m6691a((C3623d) list.get(i8), AbstractC3607C.f13053b, c7060b2));
                }
                return arrayList;
            case 2:
                C7060b c7060b3 = (C7060b) obj;
                C3623d c3623d = (C3623d) obj2;
                Object obj4 = c3623d.f13143a;
                EnumC3627h enumC3627h = obj4 instanceof C3640u ? EnumC3627h.f13152m : obj4 instanceof C3608D ? EnumC3627h.f13153n : obj4 instanceof C3619O ? EnumC3627h.f13154o : obj4 instanceof C3618N ? EnumC3627h.f13155p : obj4 instanceof C3631l ? EnumC3627h.f13156q : obj4 instanceof C3630k ? EnumC3627h.f13157r : EnumC3627h.f13158s;
                int ordinal = enumC3627h.ordinal();
                Object obj5 = c3623d.f13143a;
                switch (ordinal) {
                    case 0:
                        AbstractC5444k.m9026f(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        obj5 = AbstractC3607C.m6691a((C3640u) obj5, AbstractC3607C.f13058g, c7060b3);
                        break;
                    case 1:
                        AbstractC5444k.m9026f(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        obj5 = AbstractC3607C.m6691a((C3608D) obj5, AbstractC3607C.f13059h, c7060b3);
                        break;
                    case 2:
                        AbstractC5444k.m9026f(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        obj5 = AbstractC3607C.m6691a((C3619O) obj5, AbstractC3607C.f13054c, c7060b3);
                        break;
                    case 3:
                        AbstractC5444k.m9026f(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        obj5 = AbstractC3607C.m6691a((C3618N) obj5, AbstractC3607C.f13055d, c7060b3);
                        break;
                    case 4:
                        AbstractC5444k.m9026f(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        obj5 = AbstractC3607C.m6691a((C3631l) obj5, AbstractC3607C.f13056e, c7060b3);
                        break;
                    case 5:
                        AbstractC5444k.m9026f(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        obj5 = AbstractC3607C.m6691a((C3630k) obj5, AbstractC3607C.f13057f, c7060b3);
                        break;
                    case 6:
                        C6505n c6505n3 = AbstractC3607C.f13052a;
                        break;
                    default:
                        throw new C0907f();
                }
                return AbstractC1148q.m2341d0(enumC3627h, obj5, Integer.valueOf(c3623d.f13144b), Integer.valueOf(c3623d.f13145c), c3623d.f13146d);
            case 3:
                return Float.valueOf(((C6299a) obj2).f25474a);
            case 4:
                C3630k c3630k = (C3630k) obj2;
                String m6751b = c3630k.m6751b();
                C6505n c6505n4 = AbstractC3607C.f13052a;
                return AbstractC1148q.m2341d0(m6751b, AbstractC3607C.m6691a(c3630k.mo6750a(), AbstractC3607C.f13060i, (C7060b) obj));
            case 5:
                long j8 = ((C10548x) obj2).f44723a;
                return j8 == 16 ? Boolean.FALSE : Integer.valueOf(AbstractC10513V.m16884E(j8));
            case 6:
                return Integer.valueOf(((C4871t) obj2).f19477m);
            case 7:
                C3631l c3631l = (C3631l) obj2;
                String m6752b = c3631l.m6752b();
                C6505n c6505n5 = AbstractC3607C.f13052a;
                return AbstractC1148q.m2341d0(m6752b, AbstractC3607C.m6691a(c3631l.mo6750a(), AbstractC3607C.f13060i, (C7060b) obj));
            case 8:
                C7060b c7060b4 = (C7060b) obj;
                List list2 = ((C5608b) obj2).f22429m;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    arrayList2.add(AbstractC3607C.m6691a((C5607a) list2.get(i9), AbstractC3607C.f13071t, c7060b4));
                }
                return arrayList2;
            case 9:
                return AbstractC4587d.m7656r(((C5607a) obj2).f22427a);
            case 10:
                long j9 = ((C10333c) obj2).f44133a;
                if (C10333c.m16530c(j9, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float valueOf = Float.valueOf(C10333c.m16533f(j9));
                C6505n c6505n6 = AbstractC3607C.f13052a;
                return AbstractC1148q.m2341d0(valueOf, Float.valueOf(C10333c.m16534g(j9)));
            case 11:
                C7060b c7060b5 = (C7060b) obj;
                C3640u c3640u = (C3640u) obj2;
                C6307i c6307i = new C6307i(c3640u.f13195a);
                C6505n c6505n7 = AbstractC3607C.f13052a;
                C6309k c6309k = new C6309k(c3640u.f13196b);
                Object m6691a2 = AbstractC3607C.m6691a(new C6460o(c3640u.f13197c), AbstractC3607C.f13068q, c7060b5);
                C6313o c6313o = C6313o.f25500c;
                return AbstractC1148q.m2341d0(c6307i, c6309k, m6691a2, AbstractC3607C.m6691a(c3640u.f13198d, AbstractC3607C.f13063l, c7060b5));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C7060b c7060b6 = (C7060b) obj;
                C10519a0 c10519a0 = (C10519a0) obj2;
                return AbstractC1148q.m2341d0(AbstractC3607C.m6691a(new C10548x(c10519a0.f44661a), AbstractC3607C.f13067p, c7060b6), AbstractC3607C.m6691a(new C10333c(c10519a0.f44662b), AbstractC3607C.f13069r, c7060b6), Float.valueOf(c10519a0.f44663c));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C7060b c7060b7 = (C7060b) obj;
                C3608D c3608d = (C3608D) obj2;
                C10548x c10548x = new C10548x(c3608d.f13072a.mo10872b());
                C3606B c3606b = AbstractC3607C.f13067p;
                Object m6691a3 = AbstractC3607C.m6691a(c10548x, c3606b, c7060b7);
                C6460o c6460o = new C6460o(c3608d.f13073b);
                C3606B c3606b2 = AbstractC3607C.f13068q;
                Object m6691a4 = AbstractC3607C.m6691a(c6460o, c3606b2, c7060b7);
                C4871t c4871t = C4871t.f19467n;
                Object m6691a5 = AbstractC3607C.m6691a(c3608d.f13074c, AbstractC3607C.f13064m, c7060b7);
                Object m6691a6 = AbstractC3607C.m6691a(new C6460o(c3608d.f13079h), c3606b2, c7060b7);
                Object m6691a7 = AbstractC3607C.m6691a(c3608d.f13080i, AbstractC3607C.f13065n, c7060b7);
                Object m6691a8 = AbstractC3607C.m6691a(c3608d.f13081j, AbstractC3607C.f13062k, c7060b7);
                C5608b c5608b = C5608b.f22428o;
                Object m6691a9 = AbstractC3607C.m6691a(c3608d.f13082k, AbstractC3607C.f13070s, c7060b7);
                Object m6691a10 = AbstractC3607C.m6691a(new C10548x(c3608d.f13083l), c3606b, c7060b7);
                Object m6691a11 = AbstractC3607C.m6691a(c3608d.f13084m, AbstractC3607C.f13061j, c7060b7);
                C10519a0 c10519a02 = C10519a0.f44660d;
                return AbstractC1148q.m2341d0(m6691a3, m6691a4, m6691a5, c3608d.f13075d, c3608d.f13076e, -1, c3608d.f13078g, m6691a6, m6691a7, m6691a8, m6691a9, m6691a10, m6691a11, AbstractC3607C.m6691a(c3608d.f13085n, AbstractC3607C.f13066o, c7060b7));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return Integer.valueOf(((C6308j) obj2).f25494a);
            case AbstractC12295c.f51960e /* 15 */:
                C6312n c6312n = (C6312n) obj2;
                return AbstractC1148q.m2341d0(Float.valueOf(c6312n.f25498a), Float.valueOf(c6312n.f25499b));
            case 16:
                C7060b c7060b8 = (C7060b) obj;
                C6313o c6313o2 = (C6313o) obj2;
                C6460o c6460o2 = new C6460o(c6313o2.f25501a);
                C3606B c3606b3 = AbstractC3607C.f13068q;
                return AbstractC1148q.m2341d0(AbstractC3607C.m6691a(c6460o2, c3606b3, c7060b8), AbstractC3607C.m6691a(new C6460o(c6313o2.f25502b), c3606b3, c7060b8));
            case 17:
                C7060b c7060b9 = (C7060b) obj;
                C3614J c3614j = (C3614J) obj2;
                C3608D m6713d = c3614j.m6713d();
                C6505n c6505n8 = AbstractC3607C.f13059h;
                return AbstractC1148q.m2341d0(AbstractC3607C.m6691a(m6713d, c6505n8, c7060b9), AbstractC3607C.m6691a(c3614j.m6710a(), c6505n8, c7060b9), AbstractC3607C.m6691a(c3614j.m6711b(), c6505n8, c7060b9), AbstractC3607C.m6691a(c3614j.m6712c(), c6505n8, c7060b9));
            case 18:
                long j10 = ((C3616L) obj2).f13121a;
                int i10 = C3616L.f13120c;
                Integer valueOf2 = Integer.valueOf((int) (j10 >> 32));
                C6505n c6505n9 = AbstractC3607C.f13052a;
                return AbstractC1148q.m2341d0(valueOf2, Integer.valueOf((int) (j10 & 4294967295L)));
            case 19:
                long j11 = ((C6460o) obj2).f26005a;
                if (C6460o.m11151a(j11, C6460o.f26004c)) {
                    return Boolean.FALSE;
                }
                Float valueOf3 = Float.valueOf(C6460o.m11153c(j11));
                C6505n c6505n10 = AbstractC3607C.f13052a;
                return AbstractC1148q.m2341d0(valueOf3, new C6461p(C6460o.m11152b(j11)));
            case 20:
                String m6728a = ((C3618N) obj2).m6728a();
                C6505n c6505n11 = AbstractC3607C.f13052a;
                return m6728a;
            default:
                String m6729a = ((C3619O) obj2).m6729a();
                C6505n c6505n12 = AbstractC3607C.f13052a;
                return m6729a;
        }
    }
}
