package p159S4;

import android.os.SystemClock;
import androidx.lifecycle.AbstractC6195S;
import com.anilili.data.model.Category;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7628B0;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.AbstractC12248u1;
import p437y4.C12221l1;

/* renamed from: S4.D0 */
/* loaded from: classes.dex */
public final class C4065D0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public List f14892q;

    /* renamed from: r */
    public C4148g f14893r;

    /* renamed from: s */
    public long f14894s;

    /* renamed from: t */
    public int f14895t;

    /* renamed from: u */
    public /* synthetic */ Object f14896u;

    /* renamed from: v */
    public final /* synthetic */ boolean f14897v;

    /* renamed from: w */
    public final /* synthetic */ C4077H0 f14898w;

    /* renamed from: x */
    public final /* synthetic */ int f14899x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4065D0(boolean z8, C4077H0 c4077h0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14897v = z8;
        this.f14898w = c4077h0;
        this.f14899x = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4065D0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4065D0 c4065d0 = new C4065D0(this.f14897v, this.f14898w, this.f14899x, interfaceC2717d);
        c4065d0.f14896u = obj;
        return c4065d0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x031e, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r0, r1, r29) != r7) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0355, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r1, r2, r29) != r7) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x00a1, code lost:
    
        if (p100L4.C2880c2.m5164g(r29) == r7) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0291, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r0, r1, r29) != r7) goto L119;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01de A[Catch: all -> 0x010a, Exception -> 0x010d, TRY_ENTER, TryCatch #1 {Exception -> 0x010d, blocks: (B:23:0x01cf, B:26:0x01d4, B:29:0x01de, B:31:0x01e4, B:33:0x01ec, B:35:0x01f2, B:39:0x01fc, B:40:0x020d, B:42:0x0213, B:44:0x0225, B:46:0x0227, B:49:0x022b, B:52:0x0252, B:53:0x0255, B:55:0x0259, B:57:0x025f, B:69:0x01cb, B:82:0x00ee, B:85:0x0106, B:90:0x0110, B:92:0x0130, B:94:0x0138, B:97:0x0161, B:99:0x0172, B:100:0x0182, B:108:0x0135, B:111:0x02a3, B:112:0x02aa), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01ec A[Catch: all -> 0x010a, Exception -> 0x010d, TryCatch #1 {Exception -> 0x010d, blocks: (B:23:0x01cf, B:26:0x01d4, B:29:0x01de, B:31:0x01e4, B:33:0x01ec, B:35:0x01f2, B:39:0x01fc, B:40:0x020d, B:42:0x0213, B:44:0x0225, B:46:0x0227, B:49:0x022b, B:52:0x0252, B:53:0x0255, B:55:0x0259, B:57:0x025f, B:69:0x01cb, B:82:0x00ee, B:85:0x0106, B:90:0x0110, B:92:0x0130, B:94:0x0138, B:97:0x0161, B:99:0x0172, B:100:0x0182, B:108:0x0135, B:111:0x02a3, B:112:0x02aa), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0213 A[Catch: all -> 0x010a, Exception -> 0x010d, TryCatch #1 {Exception -> 0x010d, blocks: (B:23:0x01cf, B:26:0x01d4, B:29:0x01de, B:31:0x01e4, B:33:0x01ec, B:35:0x01f2, B:39:0x01fc, B:40:0x020d, B:42:0x0213, B:44:0x0225, B:46:0x0227, B:49:0x022b, B:52:0x0252, B:53:0x0255, B:55:0x0259, B:57:0x025f, B:69:0x01cb, B:82:0x00ee, B:85:0x0106, B:90:0x0110, B:92:0x0130, B:94:0x0138, B:97:0x0161, B:99:0x0172, B:100:0x0182, B:108:0x0135, B:111:0x02a3, B:112:0x02aa), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0252 A[Catch: all -> 0x010a, Exception -> 0x010d, TRY_ENTER, TryCatch #1 {Exception -> 0x010d, blocks: (B:23:0x01cf, B:26:0x01d4, B:29:0x01de, B:31:0x01e4, B:33:0x01ec, B:35:0x01f2, B:39:0x01fc, B:40:0x020d, B:42:0x0213, B:44:0x0225, B:46:0x0227, B:49:0x022b, B:52:0x0252, B:53:0x0255, B:55:0x0259, B:57:0x025f, B:69:0x01cb, B:82:0x00ee, B:85:0x0106, B:90:0x0110, B:92:0x0130, B:94:0x0138, B:97:0x0161, B:99:0x0172, B:100:0x0182, B:108:0x0135, B:111:0x02a3, B:112:0x02aa), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0259 A[Catch: all -> 0x010a, Exception -> 0x010d, TryCatch #1 {Exception -> 0x010d, blocks: (B:23:0x01cf, B:26:0x01d4, B:29:0x01de, B:31:0x01e4, B:33:0x01ec, B:35:0x01f2, B:39:0x01fc, B:40:0x020d, B:42:0x0213, B:44:0x0225, B:46:0x0227, B:49:0x022b, B:52:0x0252, B:53:0x0255, B:55:0x0259, B:57:0x025f, B:69:0x01cb, B:82:0x00ee, B:85:0x0106, B:90:0x0110, B:92:0x0130, B:94:0x0138, B:97:0x0161, B:99:0x0172, B:100:0x0182, B:108:0x0135, B:111:0x02a3, B:112:0x02aa), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c9 A[Catch: all -> 0x0055, Exception -> 0x005a, TRY_LEAVE, TryCatch #10 {Exception -> 0x005a, all -> 0x0055, blocks: (B:74:0x004e, B:76:0x00c3, B:78:0x00c9, B:114:0x0065, B:159:0x0095), top: B:2:0x000e }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        long j8;
        long j9;
        long j10;
        long elapsedRealtime;
        long elapsedRealtime2;
        Boolean bool;
        C9528m0 c9528m0;
        InterfaceC7631D interfaceC7631D;
        long j11;
        C12221l1 c12221l1;
        Object m19395f;
        Media media;
        long j12;
        Media media2;
        C4148g c4148g;
        Object obj2;
        Object m19432i;
        Object m7903z;
        List list;
        Integer num;
        C9528m0 c9528m02;
        long elapsedRealtime3;
        C3531v c3531v;
        C4148g c4148g2;
        String str;
        C4148g c4148g3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14895t;
        int i9 = this.f14899x;
        boolean z8 = this.f14897v;
        C4077H0 c4077h0 = this.f14898w;
        try {
            try {
                try {
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e8) {
            e = e8;
        } catch (Throwable th2) {
            th = th2;
        }
        switch (i8) {
            case 0:
                AbstractC4759u.m7881Y(obj);
                interfaceC7631D = (InterfaceC7631D) this.f14896u;
                j8 = SystemClock.elapsedRealtime();
                if (z8 && (c4077h0.f14939e.getValue() instanceof C3531v)) {
                    Boolean bool2 = Boolean.TRUE;
                    C9528m0 c9528m03 = c4077h0.f14941g;
                    c9528m03.getClass();
                    c9528m03.m15773k(null, bool2);
                } else {
                    C9528m0 c9528m04 = c4077h0.f14939e;
                    C3530u c3530u = C3530u.f12819a;
                    c9528m04.getClass();
                    c9528m04.m15773k(null, c3530u);
                }
                C2880c2 c2880c2 = C2880c2.f10210a;
                this.f14896u = interfaceC7631D;
                this.f14894s = j8;
                this.f14895t = 1;
                break;
            case 1:
                j8 = this.f14894s;
                interfaceC7631D = (InterfaceC7631D) this.f14896u;
                AbstractC4759u.m7881Y(obj);
                try {
                    c12221l1 = c4077h0.f14936b;
                } catch (Exception e9) {
                    e = e9;
                    j11 = j8;
                } catch (Throwable th3) {
                    th = th3;
                    j11 = j8;
                }
                try {
                    int i10 = this.f14899x;
                    boolean z9 = this.f14897v;
                    this.f14896u = interfaceC7631D;
                    this.f14894s = j8;
                    this.f14895t = 2;
                    j11 = j8;
                    try {
                        m19395f = C12221l1.m19395f(c12221l1, i10, z9, null, this, 4);
                    } catch (Exception e10) {
                        e = e10;
                        j10 = 550;
                        j8 = j11;
                        AbstractC1302e.m2715Y(e);
                        C9528m0 c9528m05 = c4077h0.f14939e;
                        C3529t c3529t = new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11358A, new Object[0], AbstractC1125G.m2225d0(new C0911j("anilistId", new Integer(i9)))));
                        c9528m05.getClass();
                        c9528m05.m15773k(null, c3529t);
                        elapsedRealtime2 = SystemClock.elapsedRealtime() - j8;
                        if (((Boolean) c4077h0.f14941g.getValue()).booleanValue() && elapsedRealtime2 < j10) {
                            C7628B0 c7628b0 = C7628B0.f31440n;
                            C4062C0 c4062c0 = new C4062C0(elapsedRealtime2, null);
                            this.f14896u = null;
                            this.f14892q = null;
                            this.f14893r = null;
                            this.f14895t = 5;
                            break;
                        }
                        c9528m0 = c4077h0.f14941g;
                        bool = Boolean.FALSE;
                        c9528m0.getClass();
                        c9528m0.m15773k(null, bool);
                        return C0900B.f3255a;
                    } catch (Throwable th4) {
                        th = th4;
                        j9 = 550;
                        j8 = j11;
                        elapsedRealtime = SystemClock.elapsedRealtime() - j8;
                        if (((Boolean) c4077h0.f14941g.getValue()).booleanValue() && elapsedRealtime < j9) {
                            C7628B0 c7628b02 = C7628B0.f31440n;
                            C4062C0 c4062c02 = new C4062C0(elapsedRealtime, null);
                            this.f14896u = th;
                            this.f14892q = null;
                            this.f14893r = null;
                            this.f14895t = 6;
                            break;
                        }
                        C9528m0 c9528m06 = c4077h0.f14941g;
                        Boolean bool3 = Boolean.FALSE;
                        c9528m06.getClass();
                        c9528m06.m15773k(null, bool3);
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                    j10 = 550;
                    AbstractC1302e.m2715Y(e);
                    C9528m0 c9528m052 = c4077h0.f14939e;
                    C3529t c3529t2 = new C3529t(AbstractC3656a.m6793R(e, EnumC3170a.f11358A, new Object[0], AbstractC1125G.m2225d0(new C0911j("anilistId", new Integer(i9)))));
                    c9528m052.getClass();
                    c9528m052.m15773k(null, c3529t2);
                    elapsedRealtime2 = SystemClock.elapsedRealtime() - j8;
                    if (((Boolean) c4077h0.f14941g.getValue()).booleanValue()) {
                        C7628B0 c7628b03 = C7628B0.f31440n;
                        C4062C0 c4062c03 = new C4062C0(elapsedRealtime2, null);
                        this.f14896u = null;
                        this.f14892q = null;
                        this.f14893r = null;
                        this.f14895t = 5;
                    }
                    c9528m0 = c4077h0.f14941g;
                    bool = Boolean.FALSE;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, bool);
                    return C0900B.f3255a;
                } catch (Throwable th5) {
                    th = th5;
                    j9 = 550;
                    elapsedRealtime = SystemClock.elapsedRealtime() - j8;
                    if (((Boolean) c4077h0.f14941g.getValue()).booleanValue()) {
                        C7628B0 c7628b022 = C7628B0.f31440n;
                        C4062C0 c4062c022 = new C4062C0(elapsedRealtime, null);
                        this.f14896u = th;
                        this.f14892q = null;
                        this.f14893r = null;
                        this.f14895t = 6;
                    }
                    C9528m0 c9528m062 = c4077h0.f14941g;
                    Boolean bool32 = Boolean.FALSE;
                    c9528m062.getClass();
                    c9528m062.m15773k(null, bool32);
                    throw th;
                }
                if (m19395f != enumC2975a) {
                    j8 = j11;
                    media = (Media) m19395f;
                    if (media != null) {
                        throw new IllegalStateException("Anime not found");
                    }
                    ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(media), AbstractC12248u1.m19466f(media));
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    int size = m2317c1.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = m2317c1.get(i11);
                        i11++;
                        if (hashSet.add(new Integer(((Media) obj3).getId()))) {
                            arrayList.add(obj3);
                        }
                    }
                    j12 = 550;
                    List m2324j1 = AbstractC1147p.m2324j1(arrayList, AbstractC12248u1.f51755d);
                    C4148g c4148g4 = new C4148g(media, AbstractC4092M0.m7263b(media), ((Boolean) ((C9528m0) C2880c2.f10319t.f40064m).getValue()).booleanValue() ? Category.DUB : Category.SUB, m2324j1, true, C1157z.f3959m, true, media.getId(), AbstractC4092M0.m7265d(media), null, null);
                    media2 = media;
                    C9528m0 c9528m07 = c4077h0.f14939e;
                    C3531v c3531v2 = new C3531v(c4148g4);
                    c9528m07.getClass();
                    c9528m07.m15773k(null, c3531v2);
                    C12221l1 c12221l12 = c4077h0.f14936b;
                    if (!z8) {
                        c12221l12.getClass();
                        if (!AbstractC1147p.m2294F0(C12221l1.f51586r, media2.getStatus())) {
                            AbstractC7635F.m13243x(AbstractC6195S.m10581j(c4077h0), null, null, new C4056A0(media2.getId(), null, c4077h0, media2), 3);
                        }
                    }
                    c4077h0.m7245i(media2.getId(), media2.getIdMal());
                    c4077h0.m7247k(media2);
                    AbstractC7635F.m13243x(AbstractC6195S.m10581j(c4077h0), null, null, new C4206z0(c4077h0, media2.getId(), null), 3);
                    c4077h0.m7246j(media2.getId());
                    try {
                        this.f14896u = media2;
                        this.f14892q = m2324j1;
                        this.f14893r = c4148g4;
                        this.f14894s = j8;
                        this.f14895t = 3;
                        m19432i = c12221l12.m19432i(media2, this);
                    } catch (Throwable th6) {
                        th = th6;
                        c4148g = c4148g4;
                        obj2 = m2324j1;
                        m7903z = AbstractC4759u.m7903z(th);
                        if (m7903z instanceof C0913l) {
                        }
                        list = (List) m7903z;
                        num = c4077h0.f14943i;
                        c9528m02 = c4077h0.f14939e;
                        if (num != null) {
                        }
                        elapsedRealtime3 = SystemClock.elapsedRealtime() - j8;
                        if (((Boolean) c4077h0.f14941g.getValue()).booleanValue()) {
                        }
                        c9528m0 = c4077h0.f14941g;
                        bool = Boolean.FALSE;
                        c9528m0.getClass();
                        c9528m0.m15773k(null, bool);
                        return C0900B.f3255a;
                    }
                    if (m19432i != enumC2975a) {
                        c4148g = c4148g4;
                        obj2 = m2324j1;
                        try {
                            m7903z = (List) m19432i;
                        } catch (Throwable th7) {
                            th = th7;
                            m7903z = AbstractC4759u.m7903z(th);
                            if (m7903z instanceof C0913l) {
                            }
                            list = (List) m7903z;
                            num = c4077h0.f14943i;
                            c9528m02 = c4077h0.f14939e;
                            if (num != null) {
                            }
                            elapsedRealtime3 = SystemClock.elapsedRealtime() - j8;
                            if (((Boolean) c4077h0.f14941g.getValue()).booleanValue()) {
                            }
                            c9528m0 = c4077h0.f14941g;
                            bool = Boolean.FALSE;
                            c9528m0.getClass();
                            c9528m0.m15773k(null, bool);
                            return C0900B.f3255a;
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = obj2;
                        }
                        list = (List) m7903z;
                        num = c4077h0.f14943i;
                        c9528m02 = c4077h0.f14939e;
                        if (num != null && num.intValue() == i9) {
                            Object value = c9528m02.getValue();
                            c3531v = !(value instanceof C3531v) ? (C3531v) value : null;
                            if (c3531v != null && (c4148g3 = (C4148g) c3531v.f12820a) != null) {
                                c4148g2 = c4148g3;
                                List<Media> list2 = list;
                                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                                for (Media media3 : list2) {
                                    if (media3.getId() == c4148g2.f15380a.getId()) {
                                        media3 = c4148g2.f15380a;
                                    }
                                    arrayList2.add(media3);
                                }
                                C3531v c3531v3 = new C3531v(C4148g.m7332a(c4148g2, null, null, arrayList2, null, 0, false, null, null, 2023));
                                c9528m02.getClass();
                                c9528m02.m15773k(null, c3531v3);
                                str = c4148g2.f15389j;
                                int i12 = c4148g2.f15387h;
                                if (str == null) {
                                    c4077h0.m7246j(i12);
                                }
                                if (c4148g2.f15390k == null && i12 != media2.getId()) {
                                    c4077h0.m7246j(media2.getId());
                                }
                            }
                            c4148g2 = c4148g;
                            List<Media> list22 = list;
                            ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(list22, 10));
                            while (r0.hasNext()) {
                            }
                            C3531v c3531v32 = new C3531v(C4148g.m7332a(c4148g2, null, null, arrayList22, null, 0, false, null, null, 2023));
                            c9528m02.getClass();
                            c9528m02.m15773k(null, c3531v32);
                            str = c4148g2.f15389j;
                            int i122 = c4148g2.f15387h;
                            if (str == null) {
                            }
                            if (c4148g2.f15390k == null) {
                                c4077h0.m7246j(media2.getId());
                            }
                        }
                        elapsedRealtime3 = SystemClock.elapsedRealtime() - j8;
                        if (((Boolean) c4077h0.f14941g.getValue()).booleanValue() && elapsedRealtime3 < j12) {
                            C7628B0 c7628b04 = C7628B0.f31440n;
                            C4062C0 c4062c04 = new C4062C0(elapsedRealtime3, null);
                            this.f14896u = null;
                            this.f14892q = null;
                            this.f14893r = null;
                            this.f14895t = 4;
                            break;
                        }
                        c9528m0 = c4077h0.f14941g;
                        bool = Boolean.FALSE;
                        c9528m0.getClass();
                        c9528m0.m15773k(null, bool);
                        return C0900B.f3255a;
                    }
                }
                return enumC2975a;
            case 2:
                j8 = this.f14894s;
                AbstractC4759u.m7881Y(obj);
                m19395f = obj;
                media = (Media) m19395f;
                if (media != null) {
                }
                break;
            case 3:
                j8 = this.f14894s;
                c4148g = this.f14893r;
                obj2 = (List) this.f14892q;
                media2 = (Media) this.f14896u;
                try {
                    AbstractC4759u.m7881Y(obj);
                    m19432i = obj;
                    j12 = 550;
                    m7903z = (List) m19432i;
                } catch (Throwable th8) {
                    th = th8;
                    j12 = 550;
                    m7903z = AbstractC4759u.m7903z(th);
                    if (m7903z instanceof C0913l) {
                    }
                    list = (List) m7903z;
                    num = c4077h0.f14943i;
                    c9528m02 = c4077h0.f14939e;
                    if (num != null) {
                    }
                    elapsedRealtime3 = SystemClock.elapsedRealtime() - j8;
                    if (((Boolean) c4077h0.f14941g.getValue()).booleanValue()) {
                    }
                    c9528m0 = c4077h0.f14941g;
                    bool = Boolean.FALSE;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, bool);
                    return C0900B.f3255a;
                }
                if (m7903z instanceof C0913l) {
                }
                list = (List) m7903z;
                num = c4077h0.f14943i;
                c9528m02 = c4077h0.f14939e;
                if (num != null) {
                    Object value2 = c9528m02.getValue();
                    if (!(value2 instanceof C3531v)) {
                    }
                    if (c3531v != null) {
                        c4148g2 = c4148g3;
                        List<Media> list222 = list;
                        ArrayList arrayList222 = new ArrayList(AbstractC1149r.m2354q0(list222, 10));
                        while (r0.hasNext()) {
                        }
                        C3531v c3531v322 = new C3531v(C4148g.m7332a(c4148g2, null, null, arrayList222, null, 0, false, null, null, 2023));
                        c9528m02.getClass();
                        c9528m02.m15773k(null, c3531v322);
                        str = c4148g2.f15389j;
                        int i1222 = c4148g2.f15387h;
                        if (str == null) {
                        }
                        if (c4148g2.f15390k == null) {
                        }
                        break;
                    }
                    c4148g2 = c4148g;
                    List<Media> list2222 = list;
                    ArrayList arrayList2222 = new ArrayList(AbstractC1149r.m2354q0(list2222, 10));
                    while (r0.hasNext()) {
                    }
                    C3531v c3531v3222 = new C3531v(C4148g.m7332a(c4148g2, null, null, arrayList2222, null, 0, false, null, null, 2023));
                    c9528m02.getClass();
                    c9528m02.m15773k(null, c3531v3222);
                    str = c4148g2.f15389j;
                    int i12222 = c4148g2.f15387h;
                    if (str == null) {
                    }
                    if (c4148g2.f15390k == null) {
                    }
                    break;
                }
                elapsedRealtime3 = SystemClock.elapsedRealtime() - j8;
                if (((Boolean) c4077h0.f14941g.getValue()).booleanValue()) {
                    C7628B0 c7628b042 = C7628B0.f31440n;
                    C4062C0 c4062c042 = new C4062C0(elapsedRealtime3, null);
                    this.f14896u = null;
                    this.f14892q = null;
                    this.f14893r = null;
                    this.f14895t = 4;
                    break;
                }
                c9528m0 = c4077h0.f14941g;
                bool = Boolean.FALSE;
                c9528m0.getClass();
                c9528m0.m15773k(null, bool);
                return C0900B.f3255a;
            case 4:
                AbstractC4759u.m7881Y(obj);
                c9528m0 = c4077h0.f14941g;
                bool = Boolean.FALSE;
                c9528m0.getClass();
                c9528m0.m15773k(null, bool);
                return C0900B.f3255a;
            case 5:
                AbstractC4759u.m7881Y(obj);
                c9528m0 = c4077h0.f14941g;
                bool = Boolean.FALSE;
                c9528m0.getClass();
                c9528m0.m15773k(null, bool);
                return C0900B.f3255a;
            case 6:
                th = (Throwable) this.f14896u;
                AbstractC4759u.m7881Y(obj);
                C9528m0 c9528m0622 = c4077h0.f14941g;
                Boolean bool322 = Boolean.FALSE;
                c9528m0622.getClass();
                c9528m0622.m15773k(null, bool322);
                throw th;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
