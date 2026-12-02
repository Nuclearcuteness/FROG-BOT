package p236b2;

import android.database.SQLException;
import android.os.ConditionVariable;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.TreeSet;
import p068H7.C1497g;
import p095L.C2770w;
import p129P.AbstractC3489c;
import p152R6.C3991c;
import p159S4.AbstractC4069E1;
import p188W.AbstractC5147m;
import p199X1.AbstractC5622e;
import p216Z1.InterfaceC5786a;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8323W;

/* renamed from: b2.v */
/* loaded from: classes.dex */
public final class C6336v implements InterfaceC6316b {

    /* renamed from: k */
    public static final HashSet f25580k = new HashSet();

    /* renamed from: a */
    public final File f25581a;

    /* renamed from: b */
    public final InterfaceC6321g f25582b;

    /* renamed from: c */
    public final C1497g f25583c;

    /* renamed from: d */
    public final C6323i f25584d;

    /* renamed from: e */
    public final HashMap f25585e;

    /* renamed from: f */
    public final Random f25586f;

    /* renamed from: g */
    public final boolean f25587g;

    /* renamed from: h */
    public long f25588h;

    /* renamed from: i */
    public long f25589i;

    /* renamed from: j */
    public C6315a f25590j;

    public C6336v(File file, InterfaceC6321g interfaceC6321g, InterfaceC5786a interfaceC5786a) {
        boolean add;
        C1497g c1497g = new C1497g(interfaceC5786a, file);
        C6323i c6323i = interfaceC5786a != null ? new C6323i(interfaceC5786a) : null;
        synchronized (C6336v.class) {
            add = f25580k.add(file.getAbsoluteFile());
        }
        if (!add) {
            throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
        }
        this.f25581a = file;
        this.f25582b = interfaceC6321g;
        this.f25583c = c1497g;
        this.f25584d = c6323i;
        this.f25585e = new HashMap();
        this.f25586f = new Random();
        this.f25587g = interfaceC6321g.mo5845b();
        this.f25588h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new C6335u(this, conditionVariable).start();
        conditionVariable.block();
    }

