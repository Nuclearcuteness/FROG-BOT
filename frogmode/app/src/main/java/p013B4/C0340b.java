package p013B4;

import java.net.URI;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p015B6.C0368f;
import p015B6.C0371i;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.C1127I;
import p091K4.C2642uc;
import p109M4.C3028Y;
import p125O4.C3355a1;
import p125O4.C3365c1;
import p125O4.C3374e0;
import p125O4.EnumC3360b1;
import p159S4.AbstractC4069E1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p221Z6.AbstractC5851d;
import p266e7.C7045l;
import p290h4.AbstractC7578i;
import p423w7.C11852i;
import p439y6.AbstractC12273a;
import p439y6.EnumC12276d;
import p442z0.AbstractC12295c;

/* renamed from: B4.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0340b implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f1137m;

    public /* synthetic */ C0340b(int i8) {
        this.f1137m = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01df  */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        String str;
        Object obj2;
        URI uri;
        String scheme;
        str = "";
        String str2 = null;
        str2 = null;
        switch (this.f1137m) {
            case 0:
                return Boolean.TRUE;
            case 1:
                Byte b8 = (Byte) obj;
                b8.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b8}, 1));
            case 2:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                return C0900B.f3255a;
            case 3:
                C11852i c11852i2 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i2, "$this$Json");
                c11852i2.f50154c = true;
                c11852i2.f50152a = true;
                return C0900B.f3255a;
            case 4:
                C11852i c11852i3 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i3, "$this$Json");
                c11852i3.f50154c = true;
                return C0900B.f3255a;
            case 5:
                C11852i c11852i4 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i4, "$this$Json");
                c11852i4.f50154c = true;
                c11852i4.f50152a = true;
                return C0900B.f3255a;
            case 6:
                C11852i c11852i5 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i5, "$this$Json");
                c11852i5.f50154c = true;
                c11852i5.f50152a = true;
                return C0900B.f3255a;
            case 7:
                C11852i c11852i6 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i6, "$this$Json");
                c11852i6.f50154c = true;
                c11852i6.f50152a = true;
                return C0900B.f3255a;
            case 8:
                C11852i c11852i7 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i7, "$this$Json");
                c11852i7.f50154c = true;
                return C0900B.f3255a;
            case 9:
                C2642uc c2642uc = (C2642uc) obj;
                AbstractC5444k.m9028h(c2642uc, "it");
                return "season/" + c2642uc.f9476a;
            case 10:
                C2642uc c2642uc2 = (C2642uc) obj;
                AbstractC5444k.m9028h(c2642uc2, "it");
                return c2642uc2.f9478c;
            case 11:
                C11852i c11852i8 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i8, "$this$Json");
                c11852i8.f50154c = true;
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C11852i c11852i9 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i9, "$this$Json");
                c11852i9.f50152a = true;
                c11852i9.f50153b = false;
                c11852i9.f50154c = true;
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "match");
                try {
                    uri = new URI(c7045l.m12319c());
                    scheme = uri.getScheme();
                } catch (Throwable th) {
                    obj2 = AbstractC4759u.m7903z(th);
                }
                if (scheme != null) {
                    String lowerCase = scheme.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    String host = uri.getHost();
                    if (host != null) {
                        if (uri.getPort() >= 0) {
                            str = ":" + uri.getPort();
                        }
                        obj2 = lowerCase + "://" + host + str + "/<redacted>";
                        return (String) (obj2 instanceof C0913l ? "<redacted-url>" : obj2);
                    }
                }
                obj2 = "<redacted-url>";
                return (String) (obj2 instanceof C0913l ? "<redacted-url>" : obj2);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "match");
                String str3 = (String) ((C1127I) c7045l2.m12317a()).get(1);
                String str4 = (String) ((C1127I) c7045l2.m12317a()).get(4);
                AbstractC5444k.m9028h(str4, "<this>");
                Character valueOf = str4.length() == 0 ? null : Character.valueOf(str4.charAt(0));
                if (valueOf != null) {
                    char charValue = valueOf.charValue();
                    if (charValue != '\'' && charValue != '\"') {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        str2 = valueOf.toString();
                    }
                }
                str = str2 != null ? str2 : "";
                Object obj3 = ((C1127I) c7045l2.m12317a()).get(2);
                Object obj4 = ((C1127I) c7045l2.m12317a()).get(3);
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append(obj3);
                sb.append(str3);
                sb.append(obj4);
                sb.append(str);
                return AbstractC5147m.m8448s(sb, "<redacted>", str);
            case AbstractC12295c.f51960e /* 15 */:
                C3028Y c3028y = (C3028Y) obj;
                AbstractC5444k.m9028h(c3028y, "it");
                String str5 = c3028y.f10925o;
                String str6 = c3028y.f10930t;
                long m5316l = C3028Y.m5316l(c3028y.f10913c);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str5);
                sb2.append(":");
                sb2.append(str6);
                sb2.append(":");
                return AbstractC4069E1.m7230p(m5316l, "ms", sb2);
            case 16:
                C11852i c11852i10 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i10, "$this$Json");
                c11852i10.f50154c = true;
                c11852i10.f50152a = true;
                return C0900B.f3255a;
            case 17:
                C11852i c11852i11 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i11, "$this$Json");
                c11852i11.f50154c = true;
                c11852i11.f50152a = true;
                return C0900B.f3255a;
            case 18:
                C3374e0 c3374e0 = (C3374e0) obj;
                AbstractC5444k.m9028h(c3374e0, "it");
                C3365c1 c3365c1 = (C3365c1) ((Map) C3355a1.f12088d.getValue()).get(c3374e0.m6058c());
                return Boolean.valueOf((c3365c1 != null ? c3365c1.m6012c() : null) != EnumC3360b1.f12108n);
            case 19:
                C0368f c0368f = (C0368f) obj;
                AbstractC5444k.m9028h(c0368f, "$this$hazeEffect");
                c0368f.m873C0(C0371i.m889a());
                return C0900B.f3255a;
            case 20:
                AbstractC5444k.m9028h(obj, "it");
                return Integer.valueOf(AbstractC5851d.f23062n.mo9635c(2147418112) + 65536);
            case 21:
                return Boolean.valueOf(obj == null);
            case 22:
                return obj;
            case 23:
                return C0900B.f3255a;
            case 24:
                return (AbstractC7578i) obj;
            case 25:
                AbstractC12273a abstractC12273a = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                return abstractC12273a.f51859h;
            case 26:
                AbstractC12273a abstractC12273a2 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a2, "scheme");
                return Double.valueOf(abstractC12273a2.f51854c ? 80.0d : 40.0d);
            case 27:
                AbstractC12273a abstractC12273a3 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a3, "scheme");
                return abstractC12273a3.f51856e;
            case 28:
                AbstractC12273a abstractC12273a4 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a4, "scheme");
                boolean z8 = abstractC12273a4.f51853b == EnumC12276d.f51865m;
                boolean z9 = abstractC12273a4.f51854c;
                if (z8) {
                    r4 = z9 ? 100.0d : 0.0d;
                } else if (z9) {
                    r4 = 80.0d;
                }
                return Double.valueOf(r4);
            default:
                AbstractC12273a abstractC12273a5 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a5, "scheme");
                return abstractC12273a5.f51857f;
        }
    }
}
