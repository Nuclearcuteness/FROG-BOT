package p091K4;

import android.content.Context;
import androidx.compose.material3.internal.AbstractC6091a;
import com.anilili.data.model.Media;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.C4494J;
import p170U.C4620g;
import p170U.C4627n;
import p170U.C4630q;
import p170U.C4632s;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5309V;
import p193W4.C5257D0;
import p193W4.C5262F;
import p193W4.C5268H;
import p193W4.C5306U;
import p193W4.C5359i2;
import p193W4.C5379n2;
import p193W4.C5395r2;
import p193W4.C5399s2;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p247c4.C6496e;
import p259d7.C6901l;
import p266e7.AbstractC7049p;
import p266e7.C7045l;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p320k5.AbstractC9037E6;
import p320k5.C9028D6;
import p320k5.C9042F2;
import p320k5.C9167T2;
import p320k5.C9171T6;
import p320k5.C9462y6;
import p320k5.C9466z1;
import p320k5.C9471z6;
import p322k7.C9528m0;
import p357o7.ExecutorC10362d;
import p407v.C11362b0;
import p407v.C11400u0;
import p423w7.C11862s;
import p449z7.C12470D;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: K4.r3 */
/* loaded from: classes3.dex */
public final class C2591r3 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f9323q;

    /* renamed from: r */
    public int f9324r;

    /* renamed from: s */
    public Object f9325s;

    /* renamed from: t */
    public Object f9326t;

    /* renamed from: u */
    public final /* synthetic */ Object f9327u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2591r3(C6496e c6496e, Media media, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f9323q = 1;
        this.f9327u = c6496e;
        this.f9325s = media;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f9323q) {
            case 0:
                return new C2591r3((C2382c4) this.f9326t, (Media) this.f9325s, (C2665w7) this.f9327u, (InterfaceC2717d) obj, 0).mo5p(C0900B.f3255a);
            case 1:
                return new C2591r3((C6496e) this.f9327u, (Media) this.f9325s, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
            case 2:
                return new C2591r3((C2075Fb) this.f9326t, (Media) this.f9325s, (C2516lc) this.f9327u, (InterfaceC2717d) obj, 2).mo5p(C0900B.f3255a);
            case 3:
                InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
                return new C2591r3((C4632s) this.f9326t, this.f9325s, (C4620g) this.f9327u, interfaceC2717d, 3).mo5p(C0900B.f3255a);
            case 4:
                return new C2591r3((C5379n2) this.f9327u, (InterfaceC2717d) obj, 4).mo5p(C0900B.f3255a);
            case 5:
                return new C2591r3((C5379n2) this.f9327u, (InterfaceC2717d) obj, 5).mo5p(C0900B.f3255a);
            case 6:
                return new C2591r3((String) this.f9327u, (InterfaceC2717d) obj, 6).mo5p(C0900B.f3255a);
            case 7:
                return new C2591r3((C9167T2) this.f9326t, (String) this.f9325s, (String) this.f9327u, (InterfaceC2717d) obj, 7).mo5p(C0900B.f3255a);
            case 8:
                return new C2591r3((Context) this.f9326t, (C9462y6) this.f9325s, (C4494J) this.f9327u, (InterfaceC2717d) obj, 8).mo5p(C0900B.f3255a);
            case 9:
                return new C2591r3((Context) this.f9326t, (C9462y6) this.f9325s, (InterfaceC5122Z) this.f9327u, (InterfaceC2717d) obj, 9).mo5p(C0900B.f3255a);
            case 10:
                return new C2591r3((Context) this.f9326t, (C5399s2) this.f9325s, (InterfaceC5122Z) this.f9327u, (InterfaceC2717d) obj, 10).mo5p(C0900B.f3255a);
            default:
                return new C2591r3((C11362b0) this.f9326t, this.f9325s, (C11400u0) this.f9327u, (InterfaceC2717d) obj, 11).mo5p(C0900B.f3255a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02f6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[LOOP:0: B:96:0x025d->B:108:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04bb  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m11331l;
        C6496e c6496e;
        Object m11343s;
        C2570pa c2570pa;
        C5306U c5306u;
        Object m8756c;
        C5379n2 c5379n2;
        C12505z c12505z;
        C5395r2 c5395r2;
        Object m8756c2;
        C5379n2 c5379n22;
        C12505z c12505z2;
        Object obj2;
        Object m15721s;
        C9466z1 c9466z1;
        String str;
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f9327u;
        int i8 = 1;
        switch (this.f9323q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i9 = this.f9324r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C2492k2 c2492k2 = new C2492k2((C2382c4) this.f9326t, (Media) this.f9325s, (C2665w7) obj3, i8);
                this.f9324r = 1;
                Object m13210B = AbstractC7635F.m13210B(executorC10362d, c2492k2, this);
                return m13210B == enumC2975a ? enumC2975a : m13210B;
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i10 = this.f9324r;
                C6496e c6496e2 = (C6496e) obj3;
                if (i10 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    this.f9326t = c6496e2;
                    this.f9324r = 1;
                    m11331l = C6496e.m11331l(c6496e2, (Media) this.f9325s, this);
                    if (m11331l == enumC2975a2) {
                        return enumC2975a2;
                    }
                    c6496e = c6496e2;
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        m11343s = obj;
                        c2570pa = (C2570pa) m11343s;
                        if (c2570pa.f9258a > 0) {
                            throw new IllegalStateException("AnimePahe returned no episodes");
                        }
                        int i11 = c2570pa.f9258a;
                        Set m2337w1 = AbstractC1147p.m2337w1(new C6434f(1, i11, 1));
                        c6496e2.getClass();
                        Set keySet = c2570pa.m4804b().keySet();
                        Set set = c2570pa.f9263f;
                        if (!set.isEmpty() && !keySet.isEmpty() && set.containsAll(keySet)) {
                            set = AbstractC1147p.m2337w1(new C6434f(1, i11, 1));
                        }
                        return new C2328Y4(m2337w1, set);
                    }
                    C6496e c6496e3 = (C6496e) this.f9326t;
                    AbstractC4759u.m7881Y(obj);
                    c6496e = c6496e3;
                    m11331l = obj;
                }
                this.f9326t = null;
                this.f9324r = 2;
                m11343s = c6496e.m11343s((String) m11331l, 1, null, this);
                if (m11343s == enumC2975a2) {
                    return enumC2975a2;
                }
                c2570pa = (C2570pa) m11343s;
                if (c2570pa.f9258a > 0) {
                }
                break;
            case 2:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                int i12 = this.f9324r;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                this.f9324r = 1;
                Serializable m4239a = C2075Fb.m4239a((C2075Fb) this.f9326t, (Media) this.f9325s, (C2516lc) obj3, this);
                return m4239a == enumC2975a3 ? enumC2975a3 : m4239a;
            case 3:
                EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                int i13 = this.f9324r;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                AbstractC4759u.m7881Y(obj);
                Object obj4 = this.f9325s;
                C4632s c4632s = (C4632s) this.f9326t;
                c4632s.m7682h(obj4);
                C4627n c4627n = new C4627n(c4632s, i8);
                C4630q c4630q = new C4630q((C4620g) obj3, c4632s, null);
                this.f9324r = 1;
                return AbstractC6091a.m10249a(c4627n, c4630q, this) == enumC2975a4 ? enumC2975a4 : c0900b;
            case 4:
                EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
                int i14 = this.f9324r;
                if (i14 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    c5306u = AbstractC5309V.f21480a;
                    C5257D0 c5257d0 = C5257D0.f21180a;
                    C5379n2 c5379n23 = (C5379n2) obj3;
                    String str2 = c5379n23.f21845b;
                    c5306u.getClass();
                    AbstractC5444k.m9028h(str2, "title");
                    C12504y m19791f = c5306u.f21467a.m19791f();
                    m19791f.m19776c("s", str2);
                    C12505z m19777d = m19791f.m19777d();
                    this.f9326t = c5306u;
                    this.f9325s = c5379n23;
                    this.f9324r = 1;
                    m8756c = C5257D0.m8756c(m19777d.f52740i, this);
                    if (m8756c == enumC2975a5) {
                        return enumC2975a5;
                    }
                    c5379n2 = c5379n23;
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5379n2 = (C5379n2) this.f9325s;
                    c5306u = (C5306U) this.f9326t;
                    AbstractC4759u.m7881Y(obj);
                    m8756c = obj;
                }
                String str3 = (String) m8756c;
                c5306u.getClass();
                AbstractC5444k.m9028h(c5379n2, "title");
                AbstractC5444k.m9028h(str3, "html");
                C7047n c7047n = AbstractC2017B9.f7277a;
                LinkedHashSet m2240S = AbstractC1130L.m2240S(AbstractC1130L.m2244W(AbstractC2017B9.m4170j(c5379n2.f21845b), AbstractC2017B9.m4170j(c5379n2.f21846c)), "");
                C6901l c6901l = new C6901l(C7047n.m12321c(c5306u.f21469c, str3));
                while (true) {
                    if (c6901l.hasNext()) {
                        String str4 = (String) ((C1127I) ((C7045l) c6901l.next()).m12317a()).get(1);
                        if (!m2240S.contains(AbstractC2017B9.m4170j(AbstractC2017B9.m4164d(str4, "title"))) || (c12505z = c5306u.m8808a(AbstractC2017B9.m4164d(str4, "href"))) == null || !c5306u.f21468b.m12325e(c12505z.m19787b())) {
                            c12505z = null;
                        }
                        if (c12505z != null) {
                        }
                    } else {
                        c12505z = null;
                    }
                }
                if (c12505z == null) {
                    return null;
                }
                return new C5359i2("King of Shojo", c12505z.f52740i, "king-of-shojo");
            case 5:
                EnumC2975a enumC2975a6 = EnumC2975a.f10724m;
                int i15 = this.f9324r;
                if (i15 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    c5395r2 = C5395r2.f21931a;
                    C5257D0 c5257d02 = C5257D0.f21180a;
                    C5379n2 c5379n24 = (C5379n2) obj3;
                    String str5 = c5379n24.f21845b;
                    AbstractC5444k.m9028h(str5, "title");
                    C12504y m19791f2 = C5395r2.f21932b.m19791f();
                    m19791f2.m19774a("browse");
                    m19791f2.m19776c("q", str5);
                    C12505z m19777d2 = m19791f2.m19777d();
                    this.f9326t = c5395r2;
                    this.f9325s = c5379n24;
                    this.f9324r = 1;
                    m8756c2 = C5257D0.m8756c(m19777d2.f52740i, this);
                    if (m8756c2 == enumC2975a6) {
                        return enumC2975a6;
                    }
                    c5379n22 = c5379n24;
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5379n22 = (C5379n2) this.f9325s;
                    c5395r2 = (C5395r2) this.f9326t;
                    AbstractC4759u.m7881Y(obj);
                    m8756c2 = obj;
                }
                String str6 = (String) m8756c2;
                c5395r2.getClass();
                AbstractC5444k.m9028h(c5379n22, "title");
                AbstractC5444k.m9028h(str6, "html");
                C7047n c7047n2 = AbstractC2017B9.f7277a;
                LinkedHashSet m2240S2 = AbstractC1130L.m2240S(AbstractC1130L.m2244W(AbstractC2017B9.m4170j(c5379n22.f21845b), AbstractC2017B9.m4170j(c5379n22.f21846c)), "");
                C6901l c6901l2 = new C6901l(C7047n.m12321c(C5395r2.f21936f, str6));
                while (true) {
                    if (c6901l2.hasNext()) {
                        C7045l c7045l = (C7045l) c6901l2.next();
                        C5395r2 c5395r22 = C5395r2.f21931a;
                        C7047n c7047n3 = AbstractC2017B9.f7277a;
                        c12505z2 = C5395r2.m8873a(AbstractC2017B9.m4164d((String) ((C1127I) c7045l.m12317a()).get(1), "href"));
                        if (c12505z2 != null && C5395r2.f21933c.m12325e(c12505z2.m19787b())) {
                            C6901l c6901l3 = new C6901l(C7047n.m12321c(C5395r2.f21938h, (CharSequence) ((C1127I) c7045l.m12317a()).get(2)));
                            while (true) {
                                if (c6901l3.hasNext()) {
                                    obj2 = c6901l3.next();
                                    C7047n c7047n4 = AbstractC2017B9.f7277a;
                                    if (AbstractC7049p.m12369r1(AbstractC2017B9.m4164d(((C7045l) obj2).m12319c(), "class"), new char[]{' '}, 0, 6).contains("mangaPosterImg")) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            C7045l c7045l2 = (C7045l) obj2;
                            if (c7045l2 != null) {
                                C7047n c7047n5 = AbstractC2017B9.f7277a;
                                if (m2240S2.contains(AbstractC2017B9.m4170j(AbstractC2017B9.m4164d(c7045l2.m12319c(), "alt")))) {
                                    if (c12505z2 == null) {
                                    }
                                }
                            }
                        }
                        c12505z2 = null;
                        if (c12505z2 == null) {
                        }
                    } else {
                        c12505z2 = null;
                    }
                }
                if (c12505z2 == null) {
                    return null;
                }
                return new C5359i2("QToon", c12505z2.f52740i, "qtoon");
            case 6:
                EnumC2975a enumC2975a7 = EnumC2975a.f10724m;
                int i16 = this.f9324r;
                if (i16 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9466z1 c9466z12 = C9466z1.f39967a;
                    String str7 = "https://" + AbstractC1125G.m2222a0((String) obj3, C9466z1.f39969c) + "/";
                    this.f9326t = str7;
                    this.f9325s = c9466z12;
                    this.f9324r = 1;
                    m15721s = c9466z12.m15721s(str7, this);
                    if (m15721s == enumC2975a7) {
                        return enumC2975a7;
                    }
                    c9466z1 = c9466z12;
                    str = str7;
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9466z1 = (C9466z1) this.f9325s;
                    str = (String) this.f9326t;
                    AbstractC4759u.m7881Y(obj);
                    m15721s = obj;
                }
                c9466z1.getClass();
                return C9466z1.m15710n((String) m15721s, 1, str).f38707a;
            case 7:
                EnumC2975a enumC2975a8 = EnumC2975a.f10724m;
                int i17 = this.f9324r;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9042F2 c9042f2 = C9042F2.f37831a;
                this.f9324r = 1;
                Object m15145b = C9042F2.m15145b((C9167T2) this.f9326t, (String) this.f9325s, (String) obj3, this);
                return m15145b == enumC2975a8 ? enumC2975a8 : m15145b;
            case 8:
                EnumC2975a enumC2975a9 = EnumC2975a.f10724m;
                int i18 = this.f9324r;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                AbstractC4759u.m7881Y(obj);
                C11862s c11862s = AbstractC9037E6.f37813a;
                C9171T6 c9171t6 = new C9171T6((C9462y6) this.f9325s, (C4494J) obj3);
                this.f9324r = 1;
                Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9471z6(c9171t6, (Context) this.f9326t, null), this);
                if (m13216H != enumC2975a9) {
                    m13216H = c0900b;
                }
                return m13216H == enumC2975a9 ? enumC2975a9 : c0900b;
            case 9:
                EnumC2975a enumC2975a10 = EnumC2975a.f10724m;
                int i19 = this.f9324r;
                if (i19 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C11862s c11862s2 = AbstractC9037E6.f37813a;
                    this.f9324r = 1;
                    Object m13216H2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9028D6(null, (Context) this.f9326t, (C9462y6) this.f9325s), this);
                    if (m13216H2 != enumC2975a10) {
                        m13216H2 = c0900b;
                    }
                    if (m13216H2 == enumC2975a10) {
                        return enumC2975a10;
                    }
                } else {
                    if (i19 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                ((InterfaceC5122Z) obj3).setValue(null);
                return c0900b;
            case 10:
                EnumC2975a enumC2975a11 = EnumC2975a.f10724m;
                int i20 = this.f9324r;
                if (i20 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12470D c12470d = C5268H.f21283a;
                    C5399s2 c5399s2 = (C5399s2) this.f9325s;
                    this.f9324r = 1;
                    Object m13216H3 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5262F((Context) this.f9326t, c5399s2.f21973a, c5399s2.f21974b, c5399s2.f21975c, null), this);
                    if (m13216H3 != enumC2975a11) {
                        m13216H3 = c0900b;
                    }
                    if (m13216H3 == enumC2975a11) {
                        return enumC2975a11;
                    }
                } else {
                    if (i20 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C9528m0 c9528m0 = AbstractC9037E6.f37815c;
                c9528m0.m15773k(null, new Integer(((Number) c9528m0.getValue()).intValue() + 1));
                ((InterfaceC5122Z) obj3).setValue(null);
                return c0900b;
            default:
                EnumC2975a enumC2975a12 = EnumC2975a.f10724m;
                int i21 = this.f9324r;
                C11400u0 c11400u0 = (C11400u0) obj3;
                if (i21 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C11362b0 c11362b0 = (C11362b0) this.f9326t;
                    c11362b0.m18560o();
                    c11362b0.f48212l = Long.MIN_VALUE;
                    c11362b0.m18563r(0.0f);
                    Object value = c11362b0.f48203c.getValue();
                    Object obj5 = this.f9325s;
                    boolean equals = obj5.equals(value);
                    C5136g0 c5136g0 = c11362b0.f48202b;
                    float f8 = equals ? -4.0f : obj5.equals(c5136g0.getValue()) ? -5.0f : -3.0f;
                    c11400u0.m18641q(obj5);
                    c11400u0.m18639o(0L);
                    c5136g0.setValue(obj5);
                    c11362b0.m18563r(0.0f);
                    c11362b0.mo5287f(obj5);
                    c11400u0.m18634j(f8);
                    if (f8 == -3.0f) {
                        this.f9324r = 1;
                        if (C11362b0.m18558m(c11362b0, this) == enumC2975a12) {
                            return enumC2975a12;
                        }
                    }
                } else {
                    if (i21 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c11400u0.m18633i();
                return c0900b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2591r3(Object obj, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f9323q = i8;
        this.f9327u = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2591r3(Object obj, Object obj2, Object obj3, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f9323q = i8;
        this.f9326t = obj;
        this.f9325s = obj2;
        this.f9327u = obj3;
    }
}
