package p429x5;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import p003A2.C0070g0;
import p003A2.C0080l0;
import p101L5.C2967i;
import p134P5.C3540c;
import p188W.AbstractC5147m;
import p248c5.AbstractC6537b;
import p304j$.util.Objects;
import p335m2.C10127h;
import p347n5.C10296b;
import p355o5.C10350a;
import p355o5.C10351b;
import p358p.C10450g1;
import p364p5.C10630h;
import p364p5.C10631i;
import p364p5.C10632j;
import p364p5.C10633k;
import p364p5.C10634l;
import p364p5.C10636n;
import p364p5.EnumC10642t;
import p364p5.EnumC10643u;
import p364p5.EnumC10645w;
import p373q5.AbstractC10716m;
import p373q5.C10711h;
import p373q5.C10712i;
import p373q5.C10714k;
import p381r5.C10791a;
import p381r5.C10796f;
import p381r5.InterfaceC10797g;
import p396t3.C11031N;
import p396t3.C11035P;
import p396t3.C11053Y0;
import p405u5.C11314a;
import p405u5.EnumC11316c;
import p411v3.C11526s;
import p438y5.C12265b;
import p438y5.C12270g;
import p438y5.InterfaceC12266c;
import p438y5.InterfaceC12267d;
import p447z5.InterfaceC12464b;
import p447z5.InterfaceC12465c;

/* renamed from: x5.g */
/* loaded from: classes3.dex */
public final class C11897g {

    /* renamed from: a */
    public final Context f50288a;

    /* renamed from: b */
    public final C10796f f50289b;

    /* renamed from: c */
    public final InterfaceC12267d f50290c;

    /* renamed from: d */
    public final C11893c f50291d;

    /* renamed from: e */
    public final Executor f50292e;

    /* renamed from: f */
    public final InterfaceC12465c f50293f;

    /* renamed from: g */
    public final C2967i f50294g;

    /* renamed from: h */
    public final C2967i f50295h;

    /* renamed from: i */
    public final InterfaceC12266c f50296i;

