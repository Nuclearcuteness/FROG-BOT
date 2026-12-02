package p007A7;

import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p016B7.AbstractC0387c;
import p042E7.C0937j;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1157z;
import p068H7.C1497g;
import p085J7.C1967n;
import p136P7.AbstractC3580b;
import p136P7.C3588j;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p300i5.AbstractC7972S3;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12487h;
import p449z7.C12503x;
import p449z7.C12504y;
import p449z7.C12505z;
import p449z7.EnumC12471E;
import p449z7.InterfaceC12497r;

/* renamed from: A7.c */
/* loaded from: classes3.dex */
public final class C0179c implements InterfaceC12497r {

    /* renamed from: d */
    public static final C12468B f637d;

    /* renamed from: b */
    public final C12470D f638b;

    /* renamed from: c */
    public final C12505z f639c;

    static {
        Pattern pattern = C12468B.f52508d;
        f637d = AbstractC12474H.m19727g("application/dns-message");
    }

    public C0179c(C12470D c12470d, C12505z c12505z) {
        AbstractC5444k.m9028h(c12505z, "url");
        this.f638b = c12470d;
        this.f639c = c12505z;
    }

    /* renamed from: d */
    public static void m456d(C12476J c12476j, String str, ArrayList arrayList, ArrayList arrayList2) {
        try {
            ArrayList m457e = m457e(str, c12476j);
            synchronized (arrayList) {
                arrayList.addAll(m457e);
            }
        } catch (Exception e3) {
            synchronized (arrayList2) {
                arrayList2.add(e3);
            }
        }
    }

    /* renamed from: e */
    public static ArrayList m457e(String str, C12476J c12476j) {
        if (c12476j.f52608u == null && c12476j.f52601n != EnumC12471E.HTTP_2) {
            C1967n c1967n = C1967n.f7104a;
            C1967n.m4132j(C1967n.f7104a, "Incorrect protocol: " + c12476j.f52601n, 4);
        }
        try {
            if (!c12476j.m19739e()) {
                throw new IOException("response: " + c12476j.f52603p + ' ' + c12476j.f52602o);
            }
            AbstractC12477K abstractC12477K = c12476j.f52606s;
            AbstractC5444k.m9025e(abstractC12477K);
            if (abstractC12477K.mo2382e() <= 65536) {
                ArrayList m460a = AbstractC0180d.m460a(abstractC12477K.mo2384l().mo6572g(), str);
                c12476j.close();
                return m460a;
            }
            throw new IOException("response size exceeds limit (65536 bytes): " + abstractC12477K.mo2382e() + " bytes");
        } finally {
        }
    }

    @Override // p449z7.InterfaceC12497r
    /* renamed from: a */
    public final List mo426a(String str) {
        AbstractC5444k.m9028h(str, "hostname");
        if (PublicSuffixDatabase.f44264g.m16605a(str) == null) {
            throw new UnknownHostException("private hosts not resolved");
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(2);
        ArrayList arrayList3 = new ArrayList(5);
        m458b(str, arrayList, arrayList3, arrayList2, 1);
        m458b(str, arrayList, arrayList3, arrayList2, 28);
        CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ArrayList arrayList4 = arrayList3;
            arrayList3 = arrayList4;
            ((C0937j) obj).m2009e(new C0178b(arrayList2, countDownLatch, this, str, arrayList4));
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e3) {
            arrayList2.add(e3);
        }
        if (!arrayList3.isEmpty()) {
            return arrayList3;
        }
        if (arrayList2.isEmpty()) {
            throw new UnknownHostException(str);
        }
        Exception exc = (Exception) arrayList2.get(0);
        if (exc instanceof UnknownHostException) {
            throw exc;
        }
        UnknownHostException unknownHostException = new UnknownHostException(str);
        unknownHostException.initCause(exc);
        int size2 = arrayList2.size();
        for (int i9 = 1; i9 < size2; i9++) {
            AbstractC7972S3.m13597l(unknownHostException, (Throwable) arrayList2.get(i9));
        }
        throw unknownHostException;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0142, code lost:
    
        if (r3.f52603p != 504) goto L32;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m458b(String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i8) {
        List<String> list;
        Map unmodifiableMap;
        C12476J m2010f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C5144k0 c5144k0 = new C5144k0(4);
        String str2 = f637d.f52510a;
        AbstractC5444k.m9028h(str2, "value");
        c5144k0.m8417u("Accept", str2);
        int i9 = AbstractC0180d.f640a;
        AbstractC5444k.m9028h(str, "host");
        C3588j c3588j = new C3588j();
        c3588j.m6663d0(0);
        c3588j.m6663d0(256);
        c3588j.m6663d0(1);
        c3588j.m6663d0(0);
        c3588j.m6663d0(0);
        c3588j.m6663d0(0);
        C3588j c3588j2 = new C3588j();
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{'.'}, 0, 6);
        if (!m12369r1.isEmpty()) {
            ListIterator listIterator = m12369r1.listIterator(m12369r1.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    list = AbstractC1147p.m2326l1(m12369r1, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        list = C1157z.f3959m;
        for (String str3 : list) {
            long m6631i = AbstractC3580b.m6631i(str3);
            if (m6631i != str3.length()) {
                throw new IllegalArgumentException("non-ascii hostname: ".concat(str).toString());
            }
            c3588j2.m6657Z((int) m6631i);
            c3588j2.m6666f0(str3);
        }
        c3588j2.m6657Z(0);
        c3588j2.m6664e(c3588j, 0L, c3588j2.f12991n);
        c3588j.m6663d0(i8);
        c3588j.m6663d0(1);
        String m12388F0 = AbstractC7056w.m12388F0(c3588j.m6641B(c3588j.f12991n).mo6592b(), "=", "", false);
        C12504y m19791f = this.f639c.m19791f();
        m19791f.m19776c("dns", m12388F0);
        C12505z m19777d = m19791f.m19777d();
        C12503x m8404h = c5144k0.m8404h();
        byte[] bArr = AbstractC0387c.f1313a;
        if (linkedHashMap.isEmpty()) {
            unmodifiableMap = C1119A.f3913m;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            AbstractC5444k.m9027g(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        C1497g c1497g = new C1497g(m19777d, "GET", m8404h, null, unmodifiableMap);
        C12470D c12470d = this.f638b;
        if (c12470d.f52567w != null) {
            try {
                C12487h c12487h = new C12487h(false, false, -1, -1, false, false, false, -1, -1, true, false, false, null);
                C12472F m3225k = c1497g.m3225k();
                m3225k.m19713c(c12487h);
                m2010f = c12470d.m19710b(m3225k.m19712b()).m2010f();
            } catch (IOException unused) {
            }
        }
        m2010f = null;
        if (m2010f != null) {
            m456d(m2010f, str, arrayList2, arrayList3);
        } else {
            arrayList.add(c12470d.m19710b(c1497g));
        }
    }

    /* renamed from: c */
    public final C12470D m459c() {
        return this.f638b;
    }
}
