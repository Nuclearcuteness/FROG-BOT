package p054G1;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import p008B.AbstractC0203L;

/* renamed from: G1.b */
/* loaded from: classes.dex */
public class C1186b extends InputStream implements DataInput {

    /* renamed from: m */
    public final DataInputStream f4021m;

    /* renamed from: n */
    public int f4022n;

    /* renamed from: o */
    public ByteOrder f4023o;

    /* renamed from: p */
    public byte[] f4024p;

    /* renamed from: q */
    public final int f4025q;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1186b(byte[] bArr) {
        this(r0, 0);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.f4025q = bArr.length;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f4021m.available();
    }

    /* renamed from: b */
    public final void m2393b(int i8) {
        int i9 = 0;
        while (i9 < i8) {
            DataInputStream dataInputStream = this.f4021m;
            int i10 = i8 - i9;
            int skip = (int) dataInputStream.skip(i10);
            if (skip <= 0) {
                if (this.f4024p == null) {
                    this.f4024p = new byte[8192];
                }
                skip = dataInputStream.read(this.f4024p, 0, Math.min(8192, i10));
                if (skip == -1) {
                    throw new EOFException(AbstractC0203L.m513n("Reached EOF while skipping ", i8, " bytes."));
                }
            }
            i9 += skip;
        }
        this.f4022n += i9;
    }

    @Override // java.io.InputStream
    public final void mark(int i8) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f4022n++;
        return this.f4021m.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f4022n++;
        return this.f4021m.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        this.f4022n++;
        int read = this.f4021m.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f4022n += 2;
        return this.f4021m.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i8, int i9) {
        this.f4022n += i9;
        this.f4021m.readFully(bArr, i8, i9);
    }

    @Override // java.io.DataInput
    public final int readInt() {
        this.f4022n += 4;
        DataInputStream dataInputStream = this.f4021m;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f4023o;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new IOException("Invalid byte order: " + this.f4023o);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() {
        long j8;
        long j9;
        this.f4022n += 8;
        DataInputStream dataInputStream = this.f4021m;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f4023o;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            j8 = (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8);
            j9 = read;
        } else {
            if (byteOrder != ByteOrder.BIG_ENDIAN) {
                throw new IOException("Invalid byte order: " + this.f4023o);
            }
            j8 = (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8);
            j9 = read8;
        }
        return j8 + j9;
    }

    @Override // java.io.DataInput
    public final short readShort() {
        this.f4022n += 2;
        DataInputStream dataInputStream = this.f4021m;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f4023o;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((read2 << 8) + read);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((read << 8) + read2);
        }
        throw new IOException("Invalid byte order: " + this.f4023o);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f4022n += 2;
        return this.f4021m.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f4022n++;
        return this.f4021m.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        this.f4022n += 2;
        DataInputStream dataInputStream = this.f4021m;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f4023o;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (read2 << 8) + read;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (read << 8) + read2;
        }
        throw new IOException("Invalid byte order: " + this.f4023o);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i8) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1186b(InputStream inputStream) {
        this(inputStream, 0);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i8, int i9) {
        int read = this.f4021m.read(bArr, i8, i9);
        this.f4022n += read;
        return read;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) {
        this.f4022n += bArr.length;
        this.f4021m.readFully(bArr);
    }

    public C1186b(InputStream inputStream, int i8) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f4021m = dataInputStream;
        dataInputStream.mark(0);
        this.f4022n = 0;
        this.f4023o = byteOrder;
        this.f4025q = inputStream instanceof C1186b ? ((C1186b) inputStream).f4025q : -1;
    }
}
