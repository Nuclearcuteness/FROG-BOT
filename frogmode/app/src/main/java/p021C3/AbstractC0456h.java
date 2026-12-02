package p021C3;

import android.content.Context;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import p009B0.C0307x;
import p188W.AbstractC5147m;
import p349o.AbstractC10303E;
import p410v2.C11460e;

/* renamed from: C3.h */
/* loaded from: classes3.dex */
public abstract class AbstractC0456h {

    /* renamed from: a */
    public static final byte[] f1592a = {112, 114, 111, 0};

    /* renamed from: b */
    public static final byte[] f1593b = {112, 114, 109, 0};

    /* renamed from: c */
    public static final byte[] f1594c = {48, 49, 53, 0};

    /* renamed from: d */
    public static final byte[] f1595d = {48, 49, 48, 0};

    /* renamed from: e */
    public static final byte[] f1596e = {48, 48, 57, 0};

    /* renamed from: f */
    public static final byte[] f1597f = {48, 48, 53, 0};

    /* renamed from: g */
    public static final byte[] f1598g = {48, 48, 49, 0};

    /* renamed from: h */
    public static final byte[] f1599h = {48, 48, 49, 0};

    /* renamed from: i */
    public static final byte[] f1600i = {48, 48, 50, 0};

    /* renamed from: a */
    public static byte[] m1136a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    /* renamed from: b */
    public static byte[] m1137b(C11460e[] c11460eArr, byte[] bArr) {
        int i8 = 0;
        int i9 = 0;
        for (C11460e c11460e : c11460eArr) {
            i9 += ((((c11460e.f48671u * 2) + 7) & (-8)) / 8) + (c11460e.f48668r * 2) + m1140e(bArr, (String) c11460e.f48664n, (String) c11460e.f48665o).getBytes(StandardCharsets.UTF_8).length + 16 + c11460e.f48670t;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i9);
        if (Arrays.equals(bArr, f1596e)) {
            int length = c11460eArr.length;
            while (i8 < length) {
                C11460e c11460e2 = c11460eArr[i8];
                m1152q(byteArrayOutputStream, c11460e2, m1140e(bArr, (String) c11460e2.f48664n, (String) c11460e2.f48665o));
                m1151p(byteArrayOutputStream, c11460e2);
                i8++;
            }
        } else {
            for (C11460e c11460e3 : c11460eArr) {
                m1152q(byteArrayOutputStream, c11460e3, m1140e(bArr, (String) c11460e3.f48664n, (String) c11460e3.f48665o));
            }
            int length2 = c11460eArr.length;
            while (i8 < length2) {
                m1151p(byteArrayOutputStream, c11460eArr[i8]);
                i8++;
            }
        }
        if (byteArrayOutputStream.size() == i9) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i9);
    }

    /* renamed from: c */
    public static boolean m1138c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z8 = true;
        for (File file2 : listFiles) {
            z8 = m1138c(file2) && z8;
        }
        return z8;
    }

    /* renamed from: d */
    public static void m1139d(Context context, C0307x c0307x) {
        File codeCacheDir;
        Context createDeviceProtectedStorageContext;
        Context createDeviceProtectedStorageContext2;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 34) {
            createDeviceProtectedStorageContext2 = context.createDeviceProtectedStorageContext();
            codeCacheDir = createDeviceProtectedStorageContext2.getCacheDir();
        } else if (i8 >= 24) {
            createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            codeCacheDir = createDeviceProtectedStorageContext.getCodeCacheDir();
        } else {
            codeCacheDir = i8 == 23 ? context.getCodeCacheDir() : context.getCacheDir();
        }
        if (m1138c(codeCacheDir)) {
            c0307x.mo34e(14, null);
        } else {
            c0307x.mo34e(15, null);
        }
    }

    /* renamed from: e */
    public static String m1140e(byte[] bArr, String str, String str2) {
        byte[] bArr2 = f1598g;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f1597f;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return AbstractC5147m.m8448s(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    /* renamed from: f */
    public static byte[] m1141f(InputStream inputStream, int i8) {
        byte[] bArr = new byte[i8];
        int i9 = 0;
        while (i9 < i8) {
            int read = inputStream.read(bArr, i9, i8 - i9);
            if (read < 0) {
                throw new IllegalStateException(AbstractC10303E.m16467u(i8, "Not enough bytes to read: "));
            }
            i9 += read;
        }
        return bArr;
    }

    /* renamed from: g */
    public static int[] m1142g(ByteArrayInputStream byteArrayInputStream, int i8) {
        int[] iArr = new int[i8];
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            i9 += (int) m1148m(byteArrayInputStream, 2);
            iArr[i10] = i9;
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m1143h(FileInputStream fileInputStream, int i8, int i9) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i9];
            byte[] bArr2 = new byte[2048];
            int i10 = 0;
            int i11 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i10 < i8) {
                int read = fileInputStream.read(bArr2);
                if (read < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i8 + " bytes");
                }
                inflater.setInput(bArr2, 0, read);
                try {
                    i11 += inflater.inflate(bArr, i11, i9 - i11);
                    i10 += read;
                } catch (DataFormatException e3) {
                    throw new IllegalStateException(e3.getMessage());
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i8 + " actual=" + i10);
        } finally {
            inflater.end();
        }
    }

    /* renamed from: i */
    public static C11460e[] m1144i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C11460e[] c11460eArr) {
        byte[] bArr3 = f1599h;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f1600i)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int m1148m = (int) m1148m(fileInputStream, 2);
            byte[] m1143h = m1143h(fileInputStream, (int) m1148m(fileInputStream, 4), (int) m1148m(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m1143h);
            try {
                C11460e[] m1146k = m1146k(byteArrayInputStream, bArr2, m1148m, c11460eArr);
                byteArrayInputStream.close();
                return m1146k;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f1594c, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int m1148m2 = (int) m1148m(fileInputStream, 1);
        byte[] m1143h2 = m1143h(fileInputStream, (int) m1148m(fileInputStream, 4), (int) m1148m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(m1143h2);
        try {
            C11460e[] m1145j = m1145j(byteArrayInputStream2, m1148m2, c11460eArr);
            byteArrayInputStream2.close();
            return m1145j;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* renamed from: j */
    public static C11460e[] m1145j(ByteArrayInputStream byteArrayInputStream, int i8, C11460e[] c11460eArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C11460e[0];
        }
        if (i8 != c11460eArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i8];
        int[] iArr = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            int m1148m = (int) m1148m(byteArrayInputStream, 2);
            iArr[i9] = (int) m1148m(byteArrayInputStream, 2);
            strArr[i9] = new String(m1141f(byteArrayInputStream, m1148m), StandardCharsets.UTF_8);
        }
        for (int i10 = 0; i10 < i8; i10++) {
            C11460e c11460e = c11460eArr[i10];
            if (!((String) c11460e.f48665o).equals(strArr[i10])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i11 = iArr[i10];
            c11460e.f48668r = i11;
            c11460e.f48666p = m1142g(byteArrayInputStream, i11);
        }
        return c11460eArr;
    }

    /* renamed from: k */
    public static C11460e[] m1146k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i8, C11460e[] c11460eArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C11460e[0];
        }
        if (i8 != c11460eArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i9 = 0; i9 < i8; i9++) {
            m1148m(byteArrayInputStream, 2);
            String str = new String(m1141f(byteArrayInputStream, (int) m1148m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long m1148m = m1148m(byteArrayInputStream, 4);
            int m1148m2 = (int) m1148m(byteArrayInputStream, 2);
            C11460e c11460e = null;
            if (c11460eArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                int i10 = 0;
                while (true) {
                    if (i10 >= c11460eArr.length) {
                        break;
                    }
                    if (((String) c11460eArr[i10].f48665o).equals(substring)) {
                        c11460e = c11460eArr[i10];
                        break;
                    }
                    i10++;
                }
            }
            if (c11460e == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            c11460e.f48672v = m1148m;
            int[] m1142g = m1142g(byteArrayInputStream, m1148m2);
            if (Arrays.equals(bArr, f1598g)) {
                c11460e.f48668r = m1148m2;
                c11460e.f48666p = m1142g;
            }
        }
        return c11460eArr;
    }

    /* renamed from: l */
    public static C11460e[] m1147l(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, f1595d)) {
            throw new IllegalStateException("Unsupported version");
        }
        int m1148m = (int) m1148m(fileInputStream, 1);
        byte[] m1143h = m1143h(fileInputStream, (int) m1148m(fileInputStream, 4), (int) m1148m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m1143h);
        try {
            C11460e[] m1149n = m1149n(byteArrayInputStream, str, m1148m);
            byteArrayInputStream.close();
            return m1149n;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: m */
    public static long m1148m(InputStream inputStream, int i8) {
        byte[] m1141f = m1141f(inputStream, i8);
        long j8 = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            j8 += (m1141f[i9] & 255) << (i9 * 8);
        }
        return j8;
    }

    /* renamed from: n */
    public static C11460e[] m1149n(ByteArrayInputStream byteArrayInputStream, String str, int i8) {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new C11460e[0];
        }
        C11460e[] c11460eArr = new C11460e[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            int m1148m = (int) m1148m(byteArrayInputStream, 2);
            int m1148m2 = (int) m1148m(byteArrayInputStream, 2);
            c11460eArr[i9] = new C11460e(str, new String(m1141f(byteArrayInputStream, m1148m), StandardCharsets.UTF_8), m1148m(byteArrayInputStream, 4), m1148m2, (int) m1148m(byteArrayInputStream, 4), (int) m1148m(byteArrayInputStream, 4), new int[m1148m2], new TreeMap());
        }
        for (int i10 = 0; i10 < i8; i10++) {
            C11460e c11460e = c11460eArr[i10];
            int available = byteArrayInputStream.available() - c11460e.f48670t;
            int i11 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = (TreeMap) c11460e.f48667q;
                if (available2 <= available) {
                    break;
                }
                i11 += (int) m1148m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i11), 1);
                for (int m1148m3 = (int) m1148m(byteArrayInputStream, 2); m1148m3 > 0; m1148m3--) {
                    m1148m(byteArrayInputStream, 2);
                    int m1148m4 = (int) m1148m(byteArrayInputStream, 1);
                    if (m1148m4 != 6 && m1148m4 != 7) {
                        while (m1148m4 > 0) {
                            m1148m(byteArrayInputStream, 1);
                            for (int m1148m5 = (int) m1148m(byteArrayInputStream, 1); m1148m5 > 0; m1148m5--) {
                                m1148m(byteArrayInputStream, 2);
                            }
                            m1148m4--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != available) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            c11460e.f48666p = m1142g(byteArrayInputStream, c11460e.f48668r);
            int i12 = c11460e.f48671u;
            BitSet valueOf = BitSet.valueOf(m1141f(byteArrayInputStream, (((i12 * 2) + 7) & (-8)) / 8));
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = valueOf.get(i13) ? 2 : 0;
                if (valueOf.get(i13 + i12)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | num.intValue()));
                }
            }
        }
        return c11460eArr;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: o */
    public static boolean m1150o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C11460e[] c11460eArr) {
        long j8;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f1594c;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f1595d;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] m1137b = m1137b(c11460eArr, bArr3);
                m1155t(byteArrayOutputStream, c11460eArr.length, 1);
                m1155t(byteArrayOutputStream, m1137b.length, 4);
                byte[] m1136a = m1136a(m1137b);
                m1155t(byteArrayOutputStream, m1136a.length, 4);
                byteArrayOutputStream.write(m1136a);
                return true;
            }
            byte[] bArr4 = f1597f;
            if (Arrays.equals(bArr, bArr4)) {
                m1155t(byteArrayOutputStream, c11460eArr.length, 1);
                for (C11460e c11460e : c11460eArr) {
                    int size = ((TreeMap) c11460e.f48667q).size() * 4;
                    String m1140e = m1140e(bArr4, (String) c11460e.f48664n, (String) c11460e.f48665o);
                    Charset charset = StandardCharsets.UTF_8;
                    m1156u(byteArrayOutputStream, m1140e.getBytes(charset).length);
                    m1156u(byteArrayOutputStream, ((int[]) c11460e.f48666p).length);
                    m1155t(byteArrayOutputStream, size, 4);
                    m1155t(byteArrayOutputStream, c11460e.f48669s, 4);
                    byteArrayOutputStream.write(m1140e.getBytes(charset));
                    Iterator it = ((TreeMap) c11460e.f48667q).keySet().iterator();
                    while (it.hasNext()) {
                        m1156u(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        m1156u(byteArrayOutputStream, 0);
                    }
                    for (int i8 : (int[]) c11460e.f48666p) {
                        m1156u(byteArrayOutputStream, i8);
                    }
                }
                return true;
            }
            byte[] bArr5 = f1596e;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] m1137b2 = m1137b(c11460eArr, bArr5);
                m1155t(byteArrayOutputStream, c11460eArr.length, 1);
                m1155t(byteArrayOutputStream, m1137b2.length, 4);
                byte[] m1136a2 = m1136a(m1137b2);
                m1155t(byteArrayOutputStream, m1136a2.length, 4);
                byteArrayOutputStream.write(m1136a2);
                return true;
            }
            byte[] bArr6 = f1598g;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            m1156u(byteArrayOutputStream, c11460eArr.length);
            for (C11460e c11460e2 : c11460eArr) {
                String m1140e2 = m1140e(bArr6, (String) c11460e2.f48664n, (String) c11460e2.f48665o);
                Charset charset2 = StandardCharsets.UTF_8;
                m1156u(byteArrayOutputStream, m1140e2.getBytes(charset2).length);
                TreeMap treeMap = (TreeMap) c11460e2.f48667q;
                m1156u(byteArrayOutputStream, treeMap.size());
                m1156u(byteArrayOutputStream, ((int[]) c11460e2.f48666p).length);
                m1155t(byteArrayOutputStream, c11460e2.f48669s, 4);
                byteArrayOutputStream.write(m1140e2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    m1156u(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i9 : (int[]) c11460e2.f48666p) {
                    m1156u(byteArrayOutputStream, i9);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            m1156u(byteArrayOutputStream2, c11460eArr.length);
            int i10 = 2;
            for (C11460e c11460e3 : c11460eArr) {
                m1155t(byteArrayOutputStream2, c11460e3.f48669s, 4);
                m1155t(byteArrayOutputStream2, c11460e3.f48672v, 4);
                m1155t(byteArrayOutputStream2, c11460e3.f48671u, 4);
                String m1140e3 = m1140e(bArr2, (String) c11460e3.f48664n, (String) c11460e3.f48665o);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = m1140e3.getBytes(charset3).length;
                m1156u(byteArrayOutputStream2, length2);
                i10 = i10 + 14 + length2;
                byteArrayOutputStream2.write(m1140e3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i10 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray.length);
            }
            C0460l c0460l = new C0460l(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(c0460l);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i11 = 0;
            for (int i12 = 0; i12 < c11460eArr.length; i12++) {
                try {
                    C11460e c11460e4 = c11460eArr[i12];
                    m1156u(byteArrayOutputStream3, i12);
                    m1156u(byteArrayOutputStream3, c11460e4.f48668r);
                    i11 = i11 + 4 + (c11460e4.f48668r * 2);
                    int[] iArr = (int[]) c11460e4.f48666p;
                    int length3 = iArr.length;
                    int i13 = 0;
                    int i14 = 0;
                    while (i13 < length3) {
                        int i15 = iArr[i13];
                        m1156u(byteArrayOutputStream3, i15 - i14);
                        i13++;
                        i14 = i15;
                    }
                } catch (Throwable th) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i11 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i11 + ", does not match actual size " + byteArray2.length);
            }
            C0460l c0460l2 = new C0460l(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(c0460l2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i16 = 0;
            int i17 = 0;
            while (i16 < c11460eArr.length) {
                try {
                    C11460e c11460e5 = c11460eArr[i16];
                    Iterator it3 = ((TreeMap) c11460e5.f48667q).entrySet().iterator();
                    int i18 = 0;
                    while (it3.hasNext()) {
                        i18 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        m1153r(byteArrayOutputStream4, i18, c11460e5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            m1154s(byteArrayOutputStream4, c11460e5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            m1156u(byteArrayOutputStream3, i16);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i19 = i17 + 6;
                            ArrayList arrayList4 = arrayList3;
                            m1155t(byteArrayOutputStream3, length4, 4);
                            m1156u(byteArrayOutputStream3, i18);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i17 = i19 + length4;
                            i16++;
                            arrayList3 = arrayList4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i17 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i17 + ", does not match actual size " + byteArray5.length);
            }
            C0460l c0460l3 = new C0460l(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList2.add(c0460l3);
            long j9 = 4;
            long size2 = j9 + j9 + 4 + (arrayList2.size() * 16);
            m1155t(byteArrayOutputStream, arrayList2.size(), 4);
            int i20 = 0;
            while (i20 < arrayList2.size()) {
                C0460l c0460l4 = (C0460l) arrayList2.get(i20);
                int i21 = c0460l4.f1608a;
                if (i21 == 1) {
                    j8 = 0;
                } else if (i21 == 2) {
                    j8 = 1;
                } else if (i21 == 3) {
                    j8 = 2;
                } else if (i21 == 4) {
                    j8 = 3;
                } else {
                    if (i21 != 5) {
                        throw null;
                    }
                    j8 = 4;
                }
                m1155t(byteArrayOutputStream, j8, 4);
                m1155t(byteArrayOutputStream, size2, 4);
                byte[] bArr7 = c0460l4.f1609b;
                if (c0460l4.f1610c) {
                    long length5 = bArr7.length;
                    byte[] m1136a3 = m1136a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(m1136a3);
                    m1155t(byteArrayOutputStream, m1136a3.length, 4);
                    m1155t(byteArrayOutputStream, length5, 4);
                    length = m1136a3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    m1155t(byteArrayOutputStream, bArr7.length, 4);
                    m1155t(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i20++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i22));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    /* renamed from: p */
    public static void m1151p(ByteArrayOutputStream byteArrayOutputStream, C11460e c11460e) {
        m1154s(byteArrayOutputStream, c11460e);
        int[] iArr = (int[]) c11460e.f48666p;
        int length = iArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int i10 = iArr[i8];
            m1156u(byteArrayOutputStream, i10 - i9);
            i8++;
            i9 = i10;
        }
        int i11 = c11460e.f48671u;
        byte[] bArr = new byte[(((i11 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : ((TreeMap) c11460e.f48667q).entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i12 = intValue / 8;
                bArr[i12] = (byte) (bArr[i12] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i13 = intValue + i11;
                int i14 = i13 / 8;
                bArr[i14] = (byte) ((1 << (i13 % 8)) | bArr[i14]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: q */
    public static void m1152q(ByteArrayOutputStream byteArrayOutputStream, C11460e c11460e, String str) {
        Charset charset = StandardCharsets.UTF_8;
        m1156u(byteArrayOutputStream, str.getBytes(charset).length);
        m1156u(byteArrayOutputStream, c11460e.f48668r);
        m1155t(byteArrayOutputStream, c11460e.f48670t, 4);
        m1155t(byteArrayOutputStream, c11460e.f48669s, 4);
        m1155t(byteArrayOutputStream, c11460e.f48671u, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* renamed from: r */
    public static void m1153r(ByteArrayOutputStream byteArrayOutputStream, int i8, C11460e c11460e) {
        int bitCount = Integer.bitCount(i8 & (-2));
        int i9 = c11460e.f48671u;
        byte[] bArr = new byte[(((bitCount * i9) + 7) & (-8)) / 8];
        for (Map.Entry entry : ((TreeMap) c11460e.f48667q).entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i10 = 0;
            for (int i11 = 1; i11 <= 4; i11 <<= 1) {
                if (i11 != 1 && (i11 & i8) != 0) {
                    if ((i11 & intValue2) == i11) {
                        int i12 = (i10 * i9) + intValue;
                        int i13 = i12 / 8;
                        bArr[i13] = (byte) ((1 << (i12 % 8)) | bArr[i13]);
                    }
                    i10++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: s */
    public static void m1154s(ByteArrayOutputStream byteArrayOutputStream, C11460e c11460e) {
        int i8 = 0;
        for (Map.Entry entry : ((TreeMap) c11460e.f48667q).entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                m1156u(byteArrayOutputStream, intValue - i8);
                m1156u(byteArrayOutputStream, 0);
                i8 = intValue;
            }
        }
    }

    /* renamed from: t */
    public static void m1155t(ByteArrayOutputStream byteArrayOutputStream, long j8, int i8) {
        byte[] bArr = new byte[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            bArr[i9] = (byte) ((j8 >> (i9 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: u */
    public static void m1156u(ByteArrayOutputStream byteArrayOutputStream, int i8) {
        m1155t(byteArrayOutputStream, i8, 2);
    }
}
