package p239b5;

import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p066H4.C1447I;
import p066H4.C1453f;
import p093K6.InterfaceC2717d;
import p100L4.C2804E;
import p100L4.C2848T;
import p100L4.C2880c2;
import p100L4.EnumC2869a;
import p100L4.EnumC2892f2;
import p100L4.EnumC2893g;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;

/* renamed from: b5.o0 */
/* loaded from: classes3.dex */
public final class C6404o0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Map f25854q;

    /* renamed from: r */
    public Iterator f25855r;

    /* renamed from: s */
    public Map f25856s;

    /* renamed from: t */
    public String f25857t;

    /* renamed from: u */
    public C5146l0 f25858u;

    /* renamed from: v */
    public int f25859v;

    /* renamed from: w */
    public /* synthetic */ Object f25860w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f25861x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6404o0(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f25861x = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6404o0) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6404o0 c6404o0 = new C6404o0(this.f25861x, interfaceC2717d);
        c6404o0.f25860w = obj;
        return c6404o0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00d9, code lost:
    
        if (r11.exists() != false) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0102  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00fd -> B:5:0x00fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0105 -> B:8:0x0106). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C2804E c2804e;
        Map linkedHashMap;
        C5146l0 c5146l0;
        Iterator it;
        File file;
        Map map;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f25859v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l02 = (C5146l0) this.f25860w;
            C2804E c2804e2 = new C2804E(AbstractC3656a.m6800g((EnumC2892f2) C2880c2.f10224c1.getValue(), ((Number) C2880c2.f10260i1.getValue()).intValue()), AbstractC3656a.m6809p((EnumC2893g) C2880c2.f10296o1.getValue(), (String) C2880c2.f10306q1.getValue(), (String) C2880c2.f10326u1.getValue()), ((EnumC2869a) C2880c2.f10336w1.getValue()).f10050p, ((Boolean) C2880c2.f10346y1.getValue()).booleanValue());
            List list = AbstractC6426z0.f25929a;
            List list2 = (List) this.f25861x.getValue();
            int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list2, 10));
            if (m2224c0 < 16) {
                m2224c0 = 16;
            }
            c2804e = c2804e2;
            linkedHashMap = new LinkedHashMap(m2224c0);
            c5146l0 = c5146l02;
            it = list2.iterator();
            if (!it.hasNext()) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5146l0 = this.f25858u;
            String str = this.f25857t;
            linkedHashMap = this.f25856s;
            it = this.f25855r;
            Map map2 = this.f25854q;
            c2804e = (C2804E) this.f25860w;
            AbstractC4759u.m7881Y(obj);
            C2804E c2804e3 = (C2804E) obj;
            if (c2804e3 == null) {
                map = linkedHashMap;
                linkedHashMap = map2;
                map2 = linkedHashMap;
                linkedHashMap = map;
                c2804e3 = c2804e;
            }
            linkedHashMap.put(str, c2804e3);
            linkedHashMap = map2;
            if (!it.hasNext()) {
                str = ((C1453f) it.next()).f5078a;
                C1447I c1447i = C1447I.f5064a;
                AbstractC5444k.m9028h(str, "id");
                if (C1447I.f5068e != null && !str.equals(C1447I.f5072i.getValue())) {
                    file = new File(C1447I.m3147i(str), "anilili_settings.preferences_pb");
                }
                file = null;
                if (file != null) {
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    this.f25860w = c2804e;
                    this.f25854q = linkedHashMap;
                    this.f25855r = it;
                    this.f25856s = linkedHashMap;
                    this.f25857t = str;
                    this.f25858u = c5146l0;
                    this.f25859v = 1;
                    obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2848T(file, null), this);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    map2 = linkedHashMap;
                    C2804E c2804e32 = (C2804E) obj;
                    if (c2804e32 == null) {
                    }
                    linkedHashMap.put(str, c2804e32);
                    linkedHashMap = map2;
                    if (!it.hasNext()) {
                        c5146l0.setValue(linkedHashMap);
                        return C0900B.f3255a;
                    }
                } else {
                    map = linkedHashMap;
                    map2 = linkedHashMap;
                    linkedHashMap = map;
                    c2804e32 = c2804e;
                    linkedHashMap.put(str, c2804e32);
                    linkedHashMap = map2;
                    if (!it.hasNext()) {
                    }
                }
            }
        }
    }
}
