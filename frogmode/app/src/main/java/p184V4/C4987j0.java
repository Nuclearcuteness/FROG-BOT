package p184V4;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaTitle;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p008B.AbstractC0254s;
import p017C.C0404d;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p074I4.C1767e;
import p085J7.AbstractC1957d;
import p109M4.C3016L;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p291h5.EnumC7597b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.C10505M;
import p407v.AbstractC11365d;
import p407v.C11368e0;

/* renamed from: V4.j0 */
/* loaded from: classes3.dex */
public final class C4987j0 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ Set f20106A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5042c f20107B;

    /* renamed from: C */
    public final /* synthetic */ int f20108C;

    /* renamed from: D */
    public final /* synthetic */ float f20109D;

    /* renamed from: E */
    public final /* synthetic */ Set f20110E;

    /* renamed from: m */
    public final /* synthetic */ C4902B f20111m;

    /* renamed from: n */
    public final /* synthetic */ EnumC5007q f20112n;

    /* renamed from: o */
    public final /* synthetic */ String f20113o;

    /* renamed from: p */
    public final /* synthetic */ C4977g f20114p;

    /* renamed from: q */
    public final /* synthetic */ ArrayList f20115q;

    /* renamed from: r */
    public final /* synthetic */ List f20116r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f20117s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f20118t;

    /* renamed from: u */
    public final /* synthetic */ C10257p f20119u;

    /* renamed from: v */
    public final /* synthetic */ C4956Y0 f20120v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f20121w;

    /* renamed from: x */
    public final /* synthetic */ float f20122x;

    /* renamed from: y */
    public final /* synthetic */ C4974f f20123y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f20124z;

    public C4987j0(C4902B c4902b, EnumC5007q enumC5007q, String str, C4977g c4977g, ArrayList arrayList, List list, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C10257p c10257p, C4956Y0 c4956y0, InterfaceC5042c interfaceC5042c3, float f8, C4974f c4974f, InterfaceC5122Z interfaceC5122Z, Set set, InterfaceC5042c interfaceC5042c4, int i8, float f9, Set set2) {
        this.f20111m = c4902b;
        this.f20112n = enumC5007q;
        this.f20113o = str;
        this.f20114p = c4977g;
        this.f20115q = arrayList;
        this.f20116r = list;
        this.f20117s = interfaceC5042c;
        this.f20118t = interfaceC5042c2;
        this.f20119u = c10257p;
        this.f20120v = c4956y0;
        this.f20121w = interfaceC5042c3;
        this.f20122x = f8;
        this.f20123y = c4974f;
        this.f20124z = interfaceC5122Z;
        this.f20106A = set;
        this.f20107B = interfaceC5042c4;
        this.f20108C = i8;
        this.f20109D = f9;
        this.f20110E = set2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean z8;
        MediaTitle title;
        C0404d c0404d = (C0404d) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c0404d, "$this$item");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c0404d) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
            C4902B c4902b = this.f20111m;
            EnumC5007q enumC5007q = this.f20112n;
            AbstractC5444k.m9028h(enumC5007q, "row");
            String str = this.f20113o;
            C4977g c4977g = this.f20114p;
            AbstractC5444k.m9028h(c4977g, "saved");
            ArrayList arrayList = this.f20115q;
            InterfaceC7738q mo483j = AbstractC7739r.m13358a(interfaceC7738q, new C5022v(c4977g, arrayList, enumC5007q, c4902b, str, 0)).mo483j(enumC5007q == AbstractC1147p.m2299K0(arrayList) ? AbstractC6577C.m11708U(EnumC7597b.f31360o) : interfaceC7738q);
            int ordinal = enumC5007q.ordinal();
            if (ordinal == 1) {
                interfaceC7738q = AbstractC6577C.m11708U(EnumC7597b.f31358m);
            } else if (ordinal == 2) {
                interfaceC7738q = AbstractC6577C.m11708U(EnumC7597b.f31359n);
            }
            C5136g0 c5136g0 = c4902b.f19623d;
            C11368e0 m18586q = (((EnumC5007q) c5136g0.getValue()) == null || ((EnumC5007q) c5136g0.getValue()) == enumC5007q) ? null : AbstractC11365d.m18586q(0.0f, 400.0f, 5, null);
            if (m18586q != null) {
                interfaceC7738q = interfaceC7738q.mo483j(new LazyLayoutAnimateItemElement(m18586q));
            }
            AbstractC5444k.m9028h(interfaceC7738q, "<this>");
            InterfaceC7738q m13358a = AbstractC7739r.m13358a(interfaceC7738q, new C3016L(c4902b, 6, enumC5007q));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m13358a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            int ordinal2 = enumC5007q.ordinal();
            if (ordinal2 != 0) {
                C4956Y0 c4956y0 = this.f20120v;
                InterfaceC5042c interfaceC5042c = this.f20121w;
                float f8 = this.f20122x;
                if (ordinal2 == 1) {
                    z8 = true;
                    c5155q.m8506Y(-1621547198);
                    AbstractC4912E0.m8175l(enumC5007q.f20267n, c4956y0.f19934a, interfaceC5042c, f8, false, null, false, null, 0, 0.0f, mo483j, false, null, null, c5155q, 0, 0, 15344);
                    c5155q = c5155q;
                    c5155q.m8536q(false);
                } else if (ordinal2 != 2) {
                    c5155q.m8506Y(1272650831);
                    EnumC4915F0 m4079n = AbstractC1957d.m4079n(enumC5007q);
                    if (m4079n == null) {
                        z8 = true;
                    } else {
                        List m8210b = this.f20123y.m8210b(m4079n);
                        C10505M c10505m = AbstractC4912E0.f19679a;
                        InterfaceC5122Z interfaceC5122Z = this.f20124z;
                        boolean m9023c = AbstractC5444k.m9023c((String) interfaceC5122Z.getValue(), m4079n.name());
                        c5155q.m8506Y(-1633490746);
                        boolean m8520g = c5155q.m8520g(interfaceC5122Z) | c5155q.m8516e(m4079n.ordinal());
                        Object m8497O = c5155q.m8497O();
                        C5112U c5112u = C5145l.f20694a;
                        if (m8520g || m8497O == c5112u) {
                            m8497O = new C1471x(m4079n, 16, interfaceC5122Z);
                            c5155q.m8525i0(m8497O);
                        }
                        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                        c5155q.m8536q(false);
                        boolean contains = this.f20106A.contains(m4079n);
                        c5155q.m8506Y(-1633490746);
                        InterfaceC5042c interfaceC5042c2 = this.f20107B;
                        boolean m8516e = c5155q.m8516e(m4079n.ordinal()) | c5155q.m8520g(interfaceC5042c2);
                        Object m8497O2 = c5155q.m8497O();
                        if (m8516e || m8497O2 == c5112u) {
                            m8497O2 = new C4984i0(interfaceC5042c2, m4079n, 0);
                            c5155q.m8525i0(m8497O2);
                        }
                        InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O2;
                        c5155q.m8536q(false);
                        InterfaceC5040a interfaceC5040a3 = !this.f20110E.contains(m4079n) ? interfaceC5040a2 : null;
                        z8 = true;
                        AbstractC4912E0.m8175l(enumC5007q.f20267n, m8210b, interfaceC5042c, f8, m9023c, interfaceC5040a, contains, interfaceC5040a3, this.f20108C, this.f20109D, mo483j, false, null, null, c5155q, 0, 0, 14336);
                        c5155q = c5155q;
                    }
                    c5155q.m8536q(false);
                } else {
                    z8 = true;
                    c5155q.m8506Y(1272070697);
                    C1767e c1767e = c4956y0.f19935b;
                    if (c1767e != null) {
                        Media media = c1767e.f6309b;
                        String preferred = (media == null || (title = media.getTitle()) == null) ? null : title.getPreferred();
                        if (preferred == null) {
                            preferred = "";
                        }
                        AbstractC4912E0.m8175l("Because you watched ".concat(preferred), c1767e.f6308a, interfaceC5042c, f8, false, null, false, null, 0, 0.0f, mo483j, false, null, null, c5155q, 0, 0, 15344);
                        c5155q = c5155q;
                    }
                    c5155q.m8536q(false);
                }
            } else {
                z8 = true;
                c5155q.m8506Y(-1621558982);
                AbstractC4912E0.m8164a(AbstractC1147p.m2326l1(this.f20116r, 12), this.f20117s, this.f20118t, this.f20119u, mo483j, c5155q, 3072);
                c5155q.m8536q(false);
            }
            c5155q.m8536q(z8);
        }
        return C0900B.f3255a;
    }
}
