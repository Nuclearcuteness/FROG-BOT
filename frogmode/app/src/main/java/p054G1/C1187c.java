package p054G1;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;

/* renamed from: G1.c */
/* loaded from: classes.dex */
public final class C1187c {

    /* renamed from: a */
    public final int f4026a;

    /* renamed from: b */
    public final int f4027b;

    /* renamed from: c */
    public final long f4028c;

    /* renamed from: d */
    public final byte[] f4029d;

    public C1187c(byte[] bArr, int i8, int i9) {
        this(-1L, bArr, i8, i9);
    }

    /* renamed from: a */
    public static C1187c m2394a(long j8, ByteOrder byteOrder) {
        long[] jArr = {j8};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1191g.f4038C[4]]);
        wrap.order(byteOrder);
        wrap.putInt((int) jArr[0]);
        return new C1187c(wrap.array(), 4, 1);
    }

    /* renamed from: b */
    public static C1187c m2395b(C1189e c1189e, ByteOrder byteOrder) {
        C1189e[] c1189eArr = {c1189e};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1191g.f4038C[5]]);
        wrap.order(byteOrder);
        C1189e c1189e2 = c1189eArr[0];
        wrap.putInt((int) c1189e2.f4034a);
        wrap.putInt((int) c1189e2.f4035b);
        return new C1187c(wrap.array(), 5, 1);
    }

    /* renamed from: c */
    public static C1187c m2396c(int i8, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1191g.f4038C[3]]);
        wrap.order(byteOrder);
        wrap.putShort((short) new int[]{i8}[0]);
        return new C1187c(wrap.array(), 3, 1);
    }

    /* renamed from: d */
    public final double m2397d(ByteOrder byteOrder) {
        Object m2400g = m2400g(byteOrder);
        if (m2400g == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (m2400g instanceof String) {
            return Double.parseDouble((String) m2400g);
        }
        if (m2400g instanceof long[]) {
            if (((long[]) m2400g).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (m2400g instanceof int[]) {
            if (((int[]) m2400g).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (m2400g instanceof double[]) {
            double[] dArr = (double[]) m2400g;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(m2400g instanceof C1189e[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C1189e[] c1189eArr = (C1189e[]) m2400g;
        if (c1189eArr.length == 1) {
            return c1189eArr[0].m2401a();
        }
        throw new NumberFormatException("There are more than one component");
    }

    /* renamed from: e */
    public final int m2398e(ByteOrder byteOrder) {
        Object m2400g = m2400g(byteOrder);
        if (m2400g == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (m2400g instanceof String) {
            return Integer.parseInt((String) m2400g);
        }
        if (m2400g instanceof long[]) {
            long[] jArr = (long[]) m2400g;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(m2400g instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) m2400g;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    /* renamed from: f */
    public final String m2399f(ByteOrder byteOrder) {
        Object m2400g = m2400g(byteOrder);
        if (m2400g == null) {
            return null;
        }
        if (m2400g instanceof String) {
            return (String) m2400g;
        }
        StringBuilder sb = new StringBuilder();
        int i8 = 0;
        if (m2400g instanceof long[]) {
            long[] jArr = (long[]) m2400g;
            while (i8 < jArr.length) {
                sb.append(jArr[i8]);
                i8++;
                if (i8 != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (m2400g instanceof int[]) {
            int[] iArr = (int[]) m2400g;
            while (i8 < iArr.length) {
                sb.append(iArr[i8]);
                i8++;
                if (i8 != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (m2400g instanceof double[]) {
            double[] dArr = (double[]) m2400g;
            while (i8 < dArr.length) {
                sb.append(dArr[i8]);
                i8++;
                if (i8 != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(m2400g instanceof C1189e[])) {
            return null;
        }
        C1189e[] c1189eArr = (C1189e[]) m2400g;
        while (i8 < c1189eArr.length) {
            sb.append(c1189eArr[i8].f4034a);
            sb.append('/');
            sb.append(c1189eArr[i8].f4035b);
            i8++;
            if (i8 != c1189eArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:52), block:B:162:0x0033 */
    /* JADX WARN: Removed duplicated region for block: B:165:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v22, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v23, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r15v24, types: [G1.e[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v25, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v26, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v27, types: [G1.e[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v28, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v29, types: [double[], java.io.Serializable] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m2400g(ByteOrder byteOrder) {
        C1186b c1186b;
        InputStream inputStream;
        byte b8;
        String sb;
        int i8 = 0;
        byte[] bArr = this.f4029d;
        InputStream inputStream2 = null;
        try {
            try {
                try {
                    c1186b = new C1186b(bArr);
                    try {
                        c1186b.f4023o = byteOrder;
                        int i9 = this.f4026a;
                        int i10 = this.f4027b;
                        switch (i9) {
                            case 1:
                            case 6:
                                if (bArr.length != 1 || (b8 = bArr[0]) < 0 || b8 > 1) {
                                    String str = new String(bArr, C1191g.f4047L);
                                    try {
                                        c1186b.close();
                                        return str;
                                    } catch (IOException e3) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                        return str;
                                    }
                                }
                                String str2 = new String(new char[]{(char) (b8 + 48)});
                                try {
                                    c1186b.close();
                                    return str2;
                                } catch (IOException e8) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                    return str2;
                                }
                            case 2:
                            case 7:
                                if (i10 >= C1191g.f4039D.length) {
                                    int i11 = 0;
                                    while (true) {
                                        byte[] bArr2 = C1191g.f4039D;
                                        if (i11 >= bArr2.length) {
                                            i8 = bArr2.length;
                                        } else if (bArr[i11] == bArr2[i11]) {
                                            i11++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                try {
                                    while (i8 < i10) {
                                        byte b9 = bArr[i8];
                                        if (b9 == 0) {
                                            sb = sb2.toString();
                                            c1186b.close();
                                            return sb;
                                        }
                                        if (b9 >= 32) {
                                            sb2.append((char) b9);
                                        } else {
                                            sb2.append('?');
                                        }
                                        i8++;
                                    }
                                    c1186b.close();
                                    return sb;
                                } catch (IOException e9) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                    return sb;
                                }
                                sb = sb2.toString();
                            case 3:
                                ?? r15 = new int[i10];
                                while (i8 < i10) {
                                    r15[i8] = c1186b.readUnsignedShort();
                                    i8++;
                                }
                                try {
                                    c1186b.close();
                                    return r15;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                    return r15;
                                }
                            case 4:
                                ?? r152 = new long[i10];
                                while (i8 < i10) {
                                    r152[i8] = c1186b.readInt() & 4294967295L;
                                    i8++;
                                }
                                try {
                                    c1186b.close();
                                    return r152;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                    return r152;
                                }
                            case 5:
                                ?? r153 = new C1189e[i10];
                                while (i8 < i10) {
                                    r153[i8] = new C1189e(c1186b.readInt() & 4294967295L, c1186b.readInt() & 4294967295L);
                                    i8++;
                                }
                                try {
                                    c1186b.close();
                                    return r153;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                    return r153;
                                }
                            case 8:
                                ?? r154 = new int[i10];
                                while (i8 < i10) {
                                    r154[i8] = c1186b.readShort();
                                    i8++;
                                }
                                try {
                                    c1186b.close();
                                    return r154;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                    return r154;
                                }
                            case 9:
                                ?? r155 = new int[i10];
                                while (i8 < i10) {
                                    r155[i8] = c1186b.readInt();
                                    i8++;
                                }
                                try {
                                    c1186b.close();
                                    return r155;
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                    return r155;
                                }
                            case 10:
                                ?? r156 = new C1189e[i10];
                                while (i8 < i10) {
                                    r156[i8] = new C1189e(c1186b.readInt(), c1186b.readInt());
                                    i8++;
                                }
                                try {
                                    c1186b.close();
                                    return r156;
                                } catch (IOException e15) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                                    return r156;
                                }
                            case 11:
                                ?? r157 = new double[i10];
                                while (i8 < i10) {
                                    r157[i8] = c1186b.readFloat();
                                    i8++;
                                }
                                try {
                                    c1186b.close();
                                    return r157;
                                } catch (IOException e16) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                                    return r157;
                                }
                            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                ?? r158 = new double[i10];
                                while (i8 < i10) {
                                    r158[i8] = c1186b.readDouble();
                                    i8++;
                                }
                                try {
                                    c1186b.close();
                                    return r158;
                                } catch (IOException e17) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                                    return r158;
                                }
                            default:
                                c1186b.close();
                                return null;
                        }
                    } catch (IOException e18) {
                        e = e18;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (c1186b != null) {
                            c1186b.close();
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e19) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                        }
                    }
                    throw th;
                }
            } catch (IOException e20) {
                e = e20;
                c1186b = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                }
                throw th;
            }
        } catch (IOException e21) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", e21);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(C1191g.f4037B[this.f4026a]);
        sb.append(", data length:");
        return AbstractC0203L.m514o(sb, this.f4029d.length, ")");
    }

    public C1187c(long j8, byte[] bArr, int i8, int i9) {
        this.f4026a = i8;
        this.f4027b = i9;
        this.f4028c = j8;
        this.f4029d = bArr;
    }
}
