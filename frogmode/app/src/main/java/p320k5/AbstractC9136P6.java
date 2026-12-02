package p320k5;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p070I0.C1557L0;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p125O4.AbstractC3252A1;
import p125O4.EnumC3464x1;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p152R6.AbstractC4000l;
import p172U1.C4644B;
import p172U1.C4646C;
import p172U1.C4648D;
import p172U1.C4650E;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4656H;
import p172U1.C4658I;
import p172U1.C4662M;
import p172U1.C4665P;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p241b7.C6433e;
import p241b7.C6434f;
import p247c4.C6491A;
import p247c4.C6494c;
import p248c5.C6554s;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p301i6.C8354n0;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: k5.P6 */
/* loaded from: classes3.dex */
public abstract class AbstractC9136P6 {

    /* renamed from: a */
    public static final C12470D f38383a;

    static {
        C12469C c12469c = new C12469C();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c12469c.m19706b(10L, timeUnit);
        C9235a7 c9235a7 = C9235a7.f38924a;
        c12469c.f52518d.add(new C9189V6());
        c12469c.m19708d(30L, timeUnit);
        f38383a = new C12470D(c12469c);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0312 A[Catch: all -> 0x031e, LOOP:0: B:19:0x030e->B:21:0x0312, LOOP_END, TryCatch #0 {all -> 0x031e, blocks: (B:18:0x02ef, B:19:0x030e, B:21:0x0312, B:23:0x0320, B:25:0x0327, B:32:0x0338, B:36:0x0348, B:38:0x034c, B:40:0x0352, B:44:0x0362, B:47:0x036b, B:48:0x0372, B:55:0x0381, B:56:0x0388), top: B:17:0x02ef }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0327 A[Catch: all -> 0x031e, TryCatch #0 {all -> 0x031e, blocks: (B:18:0x02ef, B:19:0x030e, B:21:0x0312, B:23:0x0320, B:25:0x0327, B:32:0x0338, B:36:0x0348, B:38:0x034c, B:40:0x0352, B:44:0x0362, B:47:0x036b, B:48:0x0372, B:55:0x0381, B:56:0x0388), top: B:17:0x02ef }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x034c A[Catch: all -> 0x031e, TryCatch #0 {all -> 0x031e, blocks: (B:18:0x02ef, B:19:0x030e, B:21:0x0312, B:23:0x0320, B:25:0x0327, B:32:0x0338, B:36:0x0348, B:38:0x034c, B:40:0x0352, B:44:0x0362, B:47:0x036b, B:48:0x0372, B:55:0x0381, B:56:0x0388), top: B:17:0x02ef }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0381 A[Catch: all -> 0x031e, TRY_ENTER, TryCatch #0 {all -> 0x031e, blocks: (B:18:0x02ef, B:19:0x030e, B:21:0x0312, B:23:0x0320, B:25:0x0327, B:32:0x0338, B:36:0x0348, B:38:0x034c, B:40:0x0352, B:44:0x0362, B:47:0x036b, B:48:0x0372, B:55:0x0381, B:56:0x0388), top: B:17:0x02ef }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0347 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /* JADX WARN: Type inference failed for: r5v16, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.Object] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15271a(Context context, File file, File file2, C9162S6 c9162s6, long j8, C9055G6 c9055g6, AbstractC3097c abstractC3097c) {
        C9082J6 c9082j6;
        int i8;
        EnumC3464x1 enumC3464x1;
        String str;
        File file3;
        C9162S6 c9162s62;
        C9162S6 c9162s63;
        long j9;
        C9055G6 c9055g62;
        AtomicReference atomicReference;
        Context context2;
        File file4;
        File file5;
        C9055G6 c9055g63;
        Object obj;
        AtomicReference atomicReference2;
        Context context3;
        long j10;
        AtomicReference atomicReference3;
        MediaFormat mediaFormat;
        Uri parse;
        Long l8;
        long j11;
        C4644B m7692a;
        C4656H c4656h;
        long j12;
        C9118N6 c9118n6;
        File file6;
        C9162S6 c9162s64;
        C9162S6 c9162s65;
        long j13;
        AtomicReference atomicReference4;
        File file7;
        MediaExtractor mediaExtractor;
        C6433e it;
        int size;
        int i9;
        MediaFormat mediaFormat2;
        MediaFormat mediaFormat3;
        File file8 = file2;
        C9162S6 c9162s66 = c9162s6;
        long j14 = j8;
        try {
            if (abstractC3097c instanceof C9082J6) {
                c9082j6 = (C9082J6) abstractC3097c;
                int i10 = c9082j6.f38095y;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c9082j6.f38095y = i10 - Integer.MIN_VALUE;
                    C9082J6 c9082j62 = c9082j6;
                    Object obj2 = c9082j62.f38094x;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c9082j62.f38095y;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj2);
                        AtomicReference atomicReference5 = new AtomicReference();
                        EnumC3464x1 m5761a = AbstractC3252A1.m5761a(c9162s66.f38519c, c9162s66.f38518b);
                        if (m5761a == EnumC3464x1.f12520s && c9162s66.f38521e == 0 && c9162s66.f38522f == null && j14 == 0) {
                            c9082j62.f38086p = file8;
                            c9082j62.f38087q = c9162s66;
                            c9082j62.f38088r = atomicReference5;
                            c9082j62.f38093w = j14;
                            c9082j62.f38095y = 1;
                            if (m15272b(c9162s66, file8, c9055g6, c9082j62) != enumC2975a) {
                                atomicReference3 = atomicReference5;
                                mediaFormat = null;
                            }
                        } else if (j14 <= 0 || m5761a != EnumC3464x1.f12516o) {
                            enumC3464x1 = m5761a;
                            str = "broadcast";
                            file3 = file2;
                            c9162s62 = c9162s6;
                            c9162s63 = c9162s62;
                            j9 = j8;
                            c9055g62 = c9055g6;
                            atomicReference = atomicReference5;
                            context2 = context;
                            file4 = file;
                            C6491A c6491a = new C6491A(f38383a, 16);
                            ((C6494c) c6491a.f26214n).m11313a(c9162s62.f38520d);
                            C4644B c4644b = new C4644B();
                            C1557L0 c1557l0 = new C1557L0();
                            List list = Collections.EMPTY_LIST;
                            C8354n0 c8354n0 = C8354n0.f35980q;
                            C4652F c4652f = new C4652F();
                            C4658I c4658i = C4658I.f18085d;
                            String str2 = c9162s62.f38518b;
                            if (str2 == null) {
                            }
                            if (enumC3464x1 != null) {
                            }
                            l8 = c9162s62.f38522f;
                            j11 = c9162s62.f38521e;
                            if (j11 <= 0) {
                            }
                            C4644B c4644b2 = new C4644B();
                            long m9277V = AbstractC5617G.m9277V(j11);
                            AbstractC3489c.m6489z(m9277V >= 0);
                            c4644b2.f18005a = m9277V;
                            if (l8 == null) {
                            }
                            if (l8 != null) {
                            }
                            if (j9 > 0) {
                            }
                            m7692a = new C4646C(c4644b2).m7692a();
                            AbstractC3489c.m6426F((((Uri) c1557l0.f5498e) == null && ((UUID) c1557l0.f5497d) == null) ? false : true);
                            if (parse != null) {
                            }
                            C4662M c4662m = new C4662M("", new C4648D(m7692a), c4656h, new C4654G(c4652f), C4665P.f18163K, c4658i);
                            if (j9 > 0) {
                            }
                            C9162S6 c9162s67 = c9162s63;
                            c9118n6 = new C9118N6(context2, c6491a, c4662m, file3, c9055g62, c9162s62, c9162s67, atomicReference, null);
                            file6 = file3;
                            c9162s64 = c9162s67;
                            AtomicReference atomicReference6 = atomicReference;
                            c9082j62.f38086p = file4;
                            c9082j62.f38087q = file6;
                            c9082j62.f38088r = c9162s64;
                            c9082j62.f38089s = atomicReference6;
                            c9082j62.f38090t = c9162s62;
                            mediaFormat = null;
                            c9082j62.f38091u = null;
                            c9082j62.f38092v = null;
                            c9082j62.f38093w = j9;
                            c9082j62.f38095y = 3;
                            if (AbstractC7635F.m13217I(j12, c9118n6, c9082j62) != enumC2975a) {
                            }
                        } else {
                            File file9 = new File(file, "broadcast");
                            C9127O6 c9127o6 = new C9127O6(c9055g6, null);
                            c9082j62.f38086p = context;
                            c9082j62.f38087q = file;
                            c9082j62.f38088r = file8;
                            c9082j62.f38089s = c9162s66;
                            c9082j62.f38090t = c9055g6;
                            c9082j62.f38091u = atomicReference5;
                            c9082j62.f38092v = m5761a;
                            c9082j62.f38093w = j14;
                            c9082j62.f38095y = 2;
                            enumC3464x1 = m5761a;
                            str = "broadcast";
                            Object m13217I = AbstractC7635F.m13217I(100000 + j14, new C9105M2(file9, c9162s66, j14, c9127o6, null), c9082j62);
                            if (m13217I != enumC2975a) {
                                file5 = file2;
                                c9162s63 = c9162s6;
                                c9055g63 = c9055g6;
                                obj = m13217I;
                                atomicReference2 = atomicReference5;
                                context3 = context;
                                file4 = file;
                                j10 = j8;
                                String uri = Uri.fromFile((File) obj).toString();
                                AbstractC5444k.m9027g(uri, "toString(...)");
                                C1119A c1119a = C1119A.f3913m;
                                Long l9 = new Long(j10);
                                String str3 = c9162s63.f38517a;
                                AbstractC5444k.m9028h(str3, "kind");
                                String str4 = c9162s63.f38519c;
                                File file10 = file5;
                                AbstractC5444k.m9028h(str4, "type");
                                String str5 = c9162s63.f38523g;
                                long j15 = j10;
                                AbstractC5444k.m9028h(str5, "language");
                                String str6 = c9162s63.f38524h;
                                AbstractC5444k.m9028h(str6, "label");
                                String str7 = c9162s63.f38526j;
                                AbstractC5444k.m9028h(str7, "artist");
                                String str8 = c9162s63.f38527k;
                                AbstractC5444k.m9028h(str8, "credits");
                                C9162S6 c9162s68 = new C9162S6(str3, uri, str4, c1119a, 0L, l9, str5, str6, c9162s63.f38525i, str7, str8);
                                file3 = file10;
                                j9 = j15;
                                atomicReference = atomicReference2;
                                c9055g62 = c9055g63;
                                context2 = context3;
                                c9162s62 = c9162s68;
                                C6491A c6491a2 = new C6491A(f38383a, 16);
                                ((C6494c) c6491a2.f26214n).m11313a(c9162s62.f38520d);
                                C4644B c4644b3 = new C4644B();
                                C1557L0 c1557l02 = new C1557L0();
                                List list2 = Collections.EMPTY_LIST;
                                C8354n0 c8354n02 = C8354n0.f35980q;
                                C4652F c4652f2 = new C4652F();
                                C4658I c4658i2 = C4658I.f18085d;
                                String str22 = c9162s62.f38518b;
                                if (str22 == null) {
                                }
                                if (enumC3464x1 != null) {
                                }
                                l8 = c9162s62.f38522f;
                                j11 = c9162s62.f38521e;
                                if (j11 <= 0) {
                                }
                                C4644B c4644b22 = new C4644B();
                                long m9277V2 = AbstractC5617G.m9277V(j11);
                                AbstractC3489c.m6489z(m9277V2 >= 0);
                                c4644b22.f18005a = m9277V2;
                                if (l8 == null) {
                                }
                                if (l8 != null) {
                                }
                                if (j9 > 0) {
                                }
                                m7692a = new C4646C(c4644b22).m7692a();
                                AbstractC3489c.m6426F((((Uri) c1557l02.f5498e) == null && ((UUID) c1557l02.f5497d) == null) ? false : true);
                                if (parse != null) {
                                }
                                C4662M c4662m2 = new C4662M("", new C4648D(m7692a), c4656h, new C4654G(c4652f2), C4665P.f18163K, c4658i2);
                                if (j9 > 0) {
                                }
                                C9162S6 c9162s672 = c9162s63;
                                c9118n6 = new C9118N6(context2, c6491a2, c4662m2, file3, c9055g62, c9162s62, c9162s672, atomicReference, null);
                                file6 = file3;
                                c9162s64 = c9162s672;
                                AtomicReference atomicReference62 = atomicReference;
                                c9082j62.f38086p = file4;
                                c9082j62.f38087q = file6;
                                c9082j62.f38088r = c9162s64;
                                c9082j62.f38089s = atomicReference62;
                                c9082j62.f38090t = c9162s62;
                                mediaFormat = null;
                                c9082j62.f38091u = null;
                                c9082j62.f38092v = null;
                                c9082j62.f38093w = j9;
                                c9082j62.f38095y = 3;
                                if (AbstractC7635F.m13217I(j12, c9118n6, c9082j62) != enumC2975a) {
                                }
                            }
                        }
                        return enumC2975a;
                    }
                    if (i8 == 1) {
                        long j16 = c9082j62.f38093w;
                        atomicReference3 = (AtomicReference) c9082j62.f38088r;
                        c9162s66 = (C9162S6) c9082j62.f38087q;
                        File file11 = (File) c9082j62.f38086p;
                        AbstractC4759u.m7881Y(obj2);
                        file8 = file11;
                        j14 = j16;
                        mediaFormat = null;
                    } else {
                        if (i8 == 2) {
                            long j17 = c9082j62.f38093w;
                            EnumC3464x1 enumC3464x12 = c9082j62.f38092v;
                            atomicReference2 = c9082j62.f38091u;
                            ?? r52 = (InterfaceC5042c) c9082j62.f38090t;
                            c9162s63 = (C9162S6) c9082j62.f38089s;
                            File file12 = (File) c9082j62.f38088r;
                            file4 = (File) c9082j62.f38087q;
                            context3 = (Context) c9082j62.f38086p;
                            AbstractC4759u.m7881Y(obj2);
                            enumC3464x1 = enumC3464x12;
                            str = "broadcast";
                            obj = obj2;
                            j10 = j17;
                            file5 = file12;
                            c9055g63 = r52;
                            String uri2 = Uri.fromFile((File) obj).toString();
                            AbstractC5444k.m9027g(uri2, "toString(...)");
                            C1119A c1119a2 = C1119A.f3913m;
                            Long l92 = new Long(j10);
                            String str32 = c9162s63.f38517a;
                            AbstractC5444k.m9028h(str32, "kind");
                            String str42 = c9162s63.f38519c;
                            File file102 = file5;
                            AbstractC5444k.m9028h(str42, "type");
                            String str52 = c9162s63.f38523g;
                            long j152 = j10;
                            AbstractC5444k.m9028h(str52, "language");
                            String str62 = c9162s63.f38524h;
                            AbstractC5444k.m9028h(str62, "label");
                            String str72 = c9162s63.f38526j;
                            AbstractC5444k.m9028h(str72, "artist");
                            String str82 = c9162s63.f38527k;
                            AbstractC5444k.m9028h(str82, "credits");
                            C9162S6 c9162s682 = new C9162S6(str32, uri2, str42, c1119a2, 0L, l92, str52, str62, c9162s63.f38525i, str72, str82);
                            file3 = file102;
                            j9 = j152;
                            atomicReference = atomicReference2;
                            c9055g62 = c9055g63;
                            context2 = context3;
                            c9162s62 = c9162s682;
                            C6491A c6491a22 = new C6491A(f38383a, 16);
                            ((C6494c) c6491a22.f26214n).m11313a(c9162s62.f38520d);
                            C4644B c4644b32 = new C4644B();
                            C1557L0 c1557l022 = new C1557L0();
                            List list22 = Collections.EMPTY_LIST;
                            C8354n0 c8354n022 = C8354n0.f35980q;
                            C4652F c4652f22 = new C4652F();
                            C4658I c4658i22 = C4658I.f18085d;
                            String str222 = c9162s62.f38518b;
                            parse = str222 == null ? null : Uri.parse(str222);
                            String str9 = enumC3464x1 != null ? enumC3464x1.f12528m : null;
                            l8 = c9162s62.f38522f;
                            j11 = c9162s62.f38521e;
                            if (j11 <= 0 || l8 != null || (j9 > 0 && c9162s62 == c9162s63)) {
                                C4644B c4644b222 = new C4644B();
                                long m9277V22 = AbstractC5617G.m9277V(j11);
                                AbstractC3489c.m6489z(m9277V22 >= 0);
                                c4644b222.f18005a = m9277V22;
                                if (l8 == null) {
                                    Long l10 = new Long(j9);
                                    l8 = l10.longValue() > 0 ? l10 : null;
                                }
                                if (l8 != null) {
                                    c4644b222.m7691a(AbstractC5617G.m9277V(l8.longValue()));
                                }
                                if (j9 > 0) {
                                    c4644b222.f18008d = true;
                                }
                                m7692a = new C4646C(c4644b222).m7692a();
                            } else {
                                m7692a = c4644b32;
                            }
                            AbstractC3489c.m6426F((((Uri) c1557l022.f5498e) == null && ((UUID) c1557l022.f5497d) == null) ? false : true);
                            if (parse != null) {
                                c4656h = new C4656H(parse, str9, ((UUID) c1557l022.f5497d) != null ? new C4650E(c1557l022) : null, null, list22, null, c8354n022, -9223372036854775807L);
                            } else {
                                c4656h = null;
                            }
                            C4662M c4662m22 = new C4662M("", new C4648D(m7692a), c4656h, new C4654G(c4652f22), C4665P.f18163K, c4658i22);
                            j12 = j9 > 0 ? 120000 + j9 : 10800000L;
                            C9162S6 c9162s6722 = c9162s63;
                            c9118n6 = new C9118N6(context2, c6491a22, c4662m22, file3, c9055g62, c9162s62, c9162s6722, atomicReference, null);
                            file6 = file3;
                            c9162s64 = c9162s6722;
                            AtomicReference atomicReference622 = atomicReference;
                            c9082j62.f38086p = file4;
                            c9082j62.f38087q = file6;
                            c9082j62.f38088r = c9162s64;
                            c9082j62.f38089s = atomicReference622;
                            c9082j62.f38090t = c9162s62;
                            mediaFormat = null;
                            c9082j62.f38091u = null;
                            c9082j62.f38092v = null;
                            c9082j62.f38093w = j9;
                            c9082j62.f38095y = 3;
                            if (AbstractC7635F.m13217I(j12, c9118n6, c9082j62) != enumC2975a) {
                                c9162s65 = c9162s62;
                                j13 = j9;
                                atomicReference4 = atomicReference622;
                                file7 = file4;
                                if (c9162s65 != c9162s64) {
                                }
                                atomicReference3 = atomicReference4;
                                c9162s66 = c9162s64;
                                file8 = file6;
                                j14 = j13;
                            }
                            return enumC2975a;
                        }
                        if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j13 = c9082j62.f38093w;
                        c9162s65 = (C9162S6) c9082j62.f38090t;
                        atomicReference4 = (AtomicReference) c9082j62.f38089s;
                        c9162s64 = (C9162S6) c9082j62.f38088r;
                        file6 = (File) c9082j62.f38087q;
                        file7 = (File) c9082j62.f38086p;
                        AbstractC4759u.m7881Y(obj2);
                        str = "broadcast";
                        mediaFormat = null;
                        if (c9162s65 != c9162s64) {
                            AbstractC4000l.m7145v0(new File(file7, str));
                        }
                        atomicReference3 = atomicReference4;
                        c9162s66 = c9162s64;
                        file8 = file6;
                        j14 = j13;
                    }
                    mediaExtractor = new MediaExtractor();
                    mediaExtractor.setDataSource(file8.getPath());
                    C6434f m6345m0 = AbstractC3487a.m6345m0(0, mediaExtractor.getTrackCount());
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
                    it = m6345m0.iterator();
                    while (it.f25940o) {
                        arrayList.add(mediaExtractor.getTrackFormat(it.mo2221a()));
                    }
                    size = arrayList.size();
                    i9 = 0;
                    while (true) {
                        if (i9 < size) {
                            mediaFormat2 = mediaFormat;
                            break;
                        }
                        ?? r9 = arrayList.get(i9);
                        i9++;
                        String string = ((MediaFormat) r9).getString("mime");
                        if (string != null && AbstractC7056w.m12391I0(string, "video/", false)) {
                            mediaFormat2 = r9;
                            break;
                        }
                    }
                    mediaFormat3 = mediaFormat2;
                    if (mediaFormat3 != null) {
                        throw new IllegalStateException("The file has no video track.");
                    }
                    if (mediaFormat3.containsKey("durationUs")) {
                        long j18 = mediaFormat3.getLong("durationUs") / 1000;
                        if (j18 <= 0 || (j14 != 0 && j18 + 1500 < j14)) {
                            throw new IllegalStateException("The recording ended early.");
                        }
                    }
                    mediaExtractor.release();
                    String str10 = (String) atomicReference3.get();
                    return str10 == null ? c9162s66.f38523g : str10;
                }
            }
            mediaExtractor.setDataSource(file8.getPath());
            C6434f m6345m02 = AbstractC3487a.m6345m0(0, mediaExtractor.getTrackCount());
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m6345m02, 10));
            it = m6345m02.iterator();
            while (it.f25940o) {
            }
            size = arrayList2.size();
            i9 = 0;
            while (true) {
                if (i9 < size) {
                }
            }
            mediaFormat3 = mediaFormat2;
            if (mediaFormat3 != null) {
            }
        } catch (Throwable th) {
            mediaExtractor.release();
            throw th;
        }
        c9082j6 = new C9082J6(abstractC3097c);
        C9082J6 c9082j622 = c9082j6;
        Object obj22 = c9082j622.f38094x;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9082j622.f38095y;
        if (i8 != 0) {
        }
        mediaExtractor = new MediaExtractor();
    }

    /* renamed from: b */
    public static final Object m15272b(C9162S6 c9162s6, File file, InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(c9162s6.f38518b);
        for (Map.Entry entry : c9162s6.f38520d.entrySet()) {
            c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
        }
        Object m15176g = AbstractC9053G4.m15176g(f38383a, c12472f.m19712b(), new C6554s(file, 18, interfaceC5042c), abstractC3097c);
        return m15176g == EnumC2975a.f10724m ? m15176g : C0900B.f3255a;
    }

    /* renamed from: c */
    public static /* synthetic */ Object m15273c(C9162S6 c9162s6, File file, C9073I6 c9073i6) {
        return m15272b(c9162s6, file, new C9124O3(19), c9073i6);
    }

    /* renamed from: d */
    public static final void m15274d(C12476J c12476j) {
        AbstractC5444k.m9028h(c12476j, "<this>");
        if (c12476j.m19739e()) {
            return;
        }
        StringBuilder sb = new StringBuilder("The source returned HTTP ");
        int i8 = c12476j.f52603p;
        String m514o = AbstractC0203L.m514o(sb, i8, ".");
        if (i8 != 408 && i8 != 500 && (502 > i8 || i8 >= 505)) {
            throw new IllegalStateException(m514o);
        }
        throw new IOException(m514o);
    }
}