    /* renamed from: a */
    public static void m10914a(C6336v c6336v) {
        long j8;
        C1497g c1497g = c6336v.f25583c;
        File file = c6336v.f25581a;
        if (!file.exists()) {
            try {
                m10915f(file);
            } catch (C6315a e3) {
                c6336v.f25590j = e3;
                return;
            }
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            AbstractC5622e.m9357d("SimpleCache", str);
            c6336v.f25590j = new C6315a(str);
            return;
        }
        int length = listFiles.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                j8 = -1;
                break;
            }
            File file2 = listFiles[i8];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    j8 = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    AbstractC5622e.m9357d("SimpleCache", "Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i8++;
        }
        c6336v.f25588h = j8;
        if (j8 == -1) {
            try {
                c6336v.f25588h = m10916g(file);
            } catch (IOException e8) {
                String str2 = "Failed to create cache UID: " + file;
                AbstractC5622e.m9358e("SimpleCache", str2, e8);
                c6336v.f25590j = new C6315a(str2, e8);
                return;
            }
        }
        try {
            c1497g.m3223i(c6336v.f25588h);
            C6323i c6323i = c6336v.f25584d;
            if (c6323i != null) {
                c6323i.m10889b(c6336v.f25588h);
                HashMap m10888a = c6323i.m10888a();
                c6336v.m10925l(file, true, listFiles, m10888a);
                c6323i.m10890c(m10888a.keySet());
            } else {
                c6336v.m10925l(file, true, listFiles, null);
            }
            AbstractC8303B0 it = AbstractC8323W.m13942p(((HashMap) c1497g.f5254b).keySet()).iterator();
            while (it.hasNext()) {
                c1497g.m3224j((String) it.next());
            }
            try {
                c1497g.m3229o();
            } catch (IOException e9) {
                AbstractC5622e.m9358e("SimpleCache", "Storing index file failed", e9);
            }
        } catch (IOException e10) {
            String str3 = "Failed to initialize cache indices: " + file;
            AbstractC5622e.m9358e("SimpleCache", str3, e10);
            c6336v.f25590j = new C6315a(str3, e10);
        }
    }

    /* renamed from: f */
    public static void m10915f(File file) {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        AbstractC5622e.m9357d("SimpleCache", str);
        throw new C6315a(str);
    }

    /* renamed from: g */
    public static long m10916g(File file) {
        long nextLong = new SecureRandom().nextLong();
        long abs = nextLong == Long.MIN_VALUE ? 0L : Math.abs(nextLong);
        File file2 = new File(file, AbstractC5147m.m8442m(Long.toString(abs, 16), ".uid"));
        if (file2.createNewFile()) {
            return abs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    /* renamed from: b */
    public final void m10917b(C6337w c6337w) {
        C1497g c1497g = this.f25583c;
        String str = c6337w.f25546m;
        c1497g.m3222h(str).m10895a(c6337w);
        this.f25589i += c6337w.f25548o;
        ArrayList arrayList = (ArrayList) this.f25585e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((InterfaceC6321g) arrayList.get(size)).mo5844a(this, c6337w);
            }
        }
        this.f25582b.mo5844a(this, c6337w);
    }

    /* renamed from: c */
    public final synchronized void m10918c(String str, C2770w c2770w) {
        m10919d();
        C1497g c1497g = this.f25583c;
        C6329o m3222h = c1497g.m3222h(str);
        if (m3222h.m10896b(c2770w)) {
            ((InterfaceC6331q) c1497g.f5258f).mo761a(m3222h);
        }
        try {
            this.f25583c.m3229o();
        } catch (IOException e3) {
            throw new C6315a(e3);
        }
    }

    /* renamed from: d */
    public final synchronized void m10919d() {
        C6315a c6315a = this.f25590j;
        if (c6315a != null) {
            throw c6315a;
        }
    }

    /* renamed from: e */
    public final synchronized void m10920e(File file, long j8) {
        if (file.exists()) {
            if (j8 == 0) {
                file.delete();
                return;
            }
            C6337w m10934c = C6337w.m10934c(file, j8, this.f25583c);
            m10934c.getClass();
            C6329o m3221g = this.f25583c.m3221g(m10934c.f25546m);
            m3221g.getClass();
            AbstractC3489c.m6426F(m3221g.m10902h(m10934c.f25547n, m10934c.f25548o));
            long m7225k = AbstractC4069E1.m7225k(m3221g.m10898d());
            if (m7225k != -1) {
                AbstractC3489c.m6426F(m10934c.f25547n + m10934c.f25548o <= m7225k);
            }
            if (this.f25584d != null) {
                try {
                    this.f25584d.m10891d(m10934c.f25548o, m10934c.f25551r, file.getName());
                } catch (IOException e3) {
                    throw new C6315a(e3);
                }
            }
            m10917b(m10934c);
            try {
                this.f25583c.m3229o();
                notifyAll();
            } catch (IOException e8) {
                throw new C6315a(e8);
            }
        }
    }

    /* renamed from: h */
    public final synchronized long m10921h(long j8, long j9, String str) {
        long j10;
        long j11 = j9 == -1 ? Long.MAX_VALUE : j9 + j8;
        long j12 = j11 >= 0 ? j11 : Long.MAX_VALUE;
        long j13 = j8;
        j10 = 0;
        while (j13 < j12) {
            String str2 = str;
            long m10922i = m10922i(j13, j12 - j13, str2);
            if (m10922i > 0) {
                j10 += m10922i;
            } else {
                m10922i = -m10922i;
            }
            j13 += m10922i;
            str = str2;
        }
        return j10;
    }

    /* renamed from: i */
    public final synchronized long m10922i(long j8, long j9, String str) {
        C6329o m3221g;
        if (j9 == -1) {
            j9 = Long.MAX_VALUE;
        }
        m3221g = this.f25583c.m3221g(str);
        return m3221g != null ? m3221g.m10897c(j8, j9) : -j9;
    }

    /* renamed from: j */
    public final synchronized TreeSet m10923j(String str) {
        TreeSet treeSet;
        try {
            C6329o m3221g = this.f25583c.m3221g(str);
            if (m3221g != null && !m3221g.m10901g()) {
                treeSet = new TreeSet((Collection) m3221g.m10900f());
            }
            treeSet = new TreeSet();
        } catch (Throwable th) {
            throw th;
        }
        return treeSet;
    }

    /* renamed from: k */
    public final synchronized C6332r m10924k(String str) {
        C6329o m3221g;
        m3221g = this.f25583c.m3221g(str);
        return m3221g != null ? m3221g.m10898d() : C6332r.f25574c;
    }

    /* renamed from: l */
    public final void m10925l(File file, boolean z8, File[] fileArr, HashMap hashMap) {
        long j8;
        long j9;
        if (fileArr == null || fileArr.length == 0) {
            if (z8) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z8 && name.indexOf(46) == -1) {
                m10925l(file2, false, file2.listFiles(), hashMap);
            } else if (!z8 || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                C6322h c6322h = hashMap != null ? (C6322h) hashMap.remove(name) : null;
                if (c6322h != null) {
                    j8 = c6322h.f25540a;
                    j9 = c6322h.f25541b;
                } else {
                    j8 = -1;
                    j9 = -9223372036854775807L;
                }
                C6337w m10933b = C6337w.m10933b(file2, j8, j9, this.f25583c);
                if (m10933b != null) {
                    m10917b(m10933b);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* renamed from: m */
    public final synchronized void m10926m(C6337w c6337w) {
        C6329o m3221g = this.f25583c.m3221g(c6337w.f25546m);
        m3221g.getClass();
        m3221g.m10907m(c6337w.f25547n);
        this.f25583c.m3224j(m3221g.f25565b);
        notifyAll();
    }

    /* renamed from: n */
    public final synchronized void m10927n(String str) {
        Iterator it = m10923j(str).iterator();
        while (it.hasNext()) {
            m10928o((AbstractC6325k) it.next());
        }
    }

    /* renamed from: o */
    public final void m10928o(AbstractC6325k abstractC6325k) {
        String str = abstractC6325k.f25546m;
        C1497g c1497g = this.f25583c;
        C6329o m3221g = c1497g.m3221g(str);
        if (m3221g == null || !m3221g.m10905k(abstractC6325k)) {
            return;
        }
        this.f25589i -= abstractC6325k.f25548o;
        C6323i c6323i = this.f25584d;
        if (c6323i != null) {
            File file = abstractC6325k.f25550q;
            file.getClass();
            String name = file.getName();
            try {
                c6323i.f25544b.getClass();
                try {
                    c6323i.f25543a.getWritableDatabase().delete(c6323i.f25544b, "name = ?", new String[]{name});
                } catch (SQLException e3) {
                    throw new C3991c(e3);
                }
            } catch (IOException unused) {
                AbstractC4069E1.m7236v("Failed to remove file index entry for: ", name, "SimpleCache");
            }
        }
        c1497g.m3224j(m3221g.f25565b);
        ArrayList arrayList = (ArrayList) this.f25585e.get(abstractC6325k.f25546m);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((InterfaceC6321g) arrayList.get(size)).mo5848e(this, abstractC6325k);
            }
        }
        this.f25582b.mo5848e(this, abstractC6325k);
    }

    /* renamed from: p */
    public final void m10929p() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.f25583c.f5254b).values()).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((C6329o) it.next()).m10900f().iterator();
            while (it2.hasNext()) {
                AbstractC6325k abstractC6325k = (AbstractC6325k) it2.next();
                File file = abstractC6325k.f25550q;
                file.getClass();
                if (file.length() != abstractC6325k.f25548o) {
                    arrayList.add(abstractC6325k);
                }
            }
        }
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            m10928o((AbstractC6325k) arrayList.get(i8));
        }
    }

    /* renamed from: q */
    public final synchronized File m10930q(long j8, long j9, String str) {
        C6329o m3221g;
        File file;
        try {
            m10919d();
            m3221g = this.f25583c.m3221g(str);
            m3221g.getClass();
            AbstractC3489c.m6426F(m3221g.m10902h(j8, j9));
            if (!this.f25581a.exists()) {
                m10915f(this.f25581a);
                m10929p();
            }
            this.f25582b.mo5847d(this, str, j9);
            file = new File(this.f25581a, Integer.toString(this.f25586f.nextInt(10)));
            if (!file.exists()) {
                m10915f(file);
            }
        } catch (Throwable th) {
            throw th;
        }
        return C6337w.m10936e(file, m3221g.f25564a, j8, System.currentTimeMillis());
    }

    /* renamed from: r */
    public final synchronized C6337w m10931r(long j8, long j9, String str) {
        C6337w m10899e;
        C6337w c6337w;
        m10919d();
        C6329o m3221g = this.f25583c.m3221g(str);
        if (m3221g == null) {
            c6337w = C6337w.m10935d(j8, j9, str);
        } else {
            while (true) {
                m10899e = m3221g.m10899e(j8, j9);
                if (!m10899e.f25549p) {
                    break;
                }
                File file = m10899e.f25550q;
                file.getClass();
                if (file.length() == m10899e.f25548o) {
                    break;
                }
                m10929p();
            }
            c6337w = m10899e;
        }
        if (c6337w.f25549p) {
            return m10932s(str, c6337w);
        }
        if (this.f25583c.m3222h(str).m10904j(j8, c6337w.f25548o)) {
            return c6337w;
        }
        return null;
    }

    /* renamed from: s */
    public final C6337w m10932s(String str, C6337w c6337w) {
        boolean z8;
        if (!this.f25587g) {
            return c6337w;
        }
        File file = c6337w.f25550q;
        file.getClass();
        String name = file.getName();
        long j8 = c6337w.f25548o;
        long currentTimeMillis = System.currentTimeMillis();
        C6323i c6323i = this.f25584d;
        if (c6323i != null) {
            try {
                c6323i.m10891d(j8, currentTimeMillis, name);
            } catch (IOException unused) {
                AbstractC5622e.m9364k("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z8 = false;
        } else {
            z8 = true;
        }
        C6329o m3221g = this.f25583c.m3221g(str);
        m3221g.getClass();
        C6337w m10906l = m3221g.m10906l(c6337w, currentTimeMillis, z8);
        ArrayList arrayList = (ArrayList) this.f25585e.get(c6337w.f25546m);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((InterfaceC6321g) arrayList.get(size)).mo5846c(this, c6337w, m10906l);
            }
        }
        this.f25582b.mo5846c(this, c6337w, m10906l);
        return m10906l;
    }
}
