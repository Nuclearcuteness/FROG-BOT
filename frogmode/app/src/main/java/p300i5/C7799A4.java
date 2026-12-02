package p300i5;

import android.content.Context;
import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3265D2;
import p125O4.C3324S2;
import p125O4.C3364c0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7042i;
import p293h7.InterfaceC7631D;

/* renamed from: i5.A4 */
/* loaded from: classes3.dex */
public final class C7799A4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f31951q;

    /* renamed from: r */
    public final /* synthetic */ SubtitleItem f31952r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7799A4(Context context, SubtitleItem subtitleItem, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31951q = context;
        this.f31952r = subtitleItem;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7799A4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7799A4(this.f31951q, this.f31952r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        List list;
        ArrayList arrayList;
        Long m5783N;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Context context = this.f31951q;
        AbstractC5444k.m9028h(context, "context");
        String m5777H = AbstractC3265D2.m5777H(context, this.f31952r);
        if (m5777H != null) {
            String m12363l1 = AbstractC7049p.m12363l1(m5777H, "\ufeff");
            Iterator it = AbstractC7049p.m12358g1(m12363l1).iterator();
            while (true) {
                C7042i c7042i = (C7042i) it;
                if (!c7042i.hasNext()) {
                    List<String> m12359h1 = AbstractC7049p.m12359h1(m12363l1);
                    arrayList = new ArrayList();
                    int i8 = 0;
                    for (String str : m12359h1) {
                        i8++;
                        int m12352a1 = AbstractC7049p.m12352a1(str, "-->", 0, false, 6);
                        if (m12352a1 >= 0) {
                            String substring = str.substring(0, m12352a1);
                            AbstractC5444k.m9027g(substring, "substring(...)");
                            Long m5783N2 = AbstractC3265D2.m5783N(substring);
                            if (m5783N2 != null) {
                                long longValue = m5783N2.longValue();
                                StringBuilder sb = new StringBuilder();
                                for (int i9 = i8; i9 < m12359h1.size() && !AbstractC7049p.m12354c1((CharSequence) m12359h1.get(i9)); i9++) {
                                    if (sb.length() > 0) {
                                        sb.append(' ');
                                    }
                                    sb.append(AbstractC7049p.m12333E1((String) m12359h1.get(i9)).toString());
                                }
                                String sb2 = sb.toString();
                                AbstractC5444k.m9027g(sb2, "toString(...)");
                                arrayList.add(new C3324S2(longValue, AbstractC3265D2.m5803d0(sb2)));
                            }
                        }
                    }
                } else if (AbstractC7056w.m12391I0(AbstractC7049p.m12337I1((String) c7042i.next()).toString(), "Dialogue:", true)) {
                    arrayList = new ArrayList();
                    Iterator it2 = AbstractC7049p.m12358g1(m12363l1).iterator();
                    while (true) {
                        C7042i c7042i2 = (C7042i) it2;
                        if (!c7042i2.hasNext()) {
                            break;
                        }
                        String obj2 = AbstractC7049p.m12337I1((String) c7042i2.next()).toString();
                        if (AbstractC7056w.m12391I0(obj2, "Dialogue:", true)) {
                            List m12370s1 = AbstractC7049p.m12370s1(AbstractC7049p.m12363l1(AbstractC7049p.m12363l1(obj2, "Dialogue:"), "dialogue:"), new String[]{","}, 10, 2);
                            if (m12370s1.size() >= 10 && (m5783N = AbstractC3265D2.m5783N((String) m12370s1.get(1))) != null) {
                                arrayList.add(new C3324S2(m5783N.longValue(), AbstractC3265D2.m5803d0((String) m12370s1.get(9))));
                            }
                        }
                    }
                }
            }
            list = AbstractC1147p.m2324j1(arrayList, new C3364c0(8));
        } else {
            list = null;
        }
        return list == null ? C1157z.f3959m : list;
    }
}
