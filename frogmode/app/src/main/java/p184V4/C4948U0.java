package p184V4;

import com.anilili.data.model.Media;
import com.anilili.data.model.MediaPage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0907f;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: V4.U0 */
/* loaded from: classes3.dex */
public final class C4948U0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19880q;

    /* renamed from: r */
    public int f19881r;

    /* renamed from: s */
    public int f19882s;

    /* renamed from: t */
    public final /* synthetic */ C4954X0 f19883t;

    /* renamed from: u */
    public final /* synthetic */ C4931L0 f19884u;

    /* renamed from: v */
    public final /* synthetic */ EnumC4915F0 f19885v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4948U0(C4954X0 c4954x0, C4931L0 c4931l0, EnumC4915F0 enumC4915F0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19883t = c4954x0;
        this.f19884u = c4931l0;
        this.f19885v = enumC4915F0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4948U0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4948U0(this.f19883t, this.f19884u, this.f19885v, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x010a A[Catch: all -> 0x0027, Exception -> 0x002b, TRY_ENTER, TryCatch #0 {Exception -> 0x002b, blocks: (B:8:0x0020, B:10:0x0092, B:11:0x00ef, B:16:0x010a, B:18:0x0112, B:20:0x0118, B:22:0x0121, B:24:0x0129, B:27:0x0137, B:29:0x013b, B:30:0x014d, B:32:0x0159, B:34:0x017a, B:36:0x0193, B:41:0x0199, B:50:0x0032, B:52:0x00a9, B:54:0x003d, B:56:0x00ba, B:58:0x0048, B:60:0x00cb, B:62:0x0053, B:64:0x00ed, B:66:0x005e, B:68:0x00dc, B:70:0x006a, B:81:0x0083, B:86:0x0095, B:87:0x009a, B:88:0x009b, B:92:0x00ac, B:96:0x00bd, B:100:0x00ce, B:104:0x00df), top: B:2:0x0011, outer: #1 }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        Object m19388M;
        int i9;
        Object m19387I;
        Object m19396f0;
        Object m19394e0;
        Object m19386G;
        Object m19397g0;
        MediaPage mediaPage;
        int i10;
        C4974f c4974f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i11 = this.f19882s;
        C0900B c0900b = C0900B.f3255a;
        C4931L0 c4931l0 = this.f19884u;
        boolean z8 = true;
        EnumC4915F0 enumC4915F0 = this.f19885v;
        C4954X0 c4954x0 = this.f19883t;
        try {
            try {
                switch (i11) {
                    case 0:
                        AbstractC4759u.m7881Y(obj);
                        i8 = c4954x0.f19929w;
                        int i12 = c4931l0.f19794a + 1;
                        int ordinal = enumC4915F0.ordinal();
                        C12221l1 c12221l1 = c4954x0.f19908b;
                        if (ordinal == 0) {
                            this.f19880q = i8;
                            this.f19881r = i12;
                            this.f19882s = 2;
                            m19388M = C12221l1.m19388M(c12221l1, i12, this);
                            if (m19388M != enumC2975a) {
                                i9 = i12;
                                mediaPage = (MediaPage) m19388M;
                                i10 = c4954x0.f19929w;
                                C9528m0 c9528m0 = c4954x0.f19909c;
                                C9528m0 c9528m02 = c4954x0.f19920n;
                                if (i8 == i10) {
                                }
                            }
                        } else if (ordinal == 1) {
                            this.f19880q = i8;
                            this.f19881r = i12;
                            this.f19882s = 1;
                            m19387I = C12221l1.m19387I(c12221l1, i12, this);
                            if (m19387I != enumC2975a) {
                                i9 = i12;
                                mediaPage = (MediaPage) m19387I;
                                i10 = c4954x0.f19929w;
                                C9528m0 c9528m03 = c4954x0.f19909c;
                                C9528m0 c9528m022 = c4954x0.f19920n;
                                if (i8 == i10) {
                                }
                            }
                        } else if (ordinal == 2) {
                            this.f19880q = i8;
                            this.f19881r = i12;
                            this.f19882s = 3;
                            m19396f0 = C12221l1.m19396f0(c12221l1, i12, this);
                            if (m19396f0 != enumC2975a) {
                                i9 = i12;
                                mediaPage = (MediaPage) m19396f0;
                                i10 = c4954x0.f19929w;
                                C9528m0 c9528m032 = c4954x0.f19909c;
                                C9528m0 c9528m0222 = c4954x0.f19920n;
                                if (i8 == i10) {
                                }
                            }
                        } else if (ordinal == 3) {
                            this.f19880q = i8;
                            this.f19881r = i12;
                            this.f19882s = 4;
                            m19394e0 = C12221l1.m19394e0(c12221l1, i12, this);
                            if (m19394e0 != enumC2975a) {
                                i9 = i12;
                                mediaPage = (MediaPage) m19394e0;
                                i10 = c4954x0.f19929w;
                                C9528m0 c9528m0322 = c4954x0.f19909c;
                                C9528m0 c9528m02222 = c4954x0.f19920n;
                                if (i8 == i10) {
                                }
                            }
                        } else if (ordinal == 4) {
                            this.f19880q = i8;
                            this.f19881r = i12;
                            this.f19882s = 5;
                            m19386G = C12221l1.m19386G(c12221l1, i12, this);
                            if (m19386G != enumC2975a) {
                                i9 = i12;
                                mediaPage = (MediaPage) m19386G;
                                i10 = c4954x0.f19929w;
                                C9528m0 c9528m03222 = c4954x0.f19909c;
                                C9528m0 c9528m022222 = c4954x0.f19920n;
                                if (i8 == i10) {
                                }
                            }
                        } else {
                            if (ordinal != 5) {
                                throw new C0907f();
                            }
                            this.f19880q = i8;
                            this.f19881r = i12;
                            this.f19882s = 6;
                            m19397g0 = C12221l1.m19397g0(c12221l1, i12, this);
                            if (m19397g0 != enumC2975a) {
                                i9 = i12;
                                mediaPage = (MediaPage) m19397g0;
                                i10 = c4954x0.f19929w;
                                C9528m0 c9528m032222 = c4954x0.f19909c;
                                C9528m0 c9528m0222222 = c4954x0.f19920n;
                                if (i8 == i10) {
                                    c4931l0.f19795b = false;
                                    LinkedHashSet m2240S = AbstractC1130L.m2240S((Set) c9528m0222222.getValue(), enumC4915F0);
                                    c9528m0222222.getClass();
                                    c9528m0222222.m15773k(null, m2240S);
                                    return c0900b;
                                }
                                Object value = c9528m032222.getValue();
                                C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                                if (c3531v == null || (c4974f = (C4974f) c3531v.f12820a) == null) {
                                    c4931l0.f19795b = false;
                                    LinkedHashSet m2240S2 = AbstractC1130L.m2240S((Set) c9528m0222222.getValue(), enumC4915F0);
                                    c9528m0222222.getClass();
                                    c9528m0222222.m15773k(null, m2240S2);
                                    return c0900b;
                                }
                                c4931l0.f19794a = i9;
                                if (!mediaPage.getHasNextPage() || mediaPage.getItems().isEmpty()) {
                                    z8 = false;
                                }
                                c4931l0.f19796c = z8;
                                if (!z8) {
                                    C9528m0 c9528m04 = c4954x0.f19922p;
                                    LinkedHashSet m2243V = AbstractC1130L.m2243V((Set) c9528m04.getValue(), enumC4915F0);
                                    c9528m04.getClass();
                                    c9528m04.m15773k(null, m2243V);
                                }
                                if (!mediaPage.getItems().isEmpty()) {
                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(c4974f.m8210b(enumC4915F0), mediaPage.getItems());
                                    HashSet hashSet = new HashSet();
                                    ArrayList arrayList = new ArrayList();
                                    int size = m2317c1.size();
                                    int i13 = 0;
                                    while (i13 < size) {
                                        Object obj2 = m2317c1.get(i13);
                                        i13++;
                                        if (hashSet.add(new Integer(((Media) obj2).getId()))) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    C3531v c3531v2 = new C3531v(c4974f.m8211c(enumC4915F0, arrayList));
                                    c9528m032222.getClass();
                                    c9528m032222.m15773k(null, c3531v2);
                                }
                                c4931l0.f19795b = false;
                                LinkedHashSet m2240S3 = AbstractC1130L.m2240S((Set) c9528m0222222.getValue(), enumC4915F0);
                                c9528m0222222.getClass();
                                c9528m0222222.m15773k(null, m2240S3);
                                return c0900b;
                            }
                        }
                        return enumC2975a;
                    case 1:
                        i9 = this.f19881r;
                        i8 = this.f19880q;
                        AbstractC4759u.m7881Y(obj);
                        m19387I = obj;
                        mediaPage = (MediaPage) m19387I;
                        i10 = c4954x0.f19929w;
                        C9528m0 c9528m0322222 = c4954x0.f19909c;
                        C9528m0 c9528m02222222 = c4954x0.f19920n;
                        if (i8 == i10) {
                        }
                        break;
                    case 2:
                        i9 = this.f19881r;
                        i8 = this.f19880q;
                        AbstractC4759u.m7881Y(obj);
                        m19388M = obj;
                        mediaPage = (MediaPage) m19388M;
                        i10 = c4954x0.f19929w;
                        C9528m0 c9528m03222222 = c4954x0.f19909c;
                        C9528m0 c9528m022222222 = c4954x0.f19920n;
                        if (i8 == i10) {
                        }
                        break;
                    case 3:
                        i9 = this.f19881r;
                        i8 = this.f19880q;
                        AbstractC4759u.m7881Y(obj);
                        m19396f0 = obj;
                        mediaPage = (MediaPage) m19396f0;
                        i10 = c4954x0.f19929w;
                        C9528m0 c9528m032222222 = c4954x0.f19909c;
                        C9528m0 c9528m0222222222 = c4954x0.f19920n;
                        if (i8 == i10) {
                        }
                        break;
                    case 4:
                        i9 = this.f19881r;
                        i8 = this.f19880q;
                        AbstractC4759u.m7881Y(obj);
                        m19394e0 = obj;
                        mediaPage = (MediaPage) m19394e0;
                        i10 = c4954x0.f19929w;
                        C9528m0 c9528m0322222222 = c4954x0.f19909c;
                        C9528m0 c9528m02222222222 = c4954x0.f19920n;
                        if (i8 == i10) {
                        }
                        break;
                    case 5:
                        i9 = this.f19881r;
                        i8 = this.f19880q;
                        AbstractC4759u.m7881Y(obj);
                        m19386G = obj;
                        mediaPage = (MediaPage) m19386G;
                        i10 = c4954x0.f19929w;
                        C9528m0 c9528m03222222222 = c4954x0.f19909c;
                        C9528m0 c9528m022222222222 = c4954x0.f19920n;
                        if (i8 == i10) {
                        }
                        break;
                    case 6:
                        i9 = this.f19881r;
                        i8 = this.f19880q;
                        AbstractC4759u.m7881Y(obj);
                        m19397g0 = obj;
                        mediaPage = (MediaPage) m19397g0;
                        i10 = c4954x0.f19929w;
                        C9528m0 c9528m032222222222 = c4954x0.f19909c;
                        C9528m0 c9528m0222222222222 = c4954x0.f19920n;
                        if (i8 == i10) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e3) {
                if (e3 instanceof CancellationException) {
                    throw e3;
                }
                C3057n0.f11008a.m5419t("Home load more failed section=" + enumC4915F0.name(), e3);
                c4931l0.f19795b = false;
                C9528m0 c9528m05 = c4954x0.f19920n;
                LinkedHashSet m2240S4 = AbstractC1130L.m2240S((Set) c9528m05.getValue(), enumC4915F0);
                c9528m05.getClass();
                c9528m05.m15773k(null, m2240S4);
                return c0900b;
            }
        } catch (Throwable th) {
            c4931l0.f19795b = false;
            C9528m0 c9528m06 = c4954x0.f19920n;
            LinkedHashSet m2240S5 = AbstractC1130L.m2240S((Set) c9528m06.getValue(), enumC4915F0);
            c9528m06.getClass();
            c9528m06.m15773k(null, m2240S5);
            throw th;
        }
    }
}
