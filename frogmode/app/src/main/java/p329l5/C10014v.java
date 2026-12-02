package p329l5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import com.anilili.data.model.StreamItem;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p043F.C0948D;
import p043F.C0966e;
import p069I.AbstractC1523g;
import p100L4.C2792A;
import p129P.AbstractC3487a;
import p159S4.C4156i1;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.C5273I1;
import p195W6.AbstractC5444k;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.AbstractC9375p0;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9277f;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: l5.v */
/* loaded from: classes3.dex */
public final class C10014v implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ List f42923m;

    /* renamed from: n */
    public final /* synthetic */ C9277f f42924n;

    /* renamed from: o */
    public final /* synthetic */ C9132P2 f42925o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f42926p;

    /* renamed from: q */
    public final /* synthetic */ boolean f42927q;

    /* renamed from: r */
    public final /* synthetic */ C0966e f42928r;

    /* renamed from: s */
    public final /* synthetic */ C9181U7 f42929s;

    /* renamed from: t */
    public final /* synthetic */ boolean f42930t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f42931u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f42932v;

    public C10014v(List list, C9277f c9277f, C9132P2 c9132p2, C5130d0 c5130d0, boolean z8, C0966e c0966e, C9181U7 c9181u7, boolean z9, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z) {
        this.f42923m = list;
        this.f42924n = c9277f;
        this.f42925o = c9132p2;
        this.f42926p = c5130d0;
        this.f42927q = z8;
        this.f42928r = c0966e;
        this.f42929s = c9181u7;
        this.f42930t = z9;
        this.f42931u = interfaceC5040a;
        this.f42932v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        String m15409a;
        String str;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C0948D) obj, "$this$HorizontalPager");
        InterfaceC9841c interfaceC9841c = (InterfaceC9841c) this.f42923m.get(intValue);
        boolean z8 = interfaceC9841c instanceof C9821a;
        Object obj5 = C5145l.f20694a;
        C7735n c7735n = C7735n.f31624m;
        C2792A c2792a = AbstractC10513V.f44630a;
        C9277f c9277f = this.f42924n;
        C5130d0 c5130d0 = this.f42926p;
        C9132P2 c9132p2 = this.f42925o;
        if (z8) {
            c5155q.m8506Y(-623789679);
            String str2 = ((C9821a) interfaceC9841c).f41711a;
            m15409a = c9277f != null ? c9277f.m15409a(str2, c9132p2.f38361l) : null;
            str = m15409a != null ? m15409a : "";
            String concat = AbstractC9375p0.m15591b(c9132p2).concat(" photo");
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, C10548x.f44714b, c2792a);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(c5130d0);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == obj5) {
                m8497O = new C5273I1(c5130d0, 9);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC6689e.m11971o(str2, str, concat, m10176b, (InterfaceC5040a) m8497O, c5155q, 3072, 0);
            c5155q.m8536q(false);
        } else {
            if (!(interfaceC9841c instanceof C9831b)) {
                throw AbstractC0165m.m411w(811160469, c5155q, false);
            }
            c5155q.m8506Y(-623245629);
            if (this.f42927q && intValue == this.f42928r.m2050j()) {
                c5155q.m8506Y(-623139578);
                StreamItem streamItem = ((C9831b) interfaceC9841c).f41756a;
                m15409a = c9277f != null ? c9277f.m15409a(streamItem.getUrl(), c9132p2.f38361l) : null;
                str = m15409a != null ? m15409a : "";
                c5155q.m8506Y(-1633490746);
                InterfaceC5122Z interfaceC5122Z = this.f42932v;
                boolean m8520g2 = c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(c5130d0);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g2 || m8497O2 == obj5) {
                    m8497O2 = new C4156i1(interfaceC5122Z, c5130d0, 3);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                AbstractC6689e.m11960d(this.f42929s, this.f42925o, streamItem, str, this.f42930t, this.f42931u, (InterfaceC5042c) m8497O2, c5155q, StreamItem.$stable << 6);
                c5155q = c5155q;
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-622178764);
                m15409a = c9277f != null ? c9277f.m15409a(((C9831b) interfaceC9841c).f41756a.getUrl(), c9132p2.f38361l) : null;
                str = m15409a != null ? m15409a : "";
                String concat2 = AbstractC9375p0.m15591b(c9132p2).concat(" video preview");
                FillElement fillElement = AbstractC6079e.f24408c;
                long j8 = C10548x.f44714b;
                AbstractC6689e.m11971o(str, "", concat2, AbstractC6065a.m10176b(fillElement, j8, c2792a), null, c5155q, 3120, 16);
                AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), null, AbstractC6075a.m10197h(AbstractC6065a.m10176b(AbstractC6079e.m10221l(C6076b.f24403a.mo590a(c7735n, C7723b.f31603q), 64), C10548x.m17061c(0.5f, j8), AbstractC1523g.f5359a), 12), C10548x.f44717e, c5155q, 3120, 0);
                c5155q.m8536q(false);
            }
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
