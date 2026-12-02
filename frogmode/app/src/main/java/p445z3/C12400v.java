package p445z3;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0916o;
import p041E6.EnumC0909h;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10108l;
import p408v0.C11424c;
import p442z0.AbstractC12295c;

/* renamed from: z3.v */
/* loaded from: classes.dex */
public final class C12400v {

    /* renamed from: m */
    public static final Pattern f52333m = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* renamed from: n */
    public static final Pattern f52334n = Pattern.compile("\\{(.+?)\\}");

    /* renamed from: a */
    public final String f52335a;

    /* renamed from: b */
    public final ArrayList f52336b;

    /* renamed from: c */
    public final String f52337c;

    /* renamed from: d */
    public final C0916o f52338d;

    /* renamed from: e */
    public final C0916o f52339e;

    /* renamed from: f */
    public final Object f52340f;

    /* renamed from: g */
    public boolean f52341g;

    /* renamed from: h */
    public final Object f52342h;

    /* renamed from: i */
    public final Object f52343i;

    /* renamed from: j */
    public final Object f52344j;

    /* renamed from: k */
    public final C0916o f52345k;

    /* renamed from: l */
    public final boolean f52346l;

    public C12400v(String str) {
        this.f52335a = str;
        ArrayList arrayList = new ArrayList();
        this.f52336b = arrayList;
        this.f52338d = AbstractC12295c.m19507B(new C12399u(this, 6));
        this.f52339e = AbstractC12295c.m19507B(new C12399u(this, 4));
        EnumC0909h enumC0909h = EnumC0909h.f3266o;
        this.f52340f = AbstractC12295c.m19506A(enumC0909h, new C12399u(this, 7));
        this.f52342h = AbstractC12295c.m19506A(enumC0909h, new C12399u(this, 1));
        this.f52343i = AbstractC12295c.m19506A(enumC0909h, new C12399u(this, 0));
        this.f52344j = AbstractC12295c.m19506A(enumC0909h, new C12399u(this, 3));
        this.f52345k = AbstractC12295c.m19507B(new C12399u(this, 2));
        AbstractC12295c.m19507B(new C12399u(this, 5));
        StringBuilder sb = new StringBuilder("^");
        if (!f52333m.matcher(str).find()) {
            sb.append("http[s]?://");
        }
        Matcher matcher = Pattern.compile("(\\?|\\#|$)").matcher(str);
        matcher.find();
        String substring = str.substring(0, matcher.start());
        AbstractC5444k.m9027g(substring, "substring(...)");
        m19640a(substring, arrayList, sb);
        this.f52346l = (AbstractC7049p.m12340O0(sb, ".*", false) || AbstractC7049p.m12340O0(sb, "([^/]+?)", false)) ? false : true;
        sb.append("($|(\\?(.)*)|(\\#(.)*))");
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "uriRegex.toString()");
        this.f52337c = AbstractC7056w.m12388F0(sb2, ".*", "\\E.*\\Q", false);
    }

    /* renamed from: a */
    public static void m19640a(String str, ArrayList arrayList, StringBuilder sb) {
        Matcher matcher = f52334n.matcher(str);
        int i8 = 0;
        while (matcher.find()) {
            String group = matcher.group(1);
            AbstractC5444k.m9026f(group, "null cannot be cast to non-null type kotlin.String");
            arrayList.add(group);
            if (matcher.start() > i8) {
                String substring = str.substring(i8, matcher.start());
                AbstractC5444k.m9027g(substring, "substring(...)");
                sb.append(Pattern.quote(substring));
            }
            sb.append("([^/]*?|)");
            i8 = matcher.end();
        }
        if (i8 < str.length()) {
            String substring2 = str.substring(i8);
            AbstractC5444k.m9027g(substring2, "substring(...)");
            sb.append(Pattern.quote(substring2));
        }
    }

    /* renamed from: g */
    public static void m19641g(Bundle bundle, String str, String str2, C12385g c12385g) {
        if (c12385g == null) {
            bundle.putString(str, str2);
            return;
        }
        AbstractC12375P abstractC12375P = c12385g.f52278a;
        AbstractC5444k.m9028h(str, "key");
        abstractC12375P.mo19612e(bundle, str, abstractC12375P.mo19611d(str2));
    }

    /* renamed from: b */
    public final int m19642b(Uri uri) {
        if (uri == null) {
            return 0;
        }
        String str = this.f52335a;
        List<String> pathSegments = uri.getPathSegments();
        List<String> pathSegments2 = Uri.parse(str).getPathSegments();
        AbstractC5444k.m9027g(pathSegments, "requestedPathSegments");
        AbstractC5444k.m9027g(pathSegments2, "uriPathSegments");
        Set m2336v1 = AbstractC1147p.m2336v1(pathSegments);
        m2336v1.retainAll(AbstractC1154w.m2362w0(pathSegments2));
        return m2336v1.size();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [E6.g, java.lang.Object] */
    /* renamed from: c */
    public final ArrayList m19643c() {
        ArrayList arrayList = this.f52336b;
        Collection values = ((Map) this.f52340f.getValue()).values();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            AbstractC1154w.m2361v0(arrayList2, ((C12398t) it.next()).f52330b);
        }
        return AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(arrayList, arrayList2), (List) this.f52343i.getValue());
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [E6.g, java.lang.Object] */
    /* renamed from: d */
    public final Bundle m19644d(Uri uri, LinkedHashMap linkedHashMap) {
        AbstractC5444k.m9028h(uri, "deepLink");
        AbstractC5444k.m9028h(linkedHashMap, "arguments");
        Pattern pattern = (Pattern) this.f52338d.getValue();
        Matcher matcher = pattern != null ? pattern.matcher(uri.toString()) : null;
        if (matcher != null && matcher.matches()) {
            Bundle bundle = new Bundle();
            if (m19645e(matcher, bundle, linkedHashMap) && (!((Boolean) this.f52339e.getValue()).booleanValue() || m19646f(uri, bundle, linkedHashMap))) {
                String fragment = uri.getFragment();
                Pattern pattern2 = (Pattern) this.f52345k.getValue();
                Matcher matcher2 = pattern2 != null ? pattern2.matcher(String.valueOf(fragment)) : null;
                if (matcher2 != null && matcher2.matches()) {
                    List list = (List) this.f52343i.getValue();
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                    int i8 = 0;
                    for (Object obj : list) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        String str = (String) obj;
                        String decode = Uri.decode(matcher2.group(i9));
                        C12385g c12385g = (C12385g) linkedHashMap.get(str);
                        try {
                            AbstractC5444k.m9027g(decode, "value");
                            m19641g(bundle, str, decode, c12385g);
                            arrayList.add(C0900B.f3255a);
                            i8 = i9;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
                if (AbstractC10108l.m16132k0(linkedHashMap, new C11424c(6, bundle)).isEmpty()) {
                    return bundle;
                }
            }
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m19645e(Matcher matcher, Bundle bundle, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = this.f52336b;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            int i10 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            String str = (String) obj;
            String decode = Uri.decode(matcher.group(i10));
            C12385g c12385g = (C12385g) linkedHashMap.get(str);
            try {
                AbstractC5444k.m9027g(decode, "value");
                m19641g(bundle, str, decode, c12385g);
                arrayList2.add(C0900B.f3255a);
                i8 = i10;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C12400v)) {
            return false;
        }
        return this.f52335a.equals(((C12400v) obj).f52335a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [E6.g, java.lang.Object] */
    /* renamed from: f */
    public final boolean m19646f(Uri uri, Bundle bundle, LinkedHashMap linkedHashMap) {
        Object obj;
        boolean z8;
        Object obj2;
        String query;
        C12400v c12400v = this;
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        for (Map.Entry entry : ((Map) c12400v.f52340f.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            C12398t c12398t = (C12398t) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (c12400v.f52341g && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = AbstractC4759u.m7871M(query);
            }
            AbstractC5444k.m9027g(queryParameters, "inputParams");
            C0900B c0900b = C0900B.f3255a;
            Bundle m15023h = AbstractC8970b.m15023h(new C0911j[0]);
            ArrayList arrayList = c12398t.f52330b;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj3 = arrayList.get(i8);
                i8++;
                String str2 = (String) obj3;
                C12385g c12385g = (C12385g) linkedHashMap2.get(str2);
                AbstractC12375P abstractC12375P = c12385g != null ? c12385g.f52278a : null;
                if ((abstractC12375P instanceof C12368I) && !c12385g.f52280c) {
                    switch (((C12368I) abstractC12375P).f52245l) {
                        case 0:
                            obj2 = new boolean[0];
                            break;
                        case 1:
                            obj2 = new float[0];
                            break;
                        case 2:
                            obj2 = new int[0];
                            break;
                        case 3:
                            obj2 = new long[0];
                            break;
                        default:
                            obj2 = new String[0];
                            break;
                    }
                    abstractC12375P.mo19612e(m15023h, str2, obj2);
                }
            }
            for (String str3 : queryParameters) {
                String str4 = c12398t.f52329a;
                Matcher matcher = str4 != null ? Pattern.compile(str4, 32).matcher(str3) : null;
                if (matcher == null || !matcher.matches()) {
                    return false;
                }
                ArrayList arrayList2 = c12398t.f52330b;
                ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                int size2 = arrayList2.size();
                int i9 = 0;
                int i10 = 0;
                while (i10 < size2) {
                    Object obj4 = arrayList2.get(i10);
                    i10++;
                    int i11 = i9 + 1;
                    if (i9 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    String str5 = (String) obj4;
                    String group = matcher.group(i11);
                    if (group == null) {
                        group = "";
                    }
                    String str6 = group;
                    C12385g c12385g2 = (C12385g) linkedHashMap2.get(str5);
                    if (m15023h.containsKey(str5)) {
                        if (m15023h.containsKey(str5)) {
                            if (c12385g2 != null) {
                                AbstractC12375P abstractC12375P2 = c12385g2.f52278a;
                                Object mo19608a = abstractC12375P2.mo19608a(str5, m15023h);
                                if (!m15023h.containsKey(str5)) {
                                    throw new IllegalArgumentException("There is no previous value in this bundle.");
                                }
                                abstractC12375P2.mo19612e(m15023h, str5, abstractC12375P2.mo19610c(mo19608a, str6));
                            }
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        obj = Boolean.valueOf(z8);
                        arrayList3.add(obj);
                        linkedHashMap2 = linkedHashMap;
                        i9 = i11;
                    } else {
                        m19641g(m15023h, str5, str6, c12385g2);
                        obj = c0900b;
                        arrayList3.add(obj);
                        linkedHashMap2 = linkedHashMap;
                        i9 = i11;
                    }
                }
                linkedHashMap2 = linkedHashMap;
            }
            bundle.putAll(m15023h);
            c12400v = this;
            linkedHashMap2 = linkedHashMap;
        }
        return true;
    }

    public final int hashCode() {
        return this.f52335a.hashCode() * 961;
    }
}
