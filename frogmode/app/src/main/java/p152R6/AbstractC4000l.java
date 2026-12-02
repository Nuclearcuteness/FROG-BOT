package p152R6;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import p050F6.AbstractC1133b;
import p050F6.AbstractC1145n;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p300i5.AbstractC7972S3;

/* renamed from: R6.l */
/* loaded from: classes.dex */
public abstract class AbstractC4000l extends AbstractC3489c {
    /* renamed from: A0 */
    public static void m7139A0(File file, byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } finally {
        }
    }

    /* renamed from: B0 */
    public static void m7140B0(File file, String str, Charset charset) {
        AbstractC5444k.m9028h(str, "text");
        AbstractC5444k.m9028h(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            m7142D0(fileOutputStream, str, charset);
            fileOutputStream.close();
        } finally {
        }
    }

    /* renamed from: D0 */
    public static final void m7142D0(FileOutputStream fileOutputStream, String str, Charset charset) {
        AbstractC5444k.m9028h(str, "text");
        AbstractC5444k.m9028h(charset, "charset");
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            AbstractC5444k.m9027g(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder newEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder onUnmappableCharacter = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer allocate = CharBuffer.allocate(8192);
        AbstractC5444k.m9025e(onUnmappableCharacter);
        ByteBuffer allocate2 = ByteBuffer.allocate(8192 * ((int) Math.ceil(onUnmappableCharacter.maxBytesPerChar())));
        AbstractC5444k.m9027g(allocate2, "allocate(...)");
        int i8 = 0;
        int i9 = 0;
        while (i8 < str.length()) {
            int min = Math.min(8192 - i9, str.length() - i8);
            int i10 = i8 + min;
            char[] array = allocate.array();
            AbstractC5444k.m9027g(array, "array(...)");
            str.getChars(i8, i10, array, i9);
            allocate.limit(min + i9);
            i9 = 1;
            if (!onUnmappableCharacter.encode(allocate, allocate2, i10 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            fileOutputStream.write(allocate2.array(), 0, allocate2.position());
            if (allocate.position() != allocate.limit()) {
                allocate.put(0, allocate.get());
            } else {
                i9 = 0;
            }
            allocate.clear();
            allocate2.clear();
            i8 = i10;
        }
    }

    /* renamed from: t0 */
    public static void m7143t0(File file, String str) {
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9028h(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            m7142D0(fileOutputStream, str, charset);
            fileOutputStream.close();
        } finally {
        }
    }

    /* renamed from: u0 */
    public static void m7144u0(File file, File file2) {
        if (!file.exists()) {
            throw new C3990b(file);
        }
        if (file2.exists() && !file2.delete()) {
            throw new C3990b(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new C3991c(AbstractC7972S3.m13593h(file, file2, "Failed to create target directory."));
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                AbstractC5852a.m9683v(fileInputStream, fileOutputStream);
                fileOutputStream.close();
                fileInputStream.close();
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: v0 */
    public static boolean m7145v0(File file) {
        AbstractC5444k.m9028h(file, "<this>");
        EnumC3999k enumC3999k = EnumC3999k.f14688m;
        Iterator it = new C3998j(file).iterator();
        while (true) {
            boolean z8 = true;
            while (true) {
                AbstractC1133b abstractC1133b = (AbstractC1133b) it;
                if (!abstractC1133b.hasNext()) {
                    return z8;
                }
                File file2 = (File) abstractC1133b.next();
                if (file2.delete() || !file2.exists()) {
                    if (z8) {
                        break;
                    }
                }
                z8 = false;
            }
        }
    }

    /* renamed from: w0 */
    public static String m7146w0(File file) {
        AbstractC5444k.m9028h(file, "<this>");
        String name = file.getName();
        AbstractC5444k.m9027g(name, "getName(...)");
        return AbstractC7049p.m12375x1('.', name, "");
    }

    /* renamed from: x0 */
    public static byte[] m7147x0(File file) {
        AbstractC5444k.m9028h(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i8 = (int) length;
            byte[] bArr = new byte[i8];
            int i9 = i8;
            int i10 = 0;
            while (i9 > 0) {
                int read = fileInputStream.read(bArr, i10, i9);
                if (read < 0) {
                    break;
                }
                i9 -= read;
                i10 += read;
            }
            if (i9 > 0) {
                bArr = Arrays.copyOf(bArr, i10);
                AbstractC5444k.m9027g(bArr, "copyOf(...)");
            } else {
                int read2 = fileInputStream.read();
                if (read2 != -1) {
                    C3989a c3989a = new C3989a();
                    c3989a.write(read2);
                    AbstractC5852a.m9683v(fileInputStream, c3989a);
                    int size = c3989a.size() + i8;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] m7136b = c3989a.m7136b();
                    bArr = Arrays.copyOf(bArr, size);
                    AbstractC5444k.m9027g(bArr, "copyOf(...)");
                    AbstractC1145n.m2264X(i8, 0, c3989a.size(), m7136b, bArr);
                }
            }
            fileInputStream.close();
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(fileInputStream, th);
                throw th2;
            }
        }
    }

    /* renamed from: y0 */
    public static String m7148y0(File file) {
        Charset charset = AbstractC7034a.f28352a;
        AbstractC5444k.m9028h(file, "<this>");
        AbstractC5444k.m9028h(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String m6318Y = AbstractC3487a.m6318Y(inputStreamReader);
            inputStreamReader.close();
            return m6318Y;
        } finally {
        }
    }

    /* renamed from: z0 */
    public static File m7149z0(File file, String str) {
        int length;
        int m12351Z0;
        AbstractC5444k.m9028h(file, "<this>");
        AbstractC5444k.m9028h(str, "relative");
        File file2 = new File(str);
        String path = file2.getPath();
        AbstractC5444k.m9027g(path, "getPath(...)");
        char c6 = File.separatorChar;
        int m12351Z02 = AbstractC7049p.m12351Z0(path, c6, 0, 4);
        if (m12351Z02 != 0) {
            length = (m12351Z02 <= 0 || path.charAt(m12351Z02 + (-1)) != ':') ? (m12351Z02 == -1 && AbstractC7049p.m12346U0(path, ':')) ? path.length() : 0 : m12351Z02 + 1;
        } else if (path.length() <= 1 || path.charAt(1) != c6 || (m12351Z0 = AbstractC7049p.m12351Z0(path, c6, 2, 4)) < 0) {
            length = 1;
        } else {
            int m12351Z03 = AbstractC7049p.m12351Z0(path, c6, m12351Z0 + 1, 4);
            length = m12351Z03 >= 0 ? m12351Z03 + 1 : path.length();
        }
        if (length > 0) {
            return file2;
        }
        String file3 = file.toString();
        AbstractC5444k.m9027g(file3, "toString(...)");
        if ((file3.length() == 0) || AbstractC7049p.m12346U0(file3, c6)) {
            return new File(file3 + file2);
        }
        return new File(file3 + c6 + file2);
    }
}
