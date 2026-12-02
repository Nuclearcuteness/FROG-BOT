package p445z3;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p008B.AbstractC0203L;
import p041E6.C0916o;
import p050F6.AbstractC1147p;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p259d7.AbstractC6904o;
import p259d7.C6890a;
import p266e7.AbstractC7049p;
import p316k1.AbstractC8970b;
import p384s.C10818I;
import p384s.C10820K;

/* renamed from: z3.y */
/* loaded from: classes.dex */
public abstract class AbstractC12403y {

    /* renamed from: u */
    public static final /* synthetic */ int f52354u = 0;

    /* renamed from: m */
    public final String f52355m;

    /* renamed from: n */
    public C12360A f52356n;

    /* renamed from: o */
    public final ArrayList f52357o;

    /* renamed from: p */
    public final C10818I f52358p;

    /* renamed from: q */
    public final LinkedHashMap f52359q;

    /* renamed from: r */
    public int f52360r;

    /* renamed from: s */
    public String f52361s;

    /* renamed from: t */
    public C0916o f52362t;

    static {
        new LinkedHashMap();
    }

    public AbstractC12403y(AbstractC12377S abstractC12377S) {
        AbstractC5444k.m9028h(abstractC12377S, "navigator");
        LinkedHashMap linkedHashMap = C12378T.f52265b;
        this.f52355m = AbstractC8970b.m15040y(abstractC12377S.getClass());
        this.f52357o = new ArrayList();
        this.f52358p = new C10818I(0);
        this.f52359q = new LinkedHashMap();
    }

