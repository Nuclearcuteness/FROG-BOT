package p320k5;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0916o;
import p050F6.AbstractC1147p;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p300i5.C7903K8;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p375q7.C10725c;
import p423w7.C11862s;
import p442z0.AbstractC12295c;

/* renamed from: k5.E6 */
/* loaded from: classes3.dex */
public abstract class AbstractC9037E6 {

    /* renamed from: a */
    public static final C11862s f37813a = AbstractC10102f.m16041H(new C9124O3(17));

    /* renamed from: b */
    public static final C10725c f37814b = new C10725c();

    /* renamed from: c */
    public static final C9528m0 f37815c = AbstractC9502Z.m15748b(0);

    /* renamed from: d */
    public static final C0916o f37816d = AbstractC12295c.m19507B(new C9405s3(6));

    /* renamed from: a */
    public static void m15132a(Context context, File file, C9462y6 c9462y6) {
        C9528m0 c9528m0;
        Object value;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(file, "dir");
        List list = c9462y6.f39951e;
        if (!list.isEmpty()) {
            List<C9162S6> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (C9162S6 c9162s6 : list2) {
                    if (AbstractC5444k.m9023c(c9162s6.f38518b, new File(c9162s6.f38518b).getName()) && c9162s6.f38525i > 0) {
                    }
                }
            }
            File m15133b = m15133b(context, c9462y6.m15701d());
            File file2 = new File(file, "media.json");
            C11862s c11862s = f37813a;
            c11862s.getClass();
            AbstractC4000l.m7140B0(file2, c11862s.m19039c(C9462y6.Companion.serializer(), c9462y6), AbstractC7034a.f28352a);
            File parentFile = m15133b.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (m15133b.exists() && m15136e(context, c9462y6.m15701d()) == null) {
                AbstractC4000l.m7145v0(m15133b);
            }
            if (m15136e(context, c9462y6.m15701d()) == null && !file.renameTo(m15133b)) {
                throw new IllegalStateException("Could not finish saving this download.");
            }
            do {
                c9528m0 = f37815c;
                value = c9528m0.getValue();
            } while (!c9528m0.m15771h(value, Integer.valueOf(((Number) value).intValue() + 1)));
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* renamed from: b */
    public static File m15133b(Context context, String str) {
        AbstractC5444k.m9028h(str, "key");
        if (((C7047n) f37816d.getValue()).m12325e(str)) {
            return new File(new File(new File(context.getFilesDir(), "offline-media"), "library"), str);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* renamed from: c */
    public static Object m15134c(Context context, C9462y6 c9462y6, AbstractC3103i abstractC3103i) {
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9001A6(null, context, c9462y6), abstractC3103i);
        return m13216H == EnumC2975a.f10724m ? m13216H : C0900B.f3255a;
    }

    /* renamed from: d */
    public static File m15135d(Context context, C9462y6 c9462y6, C9162S6 c9162s6) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(c9162s6, "part");
        File m15133b = m15133b(context, c9462y6.m15701d());
        String str = c9162s6.f38518b;
        File file = new File(m15133b, str);
        if (AbstractC5444k.m9023c(file.getName(), str)) {
            return file;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /* JADX WARN: Type inference failed for: r1v0, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [k5.y6] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9462y6 m15136e(Context context, String str) {
        ?? m7903z;
        String m15701d;
        List list;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "key");
        try {
            m7903z = m15142k(new File(m15133b(context, str), "media.json"));
            m15701d = m7903z.m15701d();
            list = m7903z.f39951e;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (AbstractC5444k.m9023c(m15701d, str) && !list.isEmpty()) {
            List<C9162S6> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (C9162S6 c9162s6 : list2) {
                    File m15135d = m15135d(context, m7903z, c9162s6);
                    if (m15135d.isFile()) {
                        long j8 = c9162s6.f38525i;
                        if (j8 > 0 && m15135d.length() == j8) {
                        }
                    }
                }
            }
            return m7903z instanceof C0913l ? null : m7903z;
        }
        m7903z = 0;
        return m7903z instanceof C0913l ? null : m7903z;
    }

    /* renamed from: f */
    public static C9528m0 m15137f() {
        return f37815c;
    }

    /* renamed from: g */
    public static List m15138g(Context context, EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        File[] listFiles = new File(new File(context.getFilesDir(), "offline-media"), "library").listFiles();
        int i8 = 0;
        if (listFiles == null) {
            listFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
            String name = file.getName();
            AbstractC5444k.m9027g(name, "getName(...)");
            if (AbstractC7056w.m12391I0(name, "m" + enumC9062H4.f37946m + "-", false)) {
                arrayList.add(file);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            String name2 = ((File) obj).getName();
            AbstractC5444k.m9027g(name2, "getName(...)");
            C9462y6 m15136e = m15136e(context, name2);
            if (m15136e != null) {
                arrayList2.add(m15136e);
            }
        }
        return AbstractC1147p.m2324j1(arrayList2, new C7903K8(17, new C7903K8(16, new C9392r(19))));
    }

    /* renamed from: h */
    public static C9132P2 m15139h(Context context, C9462y6 c9462y6) {
        AbstractC5444k.m9028h(context, "context");
        File file = new File(m15133b(context, c9462y6.m15701d()), "cover.jpg");
        String uri = file.isFile() ? Uri.fromFile(file).toString() : "";
        AbstractC5444k.m9025e(uri);
        return C9132P2.m15267a(c9462y6.f39948b, null, null, null, 0, 0, uri, null, null, null, null, null, null, 0, null, null, 16775167);
    }

    /* renamed from: i */
    public static String m15140i(Context context, C9462y6 c9462y6, C9162S6 c9162s6) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(c9162s6, "part");
        String uri = Uri.fromFile(m15135d(context, c9462y6, c9162s6)).toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        return uri;
    }

    /* renamed from: j */
    public static File m15141j(Context context, UUID uuid) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(uuid, "id");
        return new File(new File(new File(context.getFilesDir(), "offline-media"), "queue"), uuid + ".json");
    }

    /* renamed from: k */
    public static C9462y6 m15142k(File file) {
        String m7148y0 = AbstractC4000l.m7148y0(file);
        C11862s c11862s = f37813a;
        c11862s.getClass();
        return (C9462y6) c11862s.m19038b(m7148y0, C9462y6.Companion.serializer());
    }

    /* renamed from: l */
    public static File m15143l(Context context, UUID uuid) {
        return new File(new File(new File(context.getFilesDir(), "offline-media"), "partial"), uuid.toString());
    }
}
