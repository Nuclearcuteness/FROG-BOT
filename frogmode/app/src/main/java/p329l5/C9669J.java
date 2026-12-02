package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p026D.C0511s;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p162T.AbstractC4352e2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p235b1.C6307i;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9180U6;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: l5.J */
/* loaded from: classes3.dex */
public final class C9669J implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40810m;

    /* renamed from: n */
    public final /* synthetic */ C9180U6 f40811n;

    public /* synthetic */ C9669J(int i8, C9180U6 c9180u6) {
        this.f40810m = i8;
        this.f40811n = c9180u6;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40810m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), 82);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f810e, C7723b.f31612z, c5155q, 54);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10216g);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    C9180U6 c9180u6 = this.f40811n;
                    AbstractC4352e2.m7457b(0.0f, 0, 6, 28, c9180u6.f38620a, 0L, c5155q, AbstractC6079e.m10221l(c7735n, 26));
                    AbstractC4237E3.m7395b("LOADING OLDER MEDIA", AbstractC6075a.m10201l(c7735n, 0.0f, 8, 0.0f, 0.0f, 13), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 54, 1572864, 65528);
                    c5155q.m8536q(true);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4237E3.m7395b("ALL AVAILABLE MEDIA LOADED", AbstractC6075a.m10198i(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 18, 24), this.f40811n.f38631l, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q2, 54, 1572864, 65016);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0511s) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4237E3.m7395b("No matches", AbstractC6075a.m10197h(C7735n.f31624m, 8), this.f40811n.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q3, 54, 1572864, 65528);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4237E3.m7395b("No matching chapters.", AbstractC6075a.m10199j(C7735n.f31624m, 18, 0.0f, 2), this.f40811n.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q4, 54, 0, 131064);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Clear", null, this.f40811n.f38622c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q5, 6, 0, 131066);
                }
                break;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Cancel", null, this.f40811n.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q6, 6, 0, 131066);
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue7 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    C7735n c7735n2 = C7735n.f31624m;
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(c7735n2, 20, 8);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q7, 48);
                    int i9 = c5155q7.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q7.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q7, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q7.m8513c0();
                    if (c5155q7.f20739O) {
                        c5155q7.m8532m(c1388j2);
                    } else {
                        c5155q7.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q7, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q7, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q7.f20739O || !AbstractC5444k.m9023c(c5155q7.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q7, i9, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q7, m13360c2);
                    C9180U6 c9180u62 = this.f40811n;
                    AbstractC4352e2.m7457b(2, 0, 390, 24, c9180u62.f38620a, 0L, c5155q7, AbstractC6079e.m10221l(c7735n2, 22));
                    AbstractC4759u.m7893n(c5155q7, AbstractC6079e.m10225p(c7735n2, 10));
                    AbstractC4237E3.m7395b("Loading this season's episode catalog…", null, c9180u62.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q7, 6, 1572864, 65530);
                    c5155q7.m8536q(true);
                }
                break;
            case 7:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue8 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Frog-Source", AbstractC6075a.m10199j(C7735n.f31624m, 20, 0.0f, 2), this.f40811n.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q8, 54, 1572864, 65528);
                }
                break;
            case 8:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue9 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    AbstractC4352e2.m7457b(0.0f, 0, 6, 28, this.f40811n.f38620a, 0L, c5155q9, AbstractC6079e.m10221l(AbstractC6075a.m10197h(C7735n.f31624m, 20), 25));
                }
                break;
            case 9:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue10 & 17) == 16 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    C3617M c3617m = AbstractC9820Z7.f41706e;
                    C9180U6 c9180u63 = this.f40811n;
                    float f8 = 10;
                    AbstractC4237E3.m7395b("No scheduled games are live right now.", AbstractC6075a.m10197h(AbstractC9778V1.m15964z(AbstractC6075a.m10198i(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 24, f8), c9180u63, f8, c9180u63.f38627h, c9180u63.f38629j, false, false, 240), 14), c9180u63.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q10, 6, 1572864, 65528);
                }
                break;
            case 10:
                C5155q c5155q11 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue11 & 17) == 16 && c5155q11.m8487E()) {
                    c5155q11.m8500S();
                } else {
                    AbstractC4237E3.m7395b("No matches on this day.", AbstractC6075a.m10199j(C7735n.f31624m, 20, 0.0f, 2), this.f40811n.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q11, 54, 1572864, 65528);
                }
                break;
            case 11:
                C5155q c5155q12 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue12 & 17) == 16 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    AbstractC4352e2.m7457b(0.0f, 0, 6, 28, this.f40811n.f38620a, 0L, c5155q12, AbstractC6075a.m10197h(C7735n.f31624m, 20));
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue13 & 17) == 16 && c5155q13.m8487E()) {
                    c5155q13.m8500S();
                } else {
                    AbstractC4237E3.m7395b("Close", null, this.f40811n.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q13, 6, 0, 131066);
                }
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue14 & 17) == 16 && c5155q14.m8487E()) {
                    c5155q14.m8500S();
                } else {
                    AbstractC4352e2.m7457b(0.0f, 0, 6, 28, this.f40811n.f38620a, 0L, c5155q14, AbstractC6075a.m10197h(C7735n.f31624m, 20));
                }
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue15 & 17) == 16 && c5155q15.m8487E()) {
                    c5155q15.m8500S();
                } else {
                    AbstractC4352e2.m7457b(0.0f, 0, 6, 28, this.f40811n.f38620a, 0L, c5155q15, AbstractC6075a.m10197h(C7735n.f31624m, 20));
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj2;
                int intValue16 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue16 & 17) == 16 && c5155q16.m8487E()) {
                    c5155q16.m8500S();
                } else {
                    AbstractC4352e2.m7457b(0.0f, 0, 6, 28, this.f40811n.f38620a, 0L, c5155q16, AbstractC6075a.m10199j(C7735n.f31624m, 20, 0.0f, 2));
                }
                break;
            default:
                C5155q c5155q17 = (C5155q) obj2;
                int intValue17 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue17 & 17) == 16 && c5155q17.m8487E()) {
                    c5155q17.m8500S();
                } else {
                    AbstractC4237E3.m7395b("No movie or TV credits were found.", AbstractC6075a.m10199j(C7735n.f31624m, 20, 0.0f, 2), this.f40811n.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q17, 54, 1572864, 65528);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
