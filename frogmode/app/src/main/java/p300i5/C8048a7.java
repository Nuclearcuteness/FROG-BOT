package p300i5;

import android.content.Context;
import android.text.format.Formatter;
import com.anilili.data.model.StreamItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p008B.AbstractC0203L;
import p008B.C0183B;
import p041E6.C0900B;
import p041E6.C0907f;
import p100L4.EnumC2932r;
import p100L4.EnumC2935s;
import p119N6.C3208b;
import p125O4.C3250A;
import p141Q4.C3679c;
import p150R4.C3974x1;
import p159S4.C4177p1;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p264e5.C6971Q;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: i5.a7 */
/* loaded from: classes3.dex */
public final class C8048a7 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ long f33856A;

    /* renamed from: B */
    public final /* synthetic */ C8290z f33857B;

    /* renamed from: C */
    public final /* synthetic */ String f33858C;

    /* renamed from: D */
    public final /* synthetic */ boolean f33859D;

    /* renamed from: E */
    public final /* synthetic */ C3679c f33860E;

    /* renamed from: F */
    public final /* synthetic */ String f33861F;

    /* renamed from: G */
    public final /* synthetic */ String f33862G;

    /* renamed from: H */
    public final /* synthetic */ boolean f33863H;

    /* renamed from: I */
    public final /* synthetic */ boolean f33864I;

    /* renamed from: J */
    public final /* synthetic */ boolean f33865J;

    /* renamed from: K */
    public final /* synthetic */ EnumC2932r f33866K;

    /* renamed from: L */
    public final /* synthetic */ InterfaceC5042c f33867L;

    /* renamed from: m */
    public final /* synthetic */ EnumC2935s f33868m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f33869n;

    /* renamed from: o */
    public final /* synthetic */ StreamItem f33870o;

    /* renamed from: p */
    public final /* synthetic */ boolean f33871p;

    /* renamed from: q */
    public final /* synthetic */ int f33872q;

    /* renamed from: r */
    public final /* synthetic */ int f33873r;

    /* renamed from: s */
    public final /* synthetic */ boolean f33874s;

    /* renamed from: t */
    public final /* synthetic */ boolean f33875t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f33876u;

    /* renamed from: v */
    public final /* synthetic */ boolean f33877v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f33878w;

    /* renamed from: x */
    public final /* synthetic */ Context f33879x;

    /* renamed from: y */
    public final /* synthetic */ long f33880y;

    /* renamed from: z */
    public final /* synthetic */ int f33881z;

    public C8048a7(EnumC2935s enumC2935s, InterfaceC5042c interfaceC5042c, StreamItem streamItem, boolean z8, int i8, int i9, boolean z9, boolean z10, InterfaceC5042c interfaceC5042c2, boolean z11, InterfaceC5042c interfaceC5042c3, Context context, long j8, int i10, long j9, C8290z c8290z, String str, boolean z12, C3679c c3679c, String str2, String str3, boolean z13, boolean z14, boolean z15, EnumC2932r enumC2932r, InterfaceC5042c interfaceC5042c4) {
        this.f33868m = enumC2935s;
        this.f33869n = interfaceC5042c;
        this.f33870o = streamItem;
        this.f33871p = z8;
        this.f33872q = i8;
        this.f33873r = i9;
        this.f33874s = z9;
        this.f33875t = z10;
        this.f33876u = interfaceC5042c2;
        this.f33877v = z11;
        this.f33878w = interfaceC5042c3;
        this.f33879x = context;
        this.f33880y = j8;
        this.f33881z = i10;
        this.f33856A = j9;
        this.f33857B = c8290z;
        this.f33858C = str;
        this.f33859D = z12;
        this.f33860E = c3679c;
        this.f33861F = str2;
        this.f33862G = str3;
        this.f33863H = z13;
        this.f33864I = z14;
        this.f33865J = z15;
        this.f33866K = enumC2932r;
        this.f33867L = interfaceC5042c4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x01d2, code lost:
    
        if (r7 == r6) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x044a  */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean z8;
        String str;
        boolean z9;
        C5112U c5112u;
        boolean z10;
        int i8;
        int i9;
        Context context;
        C5112U c5112u2;
        boolean z11;
        boolean z12;
        int i10;
        Context context2;
        boolean z13;
        int i11;
        InterfaceC7738q interfaceC7738q;
        String str2;
        boolean z14;
        long j8;
        String str3;
        C5155q c5155q;
        boolean z15;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z16;
        boolean z17;
        boolean z18;
        C5155q c5155q2 = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
        if ((intValue & 17) == 16 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            int i12 = 2;
            AbstractC4537L.m7586d(6, 2, c5155q2, null, "Quality");
            C3208b c3208b = EnumC2935s.f10604s;
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u3 = C5145l.f20694a;
            if (m8497O == c5112u3) {
                m8497O = new C8077d6(5);
                c5155q2.m8525i0(m8497O);
            }
            boolean z19 = false;
            c5155q2.m8536q(false);
            AbstractC4537L.m7590h(c3208b, this.f33868m, this.f33869n, (InterfaceC5042c) m8497O, null, false, c5155q2, 3072, 48);
            C5155q c5155q3 = c5155q2;
            AbstractC4537L.m7584b(0, 2, c5155q3, null, this.f33870o.isHls() ? "Best available rendition at or below the selected resolution." : "Direct files use the closest resolution this source offers.");
            AbstractC4537L.m7586d(6, 2, c5155q3, null, "Save to");
            int i13 = 1;
            boolean z20 = this.f33864I;
            String str9 = this.f33862G;
            boolean z21 = this.f33871p;
            int i14 = -1633490746;
            if (z21) {
                c5155q3.m8506Y(1123022533);
                Iterator it = EnumC2932r.f10594s.iterator();
                while (it.hasNext()) {
                    EnumC2932r enumC2932r = (EnumC2932r) it.next();
                    boolean z22 = z20;
                    String str10 = enumC2932r.f10596n;
                    int ordinal = enumC2932r.ordinal();
                    if (ordinal == 0) {
                        str7 = "Available offline inside the app";
                    } else if (ordinal == i13) {
                        str7 = AbstractC5147m.m8427F("One MP4 in ", str9);
                    } else {
                        if (ordinal != i12) {
                            throw new C0907f();
                        }
                        str7 = AbstractC5147m.m8443n("MP4 in ", str9, " plus the library copy");
                    }
                    if (this.f33866K == enumC2932r) {
                        str8 = str9;
                        z16 = true;
                    } else {
                        str8 = str9;
                        z16 = false;
                    }
                    if (enumC2932r == EnumC2932r.f10591p && z22) {
                        z17 = z22;
                        z18 = false;
                    } else {
                        z17 = z22;
                        z18 = true;
                    }
                    c5155q3.m8506Y(i14);
                    InterfaceC5042c interfaceC5042c = this.f33867L;
                    boolean m8520g = c5155q3.m8520g(interfaceC5042c) | c5155q3.m8516e(enumC2932r.ordinal());
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8520g || m8497O2 == c5112u3) {
                        m8497O2 = new C6971Q(interfaceC5042c, 22, enumC2932r);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(z19);
                    boolean z23 = z17;
                    C5155q c5155q4 = c5155q3;
                    AbstractC4537L.m7583a(str10, z16, (InterfaceC5040a) m8497O2, null, str7, null, z18, false, null, c5155q4, 100663296, 680);
                    c5155q3 = c5155q4;
                    z20 = z23;
                    z21 = z21;
                    c5112u3 = c5112u3;
                    str9 = str8;
                    i13 = 1;
                    i14 = -1633490746;
                    i12 = 2;
                    z19 = false;
                }
                z8 = z20;
                str = str9;
                z9 = z21;
                c5112u = c5112u3;
                z10 = false;
                i8 = 2;
                c5155q3.m8536q(false);
            } else {
                z8 = z20;
                str = str9;
                z9 = z21;
                c5112u = c5112u3;
                z10 = false;
                i8 = 2;
                c5155q3.m8506Y(1123871840);
                AbstractC4582z.m7610i("This source can only be kept in the Frog Anime offline library.", null, null, c5155q3, 6, 6);
                c5155q3.m8536q(false);
            }
            c5155q3.m8506Y(-240834705);
            String str11 = "This episode";
            int i15 = this.f33873r;
            int i16 = this.f33881z;
            boolean z24 = this.f33874s;
            boolean z25 = this.f33877v;
            int i17 = this.f33872q;
            Context context3 = this.f33879x;
            if (i17 > 0 || i15 > 0) {
                AbstractC4537L.m7586d(6, i8, c5155q3, null, "Episodes");
                c5155q3.m8506Y(-240833359);
                if (i15 <= 0 || z24) {
                    i9 = i17;
                    context = context3;
                } else {
                    C5155q c5155q5 = c5155q3;
                    context = context3;
                    i9 = i17;
                    AbstractC4554b0.m7599e("Skip filler episodes", this.f33875t, this.f33876u, null, AbstractC0203L.m511l(i15, " left in this run are marked as filler"), false, c5155q5, 6, 40);
                    c5155q3 = c5155q5;
                }
                c5155q3.m8536q(z10);
                String str12 = z24 ? "This movie" : "This episode";
                boolean z26 = !z25;
                c5155q3.m8506Y(5004770);
                InterfaceC5042c interfaceC5042c2 = this.f33878w;
                boolean m8520g2 = c5155q3.m8520g(interfaceC5042c2);
                Object m8497O3 = c5155q3.m8497O();
                if (m8520g2) {
                    c5112u2 = c5112u;
                } else {
                    c5112u2 = c5112u;
                }
                m8497O3 = new C3974x1(interfaceC5042c2, 26);
                c5155q3.m8525i0(m8497O3);
                c5155q3.m8536q(z10);
                long j9 = this.f33880y;
                z11 = z24;
                z12 = z25;
                C5155q c5155q6 = c5155q3;
                i10 = i16;
                C5112U c5112u4 = c5112u2;
                Context context4 = context;
                AbstractC4537L.m7583a(str12, z26, (InterfaceC5040a) m8497O3, null, null, Formatter.formatShortFileSize(context, j9), false, false, null, c5155q6, 100663296, 728);
                c5155q3 = c5155q6;
                c5155q3.m8506Y(-240807858);
                List list = C3250A.f11740k;
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (((Number) obj4).intValue() < i9) {
                        arrayList.add(obj4);
                    }
                }
                int size = arrayList.size();
                int i18 = 0;
                while (i18 < size) {
                    int i19 = i18 + 1;
                    int intValue2 = ((Number) arrayList.get(i18)).intValue();
                    String m16467u = AbstractC10303E.m16467u(intValue2, "Next ");
                    boolean z27 = i10 == intValue2;
                    c5155q3.m8506Y(-1633490746);
                    boolean m8520g3 = c5155q3.m8520g(interfaceC5042c2) | c5155q3.m8516e(intValue2);
                    Object m8497O4 = c5155q3.m8497O();
                    if (m8520g3 || m8497O4 == c5112u4) {
                        m8497O4 = new C4177p1(intValue2, 3, interfaceC5042c2);
                        c5155q3.m8525i0(m8497O4);
                    }
                    c5155q3.m8536q(false);
                    long j10 = intValue2 * j9;
                    Context context5 = context4;
                    C5155q c5155q7 = c5155q3;
                    AbstractC4537L.m7583a(m16467u, z27, (InterfaceC5040a) m8497O4, null, null, Formatter.formatShortFileSize(context5, j10), false, false, null, c5155q7, 100663296, 728);
                    c5155q3 = c5155q7;
                    size = size;
                    i18 = i19;
                    arrayList = arrayList;
                    c5112u4 = c5112u4;
                    context4 = context5;
                }
                C5112U c5112u5 = c5112u4;
                Context context6 = context4;
                c5155q3.m8536q(false);
                c5155q3.m8506Y(-240788350);
                if (i9 > 1 || z12) {
                    String m513n = i9 == 1 ? "The 1 eligible episode" : AbstractC0203L.m513n("All ", i9, " left");
                    boolean z28 = z12 && i10 == i9;
                    c5155q3.m8506Y(-1633490746);
                    boolean m8520g4 = c5155q3.m8520g(interfaceC5042c2) | c5155q3.m8516e(i9);
                    Object m8497O5 = c5155q3.m8497O();
                    if (m8520g4 || m8497O5 == c5112u5) {
                        m8497O5 = new C4177p1(i9, 4, interfaceC5042c2);
                        c5155q3.m8525i0(m8497O5);
                    }
                    c5155q3.m8536q(false);
                    context2 = context6;
                    C5155q c5155q8 = c5155q3;
                    AbstractC4537L.m7583a(m513n, z28, (InterfaceC5040a) m8497O5, null, null, Formatter.formatShortFileSize(context2, j9 * i9), false, false, null, c5155q8, 100663296, 728);
                    c5155q3 = c5155q8;
                } else {
                    context2 = context6;
                }
                z13 = false;
                c5155q3.m8536q(false);
                if (z12) {
                    i11 = 6;
                    interfaceC7738q = null;
                    i8 = 2;
                    AbstractC4537L.m7584b(6, 2, c5155q3, null, "Fetched one at a time — keep watching while it runs.");
                    AbstractC4537L.m7584b(6, 2, c5155q3, null, "To choose exact episode numbers, use Download on the anime page.");
                } else {
                    i11 = 6;
                    interfaceC7738q = null;
                    i8 = 2;
                }
            } else {
                context2 = context3;
                i10 = i16;
                z11 = z24;
                z12 = z25;
                i11 = 6;
                z13 = false;
                interfaceC7738q = null;
            }
            c5155q3.m8536q(z13);
            AbstractC4537L.m7586d(i11, i8, c5155q3, interfaceC7738q, "Storage");
            long j11 = this.f33856A;
            String m8427F = AbstractC5147m.m8427F("≈ ", Formatter.formatShortFileSize(context2, j11));
            if (z12) {
                str11 = AbstractC0203L.m511l(i10, " episodes");
            } else if (z11) {
                str2 = "This movie";
                C8290z c8290z = this.f33857B;
                long j12 = c8290z.f35806c;
                String str13 = this.f33858C;
                String m8428G = j12 > 0 ? "Free space unreadable" : str13 != null ? AbstractC5147m.m8428G(Formatter.formatShortFileSize(context2, j12), " free on ", str13) : AbstractC5147m.m8442m(Formatter.formatShortFileSize(context2, j12), " free");
                long j13 = c8290z.f35807d;
                String str14 = m8428G;
                z14 = this.f33859D;
                if (z14) {
                    j8 = 0;
                    if (j12 > 0) {
                        long j14 = j12 - j13;
                        if (j14 < 0) {
                            j14 = 0;
                        }
                        str3 = AbstractC5147m.m8442m(Formatter.formatShortFileSize(context2, j14), " after");
                    } else {
                        str3 = "";
                    }
                } else {
                    j8 = 0;
                    str3 = AbstractC5147m.m8442m(Formatter.formatShortFileSize(context2, j13 - j12), " short");
                }
                float f8 = j12 <= j8 ? j13 / j12 : 0.0f;
                c5155q = c5155q3;
                AbstractC4582z.m7618q(m8427F, str2, str14, str3, f8, this.f33859D, null, c5155q, 0);
                c5155q.m8506Y(-240710365);
                if (this.f33860E.m6847i() || j12 <= j8 || z14) {
                    z15 = false;
                } else {
                    z15 = false;
                    AbstractC4537L.m7584b(0, 2, c5155q, null, AbstractC0203L.m512m(j12 / (j11 >= 1 ? j11 : 1L), "Room for about ", " more episodes"));
                }
                c5155q.m8536q(z15);
                if (!z14) {
                    c5155q.m8506Y(-240701584);
                    int ordinal2 = c8290z.f35805b.ordinal();
                    if (ordinal2 == 0) {
                        str6 = "Not enough room — choose fewer episodes, a lower resolution, or free some storage.";
                    } else if (ordinal2 == 1) {
                        str6 = AbstractC5147m.m8443n("Not enough room on internal storage — episodes are fetched there before being saved to ", str, ", so a little room is needed on both. Free some storage or choose a lower resolution.");
                    } else {
                        if (ordinal2 != 2) {
                            throw new C0907f();
                        }
                        str6 = AbstractC5147m.m8448s(new StringBuilder("Not enough room on "), this.f33861F, " — choose fewer episodes, a lower resolution, or free some storage.");
                    }
                    AbstractC4582z.m7610i(str6, null, EnumC4526A.f17482o, c5155q, 384, 2);
                    c5155q.m8536q(false);
                } else if (this.f33863H) {
                    c5155q.m8506Y(-240666767);
                    if (str13 != null) {
                        if (str13.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String valueOf = String.valueOf(str13.charAt(0));
                            AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
                            String upperCase = valueOf.toUpperCase(Locale.ROOT);
                            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                            sb.append((Object) upperCase);
                            String substring = str13.substring(1);
                            AbstractC5444k.m9027g(substring, "substring(...)");
                            sb.append(substring);
                            str5 = sb.toString();
                        } else {
                            str5 = str13;
                        }
                        str4 = AbstractC5147m.m8442m(str5, " is nearly full — the download may fail part-way or crowd out other apps.");
                    } else {
                        str4 = "Storage is nearly full — the download may fail part-way or crowd out other apps.";
                    }
                    AbstractC4582z.m7610i(str4, null, EnumC4526A.f17481n, c5155q, 384, 2);
                    c5155q.m8536q(false);
                } else {
                    c5155q.m8506Y(1129734095);
                    c5155q.m8536q(false);
                }
                c5155q.m8506Y(-240651162);
                if (z8 && z9) {
                    AbstractC4582z.m7610i("Already in your offline library — this adds a device copy only.", null, null, c5155q, 6, 6);
                }
                c5155q.m8536q(false);
                if (this.f33865J) {
                    AbstractC4582z.m7610i("An MP4 already exists in Downloads — downloading again adds a second copy.", null, null, c5155q, 6, 6);
                }
            }
            str2 = str11;
            C8290z c8290z2 = this.f33857B;
            long j122 = c8290z2.f35806c;
            String str132 = this.f33858C;
            if (j122 > 0) {
            }
            long j132 = c8290z2.f35807d;
            String str142 = m8428G;
            z14 = this.f33859D;
            if (z14) {
            }
            if (j122 <= j8) {
            }
            c5155q = c5155q3;
            AbstractC4582z.m7618q(m8427F, str2, str142, str3, f8, this.f33859D, null, c5155q, 0);
            c5155q.m8506Y(-240710365);
            if (this.f33860E.m6847i()) {
            }
            z15 = false;
            c5155q.m8536q(z15);
            if (!z14) {
            }
            c5155q.m8506Y(-240651162);
            if (z8) {
                AbstractC4582z.m7610i("Already in your offline library — this adds a device copy only.", null, null, c5155q, 6, 6);
            }
            c5155q.m8536q(false);
            if (this.f33865J) {
            }
        }
        return C0900B.f3255a;
    }
}
