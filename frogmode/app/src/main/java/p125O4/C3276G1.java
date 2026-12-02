package p125O4;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p003A2.C0105y;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p174U3.AbstractC4759u;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p225a2.C5872G;
import p225a2.C5887k;
import p225a2.C5889m;
import p236b2.C6319e;
import p236b2.C6320f;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p301i6.AbstractC8318Q;
import p349o.AbstractC10303E;
import p361p2.C10568i;
import p361p2.C10571l;
import p361p2.C10572m;
import p361p2.C10574o;
import p361p2.C10577r;

/* renamed from: O4.G1 */
/* loaded from: classes3.dex */
public final class C3276G1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f11811q;

    /* renamed from: r */
    public final /* synthetic */ C3374e0 f11812r;

    /* renamed from: s */
    public final /* synthetic */ Context f11813s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3276G1(C3374e0 c3374e0, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11812r = c3374e0;
        this.f11813s = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3276G1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3276G1 c3276g1 = new C3276G1(this.f11812r, this.f11813s, interfaceC2717d);
        c3276g1.f11811q = obj;
        return c3276g1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c8  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        long j8;
        Object m7903z;
        Throwable m1988a;
        C10574o c10574o;
        Object m7903z2;
        C10577r c10577r;
        C5872G c5872g;
        C5887k c5887k;
        C3456v1 c3456v1;
        C6320f mo254d;
        C10577r c10577r2;
        Map map;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f11811q;
        C3374e0 c3374e0 = this.f11812r;
        boolean m6064i = c3374e0.m6064i();
        C1157z c1157z = C1157z.f3959m;
        if (m6064i) {
            C6319e m6272m = C3467y0.f12539a.m6272m(this.f11813s);
            Uri parse = Uri.parse(c3374e0.f12176b);
            try {
                mo254d = m6272m.mo254d();
                c10577r2 = new C10577r();
                map = Collections.EMPTY_MAP;
                AbstractC3489c.m6428H(parse, "The uri must be set.");
                try {
                    interfaceC7631D = interfaceC7631D2;
                    j8 = 0;
                } catch (Throwable th) {
                    th = th;
                    interfaceC7631D = interfaceC7631D2;
                    j8 = 0;
                }
            } catch (Throwable th2) {
                th = th2;
                interfaceC7631D = interfaceC7631D2;
                j8 = 0;
            }
            try {
                C5889m c5889m = new C5889m(parse, 0L, 1, null, map, 0L, -1L, null, 1);
                C5872G c5872g2 = new C5872G(mo254d);
                C0105y.f406d.getAndIncrement();
                c5872g2.f23124n = 0L;
                c5887k = new C5887k(c5872g2, c5889m);
                try {
                    c5887k.m9747b();
                    Uri mo342D = c5872g2.f23123m.mo342D();
                    mo342D.getClass();
                    Object mo1600X = c10577r2.mo1600X(mo342D, c5887k);
                    AbstractC5617G.m9294g(c5887k);
                    mo1600X.getClass();
                    m7903z = mo1600X instanceof C10574o ? (C10574o) mo1600X : null;
                } finally {
                }
            } catch (Throwable th3) {
                th = th3;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                String str = c3374e0.f12175a;
                if (m1988a != null) {
                }
                if (m7903z instanceof C0913l) {
                }
                c10574o = (C10574o) m7903z;
                if (c10574o != null) {
                }
                return c1157z;
            }
            m1988a = C0914m.m1988a(m7903z);
            String str2 = c3374e0.f12175a;
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("Episode export could not read manifest id=" + str2, m1988a);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            c10574o = (C10574o) m7903z;
            if (c10574o != null) {
                List<C10572m> list = c10574o.f44859g;
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (C10572m c10572m : list) {
                        AbstractC7635F.m13232m(interfaceC7631D.mo3532l());
                        Uri uri = c10572m.f44845a;
                        C4711s c4711s = c10572m.f44846b;
                        String str3 = c4711s.f18554d;
                        try {
                            C6320f mo254d2 = m6272m.mo254d();
                            c10577r = new C10577r(c10574o, null);
                            C5889m c5889m2 = new C5889m(uri, 0L, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
                            c5872g = new C5872G(mo254d2);
                            C0105y.f406d.getAndIncrement();
                            c5872g.f23124n = j8;
                            c5887k = new C5887k(c5872g, c5889m2);
                        } catch (Throwable th4) {
                            m7903z2 = AbstractC4759u.m7903z(th4);
                        }
                        try {
                            c5887k.m9747b();
                            Uri mo342D2 = c5872g.f23123m.mo342D();
                            mo342D2.getClass();
                            Object mo1600X2 = c10577r.mo1600X(mo342D2, c5887k);
                            AbstractC5617G.m9294g(c5887k);
                            mo1600X2.getClass();
                            C10571l c10571l = (C10571l) mo1600X2;
                            AbstractC8318Q abstractC8318Q = c10571l.f44839r;
                            AbstractC5444k.m9027g(abstractC8318Q, "segments");
                            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(abstractC8318Q, 10));
                            int size = abstractC8318Q.size();
                            int i8 = 0;
                            while (i8 < size) {
                                Object obj2 = abstractC8318Q.get(i8);
                                i8++;
                                arrayList2.add(AbstractC5619b.m9326F(c10571l.f44864a, ((C10568i) obj2).f44809m));
                            }
                            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                            int size2 = arrayList2.size();
                            int i9 = 0;
                            while (i9 < size2) {
                                Object obj3 = arrayList2.get(i9);
                                i9++;
                                Uri uri2 = (Uri) obj3;
                                AbstractC7635F.m13232m(interfaceC7631D.mo3532l());
                                AbstractC5444k.m9025e(uri2);
                                C7047n c7047n = AbstractC3280H1.f11821a;
                                C6320f mo254d3 = m6272m.mo254d();
                                try {
                                    mo254d3.mo346w(new C5889m(uri2));
                                    byte[] m8088V = AbstractC4881d.m8088V(mo254d3);
                                    AbstractC5444k.m9025e(m8088V);
                                    AbstractC4881d.m8105i(mo254d3);
                                    arrayList3.add(AbstractC7056w.m12397z0(m8088V));
                                } catch (Throwable th5) {
                                    AbstractC4881d.m8105i(mo254d3);
                                    throw th5;
                                }
                            }
                            String m5852b = AbstractC3280H1.m5852b(arrayList3);
                            if (m5852b != null) {
                                String str4 = c4711s.f18552b;
                                if (str4 == null) {
                                    str4 = c10572m.f44848d;
                                }
                                c3456v1 = new C3456v1(str4, str3 == null ? "" : str3, m5852b);
                            } else {
                                c3456v1 = null;
                            }
                            m7903z2 = c3456v1;
                            Throwable m1988a2 = C0914m.m1988a(m7903z2);
                            if (m1988a2 != null) {
                                C3057n0.f11008a.m5419t(AbstractC5147m.m8444o("Episode export subtitle rendition unreadable id=", str2, " language=", str3), m1988a2);
                            }
                            if (m7903z2 instanceof C0913l) {
                                m7903z2 = null;
                            }
                            C3456v1 c3456v12 = (C3456v1) m7903z2;
                            if (c3456v12 != null) {
                                arrayList.add(c3456v12);
                            }
                            j8 = 0;
                        } finally {
                        }
                    }
                    AbstractC10303E.m16441E(AbstractC5147m.m8450u("Episode export flattened in-manifest subtitles id=", list.size(), str2, " renditions=", " extracted="), arrayList.size(), C3057n0.f11008a);
                    return arrayList;
                }
            }
        }
        return c1157z;
    }
}
