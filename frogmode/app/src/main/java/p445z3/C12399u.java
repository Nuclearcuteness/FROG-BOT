package p445z3;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p266e7.AbstractC7056w;

/* renamed from: z3.u */
/* loaded from: classes.dex */
public final class C12399u extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f52331n;

    /* renamed from: o */
    public final /* synthetic */ C12400v f52332o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12399u(C12400v c12400v, int i8) {
        super(0);
        this.f52331n = i8;
        this.f52332o = c12400v;
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v22, types: [E6.g, java.lang.Object] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        List list;
        switch (this.f52331n) {
            case 0:
                C0911j c0911j = (C0911j) this.f52332o.f52342h.getValue();
                return (c0911j == null || (list = (List) c0911j.f3268m) == null) ? new ArrayList() : list;
            case 1:
                String str = this.f52332o.f52335a;
                if (Uri.parse(str).getFragment() == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                String fragment = Uri.parse(str).getFragment();
                StringBuilder sb = new StringBuilder();
                AbstractC5444k.m9025e(fragment);
                C12400v.m19640a(fragment, arrayList, sb);
                String sb2 = sb.toString();
                AbstractC5444k.m9027g(sb2, "fragRegex.toString()");
                return new C0911j(arrayList, sb2);
            case 2:
                String str2 = (String) this.f52332o.f52344j.getValue();
                if (str2 != null) {
                    return Pattern.compile(str2, 2);
                }
                return null;
            case 3:
                C0911j c0911j2 = (C0911j) this.f52332o.f52342h.getValue();
                if (c0911j2 != null) {
                    return (String) c0911j2.f3269n;
                }
                return null;
            case 4:
                String str3 = this.f52332o.f52335a;
                return Boolean.valueOf((str3 == null || Uri.parse(str3).getQuery() == null) ? false : true);
            case 5:
                this.f52332o.getClass();
                return null;
            case 6:
                String str4 = this.f52332o.f52337c;
                if (str4 != null) {
                    return Pattern.compile(str4, 2);
                }
                return null;
            default:
                C12400v c12400v = this.f52332o;
                c12400v.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Boolean) c12400v.f52339e.getValue()).booleanValue()) {
                    String str5 = c12400v.f52335a;
                    Uri parse = Uri.parse(str5);
                    for (String str6 : parse.getQueryParameterNames()) {
                        StringBuilder sb3 = new StringBuilder();
                        List<String> queryParameters = parse.getQueryParameters(str6);
                        int i8 = 1;
                        if (queryParameters.size() > 1) {
                            throw new IllegalArgumentException(AbstractC5147m.m8445p("Query parameter ", str6, " must only be present once in ", str5, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                        }
                        String str7 = (String) AbstractC1147p.m2301M0(queryParameters);
                        if (str7 == null) {
                            c12400v.f52341g = true;
                            str7 = str6;
                        }
                        Matcher matcher = C12400v.f52334n.matcher(str7);
                        C12398t c12398t = new C12398t();
                        int i9 = 0;
                        while (matcher.find()) {
                            String group = matcher.group(i8);
                            AbstractC5444k.m9026f(group, "null cannot be cast to non-null type kotlin.String");
                            c12398t.f52330b.add(group);
                            AbstractC5444k.m9027g(str7, "queryParam");
                            String substring = str7.substring(i9, matcher.start());
                            AbstractC5444k.m9027g(substring, "substring(...)");
                            sb3.append(Pattern.quote(substring));
                            sb3.append("(.+?)?");
                            i9 = matcher.end();
                            i8 = 1;
                        }
                        if (i9 < str7.length()) {
                            String substring2 = str7.substring(i9);
                            AbstractC5444k.m9027g(substring2, "substring(...)");
                            sb3.append(Pattern.quote(substring2));
                        }
                        String sb4 = sb3.toString();
                        AbstractC5444k.m9027g(sb4, "argRegex.toString()");
                        c12398t.f52329a = AbstractC7056w.m12388F0(sb4, ".*", "\\E.*\\Q", false);
                        AbstractC5444k.m9027g(str6, "paramName");
                        linkedHashMap.put(str6, c12398t);
                    }
                }
                return linkedHashMap;
        }
    }
}
