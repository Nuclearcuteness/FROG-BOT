package p091K4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6507p;
import p293h7.InterfaceC7631D;
import p317k2.C8991t;
import p349o.AbstractC10303E;
import p423w7.C11862s;
import p449z7.C12472F;
import p449z7.C12501v;

/* renamed from: K4.K8 */
/* loaded from: classes3.dex */
public final class C2142K8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ List f7761A;

    /* renamed from: q */
    public C12501v f7762q;

    /* renamed from: r */
    public int f7763r;

    /* renamed from: s */
    public final /* synthetic */ Integer f7764s;

    /* renamed from: t */
    public final /* synthetic */ C6507p f7765t;

    /* renamed from: u */
    public final /* synthetic */ int f7766u;

    /* renamed from: v */
    public final /* synthetic */ Integer f7767v;

    /* renamed from: w */
    public final /* synthetic */ String f7768w;

    /* renamed from: x */
    public final /* synthetic */ Boolean f7769x;

    /* renamed from: y */
    public final /* synthetic */ Integer f7770y;

    /* renamed from: z */
    public final /* synthetic */ boolean f7771z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2142K8(Integer num, C6507p c6507p, int i8, Integer num2, String str, Boolean bool, Integer num3, boolean z8, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7764s = num;
        this.f7765t = c6507p;
        this.f7766u = i8;
        this.f7767v = num2;
        this.f7768w = str;
        this.f7769x = bool;
        this.f7770y = num3;
        this.f7771z = z8;
        this.f7761A = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2142K8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2142K8(this.f7764s, this.f7765t, this.f7766u, this.f7767v, this.f7768w, this.f7769x, this.f7770y, this.f7771z, this.f7761A, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m11371c;
        C12501v c12501v;
        int intValue;
        int intValue2;
        int i8;
        boolean booleanValue;
        boolean z8;
        int intValue3;
        int i9;
        int intValue4;
        int i10;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i11 = this.f7763r;
        C6507p c6507p = this.f7765t;
        Integer num = this.f7770y;
        List list = this.f7761A;
        Boolean bool = this.f7769x;
        String str = this.f7768w;
        int i12 = this.f7766u;
        Integer num2 = this.f7764s;
        Integer num3 = this.f7767v;
        if (i11 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (num2 != null && ((intValue = num2.intValue()) < 0 || intValue >= 11)) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(intValue, "A MyAnimeList score is 0 to 10, not ").toString());
            }
            C8991t c8991t = new C8991t(14);
            if (num3 != null) {
                c8991t.m15087A("num_watched_episodes", String.valueOf(num3.intValue()));
            }
            if (str != null) {
                c8991t.m15087A("status", str);
            }
            if (bool != null) {
                c8991t.m15087A("is_rewatching", String.valueOf(bool.booleanValue()));
            }
            if (list != null) {
                c8991t.m15087A("tags", AbstractC1147p.m2306R0(list, ",", null, null, 0, null, null, 62));
            }
            if (num2 != null) {
                c8991t.m15087A("score", String.valueOf(num2.intValue()));
            }
            if (num != null) {
                c8991t.m15087A("num_times_rewatched", String.valueOf(num.intValue()));
            }
            C12501v m15088C = c8991t.m15088C();
            String str2 = ((String) c6507p.f26252d) + "/anime/" + i12 + "/my_list_status";
            this.f7762q = m15088C;
            this.f7763r = 1;
            m11371c = c6507p.m11371c(str2, this);
            if (m11371c == enumC2975a) {
                return enumC2975a;
            }
            c12501v = m15088C;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c12501v = this.f7762q;
            AbstractC4759u.m7881Y(obj);
            m11371c = obj;
        }
        C12472F c12472f = (C12472F) m11371c;
        c12472f.getClass();
        AbstractC5444k.m9028h(c12501v, "body");
        c12472f.m19717g("PATCH", c12501v);
        C2293V8 c2293v8 = (C2293V8) ((C11862s) c6507p.f26250b).m19038b(c6507p.m11374f(c12472f.m19712b()), C2293V8.Companion.serializer());
        boolean z9 = this.f7771z;
        if (num3 != null) {
            Integer num4 = (z9 || c2293v8.f8301c == num3.intValue()) ? num3 : null;
            if (num4 != null && (i10 = c2293v8.f8301c) != (intValue4 = num4.intValue())) {
                throw new IllegalStateException(AbstractC0203L.m509j(i10, intValue4, "MyAnimeList confirmed ", " watched episodes after requesting ").toString());
            }
        }
        if (str != null && !AbstractC5444k.m9023c(c2293v8.f8299a, str)) {
            String str3 = c2293v8.f8299a;
            if (str3 == null) {
                str3 = "missing";
            }
            throw new IllegalStateException(AbstractC5147m.m8444o("MyAnimeList confirmed status ", str3, " after requesting ", str).toString());
        }
        if (num2 != null && (i9 = c2293v8.f8300b) != (intValue3 = num2.intValue())) {
            throw new IllegalStateException(AbstractC0203L.m509j(i9, intValue3, "MyAnimeList confirmed score ", " after requesting ").toString());
        }
        if (bool != null && (z8 = c2293v8.f8302d) != (booleanValue = bool.booleanValue())) {
            throw new IllegalStateException(("MyAnimeList confirmed is_rewatching=" + z8 + " after requesting " + booleanValue).toString());
        }
        if (num != null && (i8 = c2293v8.f8303e) != (intValue2 = num.intValue())) {
            throw new IllegalStateException(AbstractC0203L.m509j(i8, intValue2, "MyAnimeList confirmed num_times_rewatched=", " after requesting ").toString());
        }
        if (!z9 && num3 != null && c2293v8.f8301c != num3.intValue()) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            StringBuilder sb = new StringBuilder("MAL kept ");
            sb.append(c2293v8.f8301c);
            sb.append(" watched episodes on a rewatch after requesting ");
            sb.append(num3);
            sb.append(" malId=");
            AbstractC10303E.m16441E(sb, i12, c3057n0);
        }
        if (list != null) {
            List list2 = c2293v8.f8305g;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                AbstractC0165m.m382E((String) it.next(), arrayList);
            }
            Set m2337w1 = AbstractC1147p.m2337w1(arrayList);
            List list3 = list;
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                AbstractC0165m.m382E((String) it2.next(), arrayList2);
            }
            if (!m2337w1.equals(AbstractC1147p.m2337w1(arrayList2))) {
                AbstractC10303E.m16441E(AbstractC0203L.m517r(i12, list.size(), "MAL tags differ after write malId=", " requested=", " confirmed="), c2293v8.f8305g.size(), C3057n0.f11008a);
            }
        }
        return c2293v8;
    }
}