    public C11897g(Context context, C10796f c10796f, InterfaceC12267d interfaceC12267d, C11893c c11893c, Executor executor, InterfaceC12465c interfaceC12465c, C2967i c2967i, C2967i c2967i2, InterfaceC12266c interfaceC12266c) {
        this.f50288a = context;
        this.f50289b = c10796f;
        this.f50290c = interfaceC12267d;
        this.f50291d = c11893c;
        this.f50292e = executor;
        this.f50293f = interfaceC12465c;
        this.f50294g = c2967i;
        this.f50295h = c2967i2;
        this.f50296i = interfaceC12266c;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03f5 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m19070a(final C10712i c10712i, int i8) {
        InterfaceC10797g interfaceC10797g;
        C10791a c10791a;
        String str;
        int i9;
        C0080l0 m258h;
        String str2;
        Integer num;
        String str3;
        C10450g1 c10450g1;
        ArrayList arrayList;
        int i10;
        final C11897g c11897g = this;
        final C10712i c10712i2 = c10712i;
        int i11 = 3;
        final int i12 = 0;
        final int i13 = 1;
        InterfaceC10797g m17341a = c11897g.f50289b.m17341a(c10712i2.f45627a);
        long j8 = 0;
        while (true) {
            InterfaceC12464b interfaceC12464b = new InterfaceC12464b(c11897g) { // from class: x5.e

                /* renamed from: n */
                public final /* synthetic */ C11897g f50282n;

                {
                    this.f50282n = c11897g;
                }

                @Override // p447z5.InterfaceC12464b
                /* renamed from: b */
                public final Object mo89b() {
                    Boolean bool;
                    switch (i12) {
                        case 0:
                            C10712i c10712i3 = c10712i2;
                            C12270g c12270g = (C12270g) this.f50282n.f50290c;
                            SQLiteDatabase m19488b = c12270g.m19488b();
                            m19488b.beginTransaction();
                            try {
                                Long m19485c = C12270g.m19485c(m19488b, c10712i3);
                                if (m19485c == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = c12270g.m19488b().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{m19485c.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                m19488b.setTransactionSuccessful();
                                return bool;
                            } finally {
                                m19488b.endTransaction();
                            }
                        default:
                            C12270g c12270g2 = (C12270g) this.f50282n.f50290c;
                            c12270g2.getClass();
                            return (Iterable) c12270g2.m19489e(new C11526s(c12270g2, 5, c10712i2));
                    }
                }
            };
            C12270g c12270g = (C12270g) c11897g.f50293f;
            if (!((Boolean) c12270g.m19491l(interfaceC12464b)).booleanValue()) {
                c12270g.m19491l(new C11035P(j8, c11897g, c10712i2));
                return;
            }
            final Iterable iterable = (Iterable) c12270g.m19491l(new InterfaceC12464b(c11897g) { // from class: x5.e

                /* renamed from: n */
                public final /* synthetic */ C11897g f50282n;

                {
                    this.f50282n = c11897g;
                }

                @Override // p447z5.InterfaceC12464b
                /* renamed from: b */
                public final Object mo89b() {
                    Boolean bool;
                    switch (i13) {
                        case 0:
                            C10712i c10712i3 = c10712i2;
                            C12270g c12270g2 = (C12270g) this.f50282n.f50290c;
                            SQLiteDatabase m19488b = c12270g2.m19488b();
                            m19488b.beginTransaction();
                            try {
                                Long m19485c = C12270g.m19485c(m19488b, c10712i3);
                                if (m19485c == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = c12270g2.m19488b().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{m19485c.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                m19488b.setTransactionSuccessful();
                                return bool;
                            } finally {
                                m19488b.endTransaction();
                            }
                        default:
                            C12270g c12270g22 = (C12270g) this.f50282n.f50290c;
                            c12270g22.getClass();
                            return (Iterable) c12270g22.m19489e(new C11526s(c12270g22, 5, c10712i2));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            byte[] bArr = c10712i2.f45628b;
            if (m17341a == null) {
                AbstractC6537b.m11520y("Uploader", "Unknown backend for %s, deleting event batch for it...", c10712i2);
                c10791a = new C10791a(i11, -1L);
                interfaceC10797g = m17341a;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C12265b) it.next()).f51837c);
                }
                String str4 = "proto";
                if (bArr != null) {
                    InterfaceC12266c interfaceC12266c = c11897g.f50296i;
                    Objects.requireNonNull(interfaceC12266c);
                    C11314a c11314a = (C11314a) c12270g.m19491l(new C11053Y0(7, interfaceC12266c));
                    C3540c c3540c = new C3540c();
                    c3540c.f12847q = new HashMap();
                    c3540c.f12844n = Long.valueOf(c11897g.f50294g.m5259D());
                    c3540c.f12846p = Long.valueOf(c11897g.f50295h.m5259D());
                    c3540c.f12845o = "GDT_CLIENT_METRICS";
                    C10296b c10296b = new C10296b("proto");
                    c11314a.getClass();
                    C10127h c10127h = AbstractC10716m.f45638a;
                    c10127h.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        c10127h.m16241t(c11314a, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    c3540c.f12843m = new C10714k(c10296b, byteArrayOutputStream.toByteArray());
                    arrayList2.add(((C10351b) m17341a).m16579a(c3540c.m6524d()));
                }
                C10351b c10351b = (C10351b) m17341a;
                HashMap hashMap = new HashMap();
                int size = arrayList2.size();
                int i14 = 0;
                while (i14 < size) {
                    Object obj = arrayList2.get(i14);
                    i14++;
                    C10711h c10711h = (C10711h) obj;
                    String str5 = c10711h.f45621a;
                    if (hashMap.containsKey(str5)) {
                        arrayList = arrayList2;
                        ((List) hashMap.get(str5)).add(c10711h);
                    } else {
                        arrayList = arrayList2;
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(c10711h);
                        hashMap.put(str5, arrayList3);
                    }
                    arrayList2 = arrayList;
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = hashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    C10711h c10711h2 = (C10711h) ((List) entry.getValue()).get(0);
                    EnumC10645w enumC10645w = EnumC10645w.f45373m;
                    long m5259D = c10351b.f44209f.m5259D();
                    long m5259D2 = c10351b.f44208e.m5259D();
                    C10632j c10632j = new C10632j(new C10630h(Integer.valueOf(c10711h2.m17190b("sdk-version")), c10711h2.m17189a("model"), c10711h2.m17189a("hardware"), c10711h2.m17189a("device"), c10711h2.m17189a("product"), c10711h2.m17189a("os-uild"), c10711h2.m17189a("manufacturer"), c10711h2.m17189a("fingerprint"), c10711h2.m17189a("locale"), c10711h2.m17189a("country"), c10711h2.m17189a("mcc_mnc"), c10711h2.m17189a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it3 = ((List) entry.getValue()).iterator();
                    while (it3.hasNext()) {
                        C10711h c10711h3 = (C10711h) it3.next();
                        Iterator it4 = it2;
                        C10714k c10714k = c10711h3.f45623c;
                        Iterator it5 = it3;
                        C10296b c10296b2 = c10714k.f45635a;
                        InterfaceC10797g interfaceC10797g2 = m17341a;
                        boolean equals = c10296b2.equals(new C10296b(str4));
                        byte[] bArr2 = c10714k.f45636b;
                        if (equals) {
                            c10450g1 = new C10450g1();
                            c10450g1.f44471p = bArr2;
                            str3 = str4;
                        } else {
                            str3 = str4;
                            if (c10296b2.equals(new C10296b("json"))) {
                                String str6 = new String(bArr2, Charset.forName("UTF-8"));
                                C10450g1 c10450g12 = new C10450g1();
                                c10450g12.f44472q = str6;
                                c10450g1 = c10450g12;
                            } else {
                                Log.w("TransportRuntime.".concat("CctTransportBackend"), "Received event of unsupported encoding " + c10296b2 + ". Skipping...");
                                it2 = it4;
                                it3 = it5;
                                m17341a = interfaceC10797g2;
                                str4 = str3;
                            }
                        }
                        c10450g1.f44468m = Long.valueOf(c10711h3.f45624d);
                        c10450g1.f44470o = Long.valueOf(c10711h3.f45625e);
                        String str7 = (String) c10711h3.f45626f.get("tz-offset");
                        c10450g1.f44473r = Long.valueOf(str7 == null ? 0L : Long.valueOf(str7).longValue());
                        c10450g1.f44474s = new C10636n((EnumC10643u) EnumC10643u.f45371m.get(c10711h3.m17190b("net-type")), (EnumC10642t) EnumC10642t.f45369m.get(c10711h3.m17190b("mobile-subtype")));
                        Integer num2 = c10711h3.f45622b;
                        if (num2 != null) {
                            c10450g1.f44469n = num2;
                        }
                        String str8 = ((Long) c10450g1.f44468m) == null ? " eventTimeMs" : "";
                        if (((Long) c10450g1.f44470o) == null) {
                            str8 = str8.concat(" eventUptimeMs");
                        }
                        if (((Long) c10450g1.f44473r) == null) {
                            str8 = AbstractC5147m.m8442m(str8, " timezoneOffsetSeconds");
                        }
                        if (!str8.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(str8));
                        }
                        arrayList5.add(new C10633k(((Long) c10450g1.f44468m).longValue(), (Integer) c10450g1.f44469n, ((Long) c10450g1.f44470o).longValue(), (byte[]) c10450g1.f44471p, (String) c10450g1.f44472q, ((Long) c10450g1.f44473r).longValue(), (C10636n) c10450g1.f44474s));
                        it2 = it4;
                        it3 = it5;
                        m17341a = interfaceC10797g2;
                        str4 = str3;
                    }
                    arrayList4.add(new C10634l(m5259D, m5259D2, c10632j, num, str2, arrayList5));
                    it2 = it2;
                    m17341a = m17341a;
                    str4 = str4;
                }
                interfaceC10797g = m17341a;
                C10631i c10631i = new C10631i(arrayList4);
                URL url = c10351b.f44207d;
                if (bArr != null) {
                    try {
                        C10350a m16577a = C10350a.m16577a(bArr);
                        str = m16577a.f44203b;
                        if (str == null) {
                            str = null;
                        }
                        String str9 = m16577a.f44202a;
                        if (str9 != null) {
                            url = C10351b.m16578b(str9);
                        }
                    } catch (IllegalArgumentException unused3) {
                        c10791a = new C10791a(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    C10127h c10127h2 = new C10127h(url, c10631i, str, 2);
                    C0070g0 c0070g0 = new C0070g0(21, c10351b);
                    int i15 = 5;
                    do {
                        m258h = c0070g0.m258h(c10127h2);
                        URL url2 = (URL) m258h.f285c;
                        if (url2 != null) {
                            AbstractC6537b.m11520y("CctTransportBackend", "Following redirect to: %s", url2);
                            c10127h2 = new C10127h(url2, (C10631i) c10127h2.f43375o, (String) c10127h2.f43376p, 2);
                        } else {
                            c10127h2 = null;
                        }
                        if (c10127h2 == null) {
                            break;
                        } else {
                            i15--;
                        }
                    } while (i15 >= 1);
                    int i16 = m258h.f283a;
                    if (i16 == 200) {
                        c10791a = new C10791a(1, m258h.f284b);
                    } else if (i16 >= 500 || i16 == 404) {
                        c10791a = new C10791a(2, -1L);
                    } else if (i16 == 400) {
                        try {
                            c10791a = new C10791a(4, -1L);
                        } catch (IOException e3) {
                            e = e3;
                            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Could not make request to the backend", e);
                            i9 = 2;
                            c10791a = new C10791a(2, -1L);
                            i10 = c10791a.f45960a;
                            if (i10 != i9) {
                            }
                        }
                    } else {
                        c10791a = new C10791a(3, -1L);
                    }
                } catch (IOException e8) {
                    e = e8;
                }
            }
            i9 = 2;
            i10 = c10791a.f45960a;
            if (i10 != i9) {
                final long j9 = j8;
                c12270g.m19491l(new InterfaceC12464b() { // from class: x5.f
                    @Override // p447z5.InterfaceC12464b
                    /* renamed from: b */
                    public final Object mo89b() {
                        C11897g c11897g2 = C11897g.this;
                        C12270g c12270g2 = (C12270g) c11897g2.f50290c;
                        c12270g2.getClass();
                        Iterable iterable2 = iterable;
                        if (iterable2.iterator().hasNext()) {
                            String str10 = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + C12270g.m19486m(iterable2);
                            SQLiteDatabase m19488b = c12270g2.m19488b();
                            m19488b.beginTransaction();
                            try {
                                m19488b.compileStatement(str10).execute();
                                Cursor rawQuery = m19488b.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                                while (rawQuery.moveToNext()) {
                                    try {
                                        c12270g2.m19490i(rawQuery.getInt(0), EnumC11316c.f48044r, rawQuery.getString(1));
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                rawQuery.close();
                                m19488b.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                                m19488b.setTransactionSuccessful();
                            } finally {
                                m19488b.endTransaction();
                            }
                        }
                        c12270g2.m19489e(new C11031N(c11897g2.f50294g.m5259D() + j9, c10712i));
                        return null;
                    }
                });
                this.f50291d.m19069a(c10712i, i8 + 1, true);
                return;
            }
            c10712i2 = c10712i;
            c12270g.m19491l(new C11526s(this, 3, iterable));
            if (i10 == 1) {
                j8 = Math.max(j8, c10791a.f45961b);
                if (bArr != null) {
                    c12270g.m19491l(new C11053Y0(9, this));
                }
            } else if (i10 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it6 = iterable.iterator();
                while (it6.hasNext()) {
                    String str10 = ((C12265b) it6.next()).f51837c.f45621a;
                    if (hashMap2.containsKey(str10)) {
                        hashMap2.put(str10, Integer.valueOf(((Integer) hashMap2.get(str10)).intValue() + 1));
                    } else {
                        hashMap2.put(str10, 1);
                    }
                }
                c12270g.m19491l(new C11526s(this, 4, hashMap2));
                c11897g = this;
                m17341a = interfaceC10797g;
                i11 = 3;
                i12 = 0;
                i13 = 1;
            }
            c11897g = this;
            m17341a = interfaceC10797g;
            i11 = 3;
            i12 = 0;
            i13 = 1;
        }
    }
}
