package p247c4;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.work.impl.WorkDatabase_Impl;
import com.anilili.data.model.Media;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p008B.AbstractC0203L;
import p035E.C0656M;
import p042E7.C0937j;
import p044F0.C1032j0;
import p044F0.InterfaceC1034k0;
import p047F3.C1077p;
import p050F6.AbstractC1145n;
import p062H0.C1351G;
import p062H0.C1417x0;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p174U3.C4749k;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p199X1.AbstractC5622e;
import p199X1.C5618a;
import p206Y.C5707d;
import p268f0.C7060b;
import p268f0.InterfaceC7072n;
import p281g4.C7494k;
import p293h7.C7691l;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p380r4.C10775b;
import p380r4.C10777d;
import p380r4.C10781h;
import p380r4.C10784k;
import p380r4.C10786m;
import p380r4.EnumC10774a;
import p389s4.C10880b;
import p389s4.C10886h;
import p389s4.EnumC10885g;
import p412v4.AbstractC11535a;
import p412v4.AbstractC11537c;
import p412v4.AbstractC11539e;
import p412v4.C11543i;
import p412v4.C11544j;
import p412v4.ComponentCallbacks2C11545k;
import p412v4.InterfaceC11541g;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.InterfaceC12489j;

/* renamed from: c4.n */
/* loaded from: classes.dex */
public final class C6505n implements InterfaceC1034k0, InterfaceC12489j, InterfaceC7072n {

    /* renamed from: m */
    public final Object f26245m;

    /* renamed from: n */
    public final Object f26246n;

    public /* synthetic */ C6505n(Object obj, Object obj2) {
        this.f26245m = obj;
        this.f26246n = obj2;
    }

    /* renamed from: h */
    public static C10777d m11353h(C10781h c10781h, Throwable th) {
        Drawable drawable;
        if (th instanceof C10784k) {
            C10775b c10775b = c10781h.f45904B;
            drawable = c10775b.f45865l;
            C10775b c10775b2 = AbstractC11537c.f49122a;
            if (drawable == null) {
                drawable = c10775b.f45864k;
            }
        } else {
            drawable = c10781h.f45904B.f45864k;
            C10775b c10775b3 = AbstractC11537c.f49122a;
        }
        return new C10777d(drawable, c10781h, th);
    }

    /* renamed from: j */
    public static int m11354j(Media media) {
        AbstractC5444k.m9028h(media, "media");
        Integer idMal = media.getIdMal();
        if (idMal != null) {
            if (idMal.intValue() <= 0) {
                idMal = null;
            }
            if (idMal != null) {
                return idMal.intValue();
            }
        }
        throw new IllegalStateException("Zoko is keyed by MAL id and AniList has none for this title");
    }

    @Override // p268f0.InterfaceC7072n
    /* renamed from: a */
    public Object mo6690a(C7060b c7060b, Object obj) {
        return ((InterfaceC5044e) this.f26245m).mo3i(c7060b, obj);
    }

