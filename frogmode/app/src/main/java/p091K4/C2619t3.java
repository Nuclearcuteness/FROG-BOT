package p091K4;

import android.content.Context;
import androidx.compose.material3.internal.AbstractC6091a;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import p008B.AbstractC0203L;
import p015B6.C0374l;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p066H4.C1467t;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p170U.C4627n;
import p170U.C4628o;
import p170U.C4632s;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9037E6;
import p320k5.C9132P2;
import p320k5.C9190V7;
import p320k5.C9263d5;
import p320k5.C9321j3;
import p320k5.C9462y6;
import p320k5.C9466z1;
import p320k5.EnumC9062H4;
import p349o.AbstractC10303E;
import p357o7.ExecutorC10362d;
import p423w7.C11862s;
import p443z1.AbstractC12334f0;
import p443z1.C12309L;
import p443z1.C12321Y;
import p443z1.C12332e0;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.t3 */
/* loaded from: classes3.dex */
public final class C2619t3 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f9397q;

    /* renamed from: r */
    public int f9398r;

    /* renamed from: s */
    public Object f9399s;

    /* renamed from: t */
    public final /* synthetic */ Object f9400t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2619t3(int i8, InterfaceC7631D interfaceC7631D, C2211P7 c2211p7, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f9397q = 2;
        this.f9398r = i8;
        this.f9399s = interfaceC7631D;
        this.f9400t = c2211p7;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f9397q) {
            case 0:
                return new C2619t3((C2382c4) this.f9399s, (Media) this.f9400t, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            case 1:
                return new C2619t3((C2621t5) this.f9400t, interfaceC2717d, 1).mo5p(C0900B.f3255a);
            case 2:
                return new C2619t3(this.f9398r, (InterfaceC7631D) this.f9399s, (C2211P7) this.f9400t, interfaceC2717d).mo5p(C0900B.f3255a);
            case 3:
                return new C2619t3((C4632s) this.f9399s, (C1467t) this.f9400t, interfaceC2717d, 3).mo5p(C0900B.f3255a);
            case 4:
                return new C2619t3((EnumC9062H4) this.f9399s, (String) this.f9400t, interfaceC2717d, 4).mo5p(C0900B.f3255a);
            case 5:
                return new C2619t3((C9132P2) this.f9399s, (String) this.f9400t, interfaceC2717d, 5).mo5p(C0900B.f3255a);
            case 6:
                return new C2619t3((InterfaceC5044e) this.f9399s, (C9263d5) this.f9400t, interfaceC2717d, 6).mo5p(C0900B.f3255a);
            case 7:
                return new C2619t3((Context) this.f9399s, (C9462y6) this.f9400t, interfaceC2717d, 7).mo5p(C0900B.f3255a);
            default:
                return new C2619t3((C12309L) this.f9400t, interfaceC2717d, 8).mo5p(C0900B.f3255a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.LinkedHashMap, java.util.Map] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m13210B;
        C2537n5 c2537n5;
        EnumC2975a enumC2975a;
        Integer m12394L0;
        Object m7903z;
        Object m15714g;
        Object m15716j;
        Object m19567a;
        AbstractC12334f0 abstractC12334f0;
        Object m19554f;
        int i8 = 0;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f9400t;
        switch (this.f9397q) {
            case 0:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f9398r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C2464i2 c2464i2 = new C2464i2((C2382c4) this.f9399s, (Media) obj2, 14);
                this.f9398r = 1;
                Object m13210B2 = AbstractC7635F.m13210B(executorC10362d, c2464i2, this);
                return m13210B2 == enumC2975a2 ? enumC2975a2 : m13210B2;
            case 1:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                int i10 = this.f9398r;
                if (i10 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2537n5 c2537n52 = C2537n5.f9147a;
                    this.f9399s = c2537n52;
                    this.f9398r = 1;
                    C12468B c12468b = C2621t5.f9403f;
                    C2621t5 c2621t5 = (C2621t5) obj2;
                    c2621t5.getClass();
                    m13210B = AbstractC7635F.m13210B(AbstractC7655P.f31476b, new C0374l(3, c2621t5), this);
                    enumC2975a = enumC2975a3;
                    if (m13210B != enumC2975a3) {
                        c2537n5 = c2537n52;
                    }
                    return enumC2975a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2537n5 = (C2537n5) this.f9399s;
                AbstractC4759u.m7881Y(obj);
                m13210B = obj;
                String str = (String) m13210B;
                c2537n5.getClass();
                AbstractC5444k.m9028h(str, "xml");
                ArrayList arrayList = new ArrayList();
                Matcher matcher = C2537n5.f9148b.f28388m.matcher(str);
                while (matcher.find()) {
                    String group = matcher.group(1);
                    if (group != null) {
                        arrayList.add(group);
                    }
                }
                HashSet m2330p1 = AbstractC1147p.m2330p1(arrayList);
                HashMap hashMap = new HashMap();
                Iterator it = m2330p1.iterator();
                AbstractC5444k.m9027g(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC5444k.m9027g(next, "next(...)");
                    C7045l m12324d = C2537n5.f9149c.m12324d((String) next);
                    if (m12324d != null) {
                        String str2 = (String) ((C1127I) m12324d.m12317a()).get(1);
                        if (m2330p1.contains(str2) && (m12394L0 = AbstractC7056w.m12394L0((String) ((C1127I) m12324d.m12317a()).get(2))) != null) {
                            Object obj3 = hashMap.get(str2);
                            if (obj3 == null) {
                                obj3 = new HashSet();
                                hashMap.put(str2, obj3);
                            }
                            ((Set) obj3).add(m12394L0);
                        }
                    }
                }
                ?? linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(hashMap.size()));
                for (Map.Entry entry : hashMap.entrySet()) {
                    linkedHashMap.put(entry.getKey(), AbstractC1147p.m2323i1((Set) entry.getValue()));
                }
                AbstractC10303E.m16439C("HStream catalogue downloaded series=", linkedHashMap.size(), C3057n0.f11008a);
                enumC2975a = linkedHashMap;
                return enumC2975a;
            case 2:
                EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                int i11 = this.f9398r;
                String m510k = AbstractC0203L.m510k(i11 / 1000, i11, "https://cdn.jsdelivr.net/gh/DATA_OWNER/media-index@main/data/mappings/mal/", "/", ".json");
                C12472F c12472f = new C12472F();
                c12472f.m19719i(m510k);
                c12472f.m19715e("Accept", "application/json");
                C2211P7 c2211p7 = (C2211P7) obj2;
                try {
                    C12476J m2010f = c2211p7.f8037a.m19710b(c12472f.m19712b()).m2010f();
                    int i12 = m2010f.f52603p;
                    try {
                        if (i12 == 404) {
                            m7903z = new C2082G4(null);
                        } else {
                            if (!m2010f.m19739e()) {
                                throw new IllegalStateException(("Konoha HTTP " + i12).toString());
                            }
                            AbstractC12477K abstractC12477K = m2010f.f52606s;
                            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                            if (m19744m == null) {
                                m19744m = "";
                            }
                            m7903z = new C2082G4(new Integer(((C2456h8) c2211p7.f8038b.m19038b(m19744m, C2456h8.Companion.serializer())).f8898a));
                        }
                        m2010f.close();
                    } finally {
                    }
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                    return m7903z;
                }
                throw m1988a;
            case 3:
                EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
                int i13 = this.f9398r;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                AbstractC4759u.m7881Y(obj);
                C4632s c4632s = (C4632s) this.f9399s;
                C4627n c4627n = new C4627n(c4632s, i8);
                C4628o c4628o = new C4628o((C1467t) obj2, c4632s, null);
                this.f9398r = 1;
                return AbstractC6091a.m10249a(c4627n, c4628o, this) == enumC2975a5 ? enumC2975a5 : c0900b;
            case 4:
                EnumC2975a enumC2975a6 = EnumC2975a.f10724m;
                int i14 = this.f9398r;
                if (i14 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    String str3 = (String) obj2;
                    AbstractC5444k.m9025e(str3);
                    this.f9398r = 1;
                    m15714g = c9466z1.m15714g((EnumC9062H4) this.f9399s, "", str3, 1, this);
                    if (m15714g == enumC2975a6) {
                        return enumC2975a6;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    m15714g = obj;
                }
                return ((C9190V7) m15714g).f38707a;
            case 5:
                EnumC2975a enumC2975a7 = EnumC2975a.f10724m;
                int i15 = this.f9398r;
                if (i15 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9466z1 c9466z12 = C9466z1.f39967a;
                    this.f9398r = 1;
                    m15716j = c9466z12.m15716j((C9132P2) this.f9399s, this);
                    if (m15716j == enumC2975a7) {
                        return enumC2975a7;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    m15716j = obj;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : (Iterable) m15716j) {
                    C9321j3 c9321j3 = (C9321j3) obj4;
                    String str4 = (String) obj2;
                    if (AbstractC7049p.m12340O0(c9321j3.f39270a, str4, true) || AbstractC7049p.m12340O0(c9321j3.f39271b, str4, true)) {
                        arrayList2.add(obj4);
                    }
                }
                ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                int size = arrayList2.size();
                while (i8 < size) {
                    Object obj5 = arrayList2.get(i8);
                    i8++;
                    C9321j3 c9321j32 = (C9321j3) obj5;
                    C9466z1 c9466z13 = C9466z1.f39967a;
                    arrayList3.add(C9466z1.m15708h(AbstractC5147m.m8427F("recording:", c9321j32.f39272c), c9321j32.f39270a, "RECORDING", c9321j32.f39271b, c9321j32.f39273d, c9321j32.f39272c, "Recordings", 0, 0, c9321j32.f39274e, 384));
                }
                return arrayList3;
            case 6:
                EnumC2975a enumC2975a8 = EnumC2975a.f10724m;
                int i16 = this.f9398r;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                this.f9398r = 1;
                Object mo3i = ((InterfaceC5044e) this.f9399s).mo3i((C9263d5) obj2, this);
                return mo3i == enumC2975a8 ? enumC2975a8 : mo3i;
            case 7:
                EnumC2975a enumC2975a9 = EnumC2975a.f10724m;
                int i17 = this.f9398r;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                AbstractC4759u.m7881Y(obj);
                C11862s c11862s = AbstractC9037E6.f37813a;
                this.f9398r = 1;
                return AbstractC9037E6.m15134c((Context) this.f9399s, (C9462y6) obj2, this) == enumC2975a9 ? enumC2975a9 : c0900b;
            default:
                EnumC2975a enumC2975a10 = EnumC2975a.f10724m;
                int i18 = this.f9398r;
                C12309L c12309l = (C12309L) obj2;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    C12332e0 m19555g = c12309l.m19555g();
                    this.f9399s = th;
                    this.f9398r = 2;
                    m19567a = m19555g.m19567a();
                    if (m19567a == enumC2975a10) {
                        return enumC2975a10;
                    }
                }
                if (i18 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    this.f9398r = 1;
                    m19554f = C12309L.m19554f(c12309l, true, this);
                    if (m19554f == enumC2975a10) {
                        return enumC2975a10;
                    }
                } else {
                    if (i18 != 1) {
                        if (i18 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f9399s;
                        AbstractC4759u.m7881Y(obj);
                        m19567a = obj;
                        abstractC12334f0 = new C12321Y(((Number) m19567a).intValue(), th);
                        return new C0911j(abstractC12334f0, Boolean.TRUE);
                    }
                    AbstractC4759u.m7881Y(obj);
                    m19554f = obj;
                }
                abstractC12334f0 = (AbstractC12334f0) m19554f;
                return new C0911j(abstractC12334f0, Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2619t3(Object obj, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f9397q = i8;
        this.f9400t = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2619t3(Object obj, Object obj2, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f9397q = i8;
        this.f9399s = obj;
        this.f9400t = obj2;
    }
}
