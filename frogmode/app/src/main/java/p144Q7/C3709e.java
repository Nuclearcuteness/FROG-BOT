package p144Q7;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p001A0.C0020b;
import p041E6.C0911j;
import p041E6.C0916o;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p100L4.C2792A;
import p136P7.AbstractC3580b;
import p136P7.AbstractC3594p;
import p136P7.C3565A;
import p136P7.C3593o;
import p136P7.C3600v;
import p136P7.C3601w;
import p136P7.InterfaceC3573I;
import p136P7.InterfaceC3575K;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p442z0.AbstractC12295c;

/* renamed from: Q7.e */
/* loaded from: classes.dex */
public final class C3709e extends AbstractC3594p {

    /* renamed from: e */
    public static final C3565A f13441e;

    /* renamed from: b */
    public final ClassLoader f13442b;

    /* renamed from: c */
    public final AbstractC3594p f13443c;

    /* renamed from: d */
    public final C0916o f13444d;

    static {
        String str = C3565A.f12929n;
        f13441e = C2792A.m5111q("/");
    }

    public C3709e(ClassLoader classLoader) {
        C3601w c3601w = AbstractC3594p.f13007a;
        AbstractC5444k.m9028h(c3601w, "systemFileSystem");
        this.f13442b = classLoader;
        this.f13443c = c3601w;
        this.f13444d = AbstractC12295c.m19507B(new C0020b(17, this));
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: a */
    public final void mo6616a(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: d */
    public final List mo6617d(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "dir");
        C3565A c3565a2 = f13441e;
        c3565a2.getClass();
        String m6679s = AbstractC3707c.m6874b(c3565a2, c3565a, true).m6551c(c3565a2).f12930m.m6679s();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z8 = false;
        for (C0911j c0911j : (List) this.f13444d.getValue()) {
            AbstractC3594p abstractC3594p = (AbstractC3594p) c0911j.f3268m;
            C3565A c3565a3 = (C3565A) c0911j.f3269n;
            try {
                List mo6617d = abstractC3594p.mo6617d(c3565a3.m6552d(m6679s));
                ArrayList arrayList = new ArrayList();
                for (Object obj : mo6617d) {
                    if (C2792A.m5101c((C3565A) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    C3565A c3565a4 = (C3565A) obj2;
                    AbstractC5444k.m9028h(c3565a4, "<this>");
                    arrayList2.add(c3565a2.m6552d(AbstractC7056w.m12389G0(AbstractC7049p.m12363l1(c3565a4.f12930m.m6679s(), c3565a3.f12930m.m6679s()), '\\', '/')));
                }
                AbstractC1154w.m2361v0(linkedHashSet, arrayList2);
                z8 = true;
            } catch (IOException unused) {
            }
        }
        if (z8) {
            return AbstractC1147p.m2332r1(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + c3565a);
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: f */
    public final C3593o mo6618f(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "path");
        if (!C2792A.m5101c(c3565a)) {
            return null;
        }
        C3565A c3565a2 = f13441e;
        c3565a2.getClass();
        String m6679s = AbstractC3707c.m6874b(c3565a2, c3565a, true).m6551c(c3565a2).f12930m.m6679s();
        for (C0911j c0911j : (List) this.f13444d.getValue()) {
            C3593o mo6618f = ((AbstractC3594p) c0911j.f3268m).mo6618f(((C3565A) c0911j.f3269n).m6552d(m6679s));
            if (mo6618f != null) {
                return mo6618f;
            }
        }
        return null;
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: g */
    public final C3600v mo6619g(C3565A c3565a) {
        if (!C2792A.m5101c(c3565a)) {
            throw new FileNotFoundException("file not found: " + c3565a);
        }
        C3565A c3565a2 = f13441e;
        c3565a2.getClass();
        String m6679s = AbstractC3707c.m6874b(c3565a2, c3565a, true).m6551c(c3565a2).f12930m.m6679s();
        for (C0911j c0911j : (List) this.f13444d.getValue()) {
            try {
                return ((AbstractC3594p) c0911j.f3268m).mo6619g(((C3565A) c0911j.f3269n).m6552d(m6679s));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + c3565a);
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: h */
    public final InterfaceC3573I mo6620h(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: i */
    public final InterfaceC3575K mo6621i(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "file");
        if (!C2792A.m5101c(c3565a)) {
            throw new FileNotFoundException("file not found: " + c3565a);
        }
        C3565A c3565a2 = f13441e;
        c3565a2.getClass();
        URL resource = this.f13442b.getResource(AbstractC3707c.m6874b(c3565a2, c3565a, false).m6551c(c3565a2).f12930m.m6679s());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + c3565a);
        }
        URLConnection openConnection = resource.openConnection();
        if (openConnection instanceof JarURLConnection) {
            ((JarURLConnection) openConnection).setUseCaches(false);
        }
        InputStream inputStream = openConnection.getInputStream();
        AbstractC5444k.m9027g(inputStream, "getInputStream(...)");
        return AbstractC3580b.m6633k(inputStream);
    }
}
