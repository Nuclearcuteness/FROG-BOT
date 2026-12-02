package p125O4;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriPermission;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p005A4.AbstractC0165m;
import p021C3.AbstractC0449a;
import p041E6.C0907f;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p109M4.C3057n0;
import p117N4.EnumC3170a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p395t2.AbstractC10980c;

/* renamed from: O4.O */
/* loaded from: classes3.dex */
public final class C3306O {

    /* renamed from: a */
    public static final C3306O f11891a = new C3306O();

    /* renamed from: b */
    public static final C9528m0 f11892b;

    /* renamed from: c */
    public static final C9497U f11893c;

    /* renamed from: d */
    public static volatile boolean f11894d;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C3290K.f11839a);
        f11892b = m15748b;
        f11893c = new C9497U(m15748b);
    }

    /* renamed from: a */
    public static File m5865a(Context context, String str) {
        Object obj = null;
        File[] externalFilesDirs = context.getExternalFilesDirs(null);
        AbstractC5444k.m9027g(externalFilesDirs, "getExternalFilesDirs(...)");
        ArrayList m2276j0 = AbstractC1145n.m2276j0(externalFilesDirs);
        int size = m2276j0.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                break;
            }
            Object obj2 = m2276j0.get(i8);
            i8++;
            String absolutePath = ((File) obj2).getAbsolutePath();
            AbstractC5444k.m9027g(absolutePath, "getAbsolutePath(...)");
            if (AbstractC7056w.m12384B0(AbstractC3265D2.m5821m0(absolutePath), str, true)) {
                obj = obj2;
                break;
            }
        }
        return (File) obj;
    }

    /* renamed from: c */
    public static List m5866c(Context context) {
        Object m7903z;
        Set externalVolumeNames;
        Object m7903z2;
        Uri contentUri;
        boolean z8;
        try {
            externalVolumeNames = MediaStore.getExternalVolumeNames(context);
            AbstractC5444k.m9027g(externalVolumeNames, "getExternalVolumeNames(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : externalVolumeNames) {
                String str = (String) obj;
                if (!AbstractC5444k.m9023c(str, "external") && !AbstractC5444k.m9023c(str, "external_primary")) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj2 = arrayList.get(i8);
                int i9 = i8 + 1;
                String str2 = (String) obj2;
                AbstractC5444k.m9025e(str2);
                try {
                    ContentResolver contentResolver = context.getContentResolver();
                    contentUri = MediaStore.Downloads.getContentUri(str2);
                    Cursor query = contentResolver.query(contentUri, new String[]{"_id"}, "0", null, null);
                    if (query != null) {
                        query.close();
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    m7903z2 = Boolean.valueOf(z8);
                } catch (Throwable th) {
                    m7903z2 = AbstractC4759u.m7903z(th);
                }
                Object obj3 = Boolean.FALSE;
                if (m7903z2 instanceof C0913l) {
                    m7903z2 = obj3;
                }
                if (((Boolean) m7903z2).booleanValue()) {
                    arrayList2.add(obj2);
                }
                i8 = i9;
            }
            m7903z = AbstractC1147p.m2323i1(arrayList2);
        } catch (Throwable th2) {
            m7903z = AbstractC4759u.m7903z(th2);
        }
        Object obj4 = C1157z.f3959m;
        if (m7903z instanceof C0913l) {
            m7903z = obj4;
        }
        return (List) m7903z;
    }

    /* renamed from: d */
    public static Long m5867d(Context context, InterfaceC3294L interfaceC3294L) {
        Object m7903z;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        File m5877q = m5877q(context, interfaceC3294L);
        if (m5877q == null) {
            return null;
        }
        try {
            StatFs statFs = new StatFs(m5877q.getAbsolutePath());
            m7903z = Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return (Long) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* renamed from: e */
    public static boolean m5868e(Context context, InterfaceC3294L interfaceC3294L) {
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        if (interfaceC3294L instanceof C3290K) {
            return C3266E.f11788a.m5836a(context);
        }
        if (interfaceC3294L instanceof C3282I) {
            return m5869f(context, (C3282I) interfaceC3294L);
        }
        return true;
    }

    /* renamed from: f */
    public static boolean m5869f(Context context, C3282I c3282i) {
        Object m7903z;
        try {
            Uri parse = Uri.parse(c3282i.f11824a);
            List<UriPermission> persistedUriPermissions = context.getContentResolver().getPersistedUriPermissions();
            AbstractC5444k.m9027g(persistedUriPermissions, "getPersistedUriPermissions(...)");
            List<UriPermission> list = persistedUriPermissions;
            boolean z8 = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    UriPermission uriPermission = (UriPermission) it.next();
                    if (AbstractC5444k.m9023c(uriPermission.getUri(), parse) && uriPermission.isWritePermission()) {
                        z8 = true;
                        break;
                    }
                }
            }
            m7903z = Boolean.valueOf(z8);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object obj = Boolean.FALSE;
        if (m7903z instanceof C0913l) {
            m7903z = obj;
        }
        return ((Boolean) m7903z).booleanValue();
    }

    /* renamed from: g */
    public static String m5870g(Context context, InterfaceC3294L interfaceC3294L) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        if (interfaceC3294L instanceof C3290K) {
            return "Downloads/Frog Anime";
        }
        if (interfaceC3294L instanceof C3286J) {
            return AbstractC5147m.m8442m(m5879s(context, ((C3286J) interfaceC3294L).f11832a), "/Frog Anime");
        }
        if (interfaceC3294L instanceof C3278H) {
            String str = ((C3278H) interfaceC3294L).f11817a;
            return m5878r(context, new File(str), AbstractC3265D2.m5821m0(str));
        }
        if (interfaceC3294L instanceof C3282I) {
            return m5874n(context, (C3282I) interfaceC3294L);
        }
        throw new C0907f();
    }

    /* renamed from: i */
    public static boolean m5871i(InterfaceC3294L interfaceC3294L) {
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        return (interfaceC3294L instanceof C3290K) && C3266E.m5835c(C3266E.f11788a);
    }

    /* renamed from: j */
    public static File m5872j(Context context, InterfaceC3294L interfaceC3294L) {
        String absolutePath;
        String m5821m0;
        Object obj;
        Context applicationContext = context.getApplicationContext();
        File file = new File(applicationContext.getCacheDir(), "episode-exports");
        File m5877q = m5877q(applicationContext, interfaceC3294L);
        if (m5877q == null || (absolutePath = m5877q.getAbsolutePath()) == null || (m5821m0 = AbstractC3265D2.m5821m0(absolutePath)) == null) {
            file.mkdirs();
            return file;
        }
        File[] externalCacheDirs = applicationContext.getExternalCacheDirs();
        AbstractC5444k.m9027g(externalCacheDirs, "getExternalCacheDirs(...)");
        ArrayList m2276j0 = AbstractC1145n.m2276j0(externalCacheDirs);
        int size = m2276j0.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = m2276j0.get(i8);
            i8++;
            String absolutePath2 = ((File) obj).getAbsolutePath();
            AbstractC5444k.m9027g(absolutePath2, "getAbsolutePath(...)");
            if (AbstractC5444k.m9023c(AbstractC3265D2.m5821m0(absolutePath2), m5821m0)) {
                break;
            }
        }
        File file2 = (File) obj;
        if (file2 == null) {
            file.mkdirs();
            return file;
        }
        File file3 = new File(file2, "episode-exports");
        if (file3.isDirectory() || file3.mkdirs()) {
            return file3;
        }
        file.mkdirs();
        return file;
    }

    /* renamed from: m */
    public static boolean m5873m(Context context, InterfaceC3294L interfaceC3294L, File file) {
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        File m5877q = m5877q(context, interfaceC3294L);
        if (m5877q == null) {
            return true;
        }
        String absolutePath = m5877q.getAbsolutePath();
        AbstractC5444k.m9027g(absolutePath, "getAbsolutePath(...)");
        String m5821m0 = AbstractC3265D2.m5821m0(absolutePath);
        String absolutePath2 = file.getAbsolutePath();
        AbstractC5444k.m9027g(absolutePath2, "getAbsolutePath(...)");
        return AbstractC5444k.m9023c(m5821m0, AbstractC3265D2.m5821m0(absolutePath2));
    }

    /* renamed from: n */
    public static String m5874n(Context context, C3282I c3282i) {
        Object obj;
        try {
            String treeDocumentId = DocumentsContract.getTreeDocumentId(Uri.parse(c3282i.f11824a));
            AbstractC5444k.m9025e(treeDocumentId);
            String m12334F1 = AbstractC7049p.m12334F1(AbstractC7049p.m12373v1(':', treeDocumentId, ""), '/');
            String m12376y1 = AbstractC7049p.m12376y1(':', treeDocumentId, "");
            String m5879s = m12376y1.equalsIgnoreCase("primary") ? "Internal storage" : !AbstractC7049p.m12354c1(m12376y1) ? m5879s(context, m12376y1) : "Chosen folder";
            if (AbstractC7049p.m12354c1(m12334F1)) {
                obj = m5879s;
            } else {
                obj = m5879s + " — " + m12334F1;
            }
        } catch (Throwable th) {
            obj = AbstractC4759u.m7903z(th);
        }
        return (String) (obj instanceof C0913l ? "Chosen folder" : obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(android.os.Environment.getExternalStorageState(), "mounted") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0044, code lost:
    
        if (m5866c(r6).contains(((p125O4.C3286J) r7).f11832a) != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0099 A[ORIG_RETURN, RETURN] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC3170a m5875o(Context context, InterfaceC3294L interfaceC3294L) {
        Object m7903z;
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        if (!m5868e(context, interfaceC3294L)) {
            return interfaceC3294L instanceof C3282I ? EnumC3170a.f11423p0 : EnumC3170a.f11425q0;
        }
        boolean z8 = interfaceC3294L instanceof C3290K;
        boolean z9 = true;
        if (z8) {
            if (Build.VERSION.SDK_INT < 29) {
            }
            if (z9) {
                return z8 ? EnumC3170a.f11427r0 : EnumC3170a.f11429s0;
            }
            return null;
        }
        if (interfaceC3294L instanceof C3286J) {
            if (Build.VERSION.SDK_INT >= 29) {
            }
            z9 = false;
        } else if (interfaceC3294L instanceof C3278H) {
            try {
                File file = new File(((C3278H) interfaceC3294L).f11817a);
                if (!AbstractC5444k.m9023c(Environment.getExternalStorageState(file), "mounted") || (!file.isDirectory() && !file.mkdirs())) {
                    z9 = false;
                }
                m7903z = Boolean.valueOf(z9);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            Object obj = Boolean.FALSE;
            if (m7903z instanceof C0913l) {
                m7903z = obj;
            }
            z9 = ((Boolean) m7903z).booleanValue();
        } else {
            if (!(interfaceC3294L instanceof C3282I)) {
                throw new C0907f();
            }
            z9 = m5869f(context, (C3282I) interfaceC3294L);
        }
        if (z9) {
        }
    }

    /* renamed from: p */
    public static String m5876p(Context context, InterfaceC3294L interfaceC3294L) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        if (interfaceC3294L instanceof C3290K) {
            return "internal storage";
        }
        if (interfaceC3294L instanceof C3286J) {
            return m5879s(context, ((C3286J) interfaceC3294L).f11832a);
        }
        if (interfaceC3294L instanceof C3278H) {
            String str = ((C3278H) interfaceC3294L).f11817a;
            return m5878r(context, new File(str), AbstractC3265D2.m5821m0(str));
        }
        if (!(interfaceC3294L instanceof C3282I)) {
            throw new C0907f();
        }
        String m5874n = m5874n(context, (C3282I) interfaceC3294L);
        return AbstractC7049p.m12377z1(m5874n, " — ", m5874n);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File m5877q(Context context, InterfaceC3294L interfaceC3294L) {
        Object m7903z;
        String lowerCase;
        if (interfaceC3294L instanceof C3290K) {
            return context.getFilesDir();
        }
        if (interfaceC3294L instanceof C3278H) {
            File file = new File(((C3278H) interfaceC3294L).f11817a);
            if (file.isDirectory()) {
                return file;
            }
            return null;
        }
        if (interfaceC3294L instanceof C3286J) {
            return m5865a(context, ((C3286J) interfaceC3294L).f11832a);
        }
        if (!(interfaceC3294L instanceof C3282I)) {
            throw new C0907f();
        }
        try {
            String treeDocumentId = DocumentsContract.getTreeDocumentId(Uri.parse(((C3282I) interfaceC3294L).f11824a));
            AbstractC5444k.m9025e(treeDocumentId);
            lowerCase = AbstractC7049p.m12376y1(':', treeDocumentId, "").toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!lowerCase.equals("") && !lowerCase.equals("primary")) {
            m7903z = m5865a(context, lowerCase);
            return (File) (m7903z instanceof C0913l ? null : m7903z);
        }
        m7903z = context.getFilesDir();
        return (File) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        r3 = r1.getStorageVolume(r3);
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m5878r(Context context, File file, String str) {
        String upperCase;
        String m378A;
        Object m7903z;
        Object systemService;
        StorageVolume storageVolume;
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                systemService = context.getSystemService((Class<Object>) StorageManager.class);
                StorageManager storageManager = (StorageManager) systemService;
                m7903z = (storageManager == null || storageVolume == null) ? null : storageVolume.getDescription(context);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            String str2 = (String) m7903z;
            if (str2 != null) {
                String str3 = AbstractC7049p.m12354c1(str2) ? null : str2;
                if (str3 != null) {
                    return str3;
                }
            }
        }
        return (str == null || (m378A = AbstractC0165m.m378A((upperCase = str.toUpperCase(Locale.ROOT)), "toUpperCase(...)", "Memory card (", upperCase, ")")) == null) ? "Removable storage" : m378A;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0010, code lost:
    
        r0 = r0.getStorageVolumes();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        r5 = r0.getDescription(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if (r0 == false) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [E6.l] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m5879s(Context context, String str) {
        String str2;
        Object systemService;
        List storageVolumes;
        Object obj;
        String description;
        String uuid;
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                systemService = context.getSystemService((Class<Object>) StorageManager.class);
                StorageManager storageManager = (StorageManager) systemService;
                if (storageManager != null && storageVolumes != null) {
                    Iterator it = storageVolumes.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        uuid = AbstractC0449a.m1109h(obj).getUuid();
                        if (uuid != null && uuid.equalsIgnoreCase(str)) {
                            break;
                        }
                    }
                    StorageVolume m1109h = AbstractC0449a.m1109h(obj);
                    if (m1109h != null && description != null) {
                        boolean m12354c1 = AbstractC7049p.m12354c1(description);
                        str2 = description;
                    }
                }
                str2 = null;
            } catch (Throwable th) {
                str2 = AbstractC4759u.m7903z(th);
            }
            r2 = str2 instanceof C0913l ? null : str2;
        }
        if (r2 != null) {
            return r2;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        return AbstractC0165m.m378A(upperCase, "toUpperCase(...)", "Memory card (", upperCase, ")");
    }

    /* renamed from: b */
    public final InterfaceC3294L m5880b(Context context) {
        AbstractC5444k.m9028h(context, "context");
        m5881h(context);
        return (InterfaceC3294L) f11892b.getValue();
    }

    /* renamed from: h */
    public final void m5881h(Context context) {
        if (f11894d) {
            return;
        }
        synchronized (this) {
            if (f11894d) {
                return;
            }
            C9528m0 c9528m0 = f11892b;
            InterfaceC3294L m5782M = AbstractC3265D2.m5782M(context.getApplicationContext().getSharedPreferences("download_location", 0).getString("location", null));
            c9528m0.getClass();
            c9528m0.m15773k(null, m5782M);
            f11894d = true;
        }
    }

    /* renamed from: k */
    public final C9497U m5882k(Context context) {
        AbstractC5444k.m9028h(context, "context");
        m5881h(context);
        return f11893c;
    }

    /* renamed from: l */
    public final void m5883l(Context context, InterfaceC3294L interfaceC3294L) {
        String str;
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        m5881h(context);
        C9528m0 c9528m0 = f11892b;
        c9528m0.getClass();
        c9528m0.m15773k(null, interfaceC3294L);
        context.getApplicationContext().getSharedPreferences("download_location", 0).edit().putString("location", interfaceC3294L.mo5850a()).apply();
        C3057n0 c3057n0 = C3057n0.f11008a;
        if (interfaceC3294L instanceof C3290K) {
            str = "primary";
        } else if (interfaceC3294L instanceof C3286J) {
            str = "volume " + ((C3286J) interfaceC3294L).f11832a;
        } else if (interfaceC3294L instanceof C3278H) {
            str = "app directory";
        } else {
            if (!(interfaceC3294L instanceof C3282I)) {
                throw new C0907f();
            }
            str = "picked folder";
        }
        AbstractC10980c.m17938t("Download save location set to ", str, c3057n0);
    }
}
