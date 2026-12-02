package p162T;

import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.List;
import java.util.NoSuchElementException;
import p005A4.AbstractC0165m;
import p008B.InterfaceC0226e;
import p008B.InterfaceC0228f;
import p044F0.AbstractC1007U;
import p044F0.AbstractC1017c;
import p044F0.C1037n;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6446a;

/* renamed from: T.t */
/* loaded from: classes.dex */
public final class C4424t implements InterfaceC0997J {

    /* renamed from: a */
    public final /* synthetic */ C4394n f17065a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC0226e f17066b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC0228f f17067c;

    public C4424t(C4394n c4394n, InterfaceC0226e interfaceC0226e, InterfaceC0228f interfaceC0228f) {
        this.f17065a = c4394n;
        this.f17066b = interfaceC0226e;
        this.f17067c = interfaceC0228f;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        int m11061h;
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i8);
            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I), "navigationIcon")) {
                AbstractC1007U mo2100d = interfaceC0996I.mo2100d(C6446a.m11054a(j8, 0, 0, 0, 0, 14));
                int size2 = list.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i9);
                    if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I2), "actionIcons")) {
                        AbstractC1007U mo2100d2 = interfaceC0996I2.mo2100d(C6446a.m11054a(j8, 0, 0, 0, 0, 14));
                        if (C6446a.m11061h(j8) == Integer.MAX_VALUE) {
                            m11061h = C6446a.m11061h(j8);
                        } else {
                            m11061h = (C6446a.m11061h(j8) - mo2100d.f3638m) - mo2100d2.f3638m;
                            if (m11061h < 0) {
                                m11061h = 0;
                            }
                        }
                        int i10 = m11061h;
                        int size3 = list.size();
                        for (int i11 = 0; i11 < size3; i11++) {
                            InterfaceC0996I interfaceC0996I3 = (InterfaceC0996I) list.get(i11);
                            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I3), "title")) {
                                AbstractC1007U mo2100d3 = interfaceC0996I3.mo2100d(C6446a.m11054a(j8, 0, i10, 0, 0, 12));
                                C1037n c1037n = AbstractC1017c.f3655b;
                                int mo2115Y = mo2100d3.mo2115Y(c1037n) != Integer.MIN_VALUE ? mo2100d3.mo2115Y(c1037n) : 0;
                                getClass();
                                int m11060g = C6446a.m11060g(j8) == Integer.MAX_VALUE ? C6446a.m11060g(j8) : C6446a.m11060g(j8) + (Float.isNaN(0.0f) ? 0 : AbstractC5779a.m9570M(0.0f));
                                return interfaceC0999L.mo1534l0(C6446a.m11061h(j8), m11060g, C1119A.f3913m, new C4419s(mo2100d, m11060g, mo2100d3, this.f17066b, j8, mo2100d2, interfaceC0999L, this.f17067c, mo2115Y));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
