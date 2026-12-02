package p437y4;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p013B4.C0358t;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p068H7.C1497g;
import p091K4.C2211P7;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p136P7.AbstractC3580b;
import p136P7.C3567C;
import p136P7.InterfaceC3590l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5456w;
import p239b5.C6371W;
import p247c4.AbstractC6513v;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p431x7.C11914c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12486g;
import p449z7.C12487h;

/* renamed from: y4.y */
/* loaded from: classes3.dex */
public final class C12258y extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f51792q;

    /* renamed from: r */
    public ArrayList f51793r;

    /* renamed from: s */
    public int f51794s;

    /* renamed from: t */
    public /* synthetic */ Object f51795t;

    /* renamed from: u */
    public final /* synthetic */ Context f51796u;

    /* renamed from: v */
    public final /* synthetic */ C6371W f51797v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12258y(Context context, C6371W c6371w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51796u = context;
        this.f51797v = c6371w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12258y) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12258y c12258y = new C12258y(this.f51796u, this.f51797v, interfaceC2717d);
        c12258y.f51795t = obj;
        return c12258y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.util.ArrayList] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        final InterfaceC7631D interfaceC7631D;
        Object m7903z;
        Throwable th;
        C0900B c0900b;
        File file;
        EnumC2975a enumC2975a;
        ArrayList arrayList;
        C12476J c12476j;
        Throwable th2;
        C12476J c12476j2;
        File file2;
        Throwable th3;
        Object m7903z2;
        Long l8;
        Object m7903z3;
        long longValue;
        InputStream open;
        long j8;
        C12470D c12470d;
        File file3;
        Collection collection;
        int i8 = 1;
        String str = "httpClient";
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        int i9 = this.f51794s;
        C0900B c0900b2 = C0900B.f3255a;
        final C6371W c6371w = this.f51797v;
        Throwable th4 = null;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f51795t;
            Context applicationContext = this.f51796u.getApplicationContext();
            C2211P7 c2211p7 = AbstractC10102f.f43274f;
            if (c2211p7 == null) {
                AbstractC5444k.m9032l("konoha");
                throw null;
            }
            c6371w.mo350c(new C12252w(0.0f, "Starting…"));
            try {
                c12470d = AbstractC10102f.f43270b;
            } catch (Throwable th5) {
                m7903z = AbstractC4759u.m7903z(th5);
            }
            if (c12470d == null) {
                AbstractC5444k.m9032l("httpClient");
                throw null;
            }
            C12486g c12486g = c12470d.f52567w;
            if (c12486g != null) {
                c12486g.m19758b();
                m7903z = c0900b2;
            } else {
                m7903z = null;
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("Re-download metadata: HTTP cache not cleared", m1988a);
            }
            AbstractC5444k.m9025e(applicationContext);
            File file4 = new File(applicationContext.getApplicationContext().getFilesDir(), "metadata-override");
            file4.mkdirs();
            List list = AbstractC12261z.f51802a;
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
            Iterator it = list.iterator();
            while (true) {
                long j9 = 262144;
                if (it.hasNext()) {
                    C12249v c12249v = (C12249v) it.next();
                    List list2 = AbstractC12261z.f51802a;
                    String str2 = c12249v.f51756a;
                    File m11396A = AbstractC6513v.m11396A(applicationContext, str2);
                    if (m11396A != null) {
                        j9 = m11396A.length();
                        th3 = th4;
                    } else {
                        try {
                            th3 = th4;
                            try {
                                AssetFileDescriptor openFd = applicationContext.getAssets().openFd(str2);
                                try {
                                    long length = openFd.getLength();
                                    openFd.close();
                                    m7903z2 = Long.valueOf(length);
                                } catch (Throwable th6) {
                                    try {
                                        throw th6;
                                    } catch (Throwable th7) {
                                        try {
                                            AbstractC3488b.m6408s(openFd, th6);
                                            throw th7;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            m7903z2 = AbstractC4759u.m7903z(th);
                                            if (m7903z2 instanceof C0913l) {
                                            }
                                            l8 = (Long) m7903z2;
                                            if (l8 != null) {
                                            }
                                            j8 = (long) (longValue * 1.1d);
                                            if (j8 >= 262144) {
                                            }
                                            arrayList2.add(new Long(j9));
                                            th4 = th3;
                                        }
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                m7903z2 = AbstractC4759u.m7903z(th);
                                if (m7903z2 instanceof C0913l) {
                                }
                                l8 = (Long) m7903z2;
                                if (l8 != null) {
                                }
                                j8 = (long) (longValue * 1.1d);
                                if (j8 >= 262144) {
                                }
                                arrayList2.add(new Long(j9));
                                th4 = th3;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            th3 = th4;
                        }
                        if (m7903z2 instanceof C0913l) {
                            m7903z2 = th3;
                        }
                        l8 = (Long) m7903z2;
                        if (l8 != null) {
                            longValue = l8.longValue();
                        } else {
                            try {
                                open = applicationContext.getAssets().open(str2);
                            } catch (Throwable th11) {
                                m7903z3 = AbstractC4759u.m7903z(th11);
                            }
                            try {
                                long available = open.available();
                                open.close();
                                m7903z3 = Long.valueOf(available);
                                if (m7903z3 instanceof C0913l) {
                                    m7903z3 = 0L;
                                }
                                longValue = ((Number) m7903z3).longValue();
                            } finally {
                            }
                        }
                        j8 = (long) (longValue * 1.1d);
                        if (j8 >= 262144) {
                            j9 = j8;
                        }
                    }
                    arrayList2.add(new Long(j9));
                    th4 = th3;
                } else {
                    th = th4;
                    int size = arrayList2.size();
                    long j10 = 0;
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList2.get(i10);
                        i10++;
                        j10 = ((Number) obj2).longValue() + j10;
                    }
                    float f8 = j10;
                    C5456w c5456w = new C5456w();
                    List list3 = AbstractC12261z.f51802a;
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                    Iterator it2 = list3.iterator();
                    C2211P7 c2211p72 = c2211p7;
                    final int i11 = 0;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            AbstractC1148q.m2353p0();
                            throw th;
                        }
                        final C12249v c12249v2 = (C12249v) next;
                        final float f9 = f8;
                        final C5456w c5456w2 = c5456w;
                        String str3 = str;
                        File file5 = new File(file4, c12249v2.f51756a.concat(".part"));
                        List list4 = AbstractC12261z.f51802a;
                        String str4 = c12249v2.f51756a;
                        C0900B c0900b3 = c0900b2;
                        String concat = "https://cdn.jsdelivr.net/gh/DATA_OWNER/media-index@main/data/".concat(str4);
                        C2211P7 c2211p73 = c2211p72;
                        Iterator it3 = it2;
                        Context context = applicationContext;
                        final ArrayList arrayList4 = arrayList2;
                        EnumC2975a enumC2975a3 = enumC2975a2;
                        File file6 = file4;
                        InterfaceC5042c interfaceC5042c = new InterfaceC5042c() { // from class: y4.x
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj3) {
                                long longValue2 = ((Long) obj3).longValue();
                                AbstractC7635F.m13233n(InterfaceC7631D.this);
                                long doubleValue = (long) (((Number) arrayList4.get(i11)).doubleValue() * 0.98d);
                                if (longValue2 <= doubleValue) {
                                    doubleValue = longValue2;
                                }
                                float f10 = ((c5456w2.f22112m + doubleValue) * 0.9f) / f9;
                                String str5 = c12249v2.f51757b;
                                List list5 = AbstractC12261z.f51802a;
                                c6371w.mo350c(new C12252w(f10, AbstractC5147m.m8444o("Downloading ", str5, " · ", String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(longValue2 / 1048576.0d)}, 1)))));
                                return C0900B.f3255a;
                            }
                        };
                        C12472F c12472f = new C12472F();
                        c12472f.m19719i(concat);
                        c12472f.m19713c(C12487h.f52655n);
                        C1497g m19712b = c12472f.m19712b();
                        C12470D c12470d2 = AbstractC10102f.f43270b;
                        if (c12470d2 == null) {
                            AbstractC5444k.m9032l(str3);
                            throw th;
                        }
                        C12476J m2010f = c12470d2.m19710b(m19712b).m2010f();
                        try {
                            if (m2010f.m19739e()) {
                                try {
                                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                                    if (abstractC12477K == null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    InterfaceC3590l mo2384l = abstractC12477K.mo2384l();
                                    C3567C m6624b = AbstractC3580b.m6624b(AbstractC3580b.m6630h(file5));
                                    long j11 = 0;
                                    long j12 = 0;
                                    while (true) {
                                        try {
                                            file2 = file6;
                                            c12476j2 = m2010f;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            c12476j2 = m2010f;
                                        }
                                        try {
                                            long mo1177d = mo2384l.mo1177d(m6624b.f12938n, 65536L);
                                            if (mo1177d == -1) {
                                                break;
                                            }
                                            m6624b.m6558b();
                                            j11 += mo1177d;
                                            if (j11 - j12 >= 131072) {
                                                interfaceC5042c.mo350c(Long.valueOf(j11));
                                                j12 = j11;
                                            }
                                            file6 = file2;
                                            m2010f = c12476j2;
                                        } catch (Throwable th13) {
                                            th = th13;
                                            Throwable th14 = th;
                                            try {
                                                throw th14;
                                            } catch (Throwable th15) {
                                                AbstractC3488b.m6408s(m6624b, th14);
                                                throw th15;
                                            }
                                        }
                                    }
                                    interfaceC5042c.mo350c(Long.valueOf(j11));
                                    try {
                                        m6624b.close();
                                        c12476j2.close();
                                        List list5 = AbstractC12261z.f51802a;
                                        if (file5.length() < 262144) {
                                            throw new IOException(str4 + " arrived incomplete (" + file5.length() + " bytes)");
                                        }
                                        RandomAccessFile randomAccessFile = new RandomAccessFile(file5, "r");
                                        long j13 = 0;
                                        while (j13 < randomAccessFile.length()) {
                                            try {
                                                randomAccessFile.seek(j13);
                                                if (!AbstractC3487a.m6315U((char) randomAccessFile.read())) {
                                                    break;
                                                }
                                                j13++;
                                            } finally {
                                            }
                                        }
                                        long length2 = randomAccessFile.length() - 1;
                                        while (length2 > j13) {
                                            randomAccessFile.seek(length2);
                                            if (!AbstractC3487a.m6315U((char) randomAccessFile.read())) {
                                                break;
                                            }
                                            length2--;
                                        }
                                        randomAccessFile.seek(j13);
                                        Character valueOf = Character.valueOf((char) randomAccessFile.read());
                                        randomAccessFile.seek(length2);
                                        C0911j c0911j = new C0911j(valueOf, Character.valueOf((char) randomAccessFile.read()));
                                        if (!c0911j.equals(new C0911j('[', ']')) && !c0911j.equals(new C0911j('{', '}'))) {
                                            throw new IOException(str4 + " arrived incomplete");
                                        }
                                        randomAccessFile.close();
                                        c5456w2.f22112m = ((Number) arrayList4.get(i11)).longValue() + c5456w2.f22112m;
                                        arrayList3.add(new C0911j(str4, file5));
                                        f8 = f9;
                                        arrayList2 = arrayList4;
                                        c5456w = c5456w2;
                                        applicationContext = context;
                                        i11 = i12;
                                        enumC2975a2 = enumC2975a3;
                                        str = str3;
                                        c0900b2 = c0900b3;
                                        c2211p72 = c2211p73;
                                        it2 = it3;
                                        file4 = file2;
                                    } catch (Throwable th16) {
                                        th = th16;
                                        th2 = th;
                                        c12476j = c12476j2;
                                        try {
                                            throw th2;
                                        } catch (Throwable th17) {
                                            AbstractC3488b.m6408s(c12476j, th2);
                                            throw th17;
                                        }
                                    }
                                } catch (Throwable th18) {
                                    th = th18;
                                    c12476j2 = m2010f;
                                }
                            } else {
                                try {
                                    c12476j = m2010f;
                                    try {
                                        int i13 = c12476j.f52603p;
                                        String name = file5.getName();
                                        AbstractC5444k.m9027g(name, "getName(...)");
                                        throw new IOException("HTTP " + i13 + " for " + AbstractC7049p.m12364m1(name, ".part"));
                                    } catch (Throwable th19) {
                                        th = th19;
                                        th2 = th;
                                        throw th2;
                                    }
                                } catch (Throwable th20) {
                                    th = th20;
                                    c12476j = m2010f;
                                }
                            }
                        } catch (Throwable th21) {
                            th = th21;
                            c12476j = m2010f;
                        }
                    }
                    EnumC2975a enumC2975a4 = enumC2975a2;
                    c0900b = c0900b2;
                    c6371w.mo350c(new C12252w(0.9f, "Downloading dub info…"));
                    C12201f c12201f = C12201f.f51503a;
                    this.f51795t = interfaceC7631D;
                    file = file4;
                    this.f51792q = file;
                    this.f51793r = arrayList3;
                    i8 = 1;
                    this.f51794s = 1;
                    enumC2975a = enumC2975a4;
                    if (c12201f.m19384d(applicationContext, c2211p72, this) != enumC2975a) {
                        arrayList = arrayList3;
                    }
                }
            }
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Collection collection2 = (List) this.f51792q;
                file3 = (File) this.f51795t;
                AbstractC4759u.m7881Y(obj);
                c0900b = c0900b2;
                collection = collection2;
                C3057n0.f11008a.m5415e("Re-download metadata done " + AbstractC1147p.m2306R0(collection, null, null, null, 0, null, new C11914c(3, file3), 31));
                c6371w.mo350c(new C12252w(1.0f, "Restarting…"));
                return c0900b;
            }
            ArrayList arrayList5 = this.f51793r;
            File file7 = (File) this.f51792q;
            interfaceC7631D = (InterfaceC7631D) this.f51795t;
            AbstractC4759u.m7881Y(obj);
            file = file7;
            enumC2975a = enumC2975a2;
            c0900b = c0900b2;
            th = null;
            arrayList = arrayList5;
        }
        AbstractC7635F.m13233n(interfaceC7631D);
        int size2 = arrayList.size();
        int i14 = 0;
        while (i14 < size2) {
            Object obj3 = arrayList.get(i14);
            i14 += i8;
            C0911j c0911j2 = (C0911j) obj3;
            String str5 = (String) c0911j2.f3268m;
            File file8 = (File) c0911j2.f3269n;
            File file9 = new File(file, str5);
            if (file9.exists() && !file9.delete()) {
                throw new IOException(AbstractC5147m.m8427F("Could not replace ", str5));
            }
            if (!file8.renameTo(file9)) {
                throw new IOException(AbstractC5147m.m8427F("Could not save ", str5));
            }
        }
        c6371w.mo350c(new C12252w(0.96f, "Clearing old data…"));
        C0358t c0358t = AbstractC10102f.f43273e;
        if (c0358t == null) {
            AbstractC5444k.m9032l("metadataCache");
            throw null;
        }
        this.f51795t = file;
        this.f51792q = arrayList;
        this.f51793r = th;
        this.f51794s = 2;
        if (c0358t.m852a(this) != enumC2975a) {
            file3 = file;
            collection = arrayList;
            C3057n0.f11008a.m5415e("Re-download metadata done " + AbstractC1147p.m2306R0(collection, null, null, null, 0, null, new C11914c(3, file3), 31));
            c6371w.mo350c(new C12252w(1.0f, "Restarting…"));
            return c0900b;
        }
        return enumC2975a;
    }
}
