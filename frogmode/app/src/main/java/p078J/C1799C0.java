package p078J;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import java.net.UnknownHostException;
import org.chromium.net.UrlRequest;
import org.json.JSONObject;
import p003A2.C0031B0;
import p019C1.C0436f;
import p041E6.C0900B;
import p091K4.C2243Rc;
import p091K4.C2466i4;
import p091K4.C2501kb;
import p091K4.C2588r0;
import p100L4.C2834O;
import p100L4.C2880c2;
import p100L4.C2917m;
import p100L4.EnumC2901i;
import p100L4.EnumC2905j;
import p100L4.EnumC2909k;
import p100L4.EnumC2913l;
import p100L4.EnumC2920n;
import p112N.C3114K;
import p112N.C3124V;
import p129P.AbstractC3487a;
import p137Q0.C3616L;
import p159S4.C4077H0;
import p172U1.C4720w0;
import p174U3.AbstractC4759u;
import p184V4.C4954X0;
import p184V4.EnumC4915F0;
import p186V6.InterfaceC5042c;
import p189W0.C5176B;
import p189W0.C5187a;
import p193W4.C5274J;
import p193W4.C5364k;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.C5453t;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;
import p442z0.AbstractC12295c;
import p442z0.C12294b;

/* renamed from: J.C0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1799C0 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ int f6423u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1799C0(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f6423u = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04b3  */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        C5187a c5187a;
        int m3897a;
        Integer valueOf;
        switch (this.f6423u) {
            case 0:
                KeyEvent keyEvent = ((C12294b) obj).f51955a;
                C1797B0 c1797b0 = (C1797B0) this.f22094n;
                c1797b0.getClass();
                boolean z8 = true;
                if (keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar())) {
                    C1829S c1829s = c1797b0.f6417i;
                    c1829s.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        c1829s.f6555a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        valueOf = null;
                    } else {
                        Integer num = c1829s.f6555a;
                        if (num != null) {
                            c1829s.f6555a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            valueOf = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                valueOf = null;
                            }
                            if (valueOf == null) {
                                valueOf = Integer.valueOf(unicodeChar);
                            }
                        } else {
                            valueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (valueOf != null) {
                        c5187a = new C5187a(new StringBuilder().appendCodePoint(valueOf.intValue()).toString(), 1);
                        C3124V c3124v = c1797b0.f6414f;
                        boolean z9 = c1797b0.f6412d;
                        if (c5187a == null) {
                            if (z9) {
                                c1797b0.m3870a(AbstractC4759u.m7871M(c5187a));
                                c3124v.f11196a = null;
                            }
                            z8 = false;
                        } else {
                            if (AbstractC12295c.m19546w(keyEvent) == 2 && (m3897a = c1797b0.f6418j.m3897a(keyEvent)) != 0) {
                                boolean z10 = true;
                                switch (m3897a) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                    case AbstractC12295c.f51960e /* 15 */:
                                    case 16:
                                    case 17:
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                    case 30:
                                    case 31:
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                    case 38:
                                    case 39:
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                        z10 = false;
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                    case 44:
                                    case 45:
                                    case 46:
                                    case 47:
                                    case AbstractC12295c.f51961f /* 48 */:
                                        if (!z10 || z9) {
                                            C5453t c5453t = new C5453t();
                                            c5453t.f22109m = true;
                                            C1795A0 c1795a0 = new C1795A0(m3897a, c1797b0, c5453t);
                                            C1825P0 m3921d = c1797b0.f6409a.m3921d();
                                            C5176B c5176b = c1797b0.f6411c;
                                            C3114K c3114k = new C3114K(c5176b, c1797b0.f6415g, m3921d, c3124v);
                                            c1795a0.mo350c(c3114k);
                                            if (!C3616L.m6716a(c3114k.f11152f, c5176b.f20868b) || !AbstractC5444k.m9023c(c3114k.f11153g, c5176b.f20867a)) {
                                                c1797b0.f6419k.mo350c(C5176B.m8653a(c5176b, c3114k.f11153g, c3114k.f11152f, 4));
                                            }
                                            C1840X0 c1840x0 = c1797b0.f6416h;
                                            if (c1840x0 != null) {
                                                c1840x0.f6585e = true;
                                            }
                                            z8 = c5453t.f22109m;
                                            break;
                                        }
                                        break;
                                    default:
                                        throw null;
                                }
                            }
                            z8 = false;
                        }
                        return Boolean.valueOf(z8);
                    }
                }
                c5187a = null;
                C3124V c3124v2 = c1797b0.f6414f;
                boolean z92 = c1797b0.f6412d;
                if (c5187a == null) {
                }
                return Boolean.valueOf(z8);
            case 1:
                Integer num2 = (Integer) ((C2588r0) this.f22094n).f9317f.get(Integer.valueOf(((Number) obj).intValue()));
                if (num2 != null) {
                    return num2.toString();
                }
                return null;
            case 2:
                int intValue = ((Number) obj).intValue();
                C2588r0 c2588r0 = (C2588r0) this.f22094n;
                Integer num3 = (Integer) c2588r0.f9317f.remove(Integer.valueOf(intValue));
                if (num3 != null) {
                }
                return C0900B.f3255a;
            case 3:
                return (String) ((C2501kb) this.f22094n).f9035d.get(Integer.valueOf(((Number) obj).intValue()));
            case 4:
                int intValue2 = ((Number) obj).intValue();
                C2501kb c2501kb = (C2501kb) this.f22094n;
                String str = (String) c2501kb.f9035d.remove(Integer.valueOf(intValue2));
                if (str != null) {
                    c2501kb.f9036e.remove(str);
                }
                return C0900B.f3255a;
            case 5:
                return (String) ((C2243Rc) this.f22094n).f8138e.get(Integer.valueOf(((Number) obj).intValue()));
            case 6:
                int intValue3 = ((Number) obj).intValue();
                C2243Rc c2243Rc = (C2243Rc) this.f22094n;
                c2243Rc.f8138e.remove(Integer.valueOf(intValue3));
                c2243Rc.f8136c.remove(Integer.valueOf(intValue3));
                c2243Rc.f8137d.remove(Integer.valueOf(intValue3));
                return C0900B.f3255a;
            case 7:
                UnknownHostException unknownHostException = (UnknownHostException) obj;
                AbstractC5444k.m9028h(unknownHostException, "p0");
                ((C2466i4) this.f22094n).getClass();
                String message = unknownHostException.getMessage();
                boolean z11 = false;
                if (message != null && AbstractC7056w.m12383A0(message, ": NXDOMAIN", false)) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            case 8:
                return ((C0031B0) this.f22094n).m43a(((Number) obj).intValue());
            case 9:
                return Boolean.valueOf(((C4720w0) this.f22094n).f18701e[((Number) obj).intValue()]);
            case 10:
                int intValue4 = ((Number) obj).intValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5168i0(intValue4);
                return C0900B.f3255a;
            case 11:
                int intValue5 = ((Number) obj).intValue();
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m0 = C2880c2.f10345y0;
                C2917m c2917m = (C2917m) c9528m0.getValue();
                AbstractC5444k.m9028h(c2917m, "it");
                C2917m m5214a = C2917m.m5214a(c2917m, 0, null, 0, AbstractC3487a.m6301E(intValue5, 0, 100), false, null, 0, 0, null, null, null, 2039);
                c9528m0.m15773k(null, m5214a);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2834O(m5214a, null), 3);
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                EnumC2920n enumC2920n = (EnumC2920n) obj;
                AbstractC5444k.m9028h(enumC2920n, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m02 = C2880c2.f10345y0;
                C2917m c2917m2 = (C2917m) c9528m02.getValue();
                AbstractC5444k.m9028h(c2917m2, "it");
                C2917m m5214a2 = C2917m.m5214a(c2917m2, 0, null, 0, 0, false, null, 0, 0, null, enumC2920n, null, 1535);
                c9528m02.m15773k(null, m5214a2);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2834O(m5214a2, null), 3);
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                EnumC2913l enumC2913l = (EnumC2913l) obj;
                AbstractC5444k.m9028h(enumC2913l, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m03 = C2880c2.f10345y0;
                C2917m c2917m3 = (C2917m) c9528m03.getValue();
                AbstractC5444k.m9028h(c2917m3, "it");
                C2917m m5214a3 = C2917m.m5214a(c2917m3, 0, null, 0, 0, false, null, 0, 0, enumC2913l, null, null, 1791);
                c9528m03.m15773k(null, m5214a3);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2834O(m5214a3, null), 3);
                return C0900B.f3255a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                EnumC2909k enumC2909k = (EnumC2909k) obj;
                AbstractC5444k.m9028h(enumC2909k, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m04 = C2880c2.f10345y0;
                C2917m c2917m4 = (C2917m) c9528m04.getValue();
                AbstractC5444k.m9028h(c2917m4, "it");
                C2917m m5214a4 = C2917m.m5214a(c2917m4, 0, null, 0, 0, false, enumC2909k, 0, 0, null, null, null, 2015);
                c9528m04.m15773k(null, m5214a4);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2834O(m5214a4, null), 3);
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m05 = C2880c2.f10345y0;
                C2917m c2917m5 = (C2917m) c9528m05.getValue();
                AbstractC5444k.m9028h(c2917m5, "it");
                C2917m m5214a5 = C2917m.m5214a(c2917m5, 0, null, 0, 0, booleanValue, null, 0, 0, null, null, null, 2031);
                c9528m05.m15773k(null, m5214a5);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2834O(m5214a5, null), 3);
                return C0900B.f3255a;
            case 16:
                EnumC2905j enumC2905j = (EnumC2905j) obj;
                AbstractC5444k.m9028h(enumC2905j, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m06 = C2880c2.f10345y0;
                C2917m c2917m6 = (C2917m) c9528m06.getValue();
                AbstractC5444k.m9028h(c2917m6, "it");
                C2917m m5214a6 = C2917m.m5214a(c2917m6, 0, null, 0, 0, false, null, 0, 0, null, null, enumC2905j, 1023);
                c9528m06.m15773k(null, m5214a6);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2834O(m5214a6, null), 3);
                return C0900B.f3255a;
            case 17:
                int intValue6 = ((Number) obj).intValue();
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m07 = C2880c2.f10345y0;
                C2917m c2917m7 = (C2917m) c9528m07.getValue();
                AbstractC5444k.m9028h(c2917m7, "it");
                C2917m m5214a7 = C2917m.m5214a(c2917m7, AbstractC3487a.m6301E(intValue6, 0, 100), null, 0, 0, false, null, 0, 0, null, null, null, 2046);
                c9528m07.m15773k(null, m5214a7);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2834O(m5214a7, null), 3);
                return C0900B.f3255a;
            case 18:
                EnumC2901i enumC2901i = (EnumC2901i) obj;
                AbstractC5444k.m9028h(enumC2901i, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m08 = C2880c2.f10345y0;
                C2917m c2917m8 = (C2917m) c9528m08.getValue();
                AbstractC5444k.m9028h(c2917m8, "it");
                C2917m m5214a8 = C2917m.m5214a(c2917m8, 0, enumC2901i, 0, 0, false, null, 0, 0, null, null, null, 2045);
                c9528m08.m15773k(null, m5214a8);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2834O(m5214a8, null), 3);
                return C0900B.f3255a;
            case 19:
                int intValue7 = ((Number) obj).intValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5165g0(intValue7);
                return C0900B.f3255a;
            case 20:
                int intValue8 = ((Number) obj).intValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5166h0(intValue8);
                return C0900B.f3255a;
            case 21:
                ((C4077H0) this.f22094n).m7250n(((Number) obj).intValue());
                return C0900B.f3255a;
            case 22:
                ((C4077H0) this.f22094n).m7250n(((Number) obj).intValue());
                return C0900B.f3255a;
            case 23:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                C2880c2 c2880c2 = (C2880c2) this.f22094n;
                C9528m0 c9528m09 = C2880c2.f10122I1;
                C0436f c0436f = C2880c2.f10144M3;
                c2880c2.getClass();
                C2880c2.m5159d0(c0436f, booleanValue2, c9528m09);
                return C0900B.f3255a;
            case 24:
                EnumC4915F0 enumC4915F0 = (EnumC4915F0) obj;
                AbstractC5444k.m9028h(enumC4915F0, "p0");
                ((C4954X0) this.f22094n).m8204g(enumC4915F0);
                return C0900B.f3255a;
            case 25:
                EnumC4915F0 enumC4915F02 = (EnumC4915F0) obj;
                AbstractC5444k.m9028h(enumC4915F02, "p0");
                ((C4954X0) this.f22094n).m8204g(enumC4915F02);
                return C0900B.f3255a;
            case 26:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "p0");
                ((C5364k) this.f22094n).getClass();
                return Boolean.valueOf(C5364k.m8852k(str2));
            case 27:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "p0");
                ((C5364k) this.f22094n).getClass();
                return Boolean.valueOf(C5364k.m8852k(str3));
            case 28:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "p0");
                ((C5364k) this.f22094n).getClass();
                return Boolean.valueOf(C5364k.m8852k(str4));
            default:
                JSONObject jSONObject = (JSONObject) obj;
                AbstractC5444k.m9028h(jSONObject, "p0");
                return C5274J.m8787a((C5274J) this.f22094n, jSONObject);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1799C0() {
        super(1, 0, C2466i4.class, C2466i4.f8928b, "isNameDenied", "isNameDenied$app_mobileRelease(Ljava/net/UnknownHostException;)Z");
        this.f6423u = 7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1799C0(int i8, Object obj) {
        super(1, 0, C2588r0.class, obj, "cachedPostId", "cachedPostId(I)Ljava/lang/String;");
        this.f6423u = i8;
        switch (i8) {
            case 2:
                super(1, 0, C2588r0.class, obj, "forgetPostId", "forgetPostId(I)V");
                break;
            case 3:
                super(1, 0, C2501kb.class, obj, "cachedTitleId", "cachedTitleId(I)Ljava/lang/String;");
                break;
            case 4:
                super(1, 0, C2501kb.class, obj, "forgetTitleId", "forgetTitleId(I)V");
                break;
            case 5:
                super(1, 0, C2243Rc.class, obj, "cachedSubjectPath", "cachedSubjectPath(I)Ljava/lang/String;");
                break;
            case 6:
                super(1, 0, C2243Rc.class, obj, "forgetSubjectPath", "forgetSubjectPath(I)V");
                break;
            case 24:
                super(1, 0, C4954X0.class, obj, "loadMore", "loadMore(Lcom/anilili/ui/home/HomeSection;)V");
                break;
            default:
                break;
        }
    }
}
