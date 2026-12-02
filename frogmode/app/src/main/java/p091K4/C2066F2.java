package p091K4;

import com.anilili.data.model.Media;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p357o7.ExecutorC10362d;

/* renamed from: K4.F2 */
/* loaded from: classes3.dex */
public final class C2066F2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C2315X4 f7508q;

    /* renamed from: r */
    public int f7509r;

    /* renamed from: s */
    public int f7510s;

    /* renamed from: t */
    public /* synthetic */ Object f7511t;

    /* renamed from: u */
    public final /* synthetic */ C2382c4 f7512u;

    /* renamed from: v */
    public final /* synthetic */ int f7513v;

    /* renamed from: w */
    public final /* synthetic */ Media f7514w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2066F2(int i8, C2382c4 c2382c4, InterfaceC2717d interfaceC2717d, Media media) {
        super(2, interfaceC2717d);
        this.f7512u = c2382c4;
        this.f7513v = i8;
        this.f7514w = media;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:29|(1:31)(1:42)|32|33|34|(1:37)(9:36|12|13|14|(1:16)|20|(0)|23|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00da, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d4, code lost:
    
        r8 = r13;
        r13 = r11;
        r4 = r12;
        r12 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00dc, code lost:
    
        r11 = p174U3.AbstractC4759u.m7903z(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c8 -> B:12:0x00cd). Please report as a decompilation issue!!! */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4230s(int i8, C2382c4 c2382c4, AbstractC3097c abstractC3097c, Media media, String str) {
        C1996A2 c1996a2;
        int i9;
        C2382c4 c2382c42;
        Iterator it;
        Object m7903z;
        boolean z8 = true;
        if (abstractC3097c instanceof C1996A2) {
            c1996a2 = (C1996A2) abstractC3097c;
            int i10 = c1996a2.f7211v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1996a2.f7211v = i10 - Integer.MIN_VALUE;
                Object obj = c1996a2.f7210u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c1996a2.f7211v;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    List m2295G0 = AbstractC1147p.m2295G0(AbstractC1145n.m2276j0(new Integer[]{new Integer(media.getId()), media.getIdMal()}));
                    if (!(m2295G0 instanceof Collection) || !m2295G0.isEmpty()) {
                        Iterator it2 = m2295G0.iterator();
                        c2382c42 = c2382c4;
                        it = it2;
                        if (it.hasNext()) {
                        }
                    }
                    z8 = false;
                    return Boolean.valueOf(z8);
                }
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i8 = c1996a2.f7209t;
                it = c1996a2.f7208s;
                String str2 = c1996a2.f7207r;
                C2382c4 c2382c43 = c1996a2.f7206q;
                Media media2 = c1996a2.f7205p;
                try {
                    AbstractC4759u.m7881Y(obj);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                m7903z = (String) obj;
                C1996A2 c1996a22 = c1996a2;
                String str3 = str2;
                media = media2;
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null && (m1988a instanceof CancellationException)) {
                    throw m1988a;
                }
                if (m7903z instanceof C0913l) {
                    m7903z = "";
                }
                Set set = C2382c4.f8607J;
                c2382c43.getClass();
                if (!C2382c4.m4529J((String) m7903z)) {
                    c2382c42 = c2382c43;
                    str = str3;
                    c1996a2 = c1996a22;
                    if (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        StringBuilder m8450u = AbstractC5147m.m8450u("https://megaplay.buzz/stream/", intValue, intValue == media.getId() ? "ani" : "mal", "/", "/");
                        m8450u.append(i8);
                        m8450u.append("/");
                        m8450u.append(str);
                        String sb = m8450u.toString();
                        Map m2225d0 = AbstractC1125G.m2225d0(new C0911j("Referer", "https://hianimes.re/"));
                        c1996a2.f7205p = media;
                        c1996a2.f7206q = c2382c42;
                        c1996a2.f7207r = str;
                        c1996a2.f7208s = it;
                        c1996a2.f7209t = i8;
                        c1996a2.f7211v = 1;
                        Set set2 = C2382c4.f8607J;
                        Object m4553F = c2382c42.m4553F(c1996a2, sb, m2225d0);
                        if (m4553F == enumC2975a) {
                            return enumC2975a;
                        }
                        String str4 = str;
                        c2382c43 = c2382c42;
                        obj = m4553F;
                        media2 = media;
                        str2 = str4;
                        m7903z = (String) obj;
                        C1996A2 c1996a222 = c1996a2;
                        String str32 = str2;
                        media = media2;
                        Throwable m1988a2 = C0914m.m1988a(m7903z);
                        if (m1988a2 == null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        Set set3 = C2382c4.f8607J;
                        c2382c43.getClass();
                        if (!C2382c4.m4529J((String) m7903z)) {
                        }
                    }
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            }
        }
        c1996a2 = new C1996A2(abstractC3097c);
        Object obj2 = c1996a2.f7210u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c1996a2.f7211v;
        if (i9 != 0) {
        }
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2066F2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2066F2 c2066f2 = new C2066F2(this.f7513v, this.f7512u, interfaceC2717d, this.f7514w);
        c2066f2.f7511t = obj;
        return c2066f2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C2315X4 c2315x4;
        InterfaceC7641I interfaceC7641I;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f7510s;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f7511t;
            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
            C2382c4 c2382c4 = this.f7512u;
            int i10 = this.f7513v;
            Media media = this.f7514w;
            C7643J m13224e = AbstractC7635F.m13224e(interfaceC7631D, executorC10362d, null, new C2052E2(i10, c2382c4, null, media), 2);
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, executorC10362d, null, new C2024C2(i10, c2382c4, null, media), 2);
            c2315x4 = C2328Y4.f8403c;
            this.f7511t = m13224e2;
            this.f7508q = c2315x4;
            this.f7510s = 1;
            Object m13329C = m13224e.m13329C(this);
            if (m13329C != enumC2975a) {
                interfaceC7641I = m13224e2;
                obj = m13329C;
            }
            return enumC2975a;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i8 = this.f7509r;
            c2315x4 = (C2315X4) this.f7511t;
            AbstractC4759u.m7881Y(obj);
            int intValue = ((Number) obj).intValue();
            c2315x4.getClass();
            return C2315X4.m4448a(i8, intValue);
        }
        c2315x4 = this.f7508q;
        interfaceC7641I = (InterfaceC7641I) this.f7511t;
        AbstractC4759u.m7881Y(obj);
        int intValue2 = ((Number) obj).intValue();
        this.f7511t = c2315x4;
        this.f7508q = null;
        this.f7509r = intValue2;
        this.f7510s = 2;
        Object mo13253A = interfaceC7641I.mo13253A(this);
        if (mo13253A != enumC2975a) {
            i8 = intValue2;
            obj = mo13253A;
            int intValue3 = ((Number) obj).intValue();
            c2315x4.getClass();
            return C2315X4.m4448a(i8, intValue3);
        }
        return enumC2975a;
    }
}
