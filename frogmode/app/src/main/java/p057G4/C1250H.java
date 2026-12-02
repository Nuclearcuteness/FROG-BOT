package p057G4;

import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import p005A4.C0153a;
import p008B.AbstractC0203L;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p333m0.AbstractC10102f;
import p423w7.C11862s;

/* renamed from: G4.H */
/* loaded from: classes3.dex */
public final class C1250H {

    /* renamed from: a */
    public static final C1250H f4332a = new C1250H();

    /* renamed from: b */
    public static final C11862s f4333b = AbstractC10102f.m16041H(new C0153a(16));

    /* renamed from: a */
    public static byte[] m2661a(InputStream inputStream, int i8) {
        byte[] bArr = new byte[i8];
        int i9 = 0;
        while (i9 < i8) {
            int read = inputStream.read(bArr, i9, i8 - i9);
            if (read < 0) {
                throw new EOFException(AbstractC0203L.m510k(i9, i8, "Peer closed after ", " of ", " bytes"));
            }
            i9 += read;
        }
        return bArr;
    }

    /* renamed from: b */
    public static InterfaceC1261T m2662b(InputStream inputStream) {
        AbstractC5444k.m9028h(inputStream, "input");
        int i8 = 0;
        for (byte b8 : m2661a(inputStream, 4)) {
            i8 = (i8 << 8) | (b8 & 255);
        }
        if (1 > i8 || i8 >= 65537) {
            throw new C1263V(AbstractC0203L.m513n("Frame length ", i8, " is outside 1..65536"));
        }
        byte[] m2661a = m2661a(inputStream, i8);
        return (InterfaceC1261T) f4333b.m19038b(new String(m2661a, AbstractC7034a.f28352a), InterfaceC1261T.Companion.serializer());
    }

    /* renamed from: c */
    public static void m2663c(OutputStream outputStream, InterfaceC1261T interfaceC1261T) {
        AbstractC5444k.m9028h(outputStream, "output");
        byte[] bytes = f4333b.m19039c(InterfaceC1261T.Companion.serializer(), interfaceC1261T).getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        if (bytes.length > 65536) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Frame of ", bytes.length, " bytes exceeds 65536").toString());
        }
        int length = bytes.length;
        outputStream.write(AbstractC1145n.m2282p0(new byte[]{(byte) (length >>> 24), (byte) (length >>> 16), (byte) (length >>> 8), (byte) length}, bytes));
        outputStream.flush();
    }
}
