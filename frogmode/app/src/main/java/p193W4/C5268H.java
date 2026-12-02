package p193W4;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p150R4.C3906j3;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p449z7.AbstractC12477K;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: W4.H */
/* loaded from: classes3.dex */
public final class C5268H {

    /* renamed from: a */
    public static final C12470D f21283a;

    /* renamed from: b */
    public static final Object f21284b;

    /* renamed from: c */
    public static final InterfaceC10723a[] f21285c;

    static {
        C12469C c12469c = new C12469C();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c12469c.m19706b(8L, timeUnit);
        c12469c.m19708d(30L, timeUnit);
        f21283a = new C12470D(c12469c);
        f21284b = new Object();
        InterfaceC10723a[] interfaceC10723aArr = new InterfaceC10723a[64];
        for (int i8 = 0; i8 < 64; i8++) {
            interfaceC10723aArr[i8] = new C10725c();
        }
        f21285c = interfaceC10723aArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        throw new java.lang.IllegalStateException("Check failed.");
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8779b(File file, C5379n2 c5379n2) {
        C12476J m2010f;
        AbstractC12477K abstractC12477K;
        String str = c5379n2.f21855l;
        if (AbstractC7049p.m12354c1(str)) {
            str = c5379n2.f21847d;
        }
        if (!AbstractC7056w.m12391I0(str, "https://", false) && !AbstractC7056w.m12391I0(str, "http://", false)) {
            return;
        }
        File file2 = new File(file, "cover.part");
        try {
            C12469C m19709a = f21283a.m19709a();
            m19709a.m19705a(2500L, TimeUnit.MILLISECONDS);
            C12470D c12470d = new C12470D(m19709a);
            C12472F c12472f = new C12472F();
            c12472f.m19719i(str);
            m2010f = c12470d.m19710b(c12472f.m19712b()).m2010f();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        try {
            if (m2010f.m19739e() && (abstractC12477K = m2010f.f52606s) != null && abstractC12477K.mo2382e() <= 5000000) {
                InputStream m19742b = abstractC12477K.m19742b();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[16384];
                        long j8 = 0;
                        while (true) {
                            int read = m19742b.read(bArr);
                            if (read < 0) {
                                fileOutputStream.close();
                                m19742b.close();
                                break;
                            } else {
                                j8 += read;
                                if (j8 > 5000000) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, read);
                                }
                            }
                        }
                    } finally {
                    }
                } finally {
                }
            }
            m2010f.close();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file2.getPath(), options);
            if (options.outWidth > 0 && options.outHeight > 0) {
                file2.renameTo(new File(file, "cover.img"));
            }
            file2.delete();
        } finally {
        }
    }

    /* renamed from: c */
    public static final InterfaceC10723a m8780c(File file) {
        int hashCode = file.getPath().hashCode() & Integer.MAX_VALUE;
        InterfaceC10723a[] interfaceC10723aArr = f21285c;
        return interfaceC10723aArr[hashCode % interfaceC10723aArr.length];
    }

    /* renamed from: d */
    public static File m8781d(Context context, C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = c5411w.f22018b.getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        AbstractC5444k.m9027g(digest, "digest(...)");
        String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2285s0(12, digest), "", null, null, 0, null, new C3906j3(27), 30);
        return new File(context.getFilesDir(), "manga/" + c5379n2.f21844a + "/" + c5359i2.f21757c + "/" + m2306R0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009b A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:6:0x0028, B:7:0x0049, B:9:0x004d, B:11:0x0060, B:13:0x0067, B:17:0x009b, B:19:0x00aa, B:30:0x006e, B:32:0x0075, B:34:0x0087, B:36:0x008d), top: B:5:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
    /* JADX WARN: Type inference failed for: r11v3, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.ArrayList] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List m8782e(Context context, C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w) {
        ?? m7903z;
        int i8;
        ArrayList arrayList;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(c5379n2, "title");
        AbstractC5444k.m9028h(c5359i2, "source");
        AbstractC5444k.m9028h(c5411w, "chapter");
        File m8781d = m8781d(context, c5379n2, c5359i2, c5411w);
        File file = new File(m8781d, "manifest.json");
        boolean isFile = file.isFile();
        C1157z c1157z = C1157z.f3959m;
        if (!isFile) {
            return c1157z;
        }
        try {
            JSONArray jSONArray = new JSONArray(AbstractC4000l.m7148y0(file));
            i8 = 0;
            C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
            arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                arrayList.add(new File(m8781d, jSONArray.getString(it.mo2221a())));
            }
            m7903z = 0;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!arrayList.isEmpty()) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList.get(i9);
                    i9++;
                    File file2 = (File) obj;
                    if (AbstractC5444k.m9023c(file2.getParentFile(), m8781d) && file2.isFile() && file2.length() > 0) {
                    }
                }
            }
            if (arrayList != null) {
                m7903z = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
                int size2 = arrayList.size();
                while (i8 < size2) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    m7903z.add(Uri.fromFile((File) obj2).toString());
                }
            }
            if (m7903z == 0) {
                m7903z = c1157z;
            }
            if (!(m7903z instanceof C0913l)) {
                c1157z = m7903z;
            }
            return c1157z;
        }
        arrayList = null;
        if (arrayList != null) {
        }
        if (m7903z == 0) {
        }
        if (!(m7903z instanceof C0913l)) {
        }
        return c1157z;
    }

    /* renamed from: f */
    public static C5379n2 m8783f(Context context, C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w) {
        AbstractC5444k.m9028h(c5379n2, "title");
        AbstractC5444k.m9028h(c5359i2, "source");
        AbstractC5444k.m9028h(c5411w, "chapter");
        File file = new File(m8781d(context, c5379n2, c5359i2, c5411w), "cover.img");
        if (!file.isFile()) {
            return c5379n2;
        }
        String uri = Uri.fromFile(file).toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        return C5379n2.m8868a(c5379n2, 0, null, null, uri, "", null, null, 0, 0, null, 0L, uri, 0, 14311);
    }
}
