package p162T;

import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.List;
import java.util.NoSuchElementException;
import p004A3.C0119K;
import p005A4.AbstractC0165m;
import p041E6.C0911j;
import p044F0.AbstractC1007U;
import p044F0.AbstractC1017c;
import p044F0.C1037n;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.AbstractC1125G;
import p188W.C5128c0;
import p195W6.AbstractC5444k;
import p244c1.C6446a;

/* renamed from: T.y */
/* loaded from: classes.dex */
public final class C4449y implements InterfaceC0997J {

    /* renamed from: a */
    public final /* synthetic */ C5128c0 f17186a;

    /* renamed from: b */
    public final /* synthetic */ C5128c0 f17187b;

    /* renamed from: c */
    public final /* synthetic */ C5128c0 f17188c;

    /* renamed from: d */
    public final /* synthetic */ C5128c0 f17189d;

    public C4449y(C5128c0 c5128c0, C5128c0 c5128c02, C5128c0 c5128c03, C5128c0 c5128c04) {
        this.f17186a = c5128c0;
        this.f17187b = c5128c02;
        this.f17188c = c5128c03;
        this.f17189d = c5128c04;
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
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i8);
            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I), "badge")) {
                AbstractC1007U mo2100d = interfaceC0996I.mo2100d(C6446a.m11054a(j8, 0, 0, 0, 0, 11));
                int size2 = list.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i9);
                    if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I2), "anchor")) {
                        AbstractC1007U mo2100d2 = interfaceC0996I2.mo2100d(j8);
                        C1037n c1037n = AbstractC1017c.f3654a;
                        int mo2115Y = mo2100d2.mo2115Y(c1037n);
                        C1037n c1037n2 = AbstractC1017c.f3655b;
                        return interfaceC0999L.mo1534l0(mo2100d2.f3638m, mo2100d2.f3639n, AbstractC1125G.m2226e0(new C0911j(c1037n, Integer.valueOf(mo2115Y)), new C0911j(c1037n2, Integer.valueOf(mo2100d2.mo2115Y(c1037n2)))), new C0119K(mo2100d, interfaceC0999L, mo2100d2, this.f17186a, this.f17187b, this.f17188c, this.f17189d, 1));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