    @Override // p044F0.InterfaceC1034k0
    /* renamed from: b */
    public void mo2104b(C1032j0 c1032j0) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f26246n;
        linkedHashMap.clear();
        Iterator it = c1032j0.f3685m.iterator();
        while (it.hasNext()) {
            Object m1530b = ((C0656M) this.f26245m).m1530b(it.next());
            Integer num = (Integer) linkedHashMap.get(m1530b);
            int intValue = num != null ? num.intValue() : 0;
            if (intValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(m1530b, Integer.valueOf(intValue + 1));
            }
        }
    }

    @Override // p044F0.InterfaceC1034k0
    /* renamed from: c */
    public boolean mo2105c(Object obj, Object obj2) {
        C0656M c0656m = (C0656M) this.f26245m;
        return AbstractC5444k.m9023c(c0656m.m1530b(obj), c0656m.m1530b(obj2));
    }

    /* renamed from: d */
    public void m11355d(C1351G c1351g, boolean z8) {
        C6496e c6496e = (C6496e) this.f26246n;
        C6496e c6496e2 = (C6496e) this.f26245m;
        if (z8) {
            c6496e2.m11338m(c1351g);
            c6496e.m11338m(c1351g);
        } else {
            if (((C1417x0) c6496e2.f26226o).contains(c1351g)) {
                return;
            }
            c6496e.m11338m(c1351g);
        }
    }

    /* renamed from: e */
    public boolean m11356e(C1351G c1351g, boolean z8) {
        boolean contains = ((C1417x0) ((C6496e) this.f26245m).f26226o).contains(c1351g);
        return z8 ? contains : contains || ((C1417x0) ((C6496e) this.f26246n).f26226o).contains(c1351g);
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public void mo435f(C0937j c0937j, IOException iOException) {
        AbstractC5444k.m9028h(c0937j, "call");
        C7691l c7691l = (C7691l) this.f26245m;
        if (c7691l.m13314z()) {
            c7691l.mo623k(AbstractC4759u.m7903z(iOException));
        }
    }

    /* renamed from: g */
    public boolean m11357g(C6503l c6503l) {
        boolean containsKey;
        synchronized (this.f26246n) {
            containsKey = ((C1077p) this.f26245m).f3818a.containsKey(c6503l);
        }
        return containsKey;
    }

    /* renamed from: i */
    public boolean m11358i() {
        return !(((C1417x0) ((C6496e) this.f26246n).f26226o).isEmpty() && ((C1417x0) ((C6496e) this.f26245m).f26226o).isEmpty());
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0039, code lost:
    
        if (((p412v4.InterfaceC11541g) r17.f26246n).mo18817a(r19) != false) goto L21;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10786m m11359k(C10781h c10781h, C10886h c10886h) {
        boolean isEmpty = c10781h.f45912h.isEmpty();
        Bitmap.Config config = c10781h.f45910f;
        if (isEmpty || AbstractC1145n.m2262V(AbstractC11539e.f49124a, config)) {
            if (AbstractC8970b.m15007H(config)) {
                if (!AbstractC8970b.m15007H(config) || c10781h.f45917m) {
                }
            }
            AbstractC10102f abstractC10102f = c10886h.f46293a;
            C10880b c10880b = C10880b.f46282j;
            return new C10786m(c10781h.f45905a, config, null, c10886h, (!abstractC10102f.equals(c10880b) || c10886h.f46294b.equals(c10880b)) ? EnumC10885g.f46290n : c10781h.f45929y, AbstractC11537c.m18812a(c10781h), (c10781h.f45918n || !c10781h.f45912h.isEmpty() || config == Bitmap.Config.ALPHA_8) ? false : true, c10781h.f45919o, c10781h.f45909e, c10781h.f45914j, c10781h.f45915k, c10781h.f45930z, c10781h.f45920p, c10781h.f45921q, c10781h.f45922r);
        }
        config = Bitmap.Config.ARGB_8888;
        AbstractC10102f abstractC10102f2 = c10886h.f46293a;
        C10880b c10880b2 = C10880b.f46282j;
        if (c10781h.f45918n) {
        }
        return new C10786m(c10781h.f45905a, config, null, c10886h, (!abstractC10102f2.equals(c10880b2) || c10886h.f46294b.equals(c10880b2)) ? EnumC10885g.f46290n : c10781h.f45929y, AbstractC11537c.m18812a(c10781h), (c10781h.f45918n || !c10781h.f45912h.isEmpty() || config == Bitmap.Config.ALPHA_8) ? false : true, c10781h.f45919o, c10781h.f45909e, c10781h.f45914j, c10781h.f45915k, c10781h.f45930z, c10781h.f45920p, c10781h.f45921q, c10781h.f45922r);
    }

    /* renamed from: l */
    public String m11360l(int i8, int i9, String str) {
        C12472F c12472f = new C12472F();
        StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "https://zokoanime.video/stream/mal/", "/", "/");
        m517r.append(str);
        c12472f.m19719i(m517r.toString());
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19714d();
        C12476J m2010f = ((C12470D) this.f26245m).m19710b(c12472f.m19712b()).m2010f();
        try {
            if (m2010f.m19739e()) {
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
                m2010f.close();
                return m19744m;
            }
            throw new IllegalStateException(("Zoko HTTP " + m2010f.f52603p + " for episode " + i9).toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(m2010f, th);
                throw th2;
            }
        }
    }

    /* renamed from: m */
    public C4749k m11361m(C6503l c6503l) {
        C4749k m2158b;
        AbstractC5444k.m9028h(c6503l, "id");
        synchronized (this.f26246n) {
            m2158b = ((C1077p) this.f26245m).m2158b(c6503l);
        }
        return m2158b;
    }

    /* renamed from: n */
    public List m11362n(String str) {
        List m2159c;
        AbstractC5444k.m9028h(str, "workSpecId");
        synchronized (this.f26246n) {
            m2159c = ((C1077p) this.f26245m).m2159c(str);
        }
        return m2159c;
    }

    /* renamed from: o */
    public C5618a m11363o() {
        File file = (File) this.f26245m;
        if (file.exists()) {
            File file2 = (File) this.f26246n;
            if (file2.exists()) {
                file.delete();
            } else if (!file.renameTo(file2)) {
                AbstractC5622e.m9364k("AtomicFile", "Couldn't rename file " + file + " to backup file " + file2);
            }
        }
        try {
            return new C5618a(file);
        } catch (FileNotFoundException e3) {
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + file, e3);
            }
            try {
                return new C5618a(file);
            } catch (FileNotFoundException e8) {
                throw new IOException("Couldn't create " + file, e8);
            }
        }
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public void mo445p(C0937j c0937j, C12476J c12476j) {
        AbstractC5444k.m9028h(c0937j, "call");
        ((C5457x) this.f26246n).f22113m = c12476j;
        C7691l c7691l = (C7691l) this.f26245m;
        if (c7691l.m13314z()) {
            c7691l.mo623k(c12476j);
        } else {
            c12476j.close();
        }
    }

    /* renamed from: q */
    public C4749k m11364q(C6503l c6503l) {
        C4749k m2160d;
        synchronized (this.f26246n) {
            m2160d = ((C1077p) this.f26245m).m2160d(c6503l);
        }
        return m2160d;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a A[RETURN] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10786m m11365r(C10786m c10786m) {
        boolean z8;
        boolean z9;
        Bitmap.Config config = c10786m.f45934b;
        EnumC10774a enumC10774a = c10786m.f45947o;
        boolean z10 = true;
        if (!AbstractC8970b.m15007H(config) || ((InterfaceC11541g) this.f26246n).mo18818b()) {
            z8 = false;
        } else {
            config = Bitmap.Config.ARGB_8888;
            z8 = true;
        }
        Bitmap.Config config2 = config;
        if (c10786m.f45947o.f45852m) {
            ComponentCallbacks2C11545k componentCallbacks2C11545k = (ComponentCallbacks2C11545k) this.f26245m;
            synchronized (componentCallbacks2C11545k) {
                componentCallbacks2C11545k.m18820a();
                z9 = componentCallbacks2C11545k.f49144q;
            }
            if (!z9) {
                enumC10774a = EnumC10774a.f45850q;
                return !z10 ? new C10786m(c10786m.f45933a, config2, c10786m.f45935c, c10786m.f45936d, c10786m.f45937e, c10786m.f45938f, c10786m.f45939g, c10786m.f45940h, c10786m.f45941i, c10786m.f45942j, c10786m.f45943k, c10786m.f45944l, c10786m.f45945m, c10786m.f45946n, enumC10774a) : c10786m;
            }
        }
        z10 = z8;
        if (!z10) {
        }
    }

    public C6505n(C7494k c7494k, ComponentCallbacks2C11545k componentCallbacks2C11545k) {
        Object c11543i;
        this.f26245m = componentCallbacks2C11545k;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 26) {
            boolean z8 = AbstractC11535a.f49117a;
        } else if (!AbstractC11535a.f49117a) {
            c11543i = (i8 == 26 || i8 == 27) ? new C11544j() : new C11543i(true);
            this.f26246n = c11543i;
        }
        c11543i = new C11543i(false);
        this.f26246n = c11543i;
    }

    public C6505n(WorkDatabase_Impl workDatabase_Impl) {
        this.f26245m = workDatabase_Impl;
        this.f26246n = new C6493b(workDatabase_Impl, 3);
    }

    public C6505n(File file) {
        this.f26245m = file;
        this.f26246n = new File(file.getPath() + ".bak");
    }

    public C6505n(C1077p c1077p) {
        this.f26245m = c1077p;
        this.f26246n = new Object();
    }

    public C6505n(int i8) {
        switch (i8) {
            case 3:
                this.f26245m = new C5707d(new Reference[16]);
                this.f26246n = new ReferenceQueue();
                break;
            default:
                this.f26245m = new C6496e(2);
                this.f26246n = new C6496e(2);
                break;
        }
    }

    public C6505n(C0656M c0656m) {
        this.f26245m = c0656m;
        this.f26246n = new LinkedHashMap();
    }
}
