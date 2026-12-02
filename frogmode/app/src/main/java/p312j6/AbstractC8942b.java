package p312j6;

import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import p241b7.AbstractC6437i;

/* renamed from: j6.b */
/* loaded from: classes3.dex */
public abstract class AbstractC8942b {
    static {
        new C8941a();
    }

    /* renamed from: a */
    public static byte[] m14910a(ArrayDeque arrayDeque, int i8) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i8) {
            return bArr;
        }
        int length = i8 - bArr.length;
        byte[] copyOf = Arrays.copyOf(bArr, i8);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int min = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, copyOf, i8 - length, min);
            length -= min;
        }
        return copyOf;
    }

    /* renamed from: b */
    public static byte[] m14911b(InputStream inputStream) {
        inputStream.getClass();
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int min = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i8 = 0;
        while (i8 < 2147483639) {
            int min2 = Math.min(min, 2147483639 - i8);
            byte[] bArr = new byte[min2];
            arrayDeque.add(bArr);
            int i9 = 0;
            while (i9 < min2) {
                int read = inputStream.read(bArr, i9, min2 - i9);
                if (read == -1) {
                    return m14910a(arrayDeque, i8);
                }
                i9 += read;
                i8 += read;
            }
            min = AbstractC6437i.m11021K(min * (min < 4096 ? 4 : 2));
        }
        if (inputStream.read() == -1) {
            return m14910a(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }
}
