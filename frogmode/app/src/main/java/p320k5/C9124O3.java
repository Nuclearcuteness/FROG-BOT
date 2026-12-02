package p320k5;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.chromium.net.UrlRequest;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p050F6.C1127I;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p136P7.InterfaceC3590l;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p259d7.C6892c;
import p259d7.C6901l;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p375q7.C10725c;
import p395t2.AbstractC10980c;
import p423w7.C11852i;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12476J;

/* renamed from: k5.O3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9124O3 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f38330m;

    public /* synthetic */ C9124O3(int i8) {
        this.f38330m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String str;
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = false;
        switch (this.f38330m) {
            case 0:
                String str2 = (String) obj;
                String m17932n = AbstractC10980c.m17932n(str2, "sourceLine", str2);
                if (!AbstractC7056w.m12391I0(m17932n, "#EXTINF", true)) {
                    return null;
                }
                C6892c m12321c = C7047n.m12321c(C9352m4.f39419j, m17932n);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C6901l c6901l = new C6901l(m12321c);
                while (c6901l.hasNext()) {
                    C7045l c7045l = (C7045l) c6901l.next();
                    String str3 = (String) ((C1127I) c7045l.m12317a()).get(1);
                    Locale locale = Locale.ROOT;
                    linkedHashMap.put(AbstractC0203L.m516q(locale, "ROOT", str3, locale, "toLowerCase(...)"), ((C1127I) c7045l.m12317a()).get(2));
                }
                C9352m4 c9352m4 = C9352m4.f39410a;
                String obj2 = AbstractC7049p.m12333E1(AbstractC7049p.m12375x1(',', m17932n, m17932n)).toString();
                if (AbstractC7049p.m12354c1(obj2) && (obj2 = (String) linkedHashMap.get("tvg-name")) == null) {
                    obj2 = "";
                }
                String m15560i = C9352m4.m15560i(obj2);
                if (AbstractC7049p.m12354c1(m15560i)) {
                    return null;
                }
                String str4 = (String) linkedHashMap.get("tvg-logo");
                if (str4 == null) {
                    str4 = "";
                }
                str = AbstractC7056w.m12391I0(str4, "https://", false) ? str4 : null;
                if (str == null) {
                    str = "";
                }
                String str5 = (String) linkedHashMap.get("tvg-id");
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = (String) linkedHashMap.get("group-title");
                return new C9168T3(m15560i, str, str5, str6 != null ? str6 : "");
            case 1:
                C9168T3 c9168t3 = (C9168T3) obj;
                AbstractC5444k.m9028h(c9168t3, "it");
                C9352m4 c9352m42 = C9352m4.f39410a;
                return C9352m4.m15575z(c9168t3.f38559a);
            case 2:
                C9177U3 c9177u3 = (C9177U3) obj;
                AbstractC5444k.m9028h(c9177u3, "it");
                return c9177u3.f38602b;
            case 3:
                C9177U3 c9177u32 = (C9177U3) obj;
                AbstractC5444k.m9028h(c9177u32, "it");
                return c9177u32.f38604d;
            case 4:
                C9177U3 c9177u33 = (C9177U3) obj;
                AbstractC5444k.m9028h(c9177u33, "it");
                return Boolean.valueOf(AbstractC5444k.m9023c(c9177u33.f38607g.f38676b, "famelack"));
            case 5:
                C9186V3 c9186v3 = (C9186V3) obj;
                AbstractC5444k.m9028h(c9186v3, "it");
                if (AbstractC5444k.m9023c(c9186v3.f38676b, "daddy-live") && AbstractC5444k.m9023c(c9186v3.f38682h, "catalog")) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 6:
                C9399r6 c9399r6 = (C9399r6) obj;
                AbstractC5444k.m9028h(c9399r6, "it");
                return c9399r6.f39667a + ":" + c9399r6.f39668b;
            case 7:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry, "it");
                return entry.getKey() + ":" + entry.getValue();
            case 8:
                Map.Entry entry2 = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry2, "it");
                return entry2.getKey() + ":" + ((C9295g7) entry2.getValue()).f39192a + ":" + ((C9295g7) entry2.getValue()).f39193b + ":" + ((C9295g7) entry2.getValue()).f39194c;
            case 9:
                C12476J c12476j = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j, "response");
                if (c12476j.m19739e()) {
                    AbstractC12477K abstractC12477K = c12476j.f52606s;
                    str = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    return new JSONObject(str != null ? str : "");
                }
                throw new IllegalStateException(("Movie/TV catalogue HTTP " + c12476j.f52603p).toString());
            case 10:
                AbstractC5444k.m9028h((String) obj, "it");
                return new C10725c();
            case 11:
                Throwable th = (Throwable) obj;
                AbstractC5444k.m9028h(th, "it");
                return th.getCause();
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C12476J c12476j2 = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j2, "response");
                if (!c12476j2.m19739e()) {
                    throw new C9126O5(c12476j2.f52603p);
                }
                AbstractC12477K abstractC12477K2 = c12476j2.f52606s;
                str = abstractC12477K2 != null ? abstractC12477K2.m19744m() : null;
                String str7 = str != null ? str : "";
                if (AbstractC7049p.m12354c1(str7)) {
                    throw new IllegalStateException("Source returned an empty response");
                }
                return str7;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C12476J c12476j3 = (C12476J) obj;
                if (!c12476j3.m19739e()) {
                    throw new C9126O5(c12476j3.f52603p);
                }
                byte[] m19743c = c12476j3.m19741l(1048577L).m19743c();
                if (m19743c.length <= 1048576) {
                    return new JSONObject(new String(m19743c, AbstractC7034a.f28352a));
                }
                throw new IllegalStateException("Source response exceeded the media catalogue limit");
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                JSONObject jSONObject = (JSONObject) obj;
                AbstractC5444k.m9028h(jSONObject, "it");
                String optString = jSONObject.optString("text");
                AbstractC5444k.m9027g(optString, "optString(...)");
                return optString;
            case AbstractC12295c.f51960e /* 15 */:
                JSONObject jSONObject2 = (JSONObject) obj;
                AbstractC5444k.m9028h(jSONObject2, "it");
                String optString2 = jSONObject2.optString("text");
                AbstractC5444k.m9027g(optString2, "optString(...)");
                return optString2;
            case 16:
                JSONObject jSONObject3 = (JSONObject) obj;
                AbstractC5444k.m9028h(jSONObject3, "it");
                String optString3 = jSONObject3.optString("text");
                AbstractC5444k.m9027g(optString3, "optString(...)");
                return optString3;
            case 17:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                return c0900b;
            case 18:
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj;
                AbstractC5444k.m9028h(enumC9062H4, "it");
                return String.valueOf(enumC9062H4.f37946m);
            case 19:
                ((Integer) obj).getClass();
                C12470D c12470d = AbstractC9136P6.f38383a;
                return c0900b;
            case 20:
                C12476J c12476j4 = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j4, "it");
                if (!c12476j4.m19739e()) {
                    throw new IllegalStateException((AbstractC1148q.m2345h0(401, 403).contains(Integer.valueOf(c12476j4.f52603p)) ? "Check the account token for this server." : "The server could not return this library.").toString());
                }
                AbstractC12477K abstractC12477K3 = c12476j4.f52606s;
                if (abstractC12477K3 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                InterfaceC3590l mo2384l = abstractC12477K3.mo2384l();
                if (mo2384l.mo6574j(4194305L)) {
                    throw new IllegalStateException("The server response was too large.");
                }
                return new JSONObject(mo2384l.mo6583v());
            case 21:
                AbstractC5444k.m9028h((String) obj, "it");
                return "?";
            case 22:
                Byte b8 = (Byte) obj;
                b8.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b8}, 1));
            case 23:
                C12476J c12476j5 = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j5, "response");
                AbstractC12477K abstractC12477K4 = c12476j5.f52606s;
                if (abstractC12477K4 == null || !c12476j5.m19739e() || abstractC12477K4.mo2382e() > 2097152) {
                    return null;
                }
                InterfaceC3590l mo2384l2 = abstractC12477K4.mo2384l();
                if (mo2384l2.mo6574j(2097153L)) {
                    return null;
                }
                return mo2384l2.mo6583v();
            case 24:
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "it");
                String str8 = (String) ((C1127I) c7045l2.m12317a()).get(1);
                Locale locale2 = Locale.ROOT;
                return AbstractC0203L.m516q(locale2, "ROOT", str8, locale2, "toLowerCase(...)");
            case 25:
                AbstractC5444k.m9028h((String) obj, "it");
                return new C10725c();
            case 26:
                AbstractC5444k.m9028h((String) obj, "it");
                return new C10725c();
            case 27:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 28:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Show reader controls");
                return c0900b;
            default:
                return Integer.valueOf(-((Integer) obj).intValue());
        }
    }
}
