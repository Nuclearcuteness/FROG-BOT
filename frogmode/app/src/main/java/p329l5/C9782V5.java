package p329l5;

import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p008B.AbstractC0203L;
import p017C.C0404d;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9144Q5;
import p320k5.C9153R6;
import p320k5.C9162S6;
import p320k5.C9181U7;
import p395t2.AbstractC10980c;

/* renamed from: l5.V5 */
/* loaded from: classes3.dex */
public final class C9782V5 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f41467m = 0;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f41468n;

    /* renamed from: o */
    public final /* synthetic */ C9132P2 f41469o;

    /* renamed from: p */
    public final /* synthetic */ int f41470p;

    /* renamed from: q */
    public final /* synthetic */ boolean f41471q;

    /* renamed from: r */
    public final /* synthetic */ String f41472r;

    /* renamed from: s */
    public final /* synthetic */ String f41473s;

    /* renamed from: t */
    public final /* synthetic */ Object f41474t;

    /* renamed from: u */
    public final /* synthetic */ Object f41475u;

    public C9782V5(C9132P2 c9132p2, String str, boolean z8, C0911j c0911j, Integer num, String str2, C9181U7 c9181u7, int i8) {
        this.f41469o = c9132p2;
        this.f41472r = str;
        this.f41471q = z8;
        this.f41474t = c0911j;
        this.f41475u = num;
        this.f41473s = str2;
        this.f41468n = c9181u7;
        this.f41470p = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0162  */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String num;
        String str;
        int i8;
        boolean m8520g;
        Object m8497O;
        boolean m17939u;
        Object m8497O2;
        String str2;
        switch (this.f41467m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    String[] strArr = new String[5];
                    C9132P2 c9132p2 = this.f41469o;
                    boolean z8 = this.f41471q;
                    strArr[0] = z8 ? c9132p2.f38352c : null;
                    if (z8) {
                        num = "Season " + ((C0911j) this.f41474t).f3268m;
                    } else {
                        int i9 = c9132p2.f38355f;
                        Integer valueOf = Integer.valueOf(i9);
                        if (i9 <= 0) {
                            valueOf = null;
                        }
                        num = valueOf != null ? valueOf.toString() : null;
                    }
                    strArr[1] = num;
                    Integer num2 = (Integer) this.f41475u;
                    if (num2 != null) {
                        if (num2.intValue() <= 0) {
                            num2 = null;
                        }
                        if (num2 != null) {
                            str = AbstractC0203L.m511l(num2.intValue(), " min");
                            strArr[2] = str;
                            i8 = c9132p2.f38356g;
                            Integer valueOf2 = Integer.valueOf(i8);
                            if (i8 <= 0) {
                                valueOf2 = null;
                            }
                            strArr[3] = valueOf2 != null ? AbstractC0203L.m511l(valueOf2.intValue(), "% score") : null;
                            strArr[4] = AbstractC1147p.m2301M0(c9132p2.f38364o);
                            ArrayList m2276j0 = AbstractC1145n.m2276j0(strArr);
                            C9181U7 c9181u7 = this.f41468n;
                            C9071I4 c9071i4 = c9181u7.f38641c;
                            int i10 = this.f41470p;
                            Boolean valueOf3 = Boolean.valueOf(c9071i4.m15208g(i10));
                            c5155q.m8506Y(-1633490746);
                            m8520g = c5155q.m8520g(c9181u7) | c5155q.m8516e(i10);
                            m8497O = c5155q.m8497O();
                            Object obj4 = C5145l.f20694a;
                            if (!m8520g || m8497O == obj4) {
                                m8497O = new C9758T(c9181u7, i10, 10);
                                c5155q.m8525i0(m8497O);
                            }
                            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                            m17939u = AbstractC10980c.m17939u(-1633490746, i10, c5155q, false) | c5155q.m8520g(c9181u7);
                            m8497O2 = c5155q.m8497O();
                            if (!m17939u || m8497O2 == obj4) {
                                m8497O2 = new C9758T(i10, c9181u7);
                                c5155q.m8525i0(m8497O2);
                            }
                            c5155q.m8536q(false);
                            AbstractC6689e.m11935D(c9132p2, this.f41472r, m2276j0, this.f41473s, valueOf3, interfaceC5040a, (InterfaceC5040a) m8497O2, null, c5155q, 0, 128);
                        }
                    }
                    str = null;
                    strArr[2] = str;
                    i8 = c9132p2.f38356g;
                    Integer valueOf22 = Integer.valueOf(i8);
                    if (i8 <= 0) {
                    }
                    strArr[3] = valueOf22 != null ? AbstractC0203L.m511l(valueOf22.intValue(), "% score") : null;
                    strArr[4] = AbstractC1147p.m2301M0(c9132p2.f38364o);
                    ArrayList m2276j02 = AbstractC1145n.m2276j0(strArr);
                    C9181U7 c9181u72 = this.f41468n;
                    C9071I4 c9071i42 = c9181u72.f38641c;
                    int i102 = this.f41470p;
                    Boolean valueOf32 = Boolean.valueOf(c9071i42.m15208g(i102));
                    c5155q.m8506Y(-1633490746);
                    m8520g = c5155q.m8520g(c9181u72) | c5155q.m8516e(i102);
                    m8497O = c5155q.m8497O();
                    Object obj42 = C5145l.f20694a;
                    if (!m8520g) {
                    }
                    m8497O = new C9758T(c9181u72, i102, 10);
                    c5155q.m8525i0(m8497O);
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O;
                    m17939u = AbstractC10980c.m17939u(-1633490746, i102, c5155q, false) | c5155q.m8520g(c9181u72);
                    m8497O2 = c5155q.m8497O();
                    if (!m17939u) {
                    }
                    m8497O2 = new C9758T(i102, c9181u72);
                    c5155q.m8525i0(m8497O2);
                    c5155q.m8536q(false);
                    AbstractC6689e.m11935D(c9132p2, this.f41472r, m2276j02, this.f41473s, valueOf32, interfaceC5040a2, (InterfaceC5040a) m8497O2, null, c5155q, 0, 128);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C9132P2 c9132p22 = this.f41469o;
                    if (this.f41471q) {
                        str2 = this.f41472r + " · " + this.f41473s;
                    } else {
                        str2 = c9132p22.f38352c;
                    }
                    String str3 = str2;
                    C9153R6 c9153r6 = C9162S6.Companion;
                    C9144Q5 c9144q5 = (C9144Q5) this.f41474t;
                    StreamItem m15279c = c9144q5.m15279c();
                    c9153r6.getClass();
                    List m7871M = AbstractC4759u.m7871M(C9153R6.m15288c(m15279c));
                    ArrayList m2317c1 = AbstractC1147p.m2317c1(c9144q5.f38434c, (List) ((InterfaceC5122Z) this.f41475u).getValue());
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    int size = m2317c1.size();
                    int i11 = 0;
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj5 = m2317c1.get(i12);
                        i12++;
                        if (hashSet.add(((SubtitleItem) obj5).getUrl())) {
                            arrayList.add(obj5);
                        }
                    }
                    C9153R6 c9153r62 = C9162S6.Companion;
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
                    int size2 = arrayList.size();
                    while (i11 < size2) {
                        Object obj6 = arrayList.get(i11);
                        i11++;
                        c9153r62.getClass();
                        arrayList2.add(C9153R6.m15287b((SubtitleItem) obj6));
                    }
                    AbstractC6463r.m11191k(this.f41468n, c9132p22, this.f41470p, str3, AbstractC1147p.m2317c1(m7871M, arrayList2), 0L, null, c5155q2, 0, 96);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C9782V5(C9181U7 c9181u7, C9132P2 c9132p2, int i8, boolean z8, String str, String str2, C9144Q5 c9144q5, InterfaceC5122Z interfaceC5122Z) {
        this.f41468n = c9181u7;
        this.f41469o = c9132p2;
        this.f41470p = i8;
        this.f41471q = z8;
        this.f41472r = str;
        this.f41473s = str2;
        this.f41474t = c9144q5;
        this.f41475u = interfaceC5122Z;
    }
}