    /* renamed from: a */
    public final Bundle m19648a(Bundle bundle) {
        Object obj;
        LinkedHashMap linkedHashMap = this.f52359q;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            C12385g c12385g = (C12385g) entry.getValue();
            c12385g.getClass();
            AbstractC5444k.m9028h(str, "name");
            if (c12385g.f52280c && (obj = c12385g.f52281d) != null) {
                c12385g.f52278a.mo19612e(bundle2, str, obj);
            }
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                C12385g c12385g2 = (C12385g) entry2.getValue();
                c12385g2.getClass();
                AbstractC5444k.m9028h(str2, "name");
                AbstractC12375P abstractC12375P = c12385g2.f52278a;
                if (c12385g2.f52279b || !bundle2.containsKey(str2) || bundle2.get(str2) != null) {
                    try {
                        abstractC12375P.mo19608a(str2, bundle2);
                    } catch (ClassCastException unused) {
                    }
                }
                StringBuilder m8452w = AbstractC5147m.m8452w("Wrong argument type for '", str2, "' in argument bundle. ");
                m8452w.append(abstractC12375P.mo19609b());
                m8452w.append(" expected.");
                throw new IllegalArgumentException(m8452w.toString().toString());
            }
        }
        return bundle2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        boolean z8;
        int size;
        LinkedHashMap linkedHashMap;
        boolean z9;
        if (this != obj) {
            if (obj != null && (obj instanceof AbstractC12403y)) {
                AbstractC12403y abstractC12403y = (AbstractC12403y) obj;
                boolean m9023c = AbstractC5444k.m9023c(this.f52357o, abstractC12403y.f52357o);
                C10818I c10818i = this.f52358p;
                int m17381f = c10818i.m17381f();
                C10818I c10818i2 = abstractC12403y.f52358p;
                if (m17381f == c10818i2.m17381f()) {
                    Iterator it = ((C6890a) AbstractC6904o.m12202o0(new C10820K(c10818i))).iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        if (!AbstractC5444k.m9023c(c10818i.m17378c(intValue), c10818i2.m17378c(intValue))) {
                        }
                    }
                    z8 = true;
                    LinkedHashMap linkedHashMap2 = this.f52359q;
                    size = linkedHashMap2.size();
                    linkedHashMap = abstractC12403y.f52359q;
                    if (size == linkedHashMap.size()) {
                        for (Map.Entry entry : (Iterable) AbstractC1147p.m2292D0(linkedHashMap2.entrySet()).f3957b) {
                            if (linkedHashMap.containsKey(entry.getKey()) && AbstractC5444k.m9023c(linkedHashMap.get(entry.getKey()), entry.getValue())) {
                            }
                        }
                        z9 = true;
                        if (this.f52360r == abstractC12403y.f52360r || !AbstractC5444k.m9023c(this.f52361s, abstractC12403y.f52361s) || !m9023c || !z8 || !z9) {
                        }
                    }
                    z9 = false;
                    if (this.f52360r == abstractC12403y.f52360r) {
                    }
                }
                z8 = false;
                LinkedHashMap linkedHashMap22 = this.f52359q;
                size = linkedHashMap22.size();
                linkedHashMap = abstractC12403y.f52359q;
                if (size == linkedHashMap.size()) {
                }
                z9 = false;
                if (this.f52360r == abstractC12403y.f52360r) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public final boolean m19649h(String str, Bundle bundle) {
        Object obj;
        Object obj2;
        AbstractC5444k.m9028h(str, "route");
        if (AbstractC5444k.m9023c(this.f52361s, str)) {
            return true;
        }
        C12401w m19650k = m19650k(str);
        if (equals(m19650k != null ? m19650k.f52347m : null)) {
            if (bundle == null) {
                m19650k.getClass();
                return false;
            }
            Bundle bundle2 = m19650k.f52348n;
            if (bundle2 != null) {
                Set<String> keySet = bundle2.keySet();
                AbstractC5444k.m9027g(keySet, "matchingArgs.keySet()");
                for (String str2 : keySet) {
                    if (bundle.containsKey(str2)) {
                        C12385g c12385g = (C12385g) m19650k.f52347m.f52359q.get(str2);
                        AbstractC12375P abstractC12375P = c12385g != null ? c12385g.f52278a : null;
                        if (abstractC12375P != null) {
                            AbstractC5444k.m9027g(str2, "key");
                            obj = abstractC12375P.mo19608a(str2, bundle2);
                        } else {
                            obj = null;
                        }
                        if (abstractC12375P != null) {
                            AbstractC5444k.m9027g(str2, "key");
                            obj2 = abstractC12375P.mo19608a(str2, bundle);
                        } else {
                            obj2 = null;
                        }
                        if (abstractC12375P == null || abstractC12375P.mo19613f(obj, obj2)) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i8 = this.f52360r * 31;
        String str = this.f52361s;
        int hashCode = i8 + (str != null ? str.hashCode() : 0);
        ArrayList arrayList = this.f52357o;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            hashCode = (((C12400v) obj).f52335a.hashCode() + (hashCode * 31)) * 961;
        }
        C10818I c10818i = this.f52358p;
        AbstractC5444k.m9028h(c10818i, "<this>");
        if (c10818i.m17381f() > 0) {
            c10818i.m17382g(0).getClass();
            throw new ClassCastException();
        }
        LinkedHashMap linkedHashMap = this.f52359q;
        for (String str2 : linkedHashMap.keySet()) {
            int m503d = AbstractC0203L.m503d(hashCode * 31, 31, str2);
            Object obj2 = linkedHashMap.get(str2);
            hashCode = m503d + (obj2 != null ? obj2.hashCode() : 0);
        }
        return hashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        if (p333m0.AbstractC10108l.m16132k0(r0, new p445z3.C12402x(r14)).isEmpty() != false) goto L37;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C12401w mo19572j(C6491A c6491a) {
        AbstractC12403y abstractC12403y = this;
        ArrayList arrayList = abstractC12403y.f52357o;
        Bundle bundle = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        C12401w c12401w = null;
        int i8 = 0;
        while (i8 < size) {
            int i9 = i8 + 1;
            C12400v c12400v = (C12400v) arrayList.get(i8);
            LinkedHashMap linkedHashMap = abstractC12403y.f52359q;
            Uri uri = (Uri) c6491a.f26214n;
            Bundle m19644d = uri != null ? c12400v.m19644d(uri, linkedHashMap) : bundle;
            int m19642b = c12400v.m19642b(uri);
            String str = (String) c6491a.f26215o;
            boolean z8 = str != null && str.equals(bundle);
            if (m19644d == null) {
                if (z8) {
                    AbstractC5444k.m9028h(linkedHashMap, "arguments");
                    Bundle bundle2 = new Bundle();
                    if (uri != null) {
                        Pattern pattern = (Pattern) c12400v.f52338d.getValue();
                        Matcher matcher = pattern != null ? pattern.matcher(uri.toString()) : null;
                        if (matcher != null && matcher.matches()) {
                            c12400v.m19645e(matcher, bundle2, linkedHashMap);
                            if (((Boolean) c12400v.f52339e.getValue()).booleanValue()) {
                                c12400v.m19646f(uri, bundle2, linkedHashMap);
                            }
                        }
                    }
                }
                bundle = null;
                abstractC12403y = this;
                i8 = i9;
            }
            C12401w c12401w2 = new C12401w(abstractC12403y, m19644d, c12400v.f52346l, m19642b, z8);
            if (c12401w == null || c12401w2.compareTo(c12401w) > 0) {
                bundle = null;
                abstractC12403y = this;
                c12401w = c12401w2;
                i8 = i9;
            }
            bundle = null;
            abstractC12403y = this;
            i8 = i9;
        }
        return c12401w;
    }

    /* renamed from: k */
    public final C12401w m19650k(String str) {
        C12400v c12400v;
        AbstractC5444k.m9028h(str, "route");
        C0916o c0916o = this.f52362t;
        if (c0916o == null || (c12400v = (C12400v) c0916o.getValue()) == null) {
            return null;
        }
        Uri parse = Uri.parse("android-app://androidx.navigation/".concat(str));
        AbstractC5444k.m9024d(parse);
        Bundle m19644d = c12400v.m19644d(parse, this.f52359q);
        if (m19644d == null) {
            return null;
        }
        return new C12401w(this, m19644d, c12400v.f52346l, c12400v.m19642b(parse), false);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(0x");
        sb.append(Integer.toHexString(this.f52360r));
        sb.append(")");
        String str = this.f52361s;
        if (str != null && !AbstractC7049p.m12354c1(str)) {
            sb.append(" route=");
            sb.append(this.f52361s);
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "sb.toString()");
        return sb2;
    }
}
