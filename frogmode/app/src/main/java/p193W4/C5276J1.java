package p193W4;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p329l5.AbstractC9761T2;

/* renamed from: W4.J1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5276J1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f21307m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f21308n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f21309o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f21310p;

    public /* synthetic */ C5276J1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, int i8) {
        this.f21307m = i8;
        this.f21308n = interfaceC5122Z;
        this.f21309o = interfaceC5122Z2;
        this.f21310p = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Object m7903z;
        String str;
        String host;
        int i8 = 0;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f21310p;
        InterfaceC5122Z interfaceC5122Z2 = this.f21309o;
        InterfaceC5122Z interfaceC5122Z3 = this.f21308n;
        switch (this.f21307m) {
            case 0:
                int i9 = AbstractC5343e2.f21676c;
                if (((List) interfaceC5122Z3.getValue()).isEmpty()) {
                    List list = (List) interfaceC5122Z2.getValue();
                    AbstractC5444k.m9028h(list, "<this>");
                    List m2335u1 = AbstractC1147p.m2335u1(list);
                    Collections.shuffle(m2335u1);
                    interfaceC5122Z3.setValue(m2335u1);
                }
                interfaceC5122Z.setValue(Boolean.valueOf(!((List) interfaceC5122Z3.getValue()).isEmpty()));
                break;
            case 1:
                C5371l2 c5371l2 = C5371l2.f21793a;
                List list2 = AbstractC9761T2.f41287a;
                String str2 = (String) interfaceC5122Z3.getValue();
                String str3 = (String) interfaceC5122Z2.getValue();
                AbstractC5444k.m9028h(str2, "name");
                AbstractC5444k.m9028h(str3, "url");
                try {
                    m7903z = new URI(AbstractC7049p.m12333E1(str3).toString());
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                URI uri = (URI) m7903z;
                if (uri == null) {
                    str = "Enter a valid HTTPS source URL.";
                } else if (!AbstractC5444k.m9023c(uri.getScheme(), "https") || (host = uri.getHost()) == null || AbstractC7049p.m12354c1(host)) {
                    str = "Sources must use HTTPS.";
                } else {
                    String uri2 = uri.toString();
                    AbstractC5444k.m9027g(uri2, "toString(...)");
                    String m12336H1 = AbstractC7049p.m12336H1(uri2, '/');
                    List list3 = C5371l2.f21796d;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            if (AbstractC7056w.m12384B0(((C5363j2) it.next()).f21768c, m12336H1, true)) {
                                str = "That source is already installed.";
                            }
                        }
                    }
                    String obj = AbstractC7049p.m12333E1(str2).toString();
                    if (AbstractC7049p.m12354c1(obj)) {
                        String host2 = uri.getHost();
                        AbstractC5444k.m9027g(host2, "getHost(...)");
                        obj = AbstractC7049p.m12363l1(host2, "www.");
                    }
                    String str4 = obj;
                    String lowerCase = m12336H1.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    String m6337i0 = AbstractC3487a.m6337i0(lowerCase.hashCode(), 16);
                    int i10 = 2;
                    String m8427F = AbstractC5147m.m8427F("custom-", m6337i0);
                    while (true) {
                        ArrayList m2317c1 = AbstractC1147p.m2317c1(C5371l2.f21794b, C5371l2.f21796d);
                        if (!m2317c1.isEmpty()) {
                            int size = m2317c1.size();
                            while (i8 < size) {
                                Object obj2 = m2317c1.get(i8);
                                i8++;
                                if (AbstractC5444k.m9023c(((C5363j2) obj2).f21766a, m8427F)) {
                                    break;
                                }
                            }
                        }
                        m8427F = "custom-" + m6337i0 + "-" + i10;
                        i10++;
                        i8 = 0;
                    }
                    C5371l2.f21796d = AbstractC1147p.m2318d1(C5371l2.f21796d, new C5363j2(m8427F, str4, m12336H1, "madara", false));
                    C5371l2.f21797e = AbstractC1130L.m2240S(C5371l2.f21797e, m8427F);
                    C5371l2.m8863c();
                    str = null;
                }
                interfaceC5122Z.setValue(str == null ? "Source installed. It will now be searched with the built-ins." : str);
                if (str == null) {
                    interfaceC5122Z3.setValue("");
                    interfaceC5122Z2.setValue("");
                    break;
                }
                break;
            case 2:
                if (!((Boolean) interfaceC5122Z3.getValue()).booleanValue() && !((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    break;
                }
                break;
            default:
                interfaceC5122Z3.setValue(Boolean.FALSE);
                interfaceC5122Z2.setValue("");
                interfaceC5122Z.setValue(null);
                break;
        }
        return c0900b;
    }
}
