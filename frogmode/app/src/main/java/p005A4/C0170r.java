package p005A4;

import android.content.Context;
import android.text.format.DateUtils;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p039E4.AbstractC0802E;
import p039E4.AbstractC0832e0;
import p039E4.AbstractC0855q;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0814Q;
import p039E4.C0827c;
import p039E4.C0837h;
import p039E4.C0853p;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p059G6.C1326d;
import p085J7.AbstractC1965l;
import p091K4.AbstractC2209P5;
import p091K4.C2254S9;
import p100L4.C2792A;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p136P7.C3591m;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p247c4.C6491A;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p423w7.C11862s;
import p423w7.C11869z;
import p446z4.C12405A;
import p446z4.C12434c;
import p446z4.C12438e;
import p446z4.C12447k;
import p446z4.C12460x;

/* renamed from: A4.r */
/* loaded from: classes3.dex */
public final class C0170r {

    /* renamed from: a */
    public static final C0170r f609a = new C0170r();

    /* renamed from: b */
    public static final C11862s f610b = AbstractC10102f.m16041H(new C0153a(1));

    /* renamed from: c */
    public static File m415c(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        return new File(externalFilesDir, "Backups");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:0|1|(2:3|(14:5|6|(1:(4:9|10|11|12)(2:55|56))(2:57|(2:59|60)(2:61|(3:70|71|(1:73)(1:74))(7:63|(1:69)|(1:68)|30|(3:32|(2:36|(2:38|(1:40)(2:41|42))(2:44|45))|46)|47|48)))|13|14|15|16|(1:18)|19|(5:21|(1:23)|(1:25)(1:29)|(1:27)|28)|30|(0)|47|48))|78|6|(0)(0)|13|14|15|16|(0)|19|(0)|30|(0)|47|48|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007a, code lost:
    
        r11 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m416a(C0157e c0157e, AbstractC3097c abstractC3097c) {
        C0167o c0167o;
        int i8;
        C5455v c5455v;
        ArrayList arrayList;
        C5455v c5455v2;
        Object m7903z;
        Throwable m1988a;
        String str;
        if (abstractC3097c instanceof C0167o) {
            c0167o = (C0167o) abstractC3097c;
            int i9 = c0167o.f595u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0167o.f595u = i9 - Integer.MIN_VALUE;
                Object obj = c0167o.f593s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0167o.f595u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (c0157e == null) {
                        return new C0166n(0, C1157z.f3959m);
                    }
                    c5455v = new C5455v();
                    arrayList = new ArrayList();
                    if (!c0157e.m372a()) {
                        String str2 = c0157e.f563a;
                        if (!(str2 == null || AbstractC7049p.m12354c1(str2))) {
                            String str3 = c0157e.f563a;
                            AbstractC5444k.m9025e(str3);
                            C12438e c12438e = C12438e.f52436a;
                            C12438e.m19672g(str3);
                            C12447k c12447k = C12447k.f52458a;
                            C12447k.m19684i();
                            C0812O c0812o = C0812O.f2913a;
                            C0812O.m1848d();
                            C0812O.m1863t();
                            c5455v.f22111m++;
                        }
                        if (c0157e.m373b()) {
                            C12460x c12460x = C12460x.f52493a;
                            String str4 = c0157e.f564b;
                            AbstractC5444k.m9025e(str4);
                            String str5 = c0157e.f565c;
                            AbstractC5444k.m9025e(str5);
                            String obj2 = AbstractC7049p.m12333E1(str4).toString();
                            if (!AbstractC7049p.m12354c1(obj2) && !AbstractC7049p.m12354c1(str5)) {
                                C12405A c12405a = new C12405A(obj2, str5);
                                C6491A c6491a = C12460x.f52496d;
                                if (c6491a == null) {
                                    AbstractC5444k.m9032l("credentialStore");
                                    throw null;
                                }
                                c6491a.m11282S(C12460x.f52494b.m19039c(C12405A.Companion.serializer(), c12405a));
                                C2254S9 c2254s9 = C12460x.f52497e;
                                if (c2254s9 == null) {
                                    AbstractC5444k.m9032l("client");
                                    throw null;
                                }
                                c2254s9.f8185d = null;
                                C12460x.f52498f = c12405a;
                                C9528m0 c9528m0 = C12460x.f52501i;
                                c9528m0.getClass();
                                c9528m0.m15773k(null, obj2);
                                C9528m0 c9528m02 = C12460x.f52499g;
                                Boolean bool = Boolean.TRUE;
                                c9528m02.getClass();
                                c9528m02.m15773k(null, bool);
                                C3057n0.f11008a.m5415e("OpenSubtitles account restored from a backup");
                            }
                            c5455v.f22111m++;
                        }
                        return new C0166n(c5455v.f22111m, arrayList);
                    }
                    try {
                        C12434c c12434c = C12434c.f52426a;
                        String str6 = c0157e.f566d;
                        AbstractC5444k.m9025e(str6);
                        String str7 = c0157e.f567e;
                        AbstractC5444k.m9025e(str7);
                        c0167o.f590p = c0157e;
                        c0167o.f591q = c5455v;
                        c0167o.f592r = arrayList;
                        c0167o.f595u = 1;
                        if (c12434c.m19665b(str6, str7, c0167o) == enumC2975a) {
                            return enumC2975a;
                        }
                        c5455v2 = c5455v;
                    } catch (Throwable th) {
                        th = th;
                        c5455v2 = c5455v;
                        m7903z = AbstractC4759u.m7903z(th);
                        c5455v = c5455v2;
                        if (!(m7903z instanceof C0913l)) {
                        }
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        if (c0157e.m373b()) {
                        }
                        return new C0166n(c5455v.f22111m, arrayList);
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ArrayList arrayList2 = c0167o.f592r;
                    c5455v2 = c0167o.f591q;
                    C0157e c0157e2 = c0167o.f590p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        arrayList = arrayList2;
                        c0157e = c0157e2;
                    } catch (Throwable th2) {
                        th = th2;
                        arrayList = arrayList2;
                        c0157e = c0157e2;
                        m7903z = AbstractC4759u.m7903z(th);
                        c5455v = c5455v2;
                        if (!(m7903z instanceof C0913l)) {
                        }
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        if (c0157e.m373b()) {
                        }
                        return new C0166n(c5455v.f22111m, arrayList);
                    }
                }
                m7903z = C0900B.f3255a;
                c5455v = c5455v2;
                if (!(m7903z instanceof C0913l)) {
                    c5455v.f22111m++;
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("MAL hand-off from a backup was refused", m1988a);
                    Long l8 = new Long(c0157e.f568f);
                    if (l8.longValue() <= 0) {
                        l8 = null;
                    }
                    if (l8 != null) {
                        str = " The sign-in in it was made " + ((Object) DateUtils.getRelativeTimeSpanString(l8.longValue())) + ".";
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str = "";
                    }
                    arrayList.add("MyAnimeList refused the sign-in in that backup." + str + " It works once and expires quickly — pair this device from your phone, or sign in here.");
                }
                if (c0157e.m373b()) {
                }
                return new C0166n(c5455v.f22111m, arrayList);
            }
        }
        c0167o = new C0167o(this, abstractC3097c);
        Object obj3 = c0167o.f593s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0167o.f595u;
        if (i8 != 0) {
        }
        m7903z = C0900B.f3255a;
        c5455v = c5455v2;
        if (!(m7903z instanceof C0913l)) {
        }
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
        if (c0157e.m373b()) {
        }
        return new C0166n(c5455v.f22111m, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m417b(String str, C0171s c0171s, AbstractC3097c abstractC3097c) {
        C0168p c0168p;
        int i8;
        String str2;
        long j8;
        C0171s c0171s2;
        String str3;
        C0162j c0162j;
        if (abstractC3097c instanceof C0168p) {
            c0168p = (C0168p) abstractC3097c;
            int i9 = c0168p.f602v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0168p.f602v = i9 - Integer.MIN_VALUE;
                Object obj = c0168p.f600t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0168p.f602v;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    long currentTimeMillis = System.currentTimeMillis();
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    c0168p.f596p = str;
                    c0168p.f597q = c0171s;
                    c0168p.f598r = "1.0.30";
                    c0168p.f599s = currentTimeMillis;
                    c0168p.f602v = 1;
                    obj = c2880c2.m5201h(c0168p);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    str2 = str;
                    j8 = currentTimeMillis;
                    c0171s2 = c0171s;
                    str3 = "1.0.30";
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j9 = c0168p.f599s;
                    String str4 = c0168p.f598r;
                    c0171s2 = c0168p.f597q;
                    str2 = c0168p.f596p;
                    AbstractC4759u.m7881Y(obj);
                    j8 = j9;
                    str3 = str4;
                }
                C11869z c11869z = (C11869z) obj;
                List list = (List) ((C9528m0) C0812O.f2924l.f40064m).getValue();
                Iterable iterable = (Iterable) ((C9528m0) C0812O.f2922j.f40064m).getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    if (!((C0799B) obj2).f2872l) {
                        arrayList.add(obj2);
                    }
                }
                List list2 = (List) ((C9528m0) AbstractC0832e0.f2987d.f40064m).getValue();
                List list3 = (List) ((C9528m0) C0853p.f3040g.f40064m).getValue();
                List list4 = (List) ((C9528m0) C0814Q.f2947h.f40064m).getValue();
                c0162j = new C0162j("anilili-backup", 1, j8, str3, c11869z, list, arrayList, list2, list3, list4, null);
                if (str2 == null && str2.length() != 0) {
                    C12460x c12460x = C12460x.f52493a;
                    C12405A c12405a = C12460x.f52498f;
                    C0911j c0911j = c12405a != null ? new C0911j(c12405a.f52366a, c12405a.f52367b) : null;
                    C12438e c12438e = C12438e.f52436a;
                    String m19668c = C12438e.m19668c();
                    C0157e c0157e = new C0157e(m19668c, c0911j != null ? (String) c0911j.f3268m : null, c0911j != null ? (String) c0911j.f3269n : null, c0171s2 != null ? c0171s2.f611a : null, c0171s2 != null ? c0171s2.f612b : null, c0171s2 != null ? System.currentTimeMillis() : 0L);
                    if ((m19668c == null || AbstractC7049p.m12354c1(m19668c)) && !c0157e.m373b() && !c0157e.m372a()) {
                        return c0162j;
                    }
                    String m19039c = f610b.m19039c(C0157e.Companion.serializer(), c0157e);
                    byte[] m374a = c0162j.m374a();
                    SecureRandom secureRandom = new SecureRandom();
                    byte[] bArr = new byte[16];
                    secureRandom.nextBytes(bArr);
                    byte[] bArr2 = new byte[12];
                    secureRandom.nextBytes(bArr2);
                    byte[] m4119o = AbstractC1965l.m4119o(210000, str2, bArr);
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    boolean z8 = true;
                    cipher.init(1, new SecretKeySpec(m4119o, "AES"), new GCMParameterSpec(128, bArr2));
                    cipher.updateAAD(m374a);
                    C3591m c3591m = C3591m.f12992p;
                    String mo6591a = C2792A.m5116v(bArr).mo6591a();
                    String mo6591a2 = C2792A.m5116v(bArr2).mo6591a();
                    byte[] bytes = m19039c.getBytes(AbstractC7034a.f28352a);
                    AbstractC5444k.m9027g(bytes, "getBytes(...)");
                    byte[] doFinal = cipher.doFinal(bytes);
                    AbstractC5444k.m9027g(doFinal, "doFinal(...)");
                    String mo6591a3 = C2792A.m5116v(doFinal).mo6591a();
                    new C0175w("pbkdf2-hmac-sha256", 210000, mo6591a, mo6591a2, mo6591a3, C1157z.f3959m);
                    C1326d m7859A = AbstractC4759u.m7859A();
                    if (m19668c != null && !AbstractC7049p.m12354c1(m19668c)) {
                        z8 = false;
                    }
                    if (!z8) {
                        m7859A.add("anilist");
                    }
                    if (c0157e.m372a()) {
                        m7859A.add("mal");
                    }
                    if (c0157e.m373b()) {
                        m7859A.add("opensubtitles");
                    }
                    C1326d m7898t = AbstractC4759u.m7898t(m7859A);
                    AbstractC5444k.m9028h(m7898t, "services");
                    return new C0162j("anilili-backup", 1, j8, str3, c11869z, list, arrayList, list2, list3, list4, new C0175w("pbkdf2-hmac-sha256", 210000, mo6591a, mo6591a2, mo6591a3, m7898t));
                }
            }
        }
        c0168p = new C0168p(this, abstractC3097c);
        Object obj3 = c0168p.f600t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0168p.f602v;
        if (i8 != 0) {
        }
        C11869z c11869z2 = (C11869z) obj3;
        List list5 = (List) ((C9528m0) C0812O.f2924l.f40064m).getValue();
        Iterable iterable2 = (Iterable) ((C9528m0) C0812O.f2922j.f40064m).getValue();
        ArrayList arrayList2 = new ArrayList();
        while (r0.hasNext()) {
        }
        List list22 = (List) ((C9528m0) AbstractC0832e0.f2987d.f40064m).getValue();
        List list32 = (List) ((C9528m0) C0853p.f3040g.f40064m).getValue();
        List list42 = (List) ((C9528m0) C0814Q.f2947h.f40064m).getValue();
        c0162j = new C0162j("anilili-backup", 1, j8, str3, c11869z2, list5, arrayList2, list22, list32, list42, null);
        return str2 == null ? c0162j : c0162j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x0131, code lost:
    
        if (r3 == r10) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m418d(C0162j c0162j, String str, AbstractC3097c abstractC3097c) {
        C0169q c0169q;
        Object obj;
        int i8;
        char c6;
        C0157e c0157e;
        Object m7903z;
        Object m416a;
        int i9;
        List list;
        int i10;
        char c8;
        char c9;
        int size;
        C0853p c0853p;
        int i11;
        int i12;
        Object obj2;
        int i13;
        ArrayList arrayList;
        int i14;
        List list2;
        C0162j c0162j2 = c0162j;
        int i15 = 1;
        if (abstractC3097c instanceof C0169q) {
            c0169q = (C0169q) abstractC3097c;
            int i16 = c0169q.f608u;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                c0169q.f608u = i16 - Integer.MIN_VALUE;
                Object obj3 = c0169q.f606s;
                obj = EnumC2975a.f10724m;
                i8 = c0169q.f608u;
                Object obj4 = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    C0175w c0175w = c0162j2.f583k;
                    if (c0175w == null) {
                        c0157e = null;
                        c6 = 0;
                    } else if (str == null || str.length() == 0) {
                        c6 = 0;
                        c0157e = null;
                    } else {
                        byte[] m374a = c0162j2.m374a();
                        if (!AbstractC5444k.m9023c(c0175w.f622a, "pbkdf2-hmac-sha256")) {
                            throw new IllegalStateException("These logins were sealed by a newer version of Frog Anime.");
                        }
                        C3591m c3591m = C3591m.f12992p;
                        C3591m m5105j = C2792A.m5105j(c0175w.f624c);
                        if (m5105j == null) {
                            throw new IllegalStateException("The logins in that backup are damaged.");
                        }
                        byte[] mo6604r = m5105j.mo6604r();
                        c6 = 0;
                        C3591m m5105j2 = C2792A.m5105j(c0175w.f625d);
                        if (m5105j2 == null) {
                            throw new IllegalStateException("The logins in that backup are damaged.");
                        }
                        byte[] mo6604r2 = m5105j2.mo6604r();
                        C3591m m5105j3 = C2792A.m5105j(c0175w.f626e);
                        if (m5105j3 == null) {
                            throw new IllegalStateException("The logins in that backup are damaged.");
                        }
                        byte[] mo6604r3 = m5105j3.mo6604r();
                        if (mo6604r2.length != 12) {
                            throw new IllegalArgumentException("The logins in that backup are damaged.");
                        }
                        byte[] m4119o = AbstractC1965l.m4119o(c0175w.f623b, str, mo6604r);
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(2, new SecretKeySpec(m4119o, "AES"), new GCMParameterSpec(128, mo6604r2));
                        cipher.updateAAD(m374a);
                        try {
                            byte[] doFinal = cipher.doFinal(mo6604r3);
                            AbstractC5444k.m9027g(doFinal, "doFinal(...)");
                            try {
                                m7903z = (C0157e) f610b.m19038b(new String(doFinal, AbstractC7034a.f28352a), C0157e.Companion.serializer());
                            } catch (Throwable th) {
                                m7903z = AbstractC4759u.m7903z(th);
                            }
                            if (C0914m.m1988a(m7903z) != null) {
                                throw new IllegalStateException("The logins in that backup are damaged.");
                            }
                            c0157e = (C0157e) m7903z;
                        } catch (AEADBadTagException e3) {
                            throw new IllegalStateException("That passphrase doesn't match this backup.", e3);
                        }
                    }
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    C11869z c11869z = c0162j2.f577e;
                    c0169q.f603p = c0162j2;
                    c0169q.f604q = c0157e;
                    c0169q.f608u = 1;
                    obj3 = c2880c2.m5200c0(c11869z, c0169q);
                } else if (i8 == 1) {
                    c0157e = c0169q.f604q;
                    c0162j2 = c0169q.f603p;
                    AbstractC4759u.m7881Y(obj3);
                    c6 = 0;
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i17 = c0169q.f605r;
                    c0162j2 = c0169q.f603p;
                    AbstractC4759u.m7881Y(obj3);
                    i9 = i17;
                    c6 = 0;
                    C0166n c0166n = (C0166n) obj3;
                    C0812O c0812o = C0812O.f2913a;
                    int m1855k = C0812O.m1855k(c0162j2.f578f);
                    list = c0162j2.f579g;
                    AbstractC5444k.m9028h(list, "entries");
                    if (!list.isEmpty()) {
                        C9528m0 c9528m0 = C0812O.f2921i;
                        List list3 = (List) c9528m0.getValue();
                        List m1841g = AbstractC0802E.m1841g(list3, list);
                        if (!m1841g.equals(list3)) {
                            c9528m0.m15773k(null, m1841g);
                            C0812O.m1858n("history", m1841g, C0799B.Companion.serializer());
                            List list4 = list3;
                            int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list4, 10));
                            if (m2224c0 < 16) {
                                m2224c0 = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                            for (Object obj5 : list4) {
                                linkedHashMap.put(Integer.valueOf(((C0799B) obj5).f2861a), obj5);
                            }
                            List<C0799B> list5 = m1841g;
                            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                int i18 = 0;
                                for (C0799B c0799b : list5) {
                                    if (!c0799b.equals(linkedHashMap.get(Integer.valueOf(c0799b.f2861a))) && (i18 = i18 + 1) < 0) {
                                        AbstractC1148q.m2352o0();
                                        throw null;
                                    }
                                }
                                i10 = i18;
                                C11862s c11862s = AbstractC0832e0.f2984a;
                                List list6 = c0162j2.f580h;
                                AbstractC5444k.m9028h(list6, "queries");
                                if (AbstractC0832e0.f2985b == null) {
                                    size = 0;
                                    c8 = 2;
                                    c9 = 1;
                                } else {
                                    C9528m0 c9528m02 = AbstractC0832e0.f2986c;
                                    List list7 = (List) c9528m02.getValue();
                                    List list8 = list6;
                                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list8, 10));
                                    Iterator it = list8.iterator();
                                    while (it.hasNext()) {
                                        AbstractC0165m.m382E((String) it.next(), arrayList2);
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    int size2 = arrayList2.size();
                                    int i19 = 0;
                                    while (i19 < size2) {
                                        Object obj6 = arrayList2.get(i19);
                                        i19++;
                                        if (((String) obj6).length() > 0) {
                                            arrayList3.add(obj6);
                                        }
                                    }
                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(list7, arrayList3);
                                    HashSet hashSet = new HashSet();
                                    ArrayList arrayList4 = new ArrayList();
                                    int size3 = m2317c1.size();
                                    int i20 = 0;
                                    while (i20 < size3) {
                                        Object obj7 = m2317c1.get(i20);
                                        i20 += i15;
                                        String lowerCase = ((String) obj7).toLowerCase(Locale.ROOT);
                                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                                        if (hashSet.add(lowerCase)) {
                                            arrayList4.add(obj7);
                                        }
                                        i15 = 1;
                                    }
                                    c8 = 2;
                                    c9 = 1;
                                    List m2326l1 = AbstractC1147p.m2326l1(arrayList4, 12);
                                    if (m2326l1.equals(list7)) {
                                        size = 0;
                                    } else {
                                        c9528m02.m15773k(null, m2326l1);
                                        AbstractC0832e0.m1886b(m2326l1);
                                        size = m2326l1.size() - list7.size();
                                    }
                                }
                                int i21 = c0166n.f588a;
                                c0853p = C0853p.f3034a;
                                List<C0827c> list9 = c0162j2.f581i;
                                synchronized (c0853p) {
                                    try {
                                        AbstractC5444k.m9028h(list9, "imported");
                                        Object value = C0853p.f3039f.getValue();
                                        C0837h c0837h = C0853p.f3043j;
                                        i11 = 0;
                                        for (C0827c c0827c : list9) {
                                            String m1923d = AbstractC0855q.m1923d(c0827c.f2971a);
                                            if (m1923d == null) {
                                                i13 = i21;
                                            } else {
                                                Iterator it2 = ((Iterable) value).iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        obj2 = obj4;
                                                        break;
                                                    }
                                                    obj2 = it2.next();
                                                    if (AbstractC0855q.m1921b(((C0827c) obj2).f2971a).equals(AbstractC0855q.m1921b(m1923d))) {
                                                        break;
                                                    }
                                                }
                                                C0827c c0827c2 = (C0827c) obj2;
                                                List list10 = c0827c.f2972b;
                                                ArrayList arrayList5 = new ArrayList();
                                                for (Object obj8 : list10) {
                                                    C0854p0 c0854p0 = (C0854p0) obj8;
                                                    if (c0827c2 == null || (list2 = c0827c2.f2972b) == null) {
                                                        i14 = i21;
                                                    } else {
                                                        List list11 = list2;
                                                        i14 = i21;
                                                        if (!(list11 instanceof Collection) || !list11.isEmpty()) {
                                                            Iterator it3 = list11.iterator();
                                                            while (it3.hasNext()) {
                                                                Iterator it4 = it3;
                                                                if (((C0854p0) it3.next()).f3045a == c0854p0.f3045a) {
                                                                    break;
                                                                }
                                                                it3 = it4;
                                                            }
                                                        }
                                                    }
                                                    arrayList5.add(obj8);
                                                    i21 = i14;
                                                }
                                                i13 = i21;
                                                if (c0827c2 == null) {
                                                    Collection collection = (Collection) value;
                                                    long j8 = c0827c.f2973c;
                                                    Long valueOf = Long.valueOf(j8);
                                                    if (j8 <= 0) {
                                                        valueOf = null;
                                                    }
                                                    arrayList = AbstractC1147p.m2318d1(collection, new C0827c(m1923d, arrayList5, valueOf != null ? valueOf.longValue() : System.currentTimeMillis()));
                                                    c0837h = c0837h.m1895c(m1923d);
                                                    i11++;
                                                } else {
                                                    Iterable<C0827c> iterable = (Iterable) value;
                                                    arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                                                    for (C0827c c0827c3 : iterable) {
                                                        if (c0827c3 == c0827c2) {
                                                            c0827c3 = C0827c.m1883a(c0827c3, null, AbstractC1147p.m2317c1(arrayList5, c0827c3.f2972b), 5);
                                                        }
                                                        arrayList.add(c0827c3);
                                                    }
                                                }
                                                obj4 = null;
                                                int size4 = arrayList5.size();
                                                int i22 = 0;
                                                while (i22 < size4) {
                                                    Object obj9 = arrayList5.get(i22);
                                                    i22++;
                                                    int i23 = ((C0854p0) obj9).f3045a;
                                                    C7047n c7047n = AbstractC2209P5.f8035a;
                                                    if (i23 >= 0) {
                                                        c0837h = c0837h.m1894a(i23, m1923d);
                                                    }
                                                }
                                                value = arrayList;
                                            }
                                            i21 = i13;
                                        }
                                        i12 = i21;
                                        C0853p.m1914o((List) value, c0837h);
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                int m1876e = C0814Q.f2940a.m1876e(c0162j2.f582j);
                                C0172t c0172t = new C0172t(i9, m1855k, i10, size, i12, i11, m1876e, c0166n.f589b);
                                C3057n0 c3057n0 = C3057n0.f11008a;
                                C0911j c0911j = new C0911j("settings", new Integer(i9));
                                C0911j c0911j2 = new C0911j("watchlist", new Integer(m1855k));
                                C0911j c0911j3 = new C0911j("history", new Integer(i10));
                                C0911j c0911j4 = new C0911j("searchHistory", new Integer(size));
                                C0911j c0911j5 = new C0911j("logins", new Integer(i12));
                                C0911j c0911j6 = new C0911j("customLists", new Integer(i11));
                                C0911j c0911j7 = new C0911j("watched", new Integer(m1876e));
                                String str2 = c0162j2.f576d;
                                if (AbstractC7049p.m12354c1(str2)) {
                                    str2 = "unknown";
                                }
                                C0911j c0911j8 = new C0911j("fromVersion", str2);
                                C0911j[] c0911jArr = new C0911j[8];
                                c0911jArr[c6] = c0911j;
                                c0911jArr[c9] = c0911j2;
                                c0911jArr[c8] = c0911j3;
                                c0911jArr[3] = c0911j4;
                                c0911jArr[4] = c0911j5;
                                c0911jArr[5] = c0911j6;
                                c0911jArr[6] = c0911j7;
                                c0911jArr[7] = c0911j8;
                                C3057n0.m5402f(c3057n0, "backup", "restore.applied", AbstractC1125G.m2226e0(c0911jArr), 8);
                                return c0172t;
                            }
                        }
                    }
                    i10 = 0;
                    C11862s c11862s2 = AbstractC0832e0.f2984a;
                    List list62 = c0162j2.f580h;
                    AbstractC5444k.m9028h(list62, "queries");
                    if (AbstractC0832e0.f2985b == null) {
                    }
                    int i212 = c0166n.f588a;
                    c0853p = C0853p.f3034a;
                    List<C0827c> list92 = c0162j2.f581i;
                    synchronized (c0853p) {
                    }
                }
                int intValue = ((Number) obj3).intValue();
                c0169q.f603p = c0162j2;
                c0169q.f604q = null;
                c0169q.f605r = intValue;
                c0169q.f608u = 2;
                m416a = m416a(c0157e, c0169q);
                if (m416a != obj) {
                    i9 = intValue;
                    obj3 = m416a;
                    C0166n c0166n2 = (C0166n) obj3;
                    C0812O c0812o2 = C0812O.f2913a;
                    int m1855k2 = C0812O.m1855k(c0162j2.f578f);
                    list = c0162j2.f579g;
                    AbstractC5444k.m9028h(list, "entries");
                    if (!list.isEmpty()) {
                    }
                    i10 = 0;
                    C11862s c11862s22 = AbstractC0832e0.f2984a;
                    List list622 = c0162j2.f580h;
                    AbstractC5444k.m9028h(list622, "queries");
                    if (AbstractC0832e0.f2985b == null) {
                    }
                    int i2122 = c0166n2.f588a;
                    c0853p = C0853p.f3034a;
                    List<C0827c> list922 = c0162j2.f581i;
                    synchronized (c0853p) {
                    }
                }
                return obj;
            }
        }
        c0169q = new C0169q(this, abstractC3097c);
        Object obj32 = c0169q.f606s;
        obj = EnumC2975a.f10724m;
        i8 = c0169q.f608u;
        Object obj42 = null;
        if (i8 != 0) {
        }
        int intValue2 = ((Number) obj32).intValue();
        c0169q.f603p = c0162j2;
        c0169q.f604q = null;
        c0169q.f605r = intValue2;
        c0169q.f608u = 2;
        m416a = m416a(c0157e, c0169q);
        if (m416a != obj) {
        }
        return obj;
    }
}
